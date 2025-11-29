package com.gyf.immersionbar;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.view.DisplayCutout;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;

/* renamed from: com.gyf.immersionbar.l */
/* loaded from: classes4.dex */
public class C7540l {

    /* renamed from: a */
    private static final String f25239a = "android.os.SystemProperties";

    /* renamed from: b */
    private static final String f25240b = "ro.miui.notch";

    /* renamed from: c */
    private static final String f25241c = "com.huawei.android.util.HwNotchSizeUtil";

    /* renamed from: d */
    private static final String f25242d = "android.util.FtFeature";

    /* renamed from: e */
    private static final String f25243e = "com.oppo.feature.screen.heteromorphism";

    /* renamed from: a */
    public static boolean m44643a(Activity activity) {
        return activity != null && (m44642a((Context) activity) || m44639b((Context) activity) || m44634d(activity) || m44636c((Context) activity) || m44640b(activity));
    }

    /* renamed from: a */
    public static boolean m44641a(View view) {
        return view != null && (m44642a(view.getContext()) || m44639b(view.getContext()) || m44634d(view.getContext()) || m44636c(view.getContext()) || m44638b(view));
    }

    /* renamed from: b */
    private static boolean m44638b(View view) {
        return m44635c(view) != null;
    }

    /* renamed from: b */
    private static boolean m44640b(Activity activity) {
        return m44637c(activity) != null;
    }

    /* renamed from: c */
    private static DisplayCutout m44637c(Activity activity) {
        Window window;
        WindowInsets rootWindowInsets;
        if (Build.VERSION.SDK_INT < 28 || activity == null || (window = activity.getWindow()) == null || (rootWindowInsets = window.getDecorView().getRootWindowInsets()) == null) {
            return null;
        }
        return rootWindowInsets.getDisplayCutout();
    }

    /* renamed from: c */
    private static DisplayCutout m44635c(View view) {
        WindowInsets rootWindowInsets;
        if (Build.VERSION.SDK_INT < 28 || view == null || (rootWindowInsets = view.getRootWindowInsets()) == null) {
            return null;
        }
        return rootWindowInsets.getDisplayCutout();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0042 A[ORIG_RETURN, RETURN] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static boolean m44642a(android.content.Context r6) {
        /*
            java.lang.String r0 = android.os.Build.MANUFACTURER
            java.lang.String r1 = "Xiaomi"
            boolean r0 = r1.equals(r0)
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L3e
            java.lang.ClassLoader r6 = r6.getClassLoader()     // Catch: java.lang.Throwable -> L3e
            java.lang.String r0 = "android.os.SystemProperties"
            java.lang.Class r6 = r6.loadClass(r0)     // Catch: java.lang.Throwable -> L3e
            java.lang.String r0 = "getInt"
            r3 = 2
            java.lang.Class[] r4 = new java.lang.Class[r3]     // Catch: java.lang.Throwable -> L3e
            java.lang.Class<java.lang.String> r5 = java.lang.String.class
            r4[r2] = r5     // Catch: java.lang.Throwable -> L3e
            java.lang.Class r5 = java.lang.Integer.TYPE     // Catch: java.lang.Throwable -> L3e
            r4[r1] = r5     // Catch: java.lang.Throwable -> L3e
            java.lang.reflect.Method r0 = r6.getMethod(r0, r4)     // Catch: java.lang.Throwable -> L3e
            java.lang.Object[] r3 = new java.lang.Object[r3]     // Catch: java.lang.Throwable -> L3e
            java.lang.String r4 = "ro.miui.notch"
            r3[r2] = r4     // Catch: java.lang.Throwable -> L3e
            java.lang.Integer r4 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Throwable -> L3e
            r3[r1] = r4     // Catch: java.lang.Throwable -> L3e
            java.lang.Object r6 = r0.invoke(r6, r3)     // Catch: java.lang.Throwable -> L3e
            java.lang.Integer r6 = (java.lang.Integer) r6     // Catch: java.lang.Throwable -> L3e
            int r6 = r6.intValue()     // Catch: java.lang.Throwable -> L3e
            goto L3f
        L3e:
            r6 = 0
        L3f:
            if (r6 != r1) goto L42
            goto L43
        L42:
            r1 = 0
        L43:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.gyf.immersionbar.C7540l.m44642a(android.content.Context):boolean");
    }

    /* renamed from: b */
    private static boolean m44639b(Context context) {
        try {
            Class<?> loadClass = context.getClassLoader().loadClass(f25241c);
            return ((Boolean) loadClass.getMethod("hasNotchInScreen", new Class[0]).invoke(loadClass, new Object[0])).booleanValue();
        } catch (ClassNotFoundException | NoSuchMethodException | Exception unused) {
            return false;
        }
    }

    /* renamed from: c */
    private static boolean m44636c(Context context) {
        try {
            Class<?> loadClass = context.getClassLoader().loadClass(f25242d);
            return ((Boolean) loadClass.getMethod("isFeatureSupport", Integer.TYPE).invoke(loadClass, 32)).booleanValue();
        } catch (ClassNotFoundException | NoSuchMethodException | Exception unused) {
            return false;
        }
    }

    /* renamed from: d */
    private static boolean m44634d(Context context) {
        try {
            return context.getPackageManager().hasSystemFeature(f25243e);
        } catch (Exception unused) {
            return false;
        }
    }
}
