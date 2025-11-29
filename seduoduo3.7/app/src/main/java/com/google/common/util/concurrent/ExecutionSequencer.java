package com.google.common.util.concurrent;

import com.google.common.annotations.Beta;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

@Beta
/* loaded from: classes2.dex */
public final class ExecutionSequencer {

    /* renamed from: a */
    public final AtomicReference<ListenableFuture<Object>> f26534a = new AtomicReference<>(Futures.m16810a((Object) null));

    /* renamed from: com.google.common.util.concurrent.ExecutionSequencer$1 */
    /* loaded from: classes2.dex */
    public class C39071 implements AsyncCallable<T> {

        /* renamed from: a */
        public final /* synthetic */ Callable f26535a;

        @Override // com.google.common.util.concurrent.AsyncCallable
        public ListenableFuture<T> call() throws Exception {
            return Futures.m16810a(this.f26535a.call());
        }

        public String toString() {
            return this.f26535a.toString();
        }
    }

    /* renamed from: com.google.common.util.concurrent.ExecutionSequencer$2 */
    /* loaded from: classes2.dex */
    public class C39082 implements AsyncCallable<T> {

        /* renamed from: a */
        public final /* synthetic */ AtomicReference f26536a;

        /* renamed from: b */
        public final /* synthetic */ AsyncCallable f26537b;

        @Override // com.google.common.util.concurrent.AsyncCallable
        public ListenableFuture<T> call() throws Exception {
            if (!this.f26536a.compareAndSet(RunningState.NOT_RUN, RunningState.STARTED)) {
                return Futures.m16812a();
            }
            return this.f26537b.call();
        }

        public String toString() {
            return this.f26537b.toString();
        }
    }

    /* renamed from: com.google.common.util.concurrent.ExecutionSequencer$3 */
    /* loaded from: classes2.dex */
    public class ExecutorC39093 implements Executor {

        /* renamed from: a */
        public final /* synthetic */ ListenableFuture f26538a;

        /* renamed from: b */
        public final /* synthetic */ Executor f26539b;

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            this.f26538a.mo16792a(runnable, this.f26539b);
        }
    }

    /* renamed from: com.google.common.util.concurrent.ExecutionSequencer$4 */
    /* loaded from: classes2.dex */
    public class RunnableC39104 implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ ListenableFuture f26540a;

        /* renamed from: b */
        public final /* synthetic */ ListenableFuture f26541b;

        /* renamed from: c */
        public final /* synthetic */ AtomicReference f26542c;

        /* renamed from: d */
        public final /* synthetic */ SettableFuture f26543d;

        /* renamed from: e */
        public final /* synthetic */ ListenableFuture f26544e;

        @Override // java.lang.Runnable
        public void run() {
            if (this.f26540a.isDone() || (this.f26541b.isCancelled() && this.f26542c.compareAndSet(RunningState.NOT_RUN, RunningState.CANCELLED))) {
                this.f26543d.mo16732c(this.f26544e);
            }
        }
    }

    /* loaded from: classes2.dex */
    enum RunningState {
        NOT_RUN,
        CANCELLED,
        STARTED
    }
}
