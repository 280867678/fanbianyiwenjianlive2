package com.google.android.gms.common.util;

import android.os.Build;
import com.google.android.gms.common.annotation.KeepForSdk;

@VisibleForTesting
@KeepForSdk
/* loaded from: classes.dex */
public final class PlatformVersion {
    @KeepForSdk
    /* renamed from: a */
    public static boolean m24745a() {
        return true;
    }

    @KeepForSdk
    /* renamed from: b */
    public static boolean m24744b() {
        return Build.VERSION.SDK_INT >= 18;
    }

    @KeepForSdk
    /* renamed from: c */
    public static boolean m24743c() {
        return Build.VERSION.SDK_INT >= 19;
    }

    @KeepForSdk
    /* renamed from: d */
    public static boolean m24742d() {
        return Build.VERSION.SDK_INT >= 20;
    }

    @KeepForSdk
    /* renamed from: e */
    public static boolean m24741e() {
        return Build.VERSION.SDK_INT >= 21;
    }

    @KeepForSdk
    /* renamed from: f */
    public static boolean m24740f() {
        return Build.VERSION.SDK_INT >= 24;
    }

    @KeepForSdk
    /* renamed from: g */
    public static boolean m24739g() {
        return Build.VERSION.SDK_INT >= 26;
    }

    @KeepForSdk
    /* renamed from: h */
    public static boolean m24738h() {
        return Build.VERSION.SDK_INT >= 28;
    }
}
