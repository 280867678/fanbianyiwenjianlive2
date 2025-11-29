package com.google.android.gms.common.util;

import android.os.Build;
import androidx.core.os.a;
import com.google.android.gms.common.annotation.KeepForSdk;

@VisibleForTesting
@KeepForSdk
/* loaded from: classes.dex */
public final class v {
    private v() {
    }

    @KeepForSdk
    public static boolean a() {
        return true;
    }

    @KeepForSdk
    public static boolean b() {
        return true;
    }

    @KeepForSdk
    public static boolean c() {
        return true;
    }

    @KeepForSdk
    public static boolean d() {
        return true;
    }

    @KeepForSdk
    public static boolean e() {
        return true;
    }

    @KeepForSdk
    public static boolean f() {
        return Build.VERSION.SDK_INT >= 17;
    }

    @KeepForSdk
    public static boolean g() {
        return Build.VERSION.SDK_INT >= 18;
    }

    @KeepForSdk
    public static boolean h() {
        return Build.VERSION.SDK_INT >= 19;
    }

    @KeepForSdk
    public static boolean i() {
        return Build.VERSION.SDK_INT >= 20;
    }

    @KeepForSdk
    public static boolean j() {
        return Build.VERSION.SDK_INT >= 21;
    }

    @KeepForSdk
    public static boolean k() {
        return Build.VERSION.SDK_INT >= 22;
    }

    @KeepForSdk
    public static boolean l() {
        return Build.VERSION.SDK_INT >= 23;
    }

    @KeepForSdk
    public static boolean m() {
        return Build.VERSION.SDK_INT >= 24;
    }

    @KeepForSdk
    public static boolean n() {
        return Build.VERSION.SDK_INT >= 26;
    }

    @KeepForSdk
    public static boolean o() {
        return Build.VERSION.SDK_INT >= 28;
    }

    @KeepForSdk
    public static boolean p() {
        return a.f() || (Build.VERSION.CODENAME.equals("REL") && Build.VERSION.SDK_INT >= 29) || (Build.VERSION.CODENAME.length() == 1 && Build.VERSION.CODENAME.charAt(0) >= 'Q' && Build.VERSION.CODENAME.charAt(0) <= 'Z');
    }
}
