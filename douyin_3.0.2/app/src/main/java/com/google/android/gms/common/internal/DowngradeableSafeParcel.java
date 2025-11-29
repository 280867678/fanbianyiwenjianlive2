package com.google.android.gms.common.internal;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

@KeepForSdk
/* loaded from: classes.dex */
public abstract class DowngradeableSafeParcel extends AbstractSafeParcelable implements ReflectedParcelable {

    /* renamed from: a */
    private static final Object f19397a = new Object();

    /* renamed from: b */
    private static ClassLoader f19398b = null;

    /* renamed from: c */
    private static Integer f19399c = null;

    /* renamed from: d */
    private boolean f19400d = false;

    @KeepForSdk
    /* renamed from: a */
    protected abstract boolean m19080a(int i);

    /* renamed from: c */
    private static ClassLoader m19076c() {
        synchronized (f19397a) {
        }
        return null;
    }

    @KeepForSdk
    /* renamed from: a */
    protected static Integer m19081a() {
        synchronized (f19397a) {
        }
        return null;
    }

    @KeepForSdk
    /* renamed from: b */
    protected boolean m19077b() {
        return this.f19400d;
    }

    @KeepForSdk
    /* renamed from: a */
    public void m19078a(boolean z) {
        this.f19400d = z;
    }

    @KeepForSdk
    /* renamed from: a */
    protected static boolean m19079a(String str) {
        m19076c();
        return true;
    }
}
