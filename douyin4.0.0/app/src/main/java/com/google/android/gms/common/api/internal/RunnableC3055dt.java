package com.google.android.gms.common.api.internal;

import android.os.Bundle;

/* renamed from: com.google.android.gms.common.api.internal.dt */
/* loaded from: classes.dex */
final class RunnableC3055dt implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ LifecycleCallback f21198a;

    /* renamed from: b */
    private final /* synthetic */ String f21199b;

    /* renamed from: c */
    private final /* synthetic */ C3054ds f21200c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3055dt(C3054ds dsVar, LifecycleCallback lifecycleCallback, String str) {
        this.f21200c = dsVar;
        this.f21198a = lifecycleCallback;
        this.f21199b = str;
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
        i = this.f21200c.f21196c;
        if (i > 0) {
            LifecycleCallback lifecycleCallback = this.f21198a;
            bundle = this.f21200c.f21197d;
            if (bundle != null) {
                bundle3 = this.f21200c.f21197d;
                bundle2 = bundle3.getBundle(this.f21199b);
            } else {
                bundle2 = null;
            }
            lifecycleCallback.mo22166a(bundle2);
        }
        i2 = this.f21200c.f21196c;
        if (i2 >= 2) {
            this.f21198a.mo22163b();
        }
        i3 = this.f21200c.f21196c;
        if (i3 >= 3) {
            this.f21198a.mo22331c();
        }
        i4 = this.f21200c.f21196c;
        if (i4 >= 4) {
            this.f21198a.mo18181d();
        }
        i5 = this.f21200c.f21196c;
        if (i5 >= 5) {
            this.f21198a.mo22227e();
        }
    }
}
