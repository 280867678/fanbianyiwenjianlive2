package com.google.android.gms.common.util;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import com.google.android.gms.common.annotation.KeepForSdk;

@KeepForSdk
/* loaded from: classes.dex */
public final class l {

    /* renamed from: a  reason: collision with root package name */
    private static Boolean f6103a;

    /* renamed from: b  reason: collision with root package name */
    private static Boolean f6104b;

    /* renamed from: c  reason: collision with root package name */
    private static Boolean f6105c;

    /* renamed from: d  reason: collision with root package name */
    private static Boolean f6106d;
    private static Boolean e;
    private static Boolean f;
    private static Boolean g;
    private static Boolean h;

    private l() {
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x003c, code lost:
        if (com.google.android.gms.common.util.l.f6104b.booleanValue() != false) goto L_0x003e;
     */
    @com.google.android.gms.common.annotation.KeepForSdk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean a(android.content.res.Resources r4) {
        /*
            r0 = 0
            if (r4 != 0) goto L_0x0004
            return r0
        L_0x0004:
            java.lang.Boolean r1 = com.google.android.gms.common.util.l.f6103a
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
            java.lang.Boolean r1 = com.google.android.gms.common.util.l.f6104b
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
            com.google.android.gms.common.util.l.f6104b = r4
        L_0x0036:
            java.lang.Boolean r4 = com.google.android.gms.common.util.l.f6104b
            boolean r4 = r4.booleanValue()
            if (r4 == 0) goto L_0x003f
        L_0x003e:
            r0 = 1
        L_0x003f:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r0)
            com.google.android.gms.common.util.l.f6103a = r4
        L_0x0045:
            java.lang.Boolean r4 = com.google.android.gms.common.util.l.f6103a
            boolean r4 = r4.booleanValue()
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.util.l.a(android.content.res.Resources):boolean");
    }

    @KeepForSdk
    public static boolean b(Context context) {
        if (e == null) {
            PackageManager packageManager = context.getPackageManager();
            e = Boolean.valueOf(packageManager.hasSystemFeature("com.google.android.feature.services_updater") && packageManager.hasSystemFeature("cn.google.services"));
        }
        return e.booleanValue();
    }

    @KeepForSdk
    @TargetApi(21)
    public static boolean c(Context context) {
        if (f6106d == null) {
            f6106d = Boolean.valueOf(v.j() && context.getPackageManager().hasSystemFeature("cn.google"));
        }
        return f6106d.booleanValue();
    }

    @KeepForSdk
    public static boolean d(Context context) {
        if (h == null) {
            PackageManager packageManager = context.getPackageManager();
            h = Boolean.valueOf(packageManager.hasSystemFeature("com.google.android.tv") || packageManager.hasSystemFeature("android.hardware.type.television") || packageManager.hasSystemFeature("android.software.leanback"));
        }
        return h.booleanValue();
    }

    @KeepForSdk
    @TargetApi(20)
    public static boolean e(Context context) {
        if (f6105c == null) {
            f6105c = Boolean.valueOf(v.i() && context.getPackageManager().hasSystemFeature("android.hardware.type.watch"));
        }
        return f6105c.booleanValue();
    }

    @KeepForSdk
    @TargetApi(26)
    public static boolean f(Context context) {
        if (!e(context)) {
            return false;
        }
        if (v.m()) {
            return c(context) && !v.n();
        }
        return true;
    }

    public static boolean g(Context context) {
        if (f == null) {
            f = Boolean.valueOf(context.getPackageManager().hasSystemFeature("android.hardware.type.iot") || context.getPackageManager().hasSystemFeature("android.hardware.type.embedded"));
        }
        return f.booleanValue();
    }

    @KeepForSdk
    public static boolean a(Context context) {
        if (g == null) {
            g = Boolean.valueOf(v.n() && context.getPackageManager().hasSystemFeature("android.hardware.type.automotive"));
        }
        return g.booleanValue();
    }

    @KeepForSdk
    public static boolean a() {
        return "user".equals(Build.TYPE);
    }
}
