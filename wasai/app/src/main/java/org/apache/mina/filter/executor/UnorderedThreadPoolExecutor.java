package org.apache.mina.filter.executor;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.apache.mina.core.session.IoEvent;

/* loaded from: classes2.dex */
public class UnorderedThreadPoolExecutor extends ThreadPoolExecutor {
    private static final Runnable EXIT_SIGNAL = new Runnable() { // from class: org.apache.mina.filter.executor.UnorderedThreadPoolExecutor.1
        @Override // java.lang.Runnable
        public void run() {
            throw new Error("This method shouldn't be called. Please file a bug report.");
        }
    };
    private long completedTaskCount;
    private volatile int corePoolSize;
    private final AtomicInteger idleWorkers;
    private volatile int largestPoolSize;
    private volatile int maximumPoolSize;
    private final IoEventQueueHandler queueHandler;
    private volatile boolean shutdown;
    private final Set<Worker> workers;

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void purge() {
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void setRejectedExecutionHandler(RejectedExecutionHandler rejectedExecutionHandler) {
    }

    public UnorderedThreadPoolExecutor() {
        this(16);
    }

    public UnorderedThreadPoolExecutor(int i) {
        this(0, i);
    }

    public UnorderedThreadPoolExecutor(int i, int i2) {
        this(i, i2, 30L, TimeUnit.SECONDS);
    }

    public UnorderedThreadPoolExecutor(int i, int i2, long j, TimeUnit timeUnit) {
        this(i, i2, j, timeUnit, Executors.defaultThreadFactory());
    }

    public UnorderedThreadPoolExecutor(int i, int i2, long j, TimeUnit timeUnit, IoEventQueueHandler ioEventQueueHandler) {
        this(i, i2, j, timeUnit, Executors.defaultThreadFactory(), ioEventQueueHandler);
    }

    public UnorderedThreadPoolExecutor(int i, int i2, long j, TimeUnit timeUnit, ThreadFactory threadFactory) {
        this(i, i2, j, timeUnit, threadFactory, null);
    }

    public UnorderedThreadPoolExecutor(int i, int i2, long j, TimeUnit timeUnit, ThreadFactory threadFactory, IoEventQueueHandler ioEventQueueHandler) {
        super(0, 1, j, timeUnit, new LinkedBlockingQueue(), threadFactory, new ThreadPoolExecutor.AbortPolicy());
        this.workers = new HashSet();
        this.idleWorkers = new AtomicInteger();
        if (i < 0) {
            throw new IllegalArgumentException("corePoolSize: " + i);
        } else if (i2 == 0 || i2 < i) {
            throw new IllegalArgumentException("maximumPoolSize: " + i2);
        } else {
            IoEventQueueHandler ioEventQueueHandler2 = ioEventQueueHandler == null ? IoEventQueueHandler.NOOP : ioEventQueueHandler;
            this.corePoolSize = i;
            this.maximumPoolSize = i2;
            this.queueHandler = ioEventQueueHandler2;
        }
    }

    public IoEventQueueHandler getQueueHandler() {
        return this.queueHandler;
    }

    private void addWorker() {
        synchronized (this.workers) {
            if (this.workers.size() < this.maximumPoolSize) {
                Worker worker = new Worker();
                Thread newThread = getThreadFactory().newThread(worker);
                this.idleWorkers.incrementAndGet();
                newThread.start();
                this.workers.add(worker);
                if (this.workers.size() > this.largestPoolSize) {
                    this.largestPoolSize = this.workers.size();
                }
            }
        }
    }

    private void addWorkerIfNecessary() {
        if (this.idleWorkers.get() == 0) {
            synchronized (this.workers) {
                if (this.workers.isEmpty() || this.idleWorkers.get() == 0) {
                    addWorker();
                }
            }
        }
    }

    private void removeWorker() {
        synchronized (this.workers) {
            if (this.workers.size() > this.corePoolSize) {
                getQueue().offer(EXIT_SIGNAL);
            }
        }
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public int getMaximumPoolSize() {
        return this.maximumPoolSize;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void setMaximumPoolSize(int i) {
        if (i <= 0 || i < this.corePoolSize) {
            throw new IllegalArgumentException("maximumPoolSize: " + i);
        }
        synchronized (this.workers) {
            this.maximumPoolSize = i;
            for (int size = this.workers.size() - i; size > 0; size--) {
                removeWorker();
            }
        }
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
    public boolean awaitTermination(long j, TimeUnit timeUnit) throws InterruptedException {
        long currentTimeMillis = System.currentTimeMillis() + timeUnit.toMillis(j);
        synchronized (this.workers) {
            while (!isTerminated()) {
                long currentTimeMillis2 = currentTimeMillis - System.currentTimeMillis();
                if (currentTimeMillis2 <= 0) {
                    break;
                }
                this.workers.wait(currentTimeMillis2);
            }
        }
        return isTerminated();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return this.shutdown;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        boolean isEmpty;
        if (!this.shutdown) {
            return false;
        }
        synchronized (this.workers) {
            isEmpty = this.workers.isEmpty();
        }
        return isEmpty;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
    public void shutdown() {
        if (!this.shutdown) {
            this.shutdown = true;
            synchronized (this.workers) {
                for (int size = this.workers.size(); size > 0; size--) {
                    getQueue().offer(EXIT_SIGNAL);
                }
            }
        }
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
    public List<Runnable> shutdownNow() {
        shutdown();
        ArrayList arrayList = new ArrayList();
        while (true) {
            Runnable poll = getQueue().poll();
            if (poll == null) {
                return arrayList;
            }
            if (poll == EXIT_SIGNAL) {
                getQueue().offer(EXIT_SIGNAL);
                Thread.yield();
            } else {
                getQueueHandler().polled(this, (IoEvent) poll);
                arrayList.add(poll);
            }
        }
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        if (this.shutdown) {
            rejectTask(runnable);
        }
        checkTaskType(runnable);
        IoEvent ioEvent = (IoEvent) runnable;
        boolean accept = this.queueHandler.accept(this, ioEvent);
        if (accept) {
            getQueue().offer(ioEvent);
        }
        addWorkerIfNecessary();
        if (accept) {
            this.queueHandler.offered(this, ioEvent);
        }
    }

    private void rejectTask(Runnable runnable) {
        getRejectedExecutionHandler().rejectedExecution(runnable, this);
    }

    private void checkTaskType(Runnable runnable) {
        if (!(runnable instanceof IoEvent)) {
            throw new IllegalArgumentException("task must be an IoEvent or its subclass.");
        }
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public int getActiveCount() {
        int size;
        synchronized (this.workers) {
            size = this.workers.size() - this.idleWorkers.get();
        }
        return size;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public long getCompletedTaskCount() {
        long j;
        synchronized (this.workers) {
            j = this.completedTaskCount;
            for (Worker worker : this.workers) {
                j += worker.completedTaskCount.get();
            }
        }
        return j;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public int getLargestPoolSize() {
        return this.largestPoolSize;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public int getPoolSize() {
        int size;
        synchronized (this.workers) {
            size = this.workers.size();
        }
        return size;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public long getTaskCount() {
        return getCompletedTaskCount();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public boolean isTerminating() {
        boolean z;
        synchronized (this.workers) {
            z = isShutdown() && !isTerminated();
        }
        return z;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public int prestartAllCoreThreads() {
        int i;
        synchronized (this.workers) {
            i = 0;
            for (int size = this.corePoolSize - this.workers.size(); size > 0; size--) {
                addWorker();
                i++;
            }
        }
        return i;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public boolean prestartCoreThread() {
        synchronized (this.workers) {
            if (this.workers.size() >= this.corePoolSize) {
                return false;
            }
            addWorker();
            return true;
        }
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public boolean remove(Runnable runnable) {
        boolean remove = super.remove(runnable);
        if (remove) {
            getQueueHandler().polled(this, (IoEvent) runnable);
        }
        return remove;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public int getCorePoolSize() {
        return this.corePoolSize;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void setCorePoolSize(int i) {
        if (i < 0) {
            throw new IllegalArgumentException("corePoolSize: " + i);
        } else if (i <= this.maximumPoolSize) {
            synchronized (this.workers) {
                if (this.corePoolSize > i) {
                    for (int i2 = this.corePoolSize - i; i2 > 0; i2--) {
                        removeWorker();
                    }
                }
                this.corePoolSize = i;
            }
        } else {
            throw new IllegalArgumentException("corePoolSize exceeds maximumPoolSize");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class Worker implements Runnable {
        private AtomicLong completedTaskCount;
        private Thread thread;

        private Worker() {
            this.completedTaskCount = new AtomicLong(0L);
        }

        /* JADX WARN: Code restructure failed: missing block: B:9:0x002e, code lost:
            r7.this$0.workers.remove(r7);
         */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void run() {
            /*
                r7 = this;
                java.lang.Thread r0 = java.lang.Thread.currentThread()
                r7.thread = r0
            L_0x0006:
                java.lang.Runnable r0 = r7.fetchTask()     // Catch: all -> 0x009c
                org.apache.mina.filter.executor.UnorderedThreadPoolExecutor r1 = org.apache.mina.filter.executor.UnorderedThreadPoolExecutor.this     // Catch: all -> 0x009c
                java.util.concurrent.atomic.AtomicInteger r1 = org.apache.mina.filter.executor.UnorderedThreadPoolExecutor.access$200(r1)     // Catch: all -> 0x009c
                r1.decrementAndGet()     // Catch: all -> 0x009c
                if (r0 != 0) goto L_0x003e
                org.apache.mina.filter.executor.UnorderedThreadPoolExecutor r1 = org.apache.mina.filter.executor.UnorderedThreadPoolExecutor.this     // Catch: all -> 0x009c
                java.util.Set r1 = org.apache.mina.filter.executor.UnorderedThreadPoolExecutor.access$300(r1)     // Catch: all -> 0x009c
                monitor-enter(r1)     // Catch: all -> 0x009c
                org.apache.mina.filter.executor.UnorderedThreadPoolExecutor r2 = org.apache.mina.filter.executor.UnorderedThreadPoolExecutor.this     // Catch: all -> 0x003b
                java.util.Set r2 = org.apache.mina.filter.executor.UnorderedThreadPoolExecutor.access$300(r2)     // Catch: all -> 0x003b
                int r2 = r2.size()     // Catch: all -> 0x003b
                org.apache.mina.filter.executor.UnorderedThreadPoolExecutor r3 = org.apache.mina.filter.executor.UnorderedThreadPoolExecutor.this     // Catch: all -> 0x003b
                int r3 = org.apache.mina.filter.executor.UnorderedThreadPoolExecutor.access$400(r3)     // Catch: all -> 0x003b
                if (r2 <= r3) goto L_0x0039
                org.apache.mina.filter.executor.UnorderedThreadPoolExecutor r0 = org.apache.mina.filter.executor.UnorderedThreadPoolExecutor.this     // Catch: all -> 0x003b
                java.util.Set r0 = org.apache.mina.filter.executor.UnorderedThreadPoolExecutor.access$300(r0)     // Catch: all -> 0x003b
                r0.remove(r7)     // Catch: all -> 0x003b
                monitor-exit(r1)     // Catch: all -> 0x003b
                goto L_0x0044
            L_0x0039:
                monitor-exit(r1)     // Catch: all -> 0x003b
                goto L_0x003e
            L_0x003b:
                r0 = move-exception
                monitor-exit(r1)     // Catch: all -> 0x003b
                throw r0     // Catch: all -> 0x009c
            L_0x003e:
                java.lang.Runnable r1 = org.apache.mina.filter.executor.UnorderedThreadPoolExecutor.access$500()     // Catch: all -> 0x009c
                if (r0 != r1) goto L_0x0072
            L_0x0044:
                org.apache.mina.filter.executor.UnorderedThreadPoolExecutor r0 = org.apache.mina.filter.executor.UnorderedThreadPoolExecutor.this
                java.util.Set r1 = org.apache.mina.filter.executor.UnorderedThreadPoolExecutor.access$300(r0)
                monitor-enter(r1)
                org.apache.mina.filter.executor.UnorderedThreadPoolExecutor r0 = org.apache.mina.filter.executor.UnorderedThreadPoolExecutor.this     // Catch: all -> 0x006f
                java.util.Set r0 = org.apache.mina.filter.executor.UnorderedThreadPoolExecutor.access$300(r0)     // Catch: all -> 0x006f
                r0.remove(r7)     // Catch: all -> 0x006f
                org.apache.mina.filter.executor.UnorderedThreadPoolExecutor r0 = org.apache.mina.filter.executor.UnorderedThreadPoolExecutor.this     // Catch: all -> 0x006f
                long r2 = org.apache.mina.filter.executor.UnorderedThreadPoolExecutor.access$700(r0)     // Catch: all -> 0x006f
                java.util.concurrent.atomic.AtomicLong r4 = r7.completedTaskCount     // Catch: all -> 0x006f
                long r4 = r4.get()     // Catch: all -> 0x006f
                long r2 = r2 + r4
                org.apache.mina.filter.executor.UnorderedThreadPoolExecutor.access$702(r0, r2)     // Catch: all -> 0x006f
                org.apache.mina.filter.executor.UnorderedThreadPoolExecutor r0 = org.apache.mina.filter.executor.UnorderedThreadPoolExecutor.this     // Catch: all -> 0x006f
                java.util.Set r0 = org.apache.mina.filter.executor.UnorderedThreadPoolExecutor.access$300(r0)     // Catch: all -> 0x006f
                r0.notifyAll()     // Catch: all -> 0x006f
                monitor-exit(r1)     // Catch: all -> 0x006f
                return
            L_0x006f:
                r0 = move-exception
                monitor-exit(r1)     // Catch: all -> 0x006f
                throw r0
            L_0x0072:
                if (r0 == 0) goto L_0x0091
                org.apache.mina.filter.executor.UnorderedThreadPoolExecutor r1 = org.apache.mina.filter.executor.UnorderedThreadPoolExecutor.this     // Catch: all -> 0x0086
                org.apache.mina.filter.executor.IoEventQueueHandler r1 = org.apache.mina.filter.executor.UnorderedThreadPoolExecutor.access$600(r1)     // Catch: all -> 0x0086
                org.apache.mina.filter.executor.UnorderedThreadPoolExecutor r2 = org.apache.mina.filter.executor.UnorderedThreadPoolExecutor.this     // Catch: all -> 0x0086
                r3 = r0
                org.apache.mina.core.session.IoEvent r3 = (org.apache.mina.core.session.IoEvent) r3     // Catch: all -> 0x0086
                r1.polled(r2, r3)     // Catch: all -> 0x0086
                r7.runTask(r0)     // Catch: all -> 0x0086
                goto L_0x0091
            L_0x0086:
                r0 = move-exception
                org.apache.mina.filter.executor.UnorderedThreadPoolExecutor r1 = org.apache.mina.filter.executor.UnorderedThreadPoolExecutor.this     // Catch: all -> 0x009c
                java.util.concurrent.atomic.AtomicInteger r1 = org.apache.mina.filter.executor.UnorderedThreadPoolExecutor.access$200(r1)     // Catch: all -> 0x009c
                r1.incrementAndGet()     // Catch: all -> 0x009c
                throw r0     // Catch: all -> 0x009c
            L_0x0091:
                org.apache.mina.filter.executor.UnorderedThreadPoolExecutor r0 = org.apache.mina.filter.executor.UnorderedThreadPoolExecutor.this     // Catch: all -> 0x009c
                java.util.concurrent.atomic.AtomicInteger r0 = org.apache.mina.filter.executor.UnorderedThreadPoolExecutor.access$200(r0)     // Catch: all -> 0x009c
                r0.incrementAndGet()     // Catch: all -> 0x009c
                goto L_0x0006
            L_0x009c:
                r0 = move-exception
                org.apache.mina.filter.executor.UnorderedThreadPoolExecutor r1 = org.apache.mina.filter.executor.UnorderedThreadPoolExecutor.this
                java.util.Set r1 = org.apache.mina.filter.executor.UnorderedThreadPoolExecutor.access$300(r1)
                monitor-enter(r1)
                org.apache.mina.filter.executor.UnorderedThreadPoolExecutor r2 = org.apache.mina.filter.executor.UnorderedThreadPoolExecutor.this     // Catch: all -> 0x00c8
                java.util.Set r2 = org.apache.mina.filter.executor.UnorderedThreadPoolExecutor.access$300(r2)     // Catch: all -> 0x00c8
                r2.remove(r7)     // Catch: all -> 0x00c8
                org.apache.mina.filter.executor.UnorderedThreadPoolExecutor r2 = org.apache.mina.filter.executor.UnorderedThreadPoolExecutor.this     // Catch: all -> 0x00c8
                long r3 = org.apache.mina.filter.executor.UnorderedThreadPoolExecutor.access$700(r2)     // Catch: all -> 0x00c8
                java.util.concurrent.atomic.AtomicLong r5 = r7.completedTaskCount     // Catch: all -> 0x00c8
                long r5 = r5.get()     // Catch: all -> 0x00c8
                long r3 = r3 + r5
                org.apache.mina.filter.executor.UnorderedThreadPoolExecutor.access$702(r2, r3)     // Catch: all -> 0x00c8
                org.apache.mina.filter.executor.UnorderedThreadPoolExecutor r2 = org.apache.mina.filter.executor.UnorderedThreadPoolExecutor.this     // Catch: all -> 0x00c8
                java.util.Set r2 = org.apache.mina.filter.executor.UnorderedThreadPoolExecutor.access$300(r2)     // Catch: all -> 0x00c8
                r2.notifyAll()     // Catch: all -> 0x00c8
                monitor-exit(r1)     // Catch: all -> 0x00c8
                throw r0
            L_0x00c8:
                r0 = move-exception
                monitor-exit(r1)     // Catch: all -> 0x00c8
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: org.apache.mina.filter.executor.UnorderedThreadPoolExecutor.Worker.run():void");
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x002e, code lost:
            return r5;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private java.lang.Runnable fetchTask() {
            /*
                r10 = this;
                long r0 = java.lang.System.currentTimeMillis()
                org.apache.mina.filter.executor.UnorderedThreadPoolExecutor r2 = org.apache.mina.filter.executor.UnorderedThreadPoolExecutor.this
                java.util.concurrent.TimeUnit r3 = java.util.concurrent.TimeUnit.MILLISECONDS
                long r2 = r2.getKeepAliveTime(r3)
                long r2 = r2 + r0
                r4 = 0
            L_0x000e:
                long r5 = r2 - r0
                r7 = 0
                int r9 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
                if (r9 > 0) goto L_0x0017
                goto L_0x002e
            L_0x0017:
                org.apache.mina.filter.executor.UnorderedThreadPoolExecutor r7 = org.apache.mina.filter.executor.UnorderedThreadPoolExecutor.this     // Catch: all -> 0x002f
                java.util.concurrent.BlockingQueue r7 = r7.getQueue()     // Catch: all -> 0x002f
                java.util.concurrent.TimeUnit r8 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch: all -> 0x002f
                java.lang.Object r5 = r7.poll(r5, r8)     // Catch: all -> 0x002f
                java.lang.Runnable r5 = (java.lang.Runnable) r5     // Catch: all -> 0x002f
                if (r5 != 0) goto L_0x002d
                java.lang.System.currentTimeMillis()     // Catch: InterruptedException -> 0x002b
                goto L_0x002d
            L_0x002b:
                r4 = r5
                goto L_0x000e
            L_0x002d:
                r4 = r5
            L_0x002e:
                return r4
            L_0x002f:
                r5 = move-exception
                if (r4 != 0) goto L_0x0036
                long r0 = java.lang.System.currentTimeMillis()     // Catch: InterruptedException -> 0x000e
            L_0x0036:
                throw r5     // Catch: InterruptedException -> 0x000e
            */
            throw new UnsupportedOperationException("Method not decompiled: org.apache.mina.filter.executor.UnorderedThreadPoolExecutor.Worker.fetchTask():java.lang.Runnable");
        }

        private void runTask(Runnable runnable) {
            RuntimeException e;
            boolean z;
            UnorderedThreadPoolExecutor.this.beforeExecute(this.thread, runnable);
            try {
                runnable.run();
                z = true;
                try {
                    UnorderedThreadPoolExecutor.this.afterExecute(runnable, null);
                    this.completedTaskCount.incrementAndGet();
                } catch (RuntimeException e2) {
                    e = e2;
                    if (!z) {
                        UnorderedThreadPoolExecutor.this.afterExecute(runnable, e);
                    }
                    throw e;
                }
            } catch (RuntimeException e3) {
                e = e3;
                z = false;
            }
        }
    }
}
