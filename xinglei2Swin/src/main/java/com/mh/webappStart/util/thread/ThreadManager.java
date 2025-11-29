package com.mh.webappStart.util.thread;

import androidx.annotation.Nullable;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

public class ThreadManager {
    private static volatile ThreadManager instance;
    private long lastExcuteTime = 0;
    private ThreadPoolExecutor poolExecutor = new ThreadPoolExecutor(50, Integer.MAX_VALUE, 0, TimeUnit.MILLISECONDS, this.threadQueue, this.smartThreadFactory, this.smartRejectHandler);
    private SmartRejectHandler smartRejectHandler = new SmartRejectHandler();
    private SmartThreadFactory smartThreadFactory = new SmartThreadFactory();
    private LinkedBlockingQueue<Runnable> threadQueue = new LinkedBlockingQueue();

    static class SmartRejectHandler implements RejectedExecutionHandler {
        SmartRejectHandler() {
        }

        public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
            if (threadPoolExecutor.isShutdown()) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Task ");
                stringBuilder.append(runnable.toString());
                stringBuilder.append(" rejected from ");
                stringBuilder.append(threadPoolExecutor.toString());
                stringBuilder.append("\n pool is shutdown!");
                throw new RejectedExecutionException(stringBuilder.toString());
            }
            threadPoolExecutor.execute(runnable);
        }
    }

    static class SmartThreadFactory implements ThreadFactory {
        private static final AtomicInteger poolNumber = new AtomicInteger(1);
        private final ThreadGroup group;
        private String namePrefix;
        private final AtomicInteger threadNumber = new AtomicInteger(1);

        SmartThreadFactory() {
            ThreadGroup threadGroup;
            SecurityManager securityManager = System.getSecurityManager();
            if (securityManager != null) {
                threadGroup = securityManager.getThreadGroup();
            } else {
                threadGroup = Thread.currentThread().getThreadGroup();
            }
            this.group = threadGroup;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("pool-");
            stringBuilder.append(poolNumber.getAndIncrement());
            stringBuilder.append("-thread-");
            this.namePrefix = stringBuilder.toString();
        }

        public Thread newThread(Runnable runnable) {
            ThreadGroup threadGroup = this.group;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.namePrefix);
            stringBuilder.append(this.threadNumber.getAndIncrement());
            Thread thread = new Thread(threadGroup, runnable, stringBuilder.toString());
            if (thread.isDaemon() != null) {
                thread.setDaemon(null);
            }
            if (thread.getPriority() != 5) {
                thread.setPriority(5);
            }
            return thread;
        }
    }

    public static ThreadManager getInstance() {
        if (instance == null) {
            synchronized (ThreadManager.class) {
                if (instance == null) {
                    instance = new ThreadManager();
                }
            }
        }
        return instance;
    }

    private ThreadManager() {
    }

    public boolean executeTaskWithoutException(@Nullable Runnable runnable) {
        try {
            execute(runnable);
            return true;
        } catch (Runnable runnable2) {
            runnable2.printStackTrace();
            return null;
        }
    }

    public Future submitTaskWithoutException(@Nullable Callable callable) {
        try {
            return submit(callable);
        } catch (Callable callable2) {
            callable2.printStackTrace();
            return null;
        }
    }

    public void executeTask(@Nullable Runnable runnable) throws Exception {
        execute(runnable);
    }

    private void execute(Runnable runnable) throws Exception {
        this.poolExecutor.execute(runnable);
    }

    private Future submit(Callable callable) throws Exception {
        return this.poolExecutor.submit(callable);
    }
}
