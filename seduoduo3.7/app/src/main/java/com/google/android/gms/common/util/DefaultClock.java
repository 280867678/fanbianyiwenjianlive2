package com.google.android.gms.common.util;

import android.os.SystemClock;
import com.google.android.gms.common.annotation.KeepForSdk;

@KeepForSdk
/* loaded from: classes.dex */
public class DefaultClock implements Clock {

    /* renamed from: a */
    public static final DefaultClock f20080a = new DefaultClock();

    @KeepForSdk
    /* renamed from: d */
    public static Clock m24754d() {
        return f20080a;
    }

    @Override // com.google.android.gms.common.util.Clock
    /* renamed from: a */
    public long mo24757a() {
        return SystemClock.elapsedRealtime();
    }

    @Override // com.google.android.gms.common.util.Clock
    /* renamed from: b */
    public long mo24756b() {
        return System.currentTimeMillis();
    }

    @Override // com.google.android.gms.common.util.Clock
    /* renamed from: c */
    public long mo24755c() {
        return System.nanoTime();
    }
}
