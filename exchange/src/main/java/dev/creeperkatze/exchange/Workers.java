package dev.creeperkatze.exchange;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

final class Workers implements AutoCloseable {
	// Half the cores at low priority keeps the computer usable
	private static final int THREADS = Math.clamp(Runtime.getRuntime().availableProcessors() / 2, 1, 8);
	private static final int MAX_LOGGED_FAILURES = 10;

	private final ExecutorService executor;
	// Bounds the queued areas to keep memory low
	private final Semaphore queued = new Semaphore(THREADS * 2);
	private final AtomicInteger failures = new AtomicInteger();

	interface Task {
		void run() throws Exception;
	}

	Workers() {
		AtomicInteger count = new AtomicInteger();
		this.executor = Executors.newFixedThreadPool(THREADS, runnable -> {
			Thread thread = new Thread(runnable, "Exchange Worker " + count.incrementAndGet());
			thread.setDaemon(true);
			thread.setPriority(Thread.MIN_PRIORITY);
			return thread;
		});
	}

	void submit(String area, Task task) {
		this.queued.acquireUninterruptibly();
		this.executor.execute(() -> {
			try {
				task.run();
			} catch (Exception e) {
				if (this.failures.incrementAndGet() <= MAX_LOGGED_FAILURES) {
					Exchange.LOGGER.warn("Failed to copy the LODs at {}", area, e);
				}
			} finally {
				this.queued.release();
			}
		});
	}

	@Override
	public void close() throws InterruptedException {
		this.executor.shutdown();
		this.executor.awaitTermination(Long.MAX_VALUE, TimeUnit.DAYS);
		if (this.failures.get() > 0) {
			Exchange.LOGGER.warn("Skipped {} areas that failed to copy", this.failures.get());
		}
	}
}
