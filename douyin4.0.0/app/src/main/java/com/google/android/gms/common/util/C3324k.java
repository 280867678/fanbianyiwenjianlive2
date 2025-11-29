package com.google.android.gms.common.util;

import android.os.SystemClock;
import com.google.android.gms.common.annotation.KeepForSdk;

@KeepForSdk
/* renamed from: com.google.android.gms.common.util.k */
/* loaded from: classes.dex */
public class C3324k implements AbstractC3319f {

    /* renamed from: a */
    private static final C3324k f21799a = new C3324k();

    @KeepForSdk
    /* renamed from: e */
    public static AbstractC3319f m21027e() {
        return f21799a;
    }

    @Override // com.google.android.gms.common.util.AbstractC3319f
    /* renamed from: a */
    public long mo21031a() {
        return System.currentTimeMillis();
    }

    @Override // com.google.android.gms.common.util.AbstractC3319f
    /* renamed from: b */
    public long mo21030b() {
        return SystemClock.elapsedRealtime();
    }

    @Override // com.google.android.gms.common.util.AbstractC3319f
    /* renamed from: c */
    public long mo21029c() {
        return System.nanoTime();
    }

    @Override // com.google.android.gms.common.util.AbstractC3319f
    /* renamed from: d */
    public long mo21028d() {
        return SystemClock.currentThreadTimeMillis();
    }

    private C3324k() {
    }
}
