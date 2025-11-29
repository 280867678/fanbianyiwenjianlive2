package com.google.android.exoplayer2.util;

import java.lang.ref.WeakReference;
import java.util.concurrent.FutureTask;

/* renamed from: com.google.android.exoplayer2.util.oa */
/* loaded from: classes6.dex */
public final class C1707oa<V> extends FutureTask<V> {
    public final WeakReference<Runnable> OooO0Oo;

    public C1707oa(Runnable runnable, V v) {
        super(runnable, v);
        new WeakReference(null);
        this.OooO0Oo = new WeakReference<>(runnable);
    }

    public final Runnable OooO00o() {
        return this.OooO0Oo.get();
    }
}
