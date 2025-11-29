package com.google.android.gms.common.api.internal;

import android.os.Bundle;

/* renamed from: com.google.android.gms.common.api.internal.dt */
/* loaded from: classes.dex */
final class RunnableC2692dt implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ LifecycleCallback f19172a;

    /* renamed from: b */
    private final /* synthetic */ String f19173b;

    /* renamed from: c */
    private final /* synthetic */ C2691ds f19174c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC2692dt(C2691ds dsVar, LifecycleCallback lifecycleCallback, String str) {
        this.f19174c = dsVar;
        this.f19172a = lifecycleCallback;
        this.f19173b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        Bundle bundle;
        Bundle bundle2;
        Bundle bundle3;
        i = this.f19174c.f19170c;
        if (i > 0) {
            LifecycleCallback lifecycleCallback = this.f19172a;
            bundle = this.f19174c.f19171d;
            if (bundle != null) {
                bundle3 = this.f19174c.f19171d;
                bundle2 = bundle3.getBundle(this.f19173b);
            } else {
                bundle2 = null;
            }
            lifecycleCallback.mo19581a(bundle2);
        }
        i2 = this.f19174c.f19170c;
        if (i2 >= 2) {
            this.f19172a.mo19578b();
        }
        i3 = this.f19174c.f19170c;
        if (i3 >= 3) {
            this.f19172a.mo19746c();
        }
        i4 = this.f19174c.f19170c;
        if (i4 >= 4) {
            this.f19172a.mo15596d();
        }
        i5 = this.f19174c.f19170c;
        if (i5 >= 5) {
            this.f19172a.mo19642e();
        }
    }
}
