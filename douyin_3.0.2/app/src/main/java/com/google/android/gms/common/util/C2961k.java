package com.google.android.gms.common.util;

import android.os.SystemClock;
import com.google.android.gms.common.annotation.KeepForSdk;

@KeepForSdk
/* renamed from: com.google.android.gms.common.util.k */
/* loaded from: classes.dex */
public class C2961k implements AbstractC2956f {

    /* renamed from: a */
    private static final C2961k f19773a = new C2961k();

    @KeepForSdk
    /* renamed from: e */
    public static AbstractC2956f m18442e() {
        return f19773a;
    }

    @Override // com.google.android.gms.common.util.AbstractC2956f
    /* renamed from: a */
    public long mo18446a() {
        return System.currentTimeMillis();
    }

    @Override // com.google.android.gms.common.util.AbstractC2956f
    /* renamed from: b */
    public long mo18445b() {
        return SystemClock.elapsedRealtime();
    }

    @Override // com.google.android.gms.common.util.AbstractC2956f
    /* renamed from: c */
    public long mo18444c() {
        return System.nanoTime();
    }

    @Override // com.google.android.gms.common.util.AbstractC2956f
    /* renamed from: d */
    public long mo18443d() {
        return SystemClock.currentThreadTimeMillis();
    }

    private C2961k() {
    }
}
