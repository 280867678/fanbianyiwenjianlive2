package e.k.a;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.util.TypedValue;
import android.view.DisplayCutout;
import android.view.Window;
import android.view.WindowInsets;
import com.bumptech.glide.load.resource.drawable.ResourceDrawableDecoder;

/* compiled from: NotchUtils.java */
/* loaded from: classes.dex */
public class k {
    public static DisplayCutout a(Activity activity) {
        Window window;
        WindowInsets rootWindowInsets;
        if (Build.VERSION.SDK_INT < 28 || activity == null || (window = activity.getWindow()) == null || (rootWindowInsets = window.getDecorView().getRootWindowInsets()) == null) {
            return null;
        }
        return rootWindowInsets.getDisplayCutout();
    }

    public static int b(Activity activity) {
        int a2 = g.a(activity);
        DisplayCutout a3 = a(activity);
        if (Build.VERSION.SDK_INT < 28 || a3 == null) {
            int b2 = f(activity) ? b((Context) activity) : 0;
            if (c((Context) activity)) {
                b2 = a((Context) activity)[1];
            }
            if (e(activity) && (b2 = a(activity, 32)) < a2) {
                b2 = a2;
            }
            if (!d((Context) activity)) {
                return b2;
            }
            if (80 < a2) {
                return a2;
            }
            return 80;
        } else if (activity.getResources().getConfiguration().orientation == 1) {
            return a3.getSafeInsetTop();
        } else {
            if (a3.getSafeInsetLeft() == 0) {
                return a3.getSafeInsetRight();
            }
            return a3.getSafeInsetLeft();
        }
    }

    public static boolean c(Activity activity) {
        return a(activity) != null;
    }

    public static boolean d(Activity activity) {
        return activity != null && (f(activity) || c((Context) activity) || d((Context) activity) || e(activity) || c(activity));
    }

    public static boolean e(Context context) {
        try {
            Class<?> loadClass = context.getClassLoader().loadClass("android.util.FtFeature");
            return ((Boolean) loadClass.getMethod("isFeatureSupport", Integer.TYPE).invoke(loadClass, 32)).booleanValue();
        } catch (ClassNotFoundException | NoSuchMethodException | Exception unused) {
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0042 A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean f(android.content.Context r6) {
        /*
            java.lang.String r0 = android.os.Build.MANUFACTURER
            java.lang.String r1 = "Xiaomi"
            boolean r0 = r1.equals(r0)
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L_0x003e
            java.lang.ClassLoader r6 = r6.getClassLoader()     // Catch: NoSuchMethodException | IllegalAccessException | InvocationTargetException | ClassNotFoundException -> 0x003e
            java.lang.String r0 = "android.os.SystemProperties"
            java.lang.Class r6 = r6.loadClass(r0)     // Catch: NoSuchMethodException | IllegalAccessException | InvocationTargetException | ClassNotFoundException -> 0x003e
            java.lang.String r0 = "getInt"
            r3 = 2
            java.lang.Class[] r4 = new java.lang.Class[r3]     // Catch: NoSuchMethodException | IllegalAccessException | InvocationTargetException | ClassNotFoundException -> 0x003e
            java.lang.Class<java.lang.String> r5 = java.lang.String.class
            r4[r2] = r5     // Catch: NoSuchMethodException | IllegalAccessException | InvocationTargetException | ClassNotFoundException -> 0x003e
            java.lang.Class r5 = java.lang.Integer.TYPE     // Catch: NoSuchMethodException | IllegalAccessException | InvocationTargetException | ClassNotFoundException -> 0x003e
            r4[r1] = r5     // Catch: NoSuchMethodException | IllegalAccessException | InvocationTargetException | ClassNotFoundException -> 0x003e
            java.lang.reflect.Method r0 = r6.getMethod(r0, r4)     // Catch: NoSuchMethodException | IllegalAccessException | InvocationTargetException | ClassNotFoundException -> 0x003e
            java.lang.Object[] r3 = new java.lang.Object[r3]     // Catch: NoSuchMethodException | IllegalAccessException | InvocationTargetException | ClassNotFoundException -> 0x003e
            java.lang.String r4 = "ro.miui.notch"
            r3[r2] = r4     // Catch: NoSuchMethodException | IllegalAccessException | InvocationTargetException | ClassNotFoundException -> 0x003e
            java.lang.Integer r4 = java.lang.Integer.valueOf(r2)     // Catch: NoSuchMethodException | IllegalAccessException | InvocationTargetException | ClassNotFoundException -> 0x003e
            r3[r1] = r4     // Catch: NoSuchMethodException | IllegalAccessException | InvocationTargetException | ClassNotFoundException -> 0x003e
            java.lang.Object r6 = r0.invoke(r6, r3)     // Catch: NoSuchMethodException | IllegalAccessException | InvocationTargetException | ClassNotFoundException -> 0x003e
            java.lang.Integer r6 = (java.lang.Integer) r6     // Catch: NoSuchMethodException | IllegalAccessException | InvocationTargetException | ClassNotFoundException -> 0x003e
            int r6 = r6.intValue()     // Catch: NoSuchMethodException | IllegalAccessException | InvocationTargetException | ClassNotFoundException -> 0x003e
            goto L_0x003f
        L_0x003e:
            r6 = 0
        L_0x003f:
            if (r6 != r1) goto L_0x0042
            goto L_0x0043
        L_0x0042:
            r1 = 0
        L_0x0043:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: e.k.a.k.f(android.content.Context):boolean");
    }

    public static boolean c(Context context) {
        try {
            Class<?> loadClass = context.getClassLoader().loadClass("com.huawei.android.util.HwNotchSizeUtil");
            return ((Boolean) loadClass.getMethod("hasNotchInScreen", new Class[0]).invoke(loadClass, new Object[0])).booleanValue();
        } catch (ClassNotFoundException | NoSuchMethodException | Exception unused) {
            return false;
        }
    }

    public static int[] a(Context context) {
        int[] iArr = {0, 0};
        try {
            Class<?> loadClass = context.getClassLoader().loadClass("com.huawei.android.util.HwNotchSizeUtil");
            return (int[]) loadClass.getMethod("getNotchSize", new Class[0]).invoke(loadClass, new Object[0]);
        } catch (ClassNotFoundException | NoSuchMethodException | Exception unused) {
            return iArr;
        }
    }

    public static boolean d(Context context) {
        try {
            return context.getPackageManager().hasSystemFeature("com.oppo.feature.screen.heteromorphism");
        } catch (Exception unused) {
            return false;
        }
    }

    public static int a(Context context, int i2) {
        return (int) TypedValue.applyDimension(1, i2, context.getResources().getDisplayMetrics());
    }

    public static int b(Context context) {
        int identifier = context.getResources().getIdentifier("notch_height", "dimen", ResourceDrawableDecoder.ANDROID_PACKAGE_NAME);
        if (identifier > 0) {
            return context.getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }
}
