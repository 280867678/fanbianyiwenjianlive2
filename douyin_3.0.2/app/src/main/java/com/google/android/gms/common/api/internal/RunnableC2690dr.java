package com.google.android.gms.common.api.internal;

import android.os.Bundle;

/* renamed from: com.google.android.gms.common.api.internal.dr */
/* loaded from: classes.dex */
final class RunnableC2690dr implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ LifecycleCallback f19165a;

    /* renamed from: b */
    private final /* synthetic */ String f19166b;

    /* renamed from: c */
    private final /* synthetic */ zza f19167c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC2690dr(zza zzaVar, LifecycleCallback lifecycleCallback, String str) {
        this.f19167c = zzaVar;
        this.f19165a = lifecycleCallback;
        this.f19166b = str;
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
        i = this.f19167c.f19254c;
        if (i > 0) {
            LifecycleCallback lifecycleCallback = this.f19165a;
            bundle = this.f19167c.f19255d;
            if (bundle != null) {
                bundle3 = this.f19167c.f19255d;
                bundle2 = bundle3.getBundle(this.f19166b);
            } else {
                bundle2 = null;
            }
            lifecycleCallback.mo19581a(bundle2);
        }
        i2 = this.f19167c.f19254c;
        if (i2 >= 2) {
            this.f19165a.mo19578b();
        }
        i3 = this.f19167c.f19254c;
        if (i3 >= 3) {
            this.f19165a.mo19746c();
        }
        i4 = this.f19167c.f19254c;
        if (i4 >= 4) {
            this.f19165a.mo15596d();
        }
        i5 = this.f19167c.f19254c;
        if (i5 >= 5) {
            this.f19165a.mo19642e();
        }
    }
}
