package org.eclipse.jetty.util.thread;

import com.alipay.sdk.util.i;
import com.slzhibo.library.utils.ConstantUtils;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.apache.commons.cli.HelpFormatter;
import org.eclipse.jetty.util.BlockingArrayQueue;
import org.eclipse.jetty.util.component.AbstractLifeCycle;
import org.eclipse.jetty.util.component.AggregateLifeCycle;
import org.eclipse.jetty.util.component.Dumpable;
import org.eclipse.jetty.util.log.Log;
import org.eclipse.jetty.util.log.Logger;
import org.eclipse.jetty.util.thread.ThreadPool.SizedThreadPool;

public class QueuedThreadPool extends AbstractLifeCycle implements SizedThreadPool, Executor, Dumpable {
    private static final Logger LOG = Log.getLogger(QueuedThreadPool.class);
    private boolean _daemon;
    private boolean _detailedDump;
    private BlockingQueue<Runnable> _jobs;
    private final Object _joinLock;
    private final AtomicLong _lastShrink;
    private int _maxIdleTimeMs;
    private int _maxQueued;
    private int _maxStopTime;
    private int _maxThreads;
    private int _minThreads;
    private String _name;
    private int _priority;
    private Runnable _runnable;
    private final ConcurrentLinkedQueue<Thread> _threads;
    private final AtomicInteger _threadsIdle;
    private final AtomicInteger _threadsStarted;

    public QueuedThreadPool() {
        this._threadsStarted = new AtomicInteger();
        this._threadsIdle = new AtomicInteger();
        this._lastShrink = new AtomicLong();
        this._threads = new ConcurrentLinkedQueue();
        this._joinLock = new Object();
        this._maxIdleTimeMs = 60000;
        this._maxThreads = 254;
        this._minThreads = 8;
        this._maxQueued = -1;
        this._priority = 5;
        this._daemon = false;
        this._maxStopTime = 100;
        this._detailedDump = false;
        this._runnable = new Runnable() {
            /* JADX WARNING: inconsistent code. */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public void run() {
                /*
                r12 = this;
                r0 = 0;
                r1 = org.eclipse.jetty.util.thread.QueuedThreadPool.this;	 Catch:{ InterruptedException -> 0x0105, Exception -> 0x00f8, all -> 0x00f4 }
                r1 = r1._jobs;	 Catch:{ InterruptedException -> 0x0105, Exception -> 0x00f8, all -> 0x00f4 }
                r1 = r1.poll();	 Catch:{ InterruptedException -> 0x0105, Exception -> 0x00f8, all -> 0x00f4 }
                r1 = (java.lang.Runnable) r1;	 Catch:{ InterruptedException -> 0x0105, Exception -> 0x00f8, all -> 0x00f4 }
                r2 = r1;
                r1 = 0;
            L_0x000f:
                r3 = org.eclipse.jetty.util.thread.QueuedThreadPool.this;	 Catch:{ InterruptedException -> 0x00f2, Exception -> 0x00f0 }
                r3 = r3.isRunning();	 Catch:{ InterruptedException -> 0x00f2, Exception -> 0x00f0 }
                if (r3 == 0) goto L_0x00ed;
            L_0x0017:
                if (r2 == 0) goto L_0x0033;
            L_0x0019:
                r3 = org.eclipse.jetty.util.thread.QueuedThreadPool.this;	 Catch:{ InterruptedException -> 0x00f2, Exception -> 0x00f0 }
                r3 = r3.isRunning();	 Catch:{ InterruptedException -> 0x00f2, Exception -> 0x00f0 }
                if (r3 == 0) goto L_0x0033;
            L_0x0021:
                r3 = org.eclipse.jetty.util.thread.QueuedThreadPool.this;	 Catch:{ InterruptedException -> 0x00f2, Exception -> 0x00f0 }
                r3.runJob(r2);	 Catch:{ InterruptedException -> 0x00f2, Exception -> 0x00f0 }
                r2 = org.eclipse.jetty.util.thread.QueuedThreadPool.this;	 Catch:{ InterruptedException -> 0x00f2, Exception -> 0x00f0 }
                r2 = r2._jobs;	 Catch:{ InterruptedException -> 0x00f2, Exception -> 0x00f0 }
                r2 = r2.poll();	 Catch:{ InterruptedException -> 0x00f2, Exception -> 0x00f0 }
                r2 = (java.lang.Runnable) r2;	 Catch:{ InterruptedException -> 0x00f2, Exception -> 0x00f0 }
                goto L_0x0017;
            L_0x0033:
                r3 = org.eclipse.jetty.util.thread.QueuedThreadPool.this;	 Catch:{ all -> 0x00e2 }
                r3 = r3._threadsIdle;	 Catch:{ all -> 0x00e2 }
                r3.incrementAndGet();	 Catch:{ all -> 0x00e2 }
            L_0x003c:
                r3 = org.eclipse.jetty.util.thread.QueuedThreadPool.this;	 Catch:{ all -> 0x00e2 }
                r3 = r3.isRunning();	 Catch:{ all -> 0x00e2 }
                if (r3 == 0) goto L_0x00d7;
            L_0x0044:
                if (r2 != 0) goto L_0x00d7;
            L_0x0046:
                r2 = org.eclipse.jetty.util.thread.QueuedThreadPool.this;	 Catch:{ all -> 0x00e2 }
                r2 = r2._maxIdleTimeMs;	 Catch:{ all -> 0x00e2 }
                if (r2 > 0) goto L_0x005b;
            L_0x004e:
                r2 = org.eclipse.jetty.util.thread.QueuedThreadPool.this;	 Catch:{ all -> 0x00e2 }
                r2 = r2._jobs;	 Catch:{ all -> 0x00e2 }
                r2 = r2.take();	 Catch:{ all -> 0x00e2 }
                r2 = (java.lang.Runnable) r2;	 Catch:{ all -> 0x00e2 }
                goto L_0x003c;
            L_0x005b:
                r2 = org.eclipse.jetty.util.thread.QueuedThreadPool.this;	 Catch:{ all -> 0x00e2 }
                r2 = r2._threadsStarted;	 Catch:{ all -> 0x00e2 }
                r2 = r2.get();	 Catch:{ all -> 0x00e2 }
                r3 = org.eclipse.jetty.util.thread.QueuedThreadPool.this;	 Catch:{ all -> 0x00e2 }
                r3 = r3._minThreads;	 Catch:{ all -> 0x00e2 }
                if (r2 <= r3) goto L_0x00cf;
            L_0x006d:
                r3 = org.eclipse.jetty.util.thread.QueuedThreadPool.this;	 Catch:{ all -> 0x00e2 }
                r3 = r3._lastShrink;	 Catch:{ all -> 0x00e2 }
                r3 = r3.get();	 Catch:{ all -> 0x00e2 }
                r5 = java.lang.System.currentTimeMillis();	 Catch:{ all -> 0x00e2 }
                r7 = 0;
                r9 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1));
                if (r9 == 0) goto L_0x008e;
            L_0x0081:
                r7 = r5 - r3;
                r9 = org.eclipse.jetty.util.thread.QueuedThreadPool.this;	 Catch:{ all -> 0x00e2 }
                r9 = r9._maxIdleTimeMs;	 Catch:{ all -> 0x00e2 }
                r9 = (long) r9;	 Catch:{ all -> 0x00e2 }
                r11 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1));
                if (r11 <= 0) goto L_0x00cf;
            L_0x008e:
                r7 = org.eclipse.jetty.util.thread.QueuedThreadPool.this;	 Catch:{ all -> 0x00e2 }
                r7 = r7._lastShrink;	 Catch:{ all -> 0x00e2 }
                r3 = r7.compareAndSet(r3, r5);	 Catch:{ all -> 0x00e2 }
                if (r3 == 0) goto L_0x00aa;
            L_0x009a:
                r3 = org.eclipse.jetty.util.thread.QueuedThreadPool.this;	 Catch:{ all -> 0x00e2 }
                r3 = r3._threadsStarted;	 Catch:{ all -> 0x00e2 }
                r4 = r2 + -1;
                r1 = r3.compareAndSet(r2, r4);	 Catch:{ all -> 0x00e2 }
                if (r1 == 0) goto L_0x00aa;
            L_0x00a8:
                r1 = 1;
                goto L_0x00ab;
            L_0x00aa:
                r1 = 0;
            L_0x00ab:
                if (r1 == 0) goto L_0x00cf;
            L_0x00ad:
                r0 = org.eclipse.jetty.util.thread.QueuedThreadPool.this;	 Catch:{ InterruptedException -> 0x00f2, Exception -> 0x00f0 }
                r0 = r0._threadsIdle;	 Catch:{ InterruptedException -> 0x00f2, Exception -> 0x00f0 }
                r0.decrementAndGet();	 Catch:{ InterruptedException -> 0x00f2, Exception -> 0x00f0 }
                if (r1 != 0) goto L_0x00c1;
            L_0x00b8:
                r0 = org.eclipse.jetty.util.thread.QueuedThreadPool.this;
                r0 = r0._threadsStarted;
                r0.decrementAndGet();
            L_0x00c1:
                r0 = org.eclipse.jetty.util.thread.QueuedThreadPool.this;
                r0 = r0._threads;
                r1 = java.lang.Thread.currentThread();
                r0.remove(r1);
                return;
            L_0x00cf:
                r2 = org.eclipse.jetty.util.thread.QueuedThreadPool.this;	 Catch:{ all -> 0x00e2 }
                r2 = r2.idleJobPoll();	 Catch:{ all -> 0x00e2 }
                goto L_0x003c;
            L_0x00d7:
                r3 = org.eclipse.jetty.util.thread.QueuedThreadPool.this;	 Catch:{ InterruptedException -> 0x00f2, Exception -> 0x00f0 }
                r3 = r3._threadsIdle;	 Catch:{ InterruptedException -> 0x00f2, Exception -> 0x00f0 }
                r3.decrementAndGet();	 Catch:{ InterruptedException -> 0x00f2, Exception -> 0x00f0 }
                goto L_0x000f;
            L_0x00e2:
                r0 = move-exception;
                r2 = org.eclipse.jetty.util.thread.QueuedThreadPool.this;	 Catch:{ InterruptedException -> 0x00f2, Exception -> 0x00f0 }
                r2 = r2._threadsIdle;	 Catch:{ InterruptedException -> 0x00f2, Exception -> 0x00f0 }
                r2.decrementAndGet();	 Catch:{ InterruptedException -> 0x00f2, Exception -> 0x00f0 }
                throw r0;	 Catch:{ InterruptedException -> 0x00f2, Exception -> 0x00f0 }
            L_0x00ed:
                if (r1 != 0) goto L_0x011a;
            L_0x00ef:
                goto L_0x0111;
            L_0x00f0:
                r0 = move-exception;
                goto L_0x00fb;
            L_0x00f2:
                r0 = move-exception;
                goto L_0x0108;
            L_0x00f4:
                r1 = move-exception;
                r0 = r1;
                r1 = 0;
                goto L_0x0129;
            L_0x00f8:
                r1 = move-exception;
                r0 = r1;
                r1 = 0;
            L_0x00fb:
                r2 = org.eclipse.jetty.util.thread.QueuedThreadPool.LOG;	 Catch:{ all -> 0x0128 }
                r2.warn(r0);	 Catch:{ all -> 0x0128 }
                if (r1 != 0) goto L_0x011a;
            L_0x0104:
                goto L_0x0111;
            L_0x0105:
                r1 = move-exception;
                r0 = r1;
                r1 = 0;
            L_0x0108:
                r2 = org.eclipse.jetty.util.thread.QueuedThreadPool.LOG;	 Catch:{ all -> 0x0128 }
                r2.ignore(r0);	 Catch:{ all -> 0x0128 }
                if (r1 != 0) goto L_0x011a;
            L_0x0111:
                r0 = org.eclipse.jetty.util.thread.QueuedThreadPool.this;
                r0 = r0._threadsStarted;
                r0.decrementAndGet();
            L_0x011a:
                r0 = org.eclipse.jetty.util.thread.QueuedThreadPool.this;
                r0 = r0._threads;
                r1 = java.lang.Thread.currentThread();
                r0.remove(r1);
                return;
            L_0x0128:
                r0 = move-exception;
            L_0x0129:
                if (r1 != 0) goto L_0x0134;
            L_0x012b:
                r1 = org.eclipse.jetty.util.thread.QueuedThreadPool.this;
                r1 = r1._threadsStarted;
                r1.decrementAndGet();
            L_0x0134:
                r1 = org.eclipse.jetty.util.thread.QueuedThreadPool.this;
                r1 = r1._threads;
                r2 = java.lang.Thread.currentThread();
                r1.remove(r2);
                goto L_0x0143;
            L_0x0142:
                throw r0;
            L_0x0143:
                goto L_0x0142;
                */
                throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.util.thread.QueuedThreadPool.3.run():void");
            }
        };
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("qtp");
        stringBuilder.append(super.hashCode());
        this._name = stringBuilder.toString();
    }

    public QueuedThreadPool(int i) {
        this();
        setMaxThreads(i);
    }

    public QueuedThreadPool(BlockingQueue<Runnable> blockingQueue) {
        this();
        this._jobs = blockingQueue;
        this._jobs.clear();
    }

    protected void doStart() throws Exception {
        int i;
        super.doStart();
        this._threadsStarted.set(0);
        if (this._jobs == null) {
            BlockingQueue arrayBlockingQueue;
            i = this._maxQueued;
            if (i > 0) {
                arrayBlockingQueue = new ArrayBlockingQueue(i);
            } else {
                i = this._minThreads;
                arrayBlockingQueue = new BlockingArrayQueue(i, i);
            }
            this._jobs = arrayBlockingQueue;
        }
        i = this._threadsStarted.get();
        while (isRunning() && i < this._minThreads) {
            startThread(i);
            i = this._threadsStarted.get();
        }
    }

    protected void doStop() throws Exception {
        super.doStop();
        long currentTimeMillis = System.currentTimeMillis();
        while (this._threadsStarted.get() > 0 && System.currentTimeMillis() - currentTimeMillis < ((long) (this._maxStopTime / 2))) {
            Thread.sleep(1);
        }
        this._jobs.clear();
        AnonymousClass1 anonymousClass1 = new Runnable() {
            public void run() {
            }
        };
        int i = this._threadsIdle.get();
        while (true) {
            int i2 = i - 1;
            if (i <= 0) {
                break;
            }
            this._jobs.offer(anonymousClass1);
            i = i2;
        }
        Thread.yield();
        if (this._threadsStarted.get() > 0) {
            Iterator it = this._threads.iterator();
            while (it.hasNext()) {
                ((Thread) it.next()).interrupt();
            }
        }
        while (this._threadsStarted.get() > 0 && System.currentTimeMillis() - currentTimeMillis < ((long) this._maxStopTime)) {
            Thread.sleep(1);
        }
        Thread.yield();
        int size = this._threads.size();
        if (size > 0) {
            Logger logger = LOG;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(size);
            stringBuilder.append(" threads could not be stopped");
            logger.warn(stringBuilder.toString(), new Object[0]);
            if (size == 1 || LOG.isDebugEnabled()) {
                Iterator it2 = this._threads.iterator();
                while (it2.hasNext()) {
                    Thread thread = (Thread) it2.next();
                    Logger logger2 = LOG;
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("Couldn't stop ");
                    stringBuilder2.append(thread);
                    logger2.info(stringBuilder2.toString(), new Object[0]);
                    for (Object obj : thread.getStackTrace()) {
                        Logger logger3 = LOG;
                        StringBuilder stringBuilder3 = new StringBuilder();
                        stringBuilder3.append(" at ");
                        stringBuilder3.append(obj);
                        logger3.info(stringBuilder3.toString(), new Object[0]);
                    }
                }
            }
        }
        synchronized (this._joinLock) {
            this._joinLock.notifyAll();
        }
    }

    public void setDaemon(boolean z) {
        this._daemon = z;
    }

    public void setMaxIdleTimeMs(int i) {
        this._maxIdleTimeMs = i;
    }

    public void setMaxStopTimeMs(int i) {
        this._maxStopTime = i;
    }

    public void setMaxThreads(int i) {
        this._maxThreads = i;
        i = this._minThreads;
        int i2 = this._maxThreads;
        if (i > i2) {
            this._minThreads = i2;
        }
    }

    public void setMinThreads(int i) {
        this._minThreads = i;
        i = this._minThreads;
        if (i > this._maxThreads) {
            this._maxThreads = i;
        }
        i = this._threadsStarted.get();
        while (isStarted() && i < this._minThreads) {
            startThread(i);
            i = this._threadsStarted.get();
        }
    }

    public void setName(String str) {
        if (isRunning()) {
            throw new IllegalStateException("started");
        }
        this._name = str;
    }

    public void setThreadsPriority(int i) {
        this._priority = i;
    }

    public int getMaxQueued() {
        return this._maxQueued;
    }

    public void setMaxQueued(int i) {
        if (isRunning()) {
            throw new IllegalStateException("started");
        }
        this._maxQueued = i;
    }

    public int getMaxIdleTimeMs() {
        return this._maxIdleTimeMs;
    }

    public int getMaxStopTimeMs() {
        return this._maxStopTime;
    }

    public int getMaxThreads() {
        return this._maxThreads;
    }

    public int getMinThreads() {
        return this._minThreads;
    }

    public String getName() {
        return this._name;
    }

    public int getThreadsPriority() {
        return this._priority;
    }

    public boolean isDaemon() {
        return this._daemon;
    }

    public boolean isDetailedDump() {
        return this._detailedDump;
    }

    public void setDetailedDump(boolean z) {
        this._detailedDump = z;
    }

    public boolean dispatch(Runnable runnable) {
        if (isRunning()) {
            int size = this._jobs.size();
            int idleThreads = getIdleThreads();
            if (this._jobs.offer(runnable)) {
                if (idleThreads == 0 || size > idleThreads) {
                    runnable = this._threadsStarted.get();
                    if (runnable < this._maxThreads) {
                        startThread(runnable);
                    }
                }
                return true;
            }
        }
        LOG.debug("Dispatched {} to stopped {}", runnable, this);
        return false;
    }

    public void execute(Runnable runnable) {
        if (dispatch(runnable) == null) {
            throw new RejectedExecutionException();
        }
    }

    public void join() throws InterruptedException {
        synchronized (this._joinLock) {
            while (isRunning()) {
                this._joinLock.wait();
            }
        }
        while (isStopping()) {
            Thread.sleep(1);
        }
    }

    public int getThreads() {
        return this._threadsStarted.get();
    }

    public int getIdleThreads() {
        return this._threadsIdle.get();
    }

    public boolean isLowOnThreads() {
        return this._threadsStarted.get() == this._maxThreads && this._jobs.size() >= this._threadsIdle.get();
    }

    private boolean startThread(int i) {
        if (this._threadsStarted.compareAndSet(i, i + 1) == 0) {
            return false;
        }
        try {
            i = newThread(this._runnable);
            i.setDaemon(this._daemon);
            i.setPriority(this._priority);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this._name);
            stringBuilder.append(HelpFormatter.DEFAULT_OPT_PREFIX);
            stringBuilder.append(i.getId());
            i.setName(stringBuilder.toString());
            this._threads.add(i);
            i.start();
            return true;
        } catch (Throwable th) {
            this._threadsStarted.decrementAndGet();
        }
    }

    protected Thread newThread(Runnable runnable) {
        return new Thread(runnable);
    }

    public String dump() {
        return AggregateLifeCycle.dump((Dumpable) this);
    }

    public void dump(Appendable appendable, String str) throws IOException {
        List arrayList = new ArrayList(getMaxThreads());
        Iterator it = this._threads.iterator();
        while (true) {
            boolean z = true;
            if (it.hasNext()) {
                final Thread thread = (Thread) it.next();
                final StackTraceElement[] stackTrace = thread.getStackTrace();
                if (stackTrace != null) {
                    for (StackTraceElement methodName : stackTrace) {
                        if ("idleJobPoll".equals(methodName.getMethodName())) {
                            break;
                        }
                    }
                }
                z = false;
                if (this._detailedDump) {
                    arrayList.add(new Dumpable() {
                        public String dump() {
                            return null;
                        }

                        public void dump(Appendable appendable, String str) throws IOException {
                            appendable.append(String.valueOf(thread.getId())).append(' ').append(thread.getName()).append(' ').append(thread.getState().toString()).append(z ? " IDLE" : "").append('\n');
                            if (!z) {
                                AggregateLifeCycle.dump(appendable, str, Arrays.asList(stackTrace));
                            }
                        }
                    });
                } else {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(thread.getId());
                    String str2 = ConstantUtils.PLACEHOLDER_STR_ONE;
                    stringBuilder.append(str2);
                    stringBuilder.append(thread.getName());
                    stringBuilder.append(str2);
                    stringBuilder.append(thread.getState());
                    stringBuilder.append(" @ ");
                    stringBuilder.append(stackTrace.length > 0 ? stackTrace[0] : "???");
                    stringBuilder.append(z ? " IDLE" : "");
                    arrayList.add(stringBuilder.toString());
                }
            } else {
                AggregateLifeCycle.dumpObject(appendable, this);
                AggregateLifeCycle.dump(appendable, str, arrayList);
                return;
            }
        }
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this._name);
        stringBuilder.append("{");
        stringBuilder.append(getMinThreads());
        String str = "<=";
        stringBuilder.append(str);
        stringBuilder.append(getIdleThreads());
        stringBuilder.append(str);
        stringBuilder.append(getThreads());
        stringBuilder.append("/");
        stringBuilder.append(getMaxThreads());
        stringBuilder.append(",");
        BlockingQueue blockingQueue = this._jobs;
        stringBuilder.append(blockingQueue == null ? -1 : blockingQueue.size());
        stringBuilder.append(i.d);
        return stringBuilder.toString();
    }

    private Runnable idleJobPoll() throws InterruptedException {
        return (Runnable) this._jobs.poll((long) this._maxIdleTimeMs, TimeUnit.MILLISECONDS);
    }

    protected void runJob(Runnable runnable) {
        runnable.run();
    }

    protected BlockingQueue<Runnable> getQueue() {
        return this._jobs;
    }

    @Deprecated
    public boolean stopThread(long j) {
        Iterator it = this._threads.iterator();
        while (it.hasNext()) {
            Thread thread = (Thread) it.next();
            if (thread.getId() == j) {
                thread.stop();
                return 1;
            }
        }
        return 0;
    }

    public boolean interruptThread(long j) {
        Iterator it = this._threads.iterator();
        while (it.hasNext()) {
            Thread thread = (Thread) it.next();
            if (thread.getId() == j) {
                thread.interrupt();
                return 1;
            }
        }
        return 0;
    }

    public String dumpThread(long j) {
        Iterator it = this._threads.iterator();
        while (it.hasNext()) {
            Thread thread = (Thread) it.next();
            if (thread.getId() == j) {
                j = new StringBuilder();
                j.append(thread.getId());
                String str = ConstantUtils.PLACEHOLDER_STR_ONE;
                j.append(str);
                j.append(thread.getName());
                j.append(str);
                j.append(thread.getState());
                j.append(":\n");
                for (StackTraceElement stackTraceElement : thread.getStackTrace()) {
                    j.append("  at ");
                    j.append(stackTraceElement.toString());
                    j.append('\n');
                }
                return j.toString();
            }
        }
        return 0;
    }
}
