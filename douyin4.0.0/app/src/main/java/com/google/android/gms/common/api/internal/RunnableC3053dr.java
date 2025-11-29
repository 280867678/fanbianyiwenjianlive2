package com.google.android.gms.common.api.internal;

import android.os.Bundle;

/* renamed from: com.google.android.gms.common.api.internal.dr */
/* loaded from: classes.dex */
final class RunnableC3053dr implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ LifecycleCallback f21191a;

    /* renamed from: b */
    private final /* synthetic */ String f21192b;

    /* renamed from: c */
    private final /* synthetic */ zza f21193c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3053dr(zza zzaVar, LifecycleCallback lifecycleCallback, String str) {
        this.f21193c = zzaVar;
        this.f21191a = lifecycleCallback;
        this.f21192b = str;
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
        i = this.f21193c.f21280c;
        if (i > 0) {
            LifecycleCallback lifecycleCallback = this.f21191a;
            bundle = this.f21193c.f21281d;
            if (bundle != null) {
                bundle3 = this.f21193c.f21281d;
                bundle2 = bundle3.getBundle(this.f21192b);
            } else {
                bundle2 = null;
            }
            lifecycleCallback.mo22166a(bundle2);
        }
        i2 = this.f21193c.f21280c;
        if (i2 >= 2) {
            this.f21191a.mo22163b();
        }
        i3 = this.f21193c.f21280c;
        if (i3 >= 3) {
            this.f21191a.mo22331c();
        }
        i4 = this.f21193c.f21280c;
        if (i4 >= 4) {
            this.f21191a.mo18181d();
        }
        i5 = this.f21193c.f21280c;
        if (i5 >= 5) {
            this.f21191a.mo22227e();
        }
    }
}
