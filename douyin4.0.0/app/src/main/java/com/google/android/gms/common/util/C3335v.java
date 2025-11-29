package com.google.android.gms.common.util;

import android.os.Build;
import androidx.core.p033os.BuildCompat;
import com.google.android.gms.common.annotation.KeepForSdk;

@VisibleForTesting
@KeepForSdk
/* renamed from: com.google.android.gms.common.util.v */
/* loaded from: classes.dex */
public final class C3335v {
    private C3335v() {
    }

    @KeepForSdk
    /* renamed from: a */
    public static boolean m20994a() {
        return true;
    }

    @KeepForSdk
    /* renamed from: b */
    public static boolean m20993b() {
        return true;
    }

    @KeepForSdk
    /* renamed from: c */
    public static boolean m20992c() {
        return true;
    }

    @KeepForSdk
    /* renamed from: d */
    public static boolean m20991d() {
        return true;
    }

    @KeepForSdk
    /* renamed from: e */
    public static boolean m20990e() {
        return true;
    }

    @KeepForSdk
    /* renamed from: f */
    public static boolean m20989f() {
        return Build.VERSION.SDK_INT >= 17;
    }

    @KeepForSdk
    /* renamed from: g */
    public static boolean m20988g() {
        return Build.VERSION.SDK_INT >= 18;
    }

    @KeepForSdk
    /* renamed from: h */
    public static boolean m20987h() {
        return Build.VERSION.SDK_INT >= 19;
    }

    @KeepForSdk
    /* renamed from: i */
    public static boolean m20986i() {
        return Build.VERSION.SDK_INT >= 20;
    }

    @KeepForSdk
    /* renamed from: j */
    public static boolean m20985j() {
        return Build.VERSION.SDK_INT >= 21;
    }

    @KeepForSdk
    /* renamed from: k */
    public static boolean m20984k() {
        return Build.VERSION.SDK_INT >= 22;
    }

    @KeepForSdk
    /* renamed from: l */
    public static boolean m20983l() {
        return Build.VERSION.SDK_INT >= 23;
    }

    @KeepForSdk
    /* renamed from: m */
    public static boolean m20982m() {
        return Build.VERSION.SDK_INT >= 24;
    }

    @KeepForSdk
    /* renamed from: n */
    public static boolean m20981n() {
        return Build.VERSION.SDK_INT >= 26;
    }

    @KeepForSdk
    /* renamed from: o */
    public static boolean m20980o() {
        return Build.VERSION.SDK_INT >= 28;
    }

    @KeepForSdk
    /* renamed from: p */
    public static boolean m20979p() {
        return BuildCompat.m39306f() || (Build.VERSION.CODENAME.equals("REL") && Build.VERSION.SDK_INT >= 29) || (Build.VERSION.CODENAME.length() == 1 && Build.VERSION.CODENAME.charAt(0) >= 'Q' && Build.VERSION.CODENAME.charAt(0) <= 'Z');
    }
}
