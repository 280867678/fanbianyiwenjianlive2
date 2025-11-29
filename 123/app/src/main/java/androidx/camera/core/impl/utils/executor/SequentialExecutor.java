package androidx.camera.core.impl.utils.executor;

import androidx.annotation.GuardedBy;
import androidx.core.util.Preconditions;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class SequentialExecutor implements Executor {
    private static final String TAG = "SequentialExecutor";
    private final Executor mExecutor;
    @GuardedBy("mQueue")
    final Deque<Runnable> mQueue = new ArrayDeque();
    private final QueueWorker mWorker = new QueueWorker();
    @GuardedBy("mQueue")
    WorkerRunningState mWorkerRunningState = WorkerRunningState.IDLE;
    @GuardedBy("mQueue")
    long mWorkerRunCount = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public enum WorkerRunningState {
        IDLE,
        QUEUING,
        QUEUED,
        RUNNING
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public SequentialExecutor(Executor executor) {
        this.mExecutor = (Executor) Preconditions.checkNotNull(executor);
    }

    @Override // java.util.concurrent.Executor
    public void execute(final Runnable runnable) {
        Preconditions.checkNotNull(runnable);
        synchronized (this.mQueue) {
            if (!(this.mWorkerRunningState == WorkerRunningState.RUNNING || this.mWorkerRunningState == WorkerRunningState.QUEUED)) {
                long j = this.mWorkerRunCount;
                Runnable runnable2 = new Runnable() { // from class: androidx.camera.core.impl.utils.executor.SequentialExecutor.1
                    @Override // java.lang.Runnable
                    public void run() {
                        runnable.run();
                    }
                };
                this.mQueue.add(runnable2);
                this.mWorkerRunningState = WorkerRunningState.QUEUING;
                boolean z = true;
                try {
                    this.mExecutor.execute(this.mWorker);
                    if (this.mWorkerRunningState == WorkerRunningState.QUEUING) {
                        z = false;
                    }
                    if (!z) {
                        synchronized (this.mQueue) {
                            if (this.mWorkerRunCount == j && this.mWorkerRunningState == WorkerRunningState.QUEUING) {
                                this.mWorkerRunningState = WorkerRunningState.QUEUED;
                            }
                        }
                        return;
                    }
                    return;
                } catch (Error | RuntimeException e) {
                    synchronized (this.mQueue) {
                        if ((this.mWorkerRunningState != WorkerRunningState.IDLE && this.mWorkerRunningState != WorkerRunningState.QUEUING) || !this.mQueue.removeLastOccurrence(runnable2)) {
                            z = false;
                        }
                        if (!(e instanceof RejectedExecutionException) || z) {
                            throw e;
                        }
                    }
                    return;
                }
            }
            this.mQueue.add(runnable);
        }
    }

    /* loaded from: classes.dex */
    final class QueueWorker implements Runnable {
        QueueWorker() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                workOnQueue();
            } catch (Error e) {
                synchronized (SequentialExecutor.this.mQueue) {
                    SequentialExecutor.this.mWorkerRunningState = WorkerRunningState.IDLE;
                    throw e;
                }
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x003f, code lost:
            if (r1 == false) goto L_?;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x0041, code lost:
            java.lang.Thread.currentThread().interrupt();
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0048, code lost:
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x004e, code lost:
            r1 = r1 | java.lang.Thread.interrupted();
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x004f, code lost:
            r3.run();
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x0053, code lost:
            r2 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x0054, code lost:
            android.util.Log.e(androidx.camera.core.impl.utils.executor.SequentialExecutor.TAG, "Exception while executing runnable " + r3, r2);
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:?, code lost:
            return;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private void workOnQueue() {
            /*
                r7 = this;
                r0 = 0
                r1 = 0
            L_0x0002:
                androidx.camera.core.impl.utils.executor.SequentialExecutor r2 = androidx.camera.core.impl.utils.executor.SequentialExecutor.this     // Catch: all -> 0x006e
                java.util.Deque<java.lang.Runnable> r2 = r2.mQueue     // Catch: all -> 0x006e
                monitor-enter(r2)     // Catch: all -> 0x006e
                if (r0 != 0) goto L_0x002c
                androidx.camera.core.impl.utils.executor.SequentialExecutor r0 = androidx.camera.core.impl.utils.executor.SequentialExecutor.this     // Catch: all -> 0x006b
                androidx.camera.core.impl.utils.executor.SequentialExecutor$WorkerRunningState r0 = r0.mWorkerRunningState     // Catch: all -> 0x006b
                androidx.camera.core.impl.utils.executor.SequentialExecutor$WorkerRunningState r3 = androidx.camera.core.impl.utils.executor.SequentialExecutor.WorkerRunningState.RUNNING     // Catch: all -> 0x006b
                if (r0 != r3) goto L_0x001c
                monitor-exit(r2)     // Catch: all -> 0x006b
                if (r1 == 0) goto L_0x001b
                java.lang.Thread r0 = java.lang.Thread.currentThread()
                r0.interrupt()
            L_0x001b:
                return
            L_0x001c:
                androidx.camera.core.impl.utils.executor.SequentialExecutor r0 = androidx.camera.core.impl.utils.executor.SequentialExecutor.this     // Catch: all -> 0x006b
                long r3 = r0.mWorkerRunCount     // Catch: all -> 0x006b
                r5 = 1
                long r3 = r3 + r5
                r0.mWorkerRunCount = r3     // Catch: all -> 0x006b
                androidx.camera.core.impl.utils.executor.SequentialExecutor r0 = androidx.camera.core.impl.utils.executor.SequentialExecutor.this     // Catch: all -> 0x006b
                androidx.camera.core.impl.utils.executor.SequentialExecutor$WorkerRunningState r3 = androidx.camera.core.impl.utils.executor.SequentialExecutor.WorkerRunningState.RUNNING     // Catch: all -> 0x006b
                r0.mWorkerRunningState = r3     // Catch: all -> 0x006b
                r0 = 1
            L_0x002c:
                androidx.camera.core.impl.utils.executor.SequentialExecutor r3 = androidx.camera.core.impl.utils.executor.SequentialExecutor.this     // Catch: all -> 0x006b
                java.util.Deque<java.lang.Runnable> r3 = r3.mQueue     // Catch: all -> 0x006b
                java.lang.Object r3 = r3.poll()     // Catch: all -> 0x006b
                java.lang.Runnable r3 = (java.lang.Runnable) r3     // Catch: all -> 0x006b
                if (r3 != 0) goto L_0x0049
                androidx.camera.core.impl.utils.executor.SequentialExecutor r0 = androidx.camera.core.impl.utils.executor.SequentialExecutor.this     // Catch: all -> 0x006b
                androidx.camera.core.impl.utils.executor.SequentialExecutor$WorkerRunningState r3 = androidx.camera.core.impl.utils.executor.SequentialExecutor.WorkerRunningState.IDLE     // Catch: all -> 0x006b
                r0.mWorkerRunningState = r3     // Catch: all -> 0x006b
                monitor-exit(r2)     // Catch: all -> 0x006b
                if (r1 == 0) goto L_0x0048
                java.lang.Thread r0 = java.lang.Thread.currentThread()
                r0.interrupt()
            L_0x0048:
                return
            L_0x0049:
                monitor-exit(r2)     // Catch: all -> 0x006b
                boolean r2 = java.lang.Thread.interrupted()     // Catch: all -> 0x006e
                r1 = r1 | r2
                r3.run()     // Catch: RuntimeException -> 0x0053, all -> 0x006e
                goto L_0x0002
            L_0x0053:
                r2 = move-exception
                java.lang.String r4 = "SequentialExecutor"
                java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: all -> 0x006e
                r5.<init>()     // Catch: all -> 0x006e
                java.lang.String r6 = "Exception while executing runnable "
                r5.append(r6)     // Catch: all -> 0x006e
                r5.append(r3)     // Catch: all -> 0x006e
                java.lang.String r3 = r5.toString()     // Catch: all -> 0x006e
                android.util.Log.e(r4, r3, r2)     // Catch: all -> 0x006e
                goto L_0x0002
            L_0x006b:
                r0 = move-exception
                monitor-exit(r2)     // Catch: all -> 0x006b
                throw r0     // Catch: all -> 0x006e
            L_0x006e:
                r0 = move-exception
                if (r1 == 0) goto L_0x0078
                java.lang.Thread r1 = java.lang.Thread.currentThread()
                r1.interrupt()
            L_0x0078:
                goto L_0x007a
            L_0x0079:
                throw r0
            L_0x007a:
                goto L_0x0079
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.impl.utils.executor.SequentialExecutor.QueueWorker.workOnQueue():void");
        }
    }
}
