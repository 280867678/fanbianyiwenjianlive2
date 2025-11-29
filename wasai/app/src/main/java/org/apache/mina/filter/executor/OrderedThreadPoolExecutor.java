package org.apache.mina.filter.executor;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.apache.mina.core.session.AttributeKey;
import org.apache.mina.core.session.DummySession;
import org.apache.mina.core.session.IoEvent;
import org.apache.mina.core.session.IoSession;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* loaded from: classes2.dex */
public class OrderedThreadPoolExecutor extends ThreadPoolExecutor {
    private static final int DEFAULT_INITIAL_THREAD_POOL_SIZE = 0;
    private static final int DEFAULT_KEEP_ALIVE = 30;
    private static final int DEFAULT_MAX_THREAD_POOL = 16;
    private final AttributeKey TASKS_QUEUE;
    private long completedTaskCount;
    private final IoEventQueueHandler eventQueueHandler;
    private final AtomicInteger idleWorkers;
    private volatile int largestPoolSize;
    private volatile boolean shutdown;
    private final BlockingQueue<IoSession> waitingSessions;
    private final Set<Worker> workers;
    private static final Logger LOGGER = LoggerFactory.getLogger(OrderedThreadPoolExecutor.class);
    private static final IoSession EXIT_SIGNAL = new DummySession();

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void purge() {
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void setRejectedExecutionHandler(RejectedExecutionHandler rejectedExecutionHandler) {
    }

    public OrderedThreadPoolExecutor() {
        this(0, 16, 30L, TimeUnit.SECONDS, Executors.defaultThreadFactory(), null);
    }

    public OrderedThreadPoolExecutor(int i) {
        this(0, i, 30L, TimeUnit.SECONDS, Executors.defaultThreadFactory(), null);
    }

    public OrderedThreadPoolExecutor(int i, int i2) {
        this(i, i2, 30L, TimeUnit.SECONDS, Executors.defaultThreadFactory(), null);
    }

    public OrderedThreadPoolExecutor(int i, int i2, long j, TimeUnit timeUnit) {
        this(i, i2, j, timeUnit, Executors.defaultThreadFactory(), null);
    }

    public OrderedThreadPoolExecutor(int i, int i2, long j, TimeUnit timeUnit, IoEventQueueHandler ioEventQueueHandler) {
        this(i, i2, j, timeUnit, Executors.defaultThreadFactory(), ioEventQueueHandler);
    }

    public OrderedThreadPoolExecutor(int i, int i2, long j, TimeUnit timeUnit, ThreadFactory threadFactory) {
        this(i, i2, j, timeUnit, threadFactory, null);
    }

    public OrderedThreadPoolExecutor(int i, int i2, long j, TimeUnit timeUnit, ThreadFactory threadFactory, IoEventQueueHandler ioEventQueueHandler) {
        super(0, 1, j, timeUnit, new SynchronousQueue(), threadFactory, new ThreadPoolExecutor.AbortPolicy());
        this.TASKS_QUEUE = new AttributeKey(getClass(), "tasksQueue");
        this.waitingSessions = new LinkedBlockingQueue();
        this.workers = new HashSet();
        this.idleWorkers = new AtomicInteger();
        if (i < 0) {
            throw new IllegalArgumentException("corePoolSize: " + i);
        } else if (i2 == 0 || i2 < i) {
            throw new IllegalArgumentException("maximumPoolSize: " + i2);
        } else {
            super.setCorePoolSize(i);
            super.setMaximumPoolSize(i2);
            if (ioEventQueueHandler == null) {
                this.eventQueueHandler = IoEventQueueHandler.NOOP;
            } else {
                this.eventQueueHandler = ioEventQueueHandler;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public SessionTasksQueue getSessionTasksQueue(IoSession ioSession) {
        SessionTasksQueue sessionTasksQueue = (SessionTasksQueue) ioSession.getAttribute(this.TASKS_QUEUE);
        if (sessionTasksQueue != null) {
            return sessionTasksQueue;
        }
        SessionTasksQueue sessionTasksQueue2 = new SessionTasksQueue();
        SessionTasksQueue sessionTasksQueue3 = (SessionTasksQueue) ioSession.setAttributeIfAbsent(this.TASKS_QUEUE, sessionTasksQueue2);
        return sessionTasksQueue3 != null ? sessionTasksQueue3 : sessionTasksQueue2;
    }

    public IoEventQueueHandler getQueueHandler() {
        return this.eventQueueHandler;
    }

    private void addWorker() {
        synchronized (this.workers) {
            if (this.workers.size() < super.getMaximumPoolSize()) {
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
            if (this.workers.size() > super.getCorePoolSize()) {
                this.waitingSessions.offer(EXIT_SIGNAL);
            }
        }
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public int getMaximumPoolSize() {
        return super.getMaximumPoolSize();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void setMaximumPoolSize(int i) {
        if (i <= 0 || i < super.getCorePoolSize()) {
            throw new IllegalArgumentException("maximumPoolSize: " + i);
        }
        synchronized (this.workers) {
            super.setMaximumPoolSize(i);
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
                    this.waitingSessions.offer(EXIT_SIGNAL);
                }
            }
        }
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
    public List<Runnable> shutdownNow() {
        shutdown();
        ArrayList arrayList = new ArrayList();
        while (true) {
            IoSession poll = this.waitingSessions.poll();
            if (poll == null) {
                return arrayList;
            }
            IoSession ioSession = EXIT_SIGNAL;
            if (poll == ioSession) {
                this.waitingSessions.offer(ioSession);
                Thread.yield();
            } else {
                SessionTasksQueue sessionTasksQueue = (SessionTasksQueue) poll.getAttribute(this.TASKS_QUEUE);
                synchronized (sessionTasksQueue.tasksQueue) {
                    for (Runnable runnable : sessionTasksQueue.tasksQueue) {
                        getQueueHandler().polled(this, (IoEvent) runnable);
                        arrayList.add(runnable);
                    }
                    sessionTasksQueue.tasksQueue.clear();
                }
            }
        }
    }

    private void print(Queue<Runnable> queue, IoEvent ioEvent) {
        StringBuilder sb = new StringBuilder();
        sb.append("Adding event ");
        sb.append(ioEvent.getType());
        sb.append(" to session ");
        sb.append(ioEvent.getSession().getId());
        sb.append("\nQueue : [");
        boolean z = true;
        for (Runnable runnable : queue) {
            if (z) {
                z = false;
            } else {
                sb.append(", ");
            }
            sb.append(((IoEvent) runnable).getType());
            sb.append(", ");
        }
        sb.append("]\n");
        LOGGER.debug(sb.toString());
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        if (this.shutdown) {
            rejectTask(runnable);
        }
        checkTaskType(runnable);
        IoEvent ioEvent = (IoEvent) runnable;
        IoSession session = ioEvent.getSession();
        SessionTasksQueue sessionTasksQueue = getSessionTasksQueue(session);
        Queue<Runnable> queue = sessionTasksQueue.tasksQueue;
        boolean accept = this.eventQueueHandler.accept(this, ioEvent);
        boolean z = false;
        if (accept) {
            synchronized (queue) {
                queue.offer(ioEvent);
                if (sessionTasksQueue.processingCompleted) {
                    sessionTasksQueue.processingCompleted = false;
                    z = true;
                }
                if (LOGGER.isDebugEnabled()) {
                    print(queue, ioEvent);
                }
            }
        }
        if (z) {
            this.waitingSessions.offer(session);
        }
        addWorkerIfNecessary();
        if (accept) {
            this.eventQueueHandler.offered(this, ioEvent);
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
            for (int corePoolSize = super.getCorePoolSize() - this.workers.size(); corePoolSize > 0; corePoolSize--) {
                addWorker();
                i++;
            }
        }
        return i;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public boolean prestartCoreThread() {
        synchronized (this.workers) {
            if (this.workers.size() >= super.getCorePoolSize()) {
                return false;
            }
            addWorker();
            return true;
        }
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public BlockingQueue<Runnable> getQueue() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public boolean remove(Runnable runnable) {
        boolean remove;
        checkTaskType(runnable);
        IoEvent ioEvent = (IoEvent) runnable;
        SessionTasksQueue sessionTasksQueue = (SessionTasksQueue) ioEvent.getSession().getAttribute(this.TASKS_QUEUE);
        if (sessionTasksQueue == null) {
            return false;
        }
        Queue queue = sessionTasksQueue.tasksQueue;
        synchronized (queue) {
            remove = queue.remove(runnable);
        }
        if (remove) {
            getQueueHandler().polled(this, ioEvent);
        }
        return remove;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public int getCorePoolSize() {
        return super.getCorePoolSize();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void setCorePoolSize(int i) {
        if (i < 0) {
            throw new IllegalArgumentException("corePoolSize: " + i);
        } else if (i <= super.getMaximumPoolSize()) {
            synchronized (this.workers) {
                if (super.getCorePoolSize() > i) {
                    for (int corePoolSize = super.getCorePoolSize() - i; corePoolSize > 0; corePoolSize--) {
                        removeWorker();
                    }
                }
                super.setCorePoolSize(i);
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
                org.apache.mina.core.session.IoSession r0 = r7.fetchSession()     // Catch: all -> 0x0094
                org.apache.mina.filter.executor.OrderedThreadPoolExecutor r1 = org.apache.mina.filter.executor.OrderedThreadPoolExecutor.this     // Catch: all -> 0x0094
                java.util.concurrent.atomic.AtomicInteger r1 = org.apache.mina.filter.executor.OrderedThreadPoolExecutor.access$500(r1)     // Catch: all -> 0x0094
                r1.decrementAndGet()     // Catch: all -> 0x0094
                if (r0 != 0) goto L_0x003e
                org.apache.mina.filter.executor.OrderedThreadPoolExecutor r1 = org.apache.mina.filter.executor.OrderedThreadPoolExecutor.this     // Catch: all -> 0x0094
                java.util.Set r1 = org.apache.mina.filter.executor.OrderedThreadPoolExecutor.access$600(r1)     // Catch: all -> 0x0094
                monitor-enter(r1)     // Catch: all -> 0x0094
                org.apache.mina.filter.executor.OrderedThreadPoolExecutor r2 = org.apache.mina.filter.executor.OrderedThreadPoolExecutor.this     // Catch: all -> 0x003b
                java.util.Set r2 = org.apache.mina.filter.executor.OrderedThreadPoolExecutor.access$600(r2)     // Catch: all -> 0x003b
                int r2 = r2.size()     // Catch: all -> 0x003b
                org.apache.mina.filter.executor.OrderedThreadPoolExecutor r3 = org.apache.mina.filter.executor.OrderedThreadPoolExecutor.this     // Catch: all -> 0x003b
                int r3 = r3.getCorePoolSize()     // Catch: all -> 0x003b
                if (r2 <= r3) goto L_0x0039
                org.apache.mina.filter.executor.OrderedThreadPoolExecutor r0 = org.apache.mina.filter.executor.OrderedThreadPoolExecutor.this     // Catch: all -> 0x003b
                java.util.Set r0 = org.apache.mina.filter.executor.OrderedThreadPoolExecutor.access$600(r0)     // Catch: all -> 0x003b
                r0.remove(r7)     // Catch: all -> 0x003b
                monitor-exit(r1)     // Catch: all -> 0x003b
                goto L_0x0044
            L_0x0039:
                monitor-exit(r1)     // Catch: all -> 0x003b
                goto L_0x003e
            L_0x003b:
                r0 = move-exception
                monitor-exit(r1)     // Catch: all -> 0x003b
                throw r0     // Catch: all -> 0x0094
            L_0x003e:
                org.apache.mina.core.session.IoSession r1 = org.apache.mina.filter.executor.OrderedThreadPoolExecutor.access$700()     // Catch: all -> 0x0094
                if (r0 != r1) goto L_0x0072
            L_0x0044:
                org.apache.mina.filter.executor.OrderedThreadPoolExecutor r0 = org.apache.mina.filter.executor.OrderedThreadPoolExecutor.this
                java.util.Set r1 = org.apache.mina.filter.executor.OrderedThreadPoolExecutor.access$600(r0)
                monitor-enter(r1)
                org.apache.mina.filter.executor.OrderedThreadPoolExecutor r0 = org.apache.mina.filter.executor.OrderedThreadPoolExecutor.this     // Catch: all -> 0x006f
                java.util.Set r0 = org.apache.mina.filter.executor.OrderedThreadPoolExecutor.access$600(r0)     // Catch: all -> 0x006f
                r0.remove(r7)     // Catch: all -> 0x006f
                org.apache.mina.filter.executor.OrderedThreadPoolExecutor r0 = org.apache.mina.filter.executor.OrderedThreadPoolExecutor.this     // Catch: all -> 0x006f
                long r2 = org.apache.mina.filter.executor.OrderedThreadPoolExecutor.access$900(r0)     // Catch: all -> 0x006f
                java.util.concurrent.atomic.AtomicLong r4 = r7.completedTaskCount     // Catch: all -> 0x006f
                long r4 = r4.get()     // Catch: all -> 0x006f
                long r2 = r2 + r4
                org.apache.mina.filter.executor.OrderedThreadPoolExecutor.access$902(r0, r2)     // Catch: all -> 0x006f
                org.apache.mina.filter.executor.OrderedThreadPoolExecutor r0 = org.apache.mina.filter.executor.OrderedThreadPoolExecutor.this     // Catch: all -> 0x006f
                java.util.Set r0 = org.apache.mina.filter.executor.OrderedThreadPoolExecutor.access$600(r0)     // Catch: all -> 0x006f
                r0.notifyAll()     // Catch: all -> 0x006f
                monitor-exit(r1)     // Catch: all -> 0x006f
                return
            L_0x006f:
                r0 = move-exception
                monitor-exit(r1)     // Catch: all -> 0x006f
                throw r0
            L_0x0072:
                if (r0 == 0) goto L_0x0089
                org.apache.mina.filter.executor.OrderedThreadPoolExecutor r1 = org.apache.mina.filter.executor.OrderedThreadPoolExecutor.this     // Catch: all -> 0x007e
                org.apache.mina.filter.executor.OrderedThreadPoolExecutor$SessionTasksQueue r0 = org.apache.mina.filter.executor.OrderedThreadPoolExecutor.access$800(r1, r0)     // Catch: all -> 0x007e
                r7.runTasks(r0)     // Catch: all -> 0x007e
                goto L_0x0089
            L_0x007e:
                r0 = move-exception
                org.apache.mina.filter.executor.OrderedThreadPoolExecutor r1 = org.apache.mina.filter.executor.OrderedThreadPoolExecutor.this     // Catch: all -> 0x0094
                java.util.concurrent.atomic.AtomicInteger r1 = org.apache.mina.filter.executor.OrderedThreadPoolExecutor.access$500(r1)     // Catch: all -> 0x0094
                r1.incrementAndGet()     // Catch: all -> 0x0094
                throw r0     // Catch: all -> 0x0094
            L_0x0089:
                org.apache.mina.filter.executor.OrderedThreadPoolExecutor r0 = org.apache.mina.filter.executor.OrderedThreadPoolExecutor.this     // Catch: all -> 0x0094
                java.util.concurrent.atomic.AtomicInteger r0 = org.apache.mina.filter.executor.OrderedThreadPoolExecutor.access$500(r0)     // Catch: all -> 0x0094
                r0.incrementAndGet()     // Catch: all -> 0x0094
                goto L_0x0006
            L_0x0094:
                r0 = move-exception
                org.apache.mina.filter.executor.OrderedThreadPoolExecutor r1 = org.apache.mina.filter.executor.OrderedThreadPoolExecutor.this
                java.util.Set r1 = org.apache.mina.filter.executor.OrderedThreadPoolExecutor.access$600(r1)
                monitor-enter(r1)
                org.apache.mina.filter.executor.OrderedThreadPoolExecutor r2 = org.apache.mina.filter.executor.OrderedThreadPoolExecutor.this     // Catch: all -> 0x00c0
                java.util.Set r2 = org.apache.mina.filter.executor.OrderedThreadPoolExecutor.access$600(r2)     // Catch: all -> 0x00c0
                r2.remove(r7)     // Catch: all -> 0x00c0
                org.apache.mina.filter.executor.OrderedThreadPoolExecutor r2 = org.apache.mina.filter.executor.OrderedThreadPoolExecutor.this     // Catch: all -> 0x00c0
                long r3 = org.apache.mina.filter.executor.OrderedThreadPoolExecutor.access$900(r2)     // Catch: all -> 0x00c0
                java.util.concurrent.atomic.AtomicLong r5 = r7.completedTaskCount     // Catch: all -> 0x00c0
                long r5 = r5.get()     // Catch: all -> 0x00c0
                long r3 = r3 + r5
                org.apache.mina.filter.executor.OrderedThreadPoolExecutor.access$902(r2, r3)     // Catch: all -> 0x00c0
                org.apache.mina.filter.executor.OrderedThreadPoolExecutor r2 = org.apache.mina.filter.executor.OrderedThreadPoolExecutor.this     // Catch: all -> 0x00c0
                java.util.Set r2 = org.apache.mina.filter.executor.OrderedThreadPoolExecutor.access$600(r2)     // Catch: all -> 0x00c0
                r2.notifyAll()     // Catch: all -> 0x00c0
                monitor-exit(r1)     // Catch: all -> 0x00c0
                throw r0
            L_0x00c0:
                r0 = move-exception
                monitor-exit(r1)     // Catch: all -> 0x00c0
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: org.apache.mina.filter.executor.OrderedThreadPoolExecutor.Worker.run():void");
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x002e, code lost:
            return r5;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private org.apache.mina.core.session.IoSession fetchSession() {
            /*
                r10 = this;
                long r0 = java.lang.System.currentTimeMillis()
                org.apache.mina.filter.executor.OrderedThreadPoolExecutor r2 = org.apache.mina.filter.executor.OrderedThreadPoolExecutor.this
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
                org.apache.mina.filter.executor.OrderedThreadPoolExecutor r7 = org.apache.mina.filter.executor.OrderedThreadPoolExecutor.this     // Catch: all -> 0x002f
                java.util.concurrent.BlockingQueue r7 = org.apache.mina.filter.executor.OrderedThreadPoolExecutor.access$1000(r7)     // Catch: all -> 0x002f
                java.util.concurrent.TimeUnit r8 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch: all -> 0x002f
                java.lang.Object r5 = r7.poll(r5, r8)     // Catch: all -> 0x002f
                org.apache.mina.core.session.IoSession r5 = (org.apache.mina.core.session.IoSession) r5     // Catch: all -> 0x002f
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
            throw new UnsupportedOperationException("Method not decompiled: org.apache.mina.filter.executor.OrderedThreadPoolExecutor.Worker.fetchSession():org.apache.mina.core.session.IoSession");
        }

        private void runTasks(SessionTasksQueue sessionTasksQueue) {
            Runnable runnable;
            while (true) {
                Queue queue = sessionTasksQueue.tasksQueue;
                synchronized (queue) {
                    runnable = (Runnable) queue.poll();
                    if (runnable == null) {
                        sessionTasksQueue.processingCompleted = true;
                        return;
                    }
                }
                OrderedThreadPoolExecutor.this.eventQueueHandler.polled(OrderedThreadPoolExecutor.this, (IoEvent) runnable);
                runTask(runnable);
            }
        }

        private void runTask(Runnable runnable) {
            RuntimeException e;
            boolean z;
            OrderedThreadPoolExecutor.this.beforeExecute(this.thread, runnable);
            try {
                runnable.run();
                z = true;
                try {
                    OrderedThreadPoolExecutor.this.afterExecute(runnable, null);
                    this.completedTaskCount.incrementAndGet();
                } catch (RuntimeException e2) {
                    e = e2;
                    if (!z) {
                        OrderedThreadPoolExecutor.this.afterExecute(runnable, e);
                    }
                    throw e;
                }
            } catch (RuntimeException e3) {
                e = e3;
                z = false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class SessionTasksQueue {
        private boolean processingCompleted;
        private final Queue<Runnable> tasksQueue;

        private SessionTasksQueue() {
            this.tasksQueue = new ConcurrentLinkedQueue();
            this.processingCompleted = true;
        }
    }
}
