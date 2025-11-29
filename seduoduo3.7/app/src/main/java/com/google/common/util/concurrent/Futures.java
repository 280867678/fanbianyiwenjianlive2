package com.google.common.util.concurrent;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Function;
import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.AbstractFuture;
import com.google.common.util.concurrent.ImmediateFuture;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes2.dex */
public final class Futures extends GwtFuturesCatchingSpecialization {

    /* renamed from: com.google.common.util.concurrent.Futures$1 */
    /* loaded from: classes2.dex */
    public final class RunnableC39111 implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ Future f26553a;

        @Override // java.lang.Runnable
        public void run() {
            this.f26553a.cancel(false);
        }
    }

    /* renamed from: com.google.common.util.concurrent.Futures$2 */
    /* loaded from: classes2.dex */
    public final class FutureC39122 implements Future<O> {

        /* renamed from: a */
        public final /* synthetic */ Future f26554a;

        /* renamed from: b */
        public final /* synthetic */ Function f26555b;

        /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object, O] */
        /* renamed from: a */
        public final O m16807a(I i) throws ExecutionException {
            try {
                return this.f26555b.apply(i);
            } catch (Throwable th) {
                throw new ExecutionException(th);
            }
        }

        @Override // java.util.concurrent.Future
        public boolean cancel(boolean z) {
            return this.f26554a.cancel(z);
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, O] */
        @Override // java.util.concurrent.Future
        public O get() throws InterruptedException, ExecutionException {
            return m16807a(this.f26554a.get());
        }

        @Override // java.util.concurrent.Future
        public boolean isCancelled() {
            return this.f26554a.isCancelled();
        }

        @Override // java.util.concurrent.Future
        public boolean isDone() {
            return this.f26554a.isDone();
        }

        /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object, O] */
        @Override // java.util.concurrent.Future
        public O get(long j, TimeUnit timeUnit) throws InterruptedException, ExecutionException, TimeoutException {
            return m16807a(this.f26554a.get(j, timeUnit));
        }
    }

    /* renamed from: com.google.common.util.concurrent.Futures$3 */
    /* loaded from: classes2.dex */
    public final class RunnableC39133 implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ InCompletionOrderState f26556a;

        /* renamed from: b */
        public final /* synthetic */ ImmutableList f26557b;

        /* renamed from: c */
        public final /* synthetic */ int f26558c;

        @Override // java.lang.Runnable
        public void run() {
            this.f26556a.m16805a(this.f26557b, this.f26558c);
        }
    }

    /* loaded from: classes2.dex */
    private static final class CallbackListener<V> implements Runnable {

        /* renamed from: a */
        public final Future<V> f26559a;

        /* renamed from: b */
        public final FutureCallback<? super V> f26560b;

        @Override // java.lang.Runnable
        public void run() {
            Throwable e;
            try {
                this.f26560b.m16813c(Futures.m16808a((Future<Object>) this.f26559a));
            } catch (Error e2) {
                e = e2;
                this.f26560b.m16814a(e);
            } catch (RuntimeException e3) {
                e = e3;
                this.f26560b.m16814a(e);
            } catch (ExecutionException e4) {
                this.f26560b.m16814a(e4.getCause());
            }
        }

        public String toString() {
            return MoreObjects.m19062a(this).m19054b(this.f26560b).toString();
        }
    }

    @Beta
    @GwtCompatible
    /* loaded from: classes2.dex */
    public static final class FutureCombiner<V> {

        /* renamed from: com.google.common.util.concurrent.Futures$FutureCombiner$1 */
        /* loaded from: classes2.dex */
        public class CallableC39141 implements Callable<Void> {

            /* renamed from: a */
            public final /* synthetic */ Runnable f26561a;

            @Override // java.util.concurrent.Callable
            public Void call() throws Exception {
                this.f26561a.run();
                return null;
            }
        }
    }

    /* loaded from: classes2.dex */
    private static final class InCompletionOrderFuture<T> extends AbstractFuture<T> {

        /* renamed from: h */
        public InCompletionOrderState<T> f26562h;

        @Override // com.google.common.util.concurrent.AbstractFuture, java.util.concurrent.Future
        public boolean cancel(boolean z) {
            InCompletionOrderState<T> inCompletionOrderState = this.f26562h;
            if (!super.cancel(z)) {
                return false;
            }
            inCompletionOrderState.m16801a(z);
            return true;
        }

        @Override // com.google.common.util.concurrent.AbstractFuture
        /* renamed from: d */
        public void mo16711d() {
            this.f26562h = null;
        }

        @Override // com.google.common.util.concurrent.AbstractFuture
        /* renamed from: f */
        public String mo16710f() {
            InCompletionOrderState<T> inCompletionOrderState = this.f26562h;
            if (inCompletionOrderState == null) {
                return null;
            }
            return "inputCount=[" + inCompletionOrderState.f26566d.length + "], remaining=[" + inCompletionOrderState.f26565c.get() + "]";
        }
    }

    /* loaded from: classes2.dex */
    private static final class InCompletionOrderState<T> {

        /* renamed from: a */
        public boolean f26563a;

        /* renamed from: b */
        public boolean f26564b;

        /* renamed from: c */
        public final AtomicInteger f26565c;

        /* renamed from: d */
        public final ListenableFuture<? extends T>[] f26566d;

        /* renamed from: e */
        public volatile int f26567e;

        /* renamed from: a */
        public final void m16801a(boolean z) {
            this.f26563a = true;
            if (!z) {
                this.f26564b = false;
            }
            m16806a();
        }

        /* renamed from: a */
        public final void m16805a(ImmutableList<AbstractFuture<T>> immutableList, int i) {
            ListenableFuture<? extends T>[] listenableFutureArr = this.f26566d;
            ListenableFuture<? extends T> listenableFuture = listenableFutureArr[i];
            listenableFutureArr[i] = null;
            for (int i2 = this.f26567e; i2 < immutableList.size(); i2++) {
                if (immutableList.get(i2).mo16732c(listenableFuture)) {
                    m16806a();
                    this.f26567e = i2 + 1;
                    return;
                }
            }
            this.f26567e = immutableList.size();
        }

        /* renamed from: a */
        public final void m16806a() {
            ListenableFuture<? extends T>[] listenableFutureArr;
            if (this.f26565c.decrementAndGet() == 0 && this.f26563a) {
                for (ListenableFuture<? extends T> listenableFuture : this.f26566d) {
                    if (listenableFuture != null) {
                        listenableFuture.cancel(this.f26564b);
                    }
                }
            }
        }
    }

    @GwtIncompatible
    /* loaded from: classes2.dex */
    private static class MappingCheckedFuture<V, X extends Exception> extends AbstractCheckedFuture<V, X> {
    }

    /* loaded from: classes2.dex */
    private static final class NonCancellationPropagatingFuture<V> extends AbstractFuture.TrustedFuture<V> implements Runnable {

        /* renamed from: h */
        public ListenableFuture<V> f26568h;

        @Override // com.google.common.util.concurrent.AbstractFuture
        /* renamed from: d */
        public void mo16711d() {
            this.f26568h = null;
        }

        @Override // com.google.common.util.concurrent.AbstractFuture
        /* renamed from: f */
        public String mo16710f() {
            ListenableFuture<V> listenableFuture = this.f26568h;
            if (listenableFuture == null) {
                return null;
            }
            return "delegate=[" + listenableFuture + "]";
        }

        @Override // java.lang.Runnable
        public void run() {
            ListenableFuture<V> listenableFuture = this.f26568h;
            if (listenableFuture != null) {
                mo16732c((ListenableFuture) listenableFuture);
            }
        }
    }

    /* renamed from: a */
    public static <V> ListenableFuture<V> m16810a(V v) {
        if (v == null) {
            return ImmediateFuture.ImmediateSuccessfulFuture.f26581b;
        }
        return new ImmediateFuture.ImmediateSuccessfulFuture(v);
    }

    /* renamed from: a */
    public static <V> ListenableFuture<V> m16809a(Throwable th) {
        Preconditions.m19035a(th);
        return new ImmediateFuture.ImmediateFailedFuture(th);
    }

    /* renamed from: a */
    public static <V> ListenableFuture<V> m16812a() {
        return new ImmediateFuture.ImmediateCancelledFuture();
    }

    @Beta
    /* renamed from: a */
    public static <I, O> ListenableFuture<O> m16811a(ListenableFuture<I> listenableFuture, Function<? super I, ? extends O> function, Executor executor) {
        return AbstractTransformFuture.m16870a(listenableFuture, function, executor);
    }

    /* renamed from: a */
    public static <V> V m16808a(Future<V> future) throws ExecutionException {
        Preconditions.m19016b(future.isDone(), "Future was expected to be done: %s", future);
        return (V) Uninterruptibles.m16704a(future);
    }
}
