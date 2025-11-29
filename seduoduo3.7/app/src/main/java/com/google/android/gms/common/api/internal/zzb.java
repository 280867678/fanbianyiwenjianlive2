package com.google.android.gms.common.api.internal;

import android.os.Bundle;

/* loaded from: classes.dex */
public final class zzb implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ LifecycleCallback f19922a;

    /* renamed from: b */
    public final /* synthetic */ String f19923b;

    /* renamed from: c */
    public final /* synthetic */ zza f19924c;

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
        i = this.f19924c.f19920c;
        if (i > 0) {
            LifecycleCallback lifecycleCallback = this.f19922a;
            bundle = this.f19924c.f19921d;
            if (bundle != null) {
                bundle3 = this.f19924c.f19921d;
                bundle2 = bundle3.getBundle(this.f19923b);
            } else {
                bundle2 = null;
            }
            lifecycleCallback.m24945a(bundle2);
        }
        i2 = this.f19924c.f19920c;
        if (i2 >= 2) {
            this.f19922a.m24941c();
        }
        i3 = this.f19924c.f19920c;
        if (i3 >= 3) {
            this.f19922a.m24943b();
        }
        i4 = this.f19924c.f19920c;
        if (i4 >= 4) {
            this.f19922a.mo21831d();
        }
        i5 = this.f19924c.f19920c;
        if (i5 >= 5) {
            this.f19922a.m24947a();
        }
    }
}
