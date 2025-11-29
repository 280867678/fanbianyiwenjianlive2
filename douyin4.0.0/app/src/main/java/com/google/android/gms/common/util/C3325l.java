package com.google.android.gms.common.util;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import com.google.android.gms.common.annotation.KeepForSdk;

@KeepForSdk
/* renamed from: com.google.android.gms.common.util.l */
/* loaded from: classes.dex */
public final class C3325l {

    /* renamed from: a */
    private static Boolean f21800a;

    /* renamed from: b */
    private static Boolean f21801b;

    /* renamed from: c */
    private static Boolean f21802c;

    /* renamed from: d */
    private static Boolean f21803d;

    /* renamed from: e */
    private static Boolean f21804e;

    /* renamed from: f */
    private static Boolean f21805f;

    /* renamed from: g */
    private static Boolean f21806g;

    /* renamed from: h */
    private static Boolean f21807h;

    private C3325l() {
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x003c, code lost:
        if (com.google.android.gms.common.util.C3325l.f21801b.booleanValue() != false) goto L_0x003e;
     */
    @com.google.android.gms.common.annotation.KeepForSdk
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean m21024a(android.content.res.Resources r4) {
        /*
            r0 = 0
            if (r4 != 0) goto L_0x0004
            return r0
        L_0x0004:
            java.lang.Boolean r1 = com.google.android.gms.common.util.C3325l.f21800a
            if (r1 != 0) goto L_0x0045
            android.content.res.Configuration r1 = r4.getConfiguration()
            int r1 = r1.screenLayout
            r1 = r1 & 15
            r2 = 3
            r3 = 1
            if (r1 <= r2) goto L_0x0016
            r1 = 1
            goto L_0x0017
        L_0x0016:
            r1 = 0
        L_0x0017:
            if (r1 != 0) goto L_0x003e
            java.lang.Boolean r1 = com.google.android.gms.common.util.C3325l.f21801b
            if (r1 != 0) goto L_0x0036
            android.content.res.Configuration r4 = r4.getConfiguration()
            int r1 = r4.screenLayout
            r1 = r1 & 15
            if (r1 > r2) goto L_0x002f
            int r4 = r4.smallestScreenWidthDp
            r1 = 600(0x258, float:8.41E-43)
            if (r4 < r1) goto L_0x002f
            r4 = 1
            goto L_0x0030
        L_0x002f:
            r4 = 0
        L_0x0030:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            com.google.android.gms.common.util.C3325l.f21801b = r4
        L_0x0036:
            java.lang.Boolean r4 = com.google.android.gms.common.util.C3325l.f21801b
            boolean r4 = r4.booleanValue()
            if (r4 == 0) goto L_0x003f
        L_0x003e:
            r0 = 1
        L_0x003f:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r0)
            com.google.android.gms.common.util.C3325l.f21800a = r4
        L_0x0045:
            java.lang.Boolean r4 = com.google.android.gms.common.util.C3325l.f21800a
            boolean r4 = r4.booleanValue()
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.util.C3325l.m21024a(android.content.res.Resources):boolean");
    }

    @KeepForSdk
    @TargetApi(20)
    /* renamed from: a */
    public static boolean m21025a(Context context) {
        if (f21802c == null) {
            f21802c = Boolean.valueOf(C3335v.m20986i() && context.getPackageManager().hasSystemFeature("android.hardware.type.watch"));
        }
        return f21802c.booleanValue();
    }

    @KeepForSdk
    @TargetApi(26)
    /* renamed from: b */
    public static boolean m21023b(Context context) {
        if (!m21025a(context)) {
            return false;
        }
        if (C3335v.m20982m()) {
            return m21022c(context) && !C3335v.m20981n();
        }
        return true;
    }

    @KeepForSdk
    @TargetApi(21)
    /* renamed from: c */
    public static boolean m21022c(Context context) {
        if (f21803d == null) {
            f21803d = Boolean.valueOf(C3335v.m20985j() && context.getPackageManager().hasSystemFeature("cn.google"));
        }
        return f21803d.booleanValue();
    }

    @KeepForSdk
    /* renamed from: d */
    public static boolean m21021d(Context context) {
        if (f21804e == null) {
            PackageManager packageManager = context.getPackageManager();
            f21804e = Boolean.valueOf(packageManager.hasSystemFeature("com.google.android.feature.services_updater") && packageManager.hasSystemFeature("cn.google.services"));
        }
        return f21804e.booleanValue();
    }

    /* renamed from: e */
    public static boolean m21020e(Context context) {
        if (f21805f == null) {
            f21805f = Boolean.valueOf(context.getPackageManager().hasSystemFeature("android.hardware.type.iot") || context.getPackageManager().hasSystemFeature("android.hardware.type.embedded"));
        }
        return f21805f.booleanValue();
    }

    @KeepForSdk
    /* renamed from: f */
    public static boolean m21019f(Context context) {
        if (f21806g == null) {
            f21806g = Boolean.valueOf(C3335v.m20981n() && context.getPackageManager().hasSystemFeature("android.hardware.type.automotive"));
        }
        return f21806g.booleanValue();
    }

    @KeepForSdk
    /* renamed from: g */
    public static boolean m21018g(Context context) {
        if (f21807h == null) {
            PackageManager packageManager = context.getPackageManager();
            f21807h = Boolean.valueOf(packageManager.hasSystemFeature("com.google.android.tv") || packageManager.hasSystemFeature("android.hardware.type.television") || packageManager.hasSystemFeature("android.software.leanback"));
        }
        return f21807h.booleanValue();
    }

    @KeepForSdk
    /* renamed from: a */
    public static boolean m21026a() {
        return "user".equals(Build.TYPE);
    }
}
