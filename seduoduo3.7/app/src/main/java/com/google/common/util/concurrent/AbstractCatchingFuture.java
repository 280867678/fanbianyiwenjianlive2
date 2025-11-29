package com.google.common.util.concurrent;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.FluentFuture;
import java.lang.Throwable;
import java.util.concurrent.Future;

@GwtCompatible
/* loaded from: classes2.dex */
public abstract class AbstractCatchingFuture<V, X extends Throwable, F, T> extends FluentFuture.TrustedFuture<V> implements Runnable {

    /* renamed from: h */
    public ListenableFuture<? extends V> f26392h;

    /* renamed from: i */
    public Class<X> f26393i;

    /* renamed from: j */
    public F f26394j;

    /* loaded from: classes2.dex */
    private static final class AsyncCatchingFuture<V, X extends Throwable> extends AbstractCatchingFuture<V, X, AsyncFunction<? super X, ? extends V>, ListenableFuture<? extends V>> {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.util.concurrent.AbstractCatchingFuture
        /* renamed from: a */
        public /* bridge */ /* synthetic */ Object mo16948a(Object obj, Throwable th) throws Exception {
            return m16951a((AsyncFunction<? super AsyncFunction<? super X, ? extends V>, ? extends V>) obj, (AsyncFunction<? super X, ? extends V>) th);
        }

        @Override // com.google.common.util.concurrent.AbstractCatchingFuture
        /* renamed from: d */
        public /* bridge */ /* synthetic */ void mo16947d(Object obj) {
            m16950d((ListenableFuture) ((ListenableFuture) obj));
        }

        /* renamed from: a */
        public ListenableFuture<? extends V> m16951a(AsyncFunction<? super X, ? extends V> asyncFunction, X x) throws Exception {
            ListenableFuture<? extends V> apply = asyncFunction.apply(x);
            Preconditions.m19033a(apply, "AsyncFunction.apply returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", asyncFunction);
            return apply;
        }

        /* renamed from: d */
        public void m16950d(ListenableFuture<? extends V> listenableFuture) {
            mo16732c((ListenableFuture) listenableFuture);
        }
    }

    /* loaded from: classes2.dex */
    private static final class CatchingFuture<V, X extends Throwable> extends AbstractCatchingFuture<V, X, Function<? super X, ? extends V>, V> {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.util.concurrent.AbstractCatchingFuture
        /* renamed from: a */
        public /* bridge */ /* synthetic */ Object mo16948a(Object obj, Throwable th) throws Exception {
            return m16949a((Function<? super Function<? super X, ? extends V>, ? extends V>) obj, (Function<? super X, ? extends V>) th);
        }

        @Override // com.google.common.util.concurrent.AbstractCatchingFuture
        /* renamed from: d */
        public void mo16947d(V v) {
            mo16733b((CatchingFuture<V, X>) v);
        }

        /* renamed from: a */
        public V m16949a(Function<? super X, ? extends V> function, X x) throws Exception {
            return function.apply(x);
        }
    }

    /* renamed from: a */
    public abstract T mo16948a(F f, X x) throws Exception;

    @Override // com.google.common.util.concurrent.AbstractFuture
    /* renamed from: d */
    public final void mo16711d() {
        m16925b((Future<?>) this.f26392h);
        this.f26392h = null;
        this.f26393i = null;
        this.f26394j = null;
    }

    /* renamed from: d */
    public abstract void mo16947d(T t);

    @Override // com.google.common.util.concurrent.AbstractFuture
    /* renamed from: f */
    public String mo16710f() {
        String str;
        ListenableFuture<? extends V> listenableFuture = this.f26392h;
        Class<X> cls = this.f26393i;
        F f = this.f26394j;
        String f2 = super.mo16710f();
        if (listenableFuture != null) {
            str = "inputFuture=[" + listenableFuture + "], ";
        } else {
            str = "";
        }
        if (cls != null && f != null) {
            return str + "exceptionType=[" + cls + "], fallback=[" + f + "]";
        } else if (f2 == null) {
            return null;
        } else {
            return str + f2;
        }
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x003d  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void run() {
        /*
            r7 = this;
            com.google.common.util.concurrent.ListenableFuture<? extends V> r0 = r7.f26392h
            java.lang.Class<X extends java.lang.Throwable> r1 = r7.f26393i
            F r2 = r7.f26394j
            r3 = 1
            r4 = 0
            if (r0 != 0) goto Lc
            r5 = 1
            goto Ld
        Lc:
            r5 = 0
        Ld:
            if (r1 != 0) goto L11
            r6 = 1
            goto L12
        L11:
            r6 = 0
        L12:
            r5 = r5 | r6
            if (r2 != 0) goto L16
            goto L17
        L16:
            r3 = 0
        L17:
            r3 = r3 | r5
            boolean r4 = r7.isCancelled()
            r3 = r3 | r4
            if (r3 == 0) goto L20
            return
        L20:
            r3 = 0
            r7.f26392h = r3
            java.lang.Object r4 = com.google.common.util.concurrent.Futures.m16808a(r0)     // Catch: java.lang.Throwable -> L2a java.util.concurrent.ExecutionException -> L2c
            r5 = r4
            r4 = r3
            goto L37
        L2a:
            r4 = move-exception
            goto L36
        L2c:
            r4 = move-exception
            java.lang.Throwable r4 = r4.getCause()
            com.google.common.base.Preconditions.m19035a(r4)
            java.lang.Throwable r4 = (java.lang.Throwable) r4
        L36:
            r5 = r3
        L37:
            if (r4 != 0) goto L3d
            r7.mo16733b(r5)
            return
        L3d:
            boolean r1 = com.google.common.util.concurrent.Platform.m16768a(r4, r1)
            if (r1 != 0) goto L47
            r7.mo16732c(r0)
            return
        L47:
            java.lang.Object r0 = r7.mo16948a(r2, r4)     // Catch: java.lang.Throwable -> L55
            r7.f26393i = r3
            r7.f26394j = r3
            r7.mo16947d(r0)
            return
        L53:
            r0 = move-exception
            goto L5e
        L55:
            r0 = move-exception
            r7.mo16734a(r0)     // Catch: java.lang.Throwable -> L53
            r7.f26393i = r3
            r7.f26394j = r3
            return
        L5e:
            r7.f26393i = r3
            r7.f26394j = r3
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.common.util.concurrent.AbstractCatchingFuture.run():void");
    }
}
