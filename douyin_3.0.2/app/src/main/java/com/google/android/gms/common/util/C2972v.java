package com.google.android.gms.common.util;

import android.os.Build;
import androidx.core.p030os.BuildCompat;
import com.google.android.gms.common.annotation.KeepForSdk;

@VisibleForTesting
@KeepForSdk
/* renamed from: com.google.android.gms.common.util.v */
/* loaded from: classes.dex */
public final class C2972v {
    private C2972v() {
    }

    @KeepForSdk
    /* renamed from: a */
    public static boolean m18409a() {
        return true;
    }

    @KeepForSdk
    /* renamed from: b */
    public static boolean m18408b() {
        return true;
    }

    @KeepForSdk
    /* renamed from: c */
    public static boolean m18407c() {
        return true;
    }

    @KeepForSdk
    /* renamed from: d */
    public static boolean m18406d() {
        return true;
    }

    @KeepForSdk
    /* renamed from: e */
    public static boolean m18405e() {
        return true;
    }

    @KeepForSdk
    /* renamed from: f */
    public static boolean m18404f() {
        return Build.VERSION.SDK_INT >= 17;
    }

    @KeepForSdk
    /* renamed from: g */
    public static boolean m18403g() {
        return Build.VERSION.SDK_INT >= 18;
    }

    @KeepForSdk
    /* renamed from: h */
    public static boolean m18402h() {
        return Build.VERSION.SDK_INT >= 19;
    }

    @KeepForSdk
    /* renamed from: i */
    public static boolean m18401i() {
        return Build.VERSION.SDK_INT >= 20;
    }

    @KeepForSdk
    /* renamed from: j */
    public static boolean m18400j() {
        return Build.VERSION.SDK_INT >= 21;
    }

    @KeepForSdk
    /* renamed from: k */
    public static boolean m18399k() {
        return Build.VERSION.SDK_INT >= 22;
    }

    @KeepForSdk
    /* renamed from: l */
    public static boolean m18398l() {
        return Build.VERSION.SDK_INT >= 23;
    }

    @KeepForSdk
    /* renamed from: m */
    public static boolean m18397m() {
        return Build.VERSION.SDK_INT >= 24;
    }

    @KeepForSdk
    /* renamed from: n */
    public static boolean m18396n() {
        return Build.VERSION.SDK_INT >= 26;
    }

    @KeepForSdk
    /* renamed from: o */
    public static boolean m18395o() {
        return Build.VERSION.SDK_INT >= 28;
    }

    @KeepForSdk
    /* renamed from: p */
    public static boolean m18394p() {
        return BuildCompat.m35533f() || (Build.VERSION.CODENAME.equals("REL") && Build.VERSION.SDK_INT >= 29) || (Build.VERSION.CODENAME.length() == 1 && Build.VERSION.CODENAME.charAt(0) >= 'Q' && Build.VERSION.CODENAME.charAt(0) <= 'Z');
    }
}
