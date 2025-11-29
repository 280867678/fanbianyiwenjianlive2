package p067e.slzhibo.library.utils.immersionbar;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.util.TypedValue;
import android.view.DisplayCutout;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import com.bumptech.glide.load.resource.drawable.ResourceDrawableDecoder;
import com.slzhibo.library.utils.immersionbar.ImmersionBar;
import java.lang.reflect.InvocationTargetException;

/* compiled from: NotchUtils.java */
/* renamed from: e.t.a.i.j0.j */
/* loaded from: classes2.dex */
public class C6005j {
    /* renamed from: a */
    public static DisplayCutout m1429a(Activity activity) {
        Window window;
        WindowInsets rootWindowInsets;
        if (Build.VERSION.SDK_INT < 28 || activity == null || (window = activity.getWindow()) == null || (rootWindowInsets = window.getDecorView().getRootWindowInsets()) == null) {
            return null;
        }
        return rootWindowInsets.getDisplayCutout();
    }

    /* renamed from: b */
    public static boolean m1423b(View view) {
        return m1426a(view) != null;
    }

    /* renamed from: c */
    public static boolean m1420c(View view) {
        return view != null && (m1416f(view.getContext()) || m1421c(view.getContext()) || m1418d(view.getContext()) || m1417e(view.getContext()) || m1423b(view));
    }

    /* renamed from: d */
    public static boolean m1419d(Activity activity) {
        return activity != null && (m1416f(activity) || m1421c((Context) activity) || m1418d((Context) activity) || m1417e(activity) || m1422c(activity));
    }

    /* renamed from: e */
    public static boolean m1417e(Context context) {
        try {
            Class<?> loadClass = context.getClassLoader().loadClass("android.util.FtFeature");
            return ((Boolean) loadClass.getMethod("isFeatureSupport", Integer.TYPE).invoke(loadClass, 32)).booleanValue();
        } catch (ClassNotFoundException | NoSuchMethodException | Exception unused) {
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0042 A[ORIG_RETURN, RETURN] */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m1416f(Context context) {
        int intValue;
        if ("Xiaomi".equals(Build.MANUFACTURER)) {
            try {
                Class<?> loadClass = context.getClassLoader().loadClass("android.os.SystemProperties");
                intValue = ((Integer) loadClass.getMethod("getInt", String.class, Integer.TYPE).invoke(loadClass, "ro.miui.notch", 0)).intValue();
            } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            }
            return intValue != 1;
        }
        intValue = 0;
        if (intValue != 1) {
        }
    }

    /* renamed from: b */
    public static int m1425b(Activity activity) {
        int statusBarHeight = ImmersionBar.getStatusBarHeight(activity);
        DisplayCutout a = m1429a(activity);
        if (Build.VERSION.SDK_INT < 28 || a == null) {
            int b = m1416f(activity) ? m1424b((Context) activity) : 0;
            if (m1421c((Context) activity)) {
                b = m1428a((Context) activity)[1];
            }
            if (m1417e(activity) && (b = m1427a(activity, 32)) < statusBarHeight) {
                b = statusBarHeight;
            }
            if (!m1418d((Context) activity)) {
                return b;
            }
            if (80 < statusBarHeight) {
                return statusBarHeight;
            }
            return 80;
        } else if (activity.getResources().getConfiguration().orientation == 1) {
            return a.getSafeInsetTop();
        } else {
            if (a.getSafeInsetLeft() == 0) {
                return a.getSafeInsetRight();
            }
            return a.getSafeInsetLeft();
        }
    }

    /* renamed from: a */
    public static DisplayCutout m1426a(View view) {
        WindowInsets rootWindowInsets;
        if (Build.VERSION.SDK_INT < 28 || view == null || (rootWindowInsets = view.getRootWindowInsets()) == null) {
            return null;
        }
        return rootWindowInsets.getDisplayCutout();
    }

    /* renamed from: c */
    public static boolean m1422c(Activity activity) {
        return m1429a(activity) != null;
    }

    /* renamed from: d */
    public static boolean m1418d(Context context) {
        try {
            return context.getPackageManager().hasSystemFeature("com.oppo.feature.screen.heteromorphism");
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: c */
    public static boolean m1421c(Context context) {
        try {
            Class<?> loadClass = context.getClassLoader().loadClass("com.huawei.android.util.HwNotchSizeUtil");
            return ((Boolean) loadClass.getMethod("hasNotchInScreen", new Class[0]).invoke(loadClass, new Object[0])).booleanValue();
        } catch (ClassNotFoundException | NoSuchMethodException | Exception unused) {
            return false;
        }
    }

    /* renamed from: a */
    public static int[] m1428a(Context context) {
        int[] iArr = {0, 0};
        try {
            Class<?> loadClass = context.getClassLoader().loadClass("com.huawei.android.util.HwNotchSizeUtil");
            return (int[]) loadClass.getMethod("getNotchSize", new Class[0]).invoke(loadClass, new Object[0]);
        } catch (ClassNotFoundException | NoSuchMethodException | Exception unused) {
            return iArr;
        }
    }

    /* renamed from: a */
    public static int m1427a(Context context, int i) {
        return (int) TypedValue.applyDimension(1, i, context.getResources().getDisplayMetrics());
    }

    /* renamed from: b */
    public static int m1424b(Context context) {
        int identifier = context.getResources().getIdentifier("notch_height", "dimen", ResourceDrawableDecoder.ANDROID_PACKAGE_NAME);
        if (identifier > 0) {
            return context.getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }
}
