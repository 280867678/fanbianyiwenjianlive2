package com.kwad.components.core.l;

import java.lang.ref.WeakReference;

/* loaded from: classes6.dex */
public final class o implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    private WeakReference<Runnable> f2622a;

    public o(Runnable runnable) {
        this.f2622a = new WeakReference<>(runnable);
    }

    @Override // java.lang.Runnable
    public final void run() {
        Runnable runnable = this.f2622a.get();
        if (runnable != null) {
            runnable.run();
        }
    }
}
