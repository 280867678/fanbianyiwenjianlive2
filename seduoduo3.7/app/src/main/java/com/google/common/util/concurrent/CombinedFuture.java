package com.google.common.util.concurrent;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

@GwtCompatible
/* loaded from: classes2.dex */
public final class CombinedFuture<V> extends AggregateFuture<Object, V> {

    /* loaded from: classes2.dex */
    private final class AsyncCallableInterruptibleTask extends CombinedFuture<V>.CombinedFutureInterruptibleTask<ListenableFuture<V>> {

        /* renamed from: f */
        public final AsyncCallable<V> f26501f;
        public final /* synthetic */ CombinedFuture this$0;

        @Override // com.google.common.util.concurrent.CombinedFuture.CombinedFutureInterruptibleTask
        /* renamed from: a */
        public /* bridge */ /* synthetic */ void mo16836a(Object obj) {
            m16837a((ListenableFuture) ((ListenableFuture) obj));
        }

        @Override // com.google.common.util.concurrent.InterruptibleTask
        /* renamed from: e */
        public String mo16705e() {
            return this.f26501f.toString();
        }

        /* renamed from: a */
        public void m16837a(ListenableFuture<V> listenableFuture) {
            this.this$0.mo16732c((ListenableFuture) listenableFuture);
        }

        @Override // com.google.common.util.concurrent.InterruptibleTask
        /* renamed from: d */
        public ListenableFuture<V> mo16706d() throws Exception {
            this.f26504e = false;
            ListenableFuture<V> call = this.f26501f.call();
            Preconditions.m19033a(call, "AsyncCallable.call returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", this.f26501f);
            return call;
        }
    }

    /* loaded from: classes2.dex */
    private final class CallableInterruptibleTask extends CombinedFuture<V>.CombinedFutureInterruptibleTask<V> {

        /* renamed from: f */
        public final Callable<V> f26502f;
        public final /* synthetic */ CombinedFuture this$0;

        @Override // com.google.common.util.concurrent.CombinedFuture.CombinedFutureInterruptibleTask
        /* renamed from: a */
        public void mo16836a(V v) {
            this.this$0.mo16733b((CombinedFuture) v);
        }

        @Override // com.google.common.util.concurrent.InterruptibleTask
        /* renamed from: d */
        public V mo16706d() throws Exception {
            this.f26504e = false;
            return this.f26502f.call();
        }

        @Override // com.google.common.util.concurrent.InterruptibleTask
        /* renamed from: e */
        public String mo16705e() {
            return this.f26502f.toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public abstract class CombinedFutureInterruptibleTask<T> extends InterruptibleTask<T> {

        /* renamed from: d */
        public final Executor f26503d;

        /* renamed from: e */
        public boolean f26504e;
        public final /* synthetic */ CombinedFuture this$0;

        /* renamed from: a */
        public abstract void mo16836a(T t);

        @Override // com.google.common.util.concurrent.InterruptibleTask
        /* renamed from: a */
        public final void mo16708a(T t, Throwable th) {
            if (th == null) {
                mo16836a(t);
            } else if (th instanceof ExecutionException) {
                this.this$0.mo16734a(th.getCause());
            } else if (th instanceof CancellationException) {
                this.this$0.cancel(false);
            } else {
                this.this$0.mo16734a(th);
            }
        }

        @Override // com.google.common.util.concurrent.InterruptibleTask
        /* renamed from: c */
        public final boolean mo16707c() {
            return this.this$0.isDone();
        }

        /* renamed from: f */
        public final void m16835f() {
            try {
                this.f26503d.execute(this);
            } catch (RejectedExecutionException e) {
                if (this.f26504e) {
                    this.this$0.mo16734a((Throwable) e);
                }
            }
        }
    }

    /* loaded from: classes2.dex */
    private final class CombinedFutureRunningState extends AggregateFuture<Object, V>.RunningState {

        /* renamed from: h */
        public CombinedFutureInterruptibleTask f26505h;
        public final /* synthetic */ CombinedFuture this$0;

        @Override // com.google.common.util.concurrent.AggregateFuture.RunningState
        /* renamed from: a */
        public void mo16834a(boolean z, int i, Object obj) {
        }

        @Override // com.google.common.util.concurrent.AggregateFuture.RunningState
        /* renamed from: d */
        public void mo16833d() {
            CombinedFutureInterruptibleTask combinedFutureInterruptibleTask = this.f26505h;
            if (combinedFutureInterruptibleTask != null) {
                combinedFutureInterruptibleTask.m16835f();
            } else {
                Preconditions.m19019b(this.this$0.isDone());
            }
        }

        @Override // com.google.common.util.concurrent.AggregateFuture.RunningState
        /* renamed from: e */
        public void mo16832e() {
            CombinedFutureInterruptibleTask combinedFutureInterruptibleTask = this.f26505h;
            if (combinedFutureInterruptibleTask != null) {
                combinedFutureInterruptibleTask.m16796b();
            }
        }

        @Override // com.google.common.util.concurrent.AggregateFuture.RunningState
        /* renamed from: g */
        public void mo16831g() {
            super.mo16831g();
            this.f26505h = null;
        }
    }
}
