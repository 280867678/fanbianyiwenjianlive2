package com.google.android.gms.common.util;

import android.os.SystemClock;
import com.google.android.gms.common.annotation.KeepForSdk;

@KeepForSdk
/* loaded from: classes.dex */
public class k implements g {

    /* renamed from: a  reason: collision with root package name */
    private static final k f6102a = new k();

    private k() {
    }

    @KeepForSdk
    public static g e() {
        return f6102a;
    }

    @Override // com.google.android.gms.common.util.g
    public long a() {
        return SystemClock.elapsedRealtime();
    }

    @Override // com.google.android.gms.common.util.g
    public long b() {
        return System.currentTimeMillis();
    }

    @Override // com.google.android.gms.common.util.g
    public long c() {
        return System.nanoTime();
    }

    @Override // com.google.android.gms.common.util.g
    public long d() {
        return SystemClock.currentThreadTimeMillis();
    }
}
