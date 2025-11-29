package com.google.common.util.concurrent;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.FluentFuture;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.RunnableFuture;

@GwtCompatible
/* loaded from: classes2.dex */
public class TrustedListenableFutureTask<V> extends FluentFuture.TrustedFuture<V> implements RunnableFuture<V> {

    /* renamed from: h */
    public volatile InterruptibleTask<?> f26695h;

    /* loaded from: classes2.dex */
    private final class TrustedFutureInterruptibleAsyncTask extends InterruptibleTask<ListenableFuture<V>> {

        /* renamed from: d */
        public final AsyncCallable<V> f26696d;
        public final /* synthetic */ TrustedListenableFutureTask this$0;

        @Override // com.google.common.util.concurrent.InterruptibleTask
        /* renamed from: a */
        public /* bridge */ /* synthetic */ void mo16708a(Object obj, Throwable th) {
            m16709a((ListenableFuture) ((ListenableFuture) obj), th);
        }

        @Override // com.google.common.util.concurrent.InterruptibleTask
        /* renamed from: c */
        public final boolean mo16707c() {
            return this.this$0.isDone();
        }

        @Override // com.google.common.util.concurrent.InterruptibleTask
        /* renamed from: e */
        public String mo16705e() {
            return this.f26696d.toString();
        }

        /* renamed from: a */
        public void m16709a(ListenableFuture<V> listenableFuture, Throwable th) {
            if (th == null) {
                this.this$0.mo16732c((ListenableFuture) listenableFuture);
            } else {
                this.this$0.mo16734a(th);
            }
        }

        @Override // com.google.common.util.concurrent.InterruptibleTask
        /* renamed from: d */
        public ListenableFuture<V> mo16706d() throws Exception {
            ListenableFuture<V> call = this.f26696d.call();
            Preconditions.m19033a(call, "AsyncCallable.call returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", this.f26696d);
            return call;
        }
    }

    /* loaded from: classes2.dex */
    private final class TrustedFutureInterruptibleTask extends InterruptibleTask<V> {

        /* renamed from: d */
        public final Callable<V> f26697d;

        public TrustedFutureInterruptibleTask(Callable<V> callable) {
            Preconditions.m19035a(callable);
            this.f26697d = callable;
        }

        @Override // com.google.common.util.concurrent.InterruptibleTask
        /* renamed from: a */
        public void mo16708a(V v, Throwable th) {
            if (th == null) {
                TrustedListenableFutureTask.this.mo16733b((TrustedListenableFutureTask) v);
            } else {
                TrustedListenableFutureTask.this.mo16734a(th);
            }
        }

        @Override // com.google.common.util.concurrent.InterruptibleTask
        /* renamed from: c */
        public final boolean mo16707c() {
            return TrustedListenableFutureTask.this.isDone();
        }

        @Override // com.google.common.util.concurrent.InterruptibleTask
        /* renamed from: d */
        public V mo16706d() throws Exception {
            return this.f26697d.call();
        }

        @Override // com.google.common.util.concurrent.InterruptibleTask
        /* renamed from: e */
        public String mo16705e() {
            return this.f26697d.toString();
        }
    }

    public TrustedListenableFutureTask(Callable<V> callable) {
        this.f26695h = new TrustedFutureInterruptibleTask(callable);
    }

    /* renamed from: a */
    public static <V> TrustedListenableFutureTask<V> m16712a(Callable<V> callable) {
        return new TrustedListenableFutureTask<>(callable);
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    /* renamed from: d */
    public void mo16711d() {
        InterruptibleTask<?> interruptibleTask;
        super.mo16711d();
        if (m16917h() && (interruptibleTask = this.f26695h) != null) {
            interruptibleTask.m16796b();
        }
        this.f26695h = null;
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    /* renamed from: f */
    public String mo16710f() {
        InterruptibleTask<?> interruptibleTask = this.f26695h;
        if (interruptibleTask == null) {
            return super.mo16710f();
        }
        return "task=[" + interruptibleTask + "]";
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public void run() {
        InterruptibleTask<?> interruptibleTask = this.f26695h;
        if (interruptibleTask != null) {
            interruptibleTask.run();
        }
        this.f26695h = null;
    }

    /* renamed from: a */
    public static <V> TrustedListenableFutureTask<V> m16713a(Runnable runnable, V v) {
        return new TrustedListenableFutureTask<>(Executors.callable(runnable, v));
    }
}
