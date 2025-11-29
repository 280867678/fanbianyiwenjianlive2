package com.google.common.util.concurrent;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.FluentFuture;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;

@GwtCompatible
/* loaded from: classes2.dex */
public abstract class AbstractTransformFuture<I, O, F, T> extends FluentFuture.TrustedFuture<O> implements Runnable {

    /* renamed from: h */
    public ListenableFuture<? extends I> f26475h;

    /* renamed from: i */
    public F f26476i;

    /* loaded from: classes2.dex */
    private static final class AsyncTransformFuture<I, O> extends AbstractTransformFuture<I, O, AsyncFunction<? super I, ? extends O>, ListenableFuture<? extends O>> {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.util.concurrent.AbstractTransformFuture
        /* renamed from: a */
        public /* bridge */ /* synthetic */ Object mo16866a(Object obj, Object obj2) throws Exception {
            return m16869a((AsyncFunction<? super AsyncFunction<? super I, ? extends O>, ? extends O>) obj, (AsyncFunction<? super I, ? extends O>) obj2);
        }

        @Override // com.google.common.util.concurrent.AbstractTransformFuture
        /* renamed from: d */
        public /* bridge */ /* synthetic */ void mo16865d(Object obj) {
            m16868d((ListenableFuture) ((ListenableFuture) obj));
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: a */
        public ListenableFuture<? extends O> m16869a(AsyncFunction<? super I, ? extends O> asyncFunction, I i) throws Exception {
            ListenableFuture<? extends O> apply = asyncFunction.apply(i);
            Preconditions.m19033a(apply, "AsyncFunction.apply returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", asyncFunction);
            return apply;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: d */
        public void m16868d(ListenableFuture<? extends O> listenableFuture) {
            mo16732c((ListenableFuture) listenableFuture);
        }
    }

    /* loaded from: classes2.dex */
    private static final class TransformFuture<I, O> extends AbstractTransformFuture<I, O, Function<? super I, ? extends O>, O> {
        public TransformFuture(ListenableFuture<? extends I> listenableFuture, Function<? super I, ? extends O> function) {
            super(listenableFuture, function);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.util.concurrent.AbstractTransformFuture
        /* renamed from: a */
        public /* bridge */ /* synthetic */ Object mo16866a(Object obj, Object obj2) throws Exception {
            return m16867a((Function<? super Function<? super I, ? extends O>, ? extends O>) obj, (Function<? super I, ? extends O>) obj2);
        }

        @Override // com.google.common.util.concurrent.AbstractTransformFuture
        /* renamed from: d */
        public void mo16865d(O o) {
            mo16733b((TransformFuture<I, O>) o);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: a */
        public O m16867a(Function<? super I, ? extends O> function, I i) {
            return function.apply(i);
        }
    }

    public AbstractTransformFuture(ListenableFuture<? extends I> listenableFuture, F f) {
        Preconditions.m19035a(listenableFuture);
        this.f26475h = listenableFuture;
        Preconditions.m19035a(f);
        this.f26476i = f;
    }

    /* renamed from: a */
    public static <I, O> ListenableFuture<O> m16870a(ListenableFuture<I> listenableFuture, Function<? super I, ? extends O> function, Executor executor) {
        Preconditions.m19035a(function);
        TransformFuture transformFuture = new TransformFuture(listenableFuture, function);
        listenableFuture.mo16792a(transformFuture, MoreExecutors.m16774a(executor, transformFuture));
        return transformFuture;
    }

    /* renamed from: a */
    public abstract T mo16866a(F f, I i) throws Exception;

    @Override // com.google.common.util.concurrent.AbstractFuture
    /* renamed from: d */
    public final void mo16711d() {
        m16925b((Future<?>) this.f26475h);
        this.f26475h = null;
        this.f26476i = null;
    }

    /* renamed from: d */
    public abstract void mo16865d(T t);

    @Override // com.google.common.util.concurrent.AbstractFuture
    /* renamed from: f */
    public String mo16710f() {
        String str;
        ListenableFuture<? extends I> listenableFuture = this.f26475h;
        F f = this.f26476i;
        String f2 = super.mo16710f();
        if (listenableFuture != null) {
            str = "inputFuture=[" + listenableFuture + "], ";
        } else {
            str = "";
        }
        if (f != null) {
            return str + "function=[" + f + "]";
        } else if (f2 == null) {
            return null;
        } else {
            return str + f2;
        }
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        ListenableFuture<? extends I> listenableFuture = this.f26475h;
        F f = this.f26476i;
        boolean z = true;
        boolean isCancelled = isCancelled() | (listenableFuture == null);
        if (f != null) {
            z = false;
        }
        if (!isCancelled && !z) {
            this.f26475h = null;
            if (listenableFuture.isCancelled()) {
                mo16732c((ListenableFuture) listenableFuture);
                return;
            }
            try {
                try {
                    Object a = mo16866a((AbstractTransformFuture<I, O, F, T>) f, (F) Futures.m16808a((Future<Object>) listenableFuture));
                    this.f26476i = null;
                    mo16865d((AbstractTransformFuture<I, O, F, T>) a);
                } catch (Throwable th) {
                    try {
                        mo16734a(th);
                        this.f26476i = null;
                    } catch (Throwable th2) {
                        this.f26476i = null;
                        throw th2;
                    }
                }
            } catch (Error e) {
                mo16734a((Throwable) e);
            } catch (CancellationException unused) {
                cancel(false);
            } catch (RuntimeException e2) {
                mo16734a((Throwable) e2);
            } catch (ExecutionException e3) {
                mo16734a(e3.getCause());
            }
        }
    }
}
