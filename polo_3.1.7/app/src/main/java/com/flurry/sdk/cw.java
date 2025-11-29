package com.flurry.sdk;

import java.lang.ref.WeakReference;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

/* loaded from: classes.dex */
public final class cw<V> extends FutureTask<V> {

    /* renamed from: a  reason: collision with root package name */
    public final WeakReference<Callable<V>> f1823a = new WeakReference<>(null);

    /* renamed from: b  reason: collision with root package name */
    public final WeakReference<Runnable> f1824b;

    public cw(Runnable runnable, V v) {
        super(runnable, v);
        this.f1824b = new WeakReference<>(runnable);
    }

    public final Runnable a() {
        return this.f1824b.get();
    }
}
