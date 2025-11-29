package com.google.android.gms.common.internal;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

@KeepForSdk
/* loaded from: classes.dex */
public abstract class DowngradeableSafeParcel extends AbstractSafeParcelable implements ReflectedParcelable {

    /* renamed from: a */
    private static final Object f21423a = new Object();

    /* renamed from: b */
    private static ClassLoader f21424b = null;

    /* renamed from: c */
    private static Integer f21425c = null;

    /* renamed from: d */
    private boolean f21426d = false;

    @KeepForSdk
    /* renamed from: a */
    protected abstract boolean m21665a(int i);

    /* renamed from: c */
    private static ClassLoader m21661c() {
        synchronized (f21423a) {
        }
        return null;
    }

    @KeepForSdk
    /* renamed from: a */
    protected static Integer m21666a() {
        synchronized (f21423a) {
        }
        return null;
    }

    @KeepForSdk
    /* renamed from: b */
    protected boolean m21662b() {
        return this.f21426d;
    }

    @KeepForSdk
    /* renamed from: a */
    public void m21663a(boolean z) {
        this.f21426d = z;
    }

    @KeepForSdk
    /* renamed from: a */
    protected static boolean m21664a(String str) {
        m21661c();
        return true;
    }
}
