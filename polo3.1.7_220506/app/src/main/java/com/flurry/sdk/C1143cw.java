package com.flurry.sdk;

import java.lang.ref.WeakReference;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

/* renamed from: com.flurry.sdk.cw */
/* loaded from: classes.dex */
public final class C1143cw<V> extends FutureTask<V> {

    /* renamed from: a */
    public final WeakReference<Callable<V>> f2605a = new WeakReference<>(null);

    /* renamed from: b */
    public final WeakReference<Runnable> f2606b;

    public C1143cw(Runnable runnable, V v) {
        super(runnable, v);
        this.f2606b = new WeakReference<>(runnable);
    }

    /* renamed from: a */
    public final Runnable m19617a() {
        return this.f2606b.get();
    }
}
