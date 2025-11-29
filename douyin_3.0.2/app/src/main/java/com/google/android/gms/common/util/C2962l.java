package com.google.android.gms.common.util;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import com.google.android.gms.common.annotation.KeepForSdk;

@KeepForSdk
/* renamed from: com.google.android.gms.common.util.l */
/* loaded from: classes.dex */
public final class C2962l {

    /* renamed from: a */
    private static Boolean f19774a;

    /* renamed from: b */
    private static Boolean f19775b;

    /* renamed from: c */
    private static Boolean f19776c;

    /* renamed from: d */
    private static Boolean f19777d;

    /* renamed from: e */
    private static Boolean f19778e;

    /* renamed from: f */
    private static Boolean f19779f;

    /* renamed from: g */
    private static Boolean f19780g;

    /* renamed from: h */
    private static Boolean f19781h;

    private C2962l() {
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x003c, code lost:
        if (com.google.android.gms.common.util.C2962l.f19775b.booleanValue() != false) goto L_0x003e;
     */
    @com.google.android.gms.common.annotation.KeepForSdk
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean m18439a(android.content.res.Resources r4) {
        /*
            r0 = 0
            if (r4 != 0) goto L_0x0004
            return r0
        L_0x0004:
            java.lang.Boolean r1 = com.google.android.gms.common.util.C2962l.f19774a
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
            java.lang.Boolean r1 = com.google.android.gms.common.util.C2962l.f19775b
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
            com.google.android.gms.common.util.C2962l.f19775b = r4
        L_0x0036:
            java.lang.Boolean r4 = com.google.android.gms.common.util.C2962l.f19775b
            boolean r4 = r4.booleanValue()
            if (r4 == 0) goto L_0x003f
        L_0x003e:
            r0 = 1
        L_0x003f:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r0)
            com.google.android.gms.common.util.C2962l.f19774a = r4
        L_0x0045:
            java.lang.Boolean r4 = com.google.android.gms.common.util.C2962l.f19774a
            boolean r4 = r4.booleanValue()
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.util.C2962l.m18439a(android.content.res.Resources):boolean");
    }

    @KeepForSdk
    @TargetApi(20)
    /* renamed from: a */
    public static boolean m18440a(Context context) {
        if (f19776c == null) {
            f19776c = Boolean.valueOf(C2972v.m18401i() && context.getPackageManager().hasSystemFeature("android.hardware.type.watch"));
        }
        return f19776c.booleanValue();
    }

    @KeepForSdk
    @TargetApi(26)
    /* renamed from: b */
    public static boolean m18438b(Context context) {
        if (!m18440a(context)) {
            return false;
        }
        if (C2972v.m18397m()) {
            return m18437c(context) && !C2972v.m18396n();
        }
        return true;
    }

    @KeepForSdk
    @TargetApi(21)
    /* renamed from: c */
    public static boolean m18437c(Context context) {
        if (f19777d == null) {
            f19777d = Boolean.valueOf(C2972v.m18400j() && context.getPackageManager().hasSystemFeature("cn.google"));
        }
        return f19777d.booleanValue();
    }

    @KeepForSdk
    /* renamed from: d */
    public static boolean m18436d(Context context) {
        if (f19778e == null) {
            PackageManager packageManager = context.getPackageManager();
            f19778e = Boolean.valueOf(packageManager.hasSystemFeature("com.google.android.feature.services_updater") && packageManager.hasSystemFeature("cn.google.services"));
        }
        return f19778e.booleanValue();
    }

    /* renamed from: e */
    public static boolean m18435e(Context context) {
        if (f19779f == null) {
            f19779f = Boolean.valueOf(context.getPackageManager().hasSystemFeature("android.hardware.type.iot") || context.getPackageManager().hasSystemFeature("android.hardware.type.embedded"));
        }
        return f19779f.booleanValue();
    }

    @KeepForSdk
    /* renamed from: f */
    public static boolean m18434f(Context context) {
        if (f19780g == null) {
            f19780g = Boolean.valueOf(C2972v.m18396n() && context.getPackageManager().hasSystemFeature("android.hardware.type.automotive"));
        }
        return f19780g.booleanValue();
    }

    @KeepForSdk
    /* renamed from: g */
    public static boolean m18433g(Context context) {
        if (f19781h == null) {
            PackageManager packageManager = context.getPackageManager();
            f19781h = Boolean.valueOf(packageManager.hasSystemFeature("com.google.android.tv") || packageManager.hasSystemFeature("android.hardware.type.television") || packageManager.hasSystemFeature("android.software.leanback"));
        }
        return f19781h.booleanValue();
    }

    @KeepForSdk
    /* renamed from: a */
    public static boolean m18441a() {
        return "user".equals(Build.TYPE);
    }
}
