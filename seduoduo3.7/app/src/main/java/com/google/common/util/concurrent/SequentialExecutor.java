package com.google.common.util.concurrent;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Preconditions;
import java.util.Deque;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Logger;

@GwtIncompatible
/* loaded from: classes2.dex */
public final class SequentialExecutor implements Executor {

    /* renamed from: a */
    public static final Logger f26630a = Logger.getLogger(SequentialExecutor.class.getName());

    /* renamed from: b */
    public final Executor f26631b;

    /* renamed from: c */
    public final Deque<Runnable> f26632c;

    /* renamed from: d */
    public WorkerRunningState f26633d;

    /* renamed from: e */
    public long f26634e;

    /* renamed from: f */
    public final QueueWorker f26635f;

    /* loaded from: classes2.dex */
    private final class QueueWorker implements Runnable {
        public final /* synthetic */ SequentialExecutor this$0;

        /* JADX WARN: Code restructure failed: missing block: B:17:0x0043, code lost:
            if (r1 == false) goto L39;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x0045, code lost:
            java.lang.Thread.currentThread().interrupt();
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x004c, code lost:
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0052, code lost:
            r1 = r1 | java.lang.Thread.interrupted();
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0053, code lost:
            r3.run();
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x0057, code lost:
            r2 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x0058, code lost:
            r4 = com.google.common.util.concurrent.SequentialExecutor.f26630a;
            r5 = java.util.logging.Level.SEVERE;
            r4.log(r5, "Exception while executing runnable " + r3, (java.lang.Throwable) r2);
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:?, code lost:
            return;
         */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void m16760a() {
            /*
                r8 = this;
                r0 = 0
                r1 = 0
            L2:
                com.google.common.util.concurrent.SequentialExecutor r2 = r8.this$0     // Catch: java.lang.Throwable -> L76
                java.util.Deque r2 = com.google.common.util.concurrent.SequentialExecutor.m16764a(r2)     // Catch: java.lang.Throwable -> L76
                monitor-enter(r2)     // Catch: java.lang.Throwable -> L76
                if (r0 != 0) goto L2d
                com.google.common.util.concurrent.SequentialExecutor r0 = r8.this$0     // Catch: java.lang.Throwable -> L73
                com.google.common.util.concurrent.SequentialExecutor$WorkerRunningState r0 = com.google.common.util.concurrent.SequentialExecutor.m16762b(r0)     // Catch: java.lang.Throwable -> L73
                com.google.common.util.concurrent.SequentialExecutor$WorkerRunningState r3 = com.google.common.util.concurrent.SequentialExecutor.WorkerRunningState.RUNNING     // Catch: java.lang.Throwable -> L73
                if (r0 != r3) goto L20
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L73
                if (r1 == 0) goto L1f
                java.lang.Thread r0 = java.lang.Thread.currentThread()
                r0.interrupt()
            L1f:
                return
            L20:
                com.google.common.util.concurrent.SequentialExecutor r0 = r8.this$0     // Catch: java.lang.Throwable -> L73
                com.google.common.util.concurrent.SequentialExecutor.m16761c(r0)     // Catch: java.lang.Throwable -> L73
                com.google.common.util.concurrent.SequentialExecutor r0 = r8.this$0     // Catch: java.lang.Throwable -> L73
                com.google.common.util.concurrent.SequentialExecutor$WorkerRunningState r3 = com.google.common.util.concurrent.SequentialExecutor.WorkerRunningState.RUNNING     // Catch: java.lang.Throwable -> L73
                com.google.common.util.concurrent.SequentialExecutor.m16763a(r0, r3)     // Catch: java.lang.Throwable -> L73
                r0 = 1
            L2d:
                com.google.common.util.concurrent.SequentialExecutor r3 = r8.this$0     // Catch: java.lang.Throwable -> L73
                java.util.Deque r3 = com.google.common.util.concurrent.SequentialExecutor.m16764a(r3)     // Catch: java.lang.Throwable -> L73
                java.lang.Object r3 = r3.poll()     // Catch: java.lang.Throwable -> L73
                java.lang.Runnable r3 = (java.lang.Runnable) r3     // Catch: java.lang.Throwable -> L73
                if (r3 != 0) goto L4d
                com.google.common.util.concurrent.SequentialExecutor r0 = r8.this$0     // Catch: java.lang.Throwable -> L73
                com.google.common.util.concurrent.SequentialExecutor$WorkerRunningState r3 = com.google.common.util.concurrent.SequentialExecutor.WorkerRunningState.IDLE     // Catch: java.lang.Throwable -> L73
                com.google.common.util.concurrent.SequentialExecutor.m16763a(r0, r3)     // Catch: java.lang.Throwable -> L73
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L73
                if (r1 == 0) goto L4c
                java.lang.Thread r0 = java.lang.Thread.currentThread()
                r0.interrupt()
            L4c:
                return
            L4d:
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L73
                boolean r2 = java.lang.Thread.interrupted()     // Catch: java.lang.Throwable -> L76
                r1 = r1 | r2
                r3.run()     // Catch: java.lang.RuntimeException -> L57 java.lang.Throwable -> L76
                goto L2
            L57:
                r2 = move-exception
                java.util.logging.Logger r4 = com.google.common.util.concurrent.SequentialExecutor.m16765a()     // Catch: java.lang.Throwable -> L76
                java.util.logging.Level r5 = java.util.logging.Level.SEVERE     // Catch: java.lang.Throwable -> L76
                java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L76
                r6.<init>()     // Catch: java.lang.Throwable -> L76
                java.lang.String r7 = "Exception while executing runnable "
                r6.append(r7)     // Catch: java.lang.Throwable -> L76
                r6.append(r3)     // Catch: java.lang.Throwable -> L76
                java.lang.String r3 = r6.toString()     // Catch: java.lang.Throwable -> L76
                r4.log(r5, r3, r2)     // Catch: java.lang.Throwable -> L76
                goto L2
            L73:
                r0 = move-exception
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L73
                throw r0     // Catch: java.lang.Throwable -> L76
            L76:
                r0 = move-exception
                if (r1 == 0) goto L80
                java.lang.Thread r1 = java.lang.Thread.currentThread()
                r1.interrupt()
            L80:
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.common.util.concurrent.SequentialExecutor.QueueWorker.m16760a():void");
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                m16760a();
            } catch (Error e) {
                synchronized (this.this$0.f26632c) {
                    this.this$0.f26633d = WorkerRunningState.IDLE;
                    throw e;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public enum WorkerRunningState {
        IDLE,
        QUEUING,
        QUEUED,
        RUNNING
    }

    /* renamed from: c */
    public static /* synthetic */ long m16761c(SequentialExecutor sequentialExecutor) {
        long j = sequentialExecutor.f26634e;
        sequentialExecutor.f26634e = 1 + j;
        return j;
    }

    @Override // java.util.concurrent.Executor
    public void execute(final Runnable runnable) {
        Preconditions.m19035a(runnable);
        synchronized (this.f26632c) {
            if (!(this.f26633d == WorkerRunningState.RUNNING || this.f26633d == WorkerRunningState.QUEUED)) {
                long j = this.f26634e;
                Runnable runnable2 = new Runnable() { // from class: com.google.common.util.concurrent.SequentialExecutor.1
                    @Override // java.lang.Runnable
                    public void run() {
                        runnable.run();
                    }
                };
                this.f26632c.add(runnable2);
                this.f26633d = WorkerRunningState.QUEUING;
                boolean z = true;
                try {
                    this.f26631b.execute(this.f26635f);
                    if (this.f26633d == WorkerRunningState.QUEUING) {
                        z = false;
                    }
                    if (!z) {
                        synchronized (this.f26632c) {
                            if (this.f26634e == j && this.f26633d == WorkerRunningState.QUEUING) {
                                this.f26633d = WorkerRunningState.QUEUED;
                            }
                        }
                        return;
                    }
                    return;
                } catch (Error | RuntimeException e) {
                    synchronized (this.f26632c) {
                        if ((this.f26633d != WorkerRunningState.IDLE && this.f26633d != WorkerRunningState.QUEUING) || !this.f26632c.removeLastOccurrence(runnable2)) {
                            z = false;
                        }
                        if (!(e instanceof RejectedExecutionException) || z) {
                            throw e;
                        }
                    }
                    return;
                }
            }
            this.f26632c.add(runnable);
        }
    }
}
