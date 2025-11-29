package androidx.camera.core.impl.utils.executor;

import androidx.annotation.GuardedBy;
import androidx.core.util.Preconditions;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.Executor;

final class SequentialExecutor implements Executor {
    private static final String TAG = "SequentialExecutor";
    private final Executor mExecutor;
    @GuardedBy("mQueue")
    final Deque<Runnable> mQueue = new ArrayDeque();
    private final QueueWorker mWorker = new QueueWorker();
    @GuardedBy("mQueue")
    long mWorkerRunCount = 0;
    @GuardedBy("mQueue")
    WorkerRunningState mWorkerRunningState = WorkerRunningState.IDLE;

    final class QueueWorker implements Runnable {
        QueueWorker() {
        }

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

        /* JADX WARNING: inconsistent code. */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private void workOnQueue() {
            /*
            r7 = this;
            r0 = 0;
            r1 = 0;
        L_0x0002:
            r2 = androidx.camera.core.impl.utils.executor.SequentialExecutor.this;	 Catch:{ all -> 0x006e }
            r2 = r2.mQueue;	 Catch:{ all -> 0x006e }
            monitor-enter(r2);	 Catch:{ all -> 0x006e }
            if (r0 != 0) goto L_0x002c;
        L_0x0009:
            r0 = androidx.camera.core.impl.utils.executor.SequentialExecutor.this;	 Catch:{ all -> 0x006b }
            r0 = r0.mWorkerRunningState;	 Catch:{ all -> 0x006b }
            r3 = androidx.camera.core.impl.utils.executor.SequentialExecutor.WorkerRunningState.RUNNING;	 Catch:{ all -> 0x006b }
            if (r0 != r3) goto L_0x001c;
        L_0x0011:
            monitor-exit(r2);	 Catch:{ all -> 0x006b }
            if (r1 == 0) goto L_0x001b;
        L_0x0014:
            r0 = java.lang.Thread.currentThread();
            r0.interrupt();
        L_0x001b:
            return;
        L_0x001c:
            r0 = androidx.camera.core.impl.utils.executor.SequentialExecutor.this;	 Catch:{ all -> 0x006b }
            r3 = r0.mWorkerRunCount;	 Catch:{ all -> 0x006b }
            r5 = 1;
            r3 = r3 + r5;
            r0.mWorkerRunCount = r3;	 Catch:{ all -> 0x006b }
            r0 = androidx.camera.core.impl.utils.executor.SequentialExecutor.this;	 Catch:{ all -> 0x006b }
            r3 = androidx.camera.core.impl.utils.executor.SequentialExecutor.WorkerRunningState.RUNNING;	 Catch:{ all -> 0x006b }
            r0.mWorkerRunningState = r3;	 Catch:{ all -> 0x006b }
            r0 = 1;
        L_0x002c:
            r3 = androidx.camera.core.impl.utils.executor.SequentialExecutor.this;	 Catch:{ all -> 0x006b }
            r3 = r3.mQueue;	 Catch:{ all -> 0x006b }
            r3 = r3.poll();	 Catch:{ all -> 0x006b }
            r3 = (java.lang.Runnable) r3;	 Catch:{ all -> 0x006b }
            if (r3 != 0) goto L_0x0049;
        L_0x0038:
            r0 = androidx.camera.core.impl.utils.executor.SequentialExecutor.this;	 Catch:{ all -> 0x006b }
            r3 = androidx.camera.core.impl.utils.executor.SequentialExecutor.WorkerRunningState.IDLE;	 Catch:{ all -> 0x006b }
            r0.mWorkerRunningState = r3;	 Catch:{ all -> 0x006b }
            monitor-exit(r2);	 Catch:{ all -> 0x006b }
            if (r1 == 0) goto L_0x0048;
        L_0x0041:
            r0 = java.lang.Thread.currentThread();
            r0.interrupt();
        L_0x0048:
            return;
        L_0x0049:
            monitor-exit(r2);	 Catch:{ all -> 0x006b }
            r2 = java.lang.Thread.interrupted();	 Catch:{ all -> 0x006e }
            r1 = r1 | r2;
            r3.run();	 Catch:{ RuntimeException -> 0x0053 }
            goto L_0x0002;
        L_0x0053:
            r2 = move-exception;
            r4 = "SequentialExecutor";
            r5 = new java.lang.StringBuilder;	 Catch:{ all -> 0x006e }
            r5.<init>();	 Catch:{ all -> 0x006e }
            r6 = "Exception while executing runnable ";
            r5.append(r6);	 Catch:{ all -> 0x006e }
            r5.append(r3);	 Catch:{ all -> 0x006e }
            r3 = r5.toString();	 Catch:{ all -> 0x006e }
            android.util.Log.e(r4, r3, r2);	 Catch:{ all -> 0x006e }
            goto L_0x0002;
        L_0x006b:
            r0 = move-exception;
            monitor-exit(r2);	 Catch:{ all -> 0x006b }
            throw r0;	 Catch:{ all -> 0x006e }
        L_0x006e:
            r0 = move-exception;
            if (r1 == 0) goto L_0x0078;
        L_0x0071:
            r1 = java.lang.Thread.currentThread();
            r1.interrupt();
        L_0x0078:
            goto L_0x007a;
        L_0x0079:
            throw r0;
        L_0x007a:
            goto L_0x0079;
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.impl.utils.executor.SequentialExecutor.QueueWorker.workOnQueue():void");
        }
    }

    enum WorkerRunningState {
        IDLE,
        QUEUING,
        QUEUED,
        RUNNING
    }

    SequentialExecutor(Executor executor) {
        this.mExecutor = (Executor) Preconditions.checkNotNull(executor);
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void execute(final java.lang.Runnable r8) {
        /*
        r7 = this;
        androidx.core.util.Preconditions.checkNotNull(r8);
        r0 = r7.mQueue;
        monitor-enter(r0);
        r1 = r7.mWorkerRunningState;	 Catch:{ all -> 0x007f }
        r2 = androidx.camera.core.impl.utils.executor.SequentialExecutor.WorkerRunningState.RUNNING;	 Catch:{ all -> 0x007f }
        if (r1 == r2) goto L_0x0078;
    L_0x000c:
        r1 = r7.mWorkerRunningState;	 Catch:{ all -> 0x007f }
        r2 = androidx.camera.core.impl.utils.executor.SequentialExecutor.WorkerRunningState.QUEUED;	 Catch:{ all -> 0x007f }
        if (r1 != r2) goto L_0x0013;
    L_0x0012:
        goto L_0x0078;
    L_0x0013:
        r1 = r7.mWorkerRunCount;	 Catch:{ all -> 0x007f }
        r3 = new androidx.camera.core.impl.utils.executor.SequentialExecutor$1;	 Catch:{ all -> 0x007f }
        r3.<init>(r8);	 Catch:{ all -> 0x007f }
        r8 = r7.mQueue;	 Catch:{ all -> 0x007f }
        r8.add(r3);	 Catch:{ all -> 0x007f }
        r8 = androidx.camera.core.impl.utils.executor.SequentialExecutor.WorkerRunningState.QUEUING;	 Catch:{ all -> 0x007f }
        r7.mWorkerRunningState = r8;	 Catch:{ all -> 0x007f }
        monitor-exit(r0);	 Catch:{ all -> 0x007f }
        r8 = 1;
        r0 = 0;
        r4 = r7.mExecutor;	 Catch:{ RuntimeException -> 0x0052, Error -> 0x0050 }
        r5 = r7.mWorker;	 Catch:{ RuntimeException -> 0x0052, Error -> 0x0050 }
        r4.execute(r5);	 Catch:{ RuntimeException -> 0x0052, Error -> 0x0050 }
        r3 = r7.mWorkerRunningState;
        r4 = androidx.camera.core.impl.utils.executor.SequentialExecutor.WorkerRunningState.QUEUING;
        if (r3 == r4) goto L_0x0034;
    L_0x0033:
        goto L_0x0035;
    L_0x0034:
        r8 = 0;
    L_0x0035:
        if (r8 == 0) goto L_0x0038;
    L_0x0037:
        return;
    L_0x0038:
        r4 = r7.mQueue;
        monitor-enter(r4);
        r5 = r7.mWorkerRunCount;	 Catch:{ all -> 0x004d }
        r8 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1));
        if (r8 != 0) goto L_0x004b;
    L_0x0041:
        r8 = r7.mWorkerRunningState;	 Catch:{ all -> 0x004d }
        r0 = androidx.camera.core.impl.utils.executor.SequentialExecutor.WorkerRunningState.QUEUING;	 Catch:{ all -> 0x004d }
        if (r8 != r0) goto L_0x004b;
    L_0x0047:
        r8 = androidx.camera.core.impl.utils.executor.SequentialExecutor.WorkerRunningState.QUEUED;	 Catch:{ all -> 0x004d }
        r7.mWorkerRunningState = r8;	 Catch:{ all -> 0x004d }
    L_0x004b:
        monitor-exit(r4);	 Catch:{ all -> 0x004d }
        return;
    L_0x004d:
        r8 = move-exception;
        monitor-exit(r4);	 Catch:{ all -> 0x004d }
        throw r8;
    L_0x0050:
        r1 = move-exception;
        goto L_0x0053;
    L_0x0052:
        r1 = move-exception;
    L_0x0053:
        r2 = r7.mQueue;
        monitor-enter(r2);
        r4 = r7.mWorkerRunningState;	 Catch:{ all -> 0x0075 }
        r5 = androidx.camera.core.impl.utils.executor.SequentialExecutor.WorkerRunningState.IDLE;	 Catch:{ all -> 0x0075 }
        if (r4 == r5) goto L_0x0062;
    L_0x005c:
        r4 = r7.mWorkerRunningState;	 Catch:{ all -> 0x0075 }
        r5 = androidx.camera.core.impl.utils.executor.SequentialExecutor.WorkerRunningState.QUEUING;	 Catch:{ all -> 0x0075 }
        if (r4 != r5) goto L_0x006b;
    L_0x0062:
        r4 = r7.mQueue;	 Catch:{ all -> 0x0075 }
        r3 = r4.removeLastOccurrence(r3);	 Catch:{ all -> 0x0075 }
        if (r3 == 0) goto L_0x006b;
    L_0x006a:
        goto L_0x006c;
    L_0x006b:
        r8 = 0;
    L_0x006c:
        r0 = r1 instanceof java.util.concurrent.RejectedExecutionException;	 Catch:{ all -> 0x0075 }
        if (r0 == 0) goto L_0x0074;
    L_0x0070:
        if (r8 != 0) goto L_0x0074;
    L_0x0072:
        monitor-exit(r2);	 Catch:{ all -> 0x0075 }
        return;
    L_0x0074:
        throw r1;	 Catch:{ all -> 0x0075 }
    L_0x0075:
        r8 = move-exception;
        monitor-exit(r2);	 Catch:{ all -> 0x0075 }
        throw r8;
    L_0x0078:
        r1 = r7.mQueue;	 Catch:{ all -> 0x007f }
        r1.add(r8);	 Catch:{ all -> 0x007f }
        monitor-exit(r0);	 Catch:{ all -> 0x007f }
        return;
    L_0x007f:
        r8 = move-exception;
        monitor-exit(r0);	 Catch:{ all -> 0x007f }
        throw r8;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.impl.utils.executor.SequentialExecutor.execute(java.lang.Runnable):void");
    }
}
