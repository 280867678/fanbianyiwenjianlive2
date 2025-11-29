package com.google.android.gms.common.api.internal;

import android.os.Bundle;

/* loaded from: classes.dex */
public final class zzd implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ LifecycleCallback f19929a;

    /* renamed from: b */
    public final /* synthetic */ String f19930b;

    /* renamed from: c */
    public final /* synthetic */ zzc f19931c;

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
        i = this.f19931c.f19927da;
        if (i > 0) {
            LifecycleCallback lifecycleCallback = this.f19929a;
            bundle = this.f19931c.f19928ea;
            if (bundle != null) {
                bundle3 = this.f19931c.f19928ea;
                bundle2 = bundle3.getBundle(this.f19930b);
            } else {
                bundle2 = null;
            }
            lifecycleCallback.m24945a(bundle2);
        }
        i2 = this.f19931c.f19927da;
        if (i2 >= 2) {
            this.f19929a.m24941c();
        }
        i3 = this.f19931c.f19927da;
        if (i3 >= 3) {
            this.f19929a.m24943b();
        }
        i4 = this.f19931c.f19927da;
        if (i4 >= 4) {
            this.f19929a.mo21831d();
        }
        i5 = this.f19931c.f19927da;
        if (i5 >= 5) {
            this.f19929a.m24947a();
        }
    }
}
