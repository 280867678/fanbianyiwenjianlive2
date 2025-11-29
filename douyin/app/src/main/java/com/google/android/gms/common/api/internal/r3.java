package com.google.android.gms.common.api.internal;

import android.os.Bundle;

/* loaded from: classes.dex */
final class r3 implements Runnable {
    private final /* synthetic */ LifecycleCallback o0;
    private final /* synthetic */ String p0;
    private final /* synthetic */ zza q0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public r3(zza zzaVar, LifecycleCallback lifecycleCallback, String str) {
        this.q0 = zzaVar;
        this.o0 = lifecycleCallback;
        this.p0 = str;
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
        i = this.q0.p0;
        if (i > 0) {
            LifecycleCallback lifecycleCallback = this.o0;
            bundle = this.q0.q0;
            if (bundle != null) {
                bundle3 = this.q0.q0;
                bundle2 = bundle3.getBundle(this.p0);
            } else {
                bundle2 = null;
            }
            lifecycleCallback.a(bundle2);
        }
        i2 = this.q0.p0;
        if (i2 >= 2) {
            this.o0.d();
        }
        i3 = this.q0.p0;
        if (i3 >= 3) {
            this.o0.c();
        }
        i4 = this.q0.p0;
        if (i4 >= 4) {
            this.o0.e();
        }
        i5 = this.q0.p0;
        if (i5 >= 5) {
            this.o0.b();
        }
    }
}
