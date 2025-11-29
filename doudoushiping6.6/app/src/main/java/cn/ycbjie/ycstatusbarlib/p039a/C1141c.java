package cn.ycbjie.ycstatusbarlib.p039a;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0237k;
import android.support.design.widget.AppBarLayout;
import android.support.design.widget.CollapsingToolbarLayout;
import android.support.p019v4.view.ViewCompat;
import android.support.p022v7.widget.Toolbar;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* renamed from: cn.ycbjie.ycstatusbarlib.a.c */
/* loaded from: classes2.dex */
public final class C1141c {
    /* renamed from: a */
    public static void m68628a(Activity activity, int i) {
        if (Build.VERSION.SDK_INT >= 21) {
            C1136b.m68633a(activity, i);
        } else if (Build.VERSION.SDK_INT >= 19) {
            C1133a.m68640a(activity, i);
        }
    }

    /* renamed from: a */
    public static void m68629a(Activity activity) {
        m68626a(activity, false);
    }

    /* renamed from: a */
    public static void m68626a(Activity activity, boolean z) {
        if (Build.VERSION.SDK_INT >= 21) {
            C1136b.m68631a(activity, z);
        } else if (Build.VERSION.SDK_INT >= 19) {
            C1133a.m68641a(activity);
        }
    }

    /* renamed from: a */
    public static void m68627a(@AbstractC0208af Activity activity, AppBarLayout appBarLayout, CollapsingToolbarLayout collapsingToolbarLayout, Toolbar toolbar, @AbstractC0237k int i) {
        if (Build.VERSION.SDK_INT >= 21) {
            C1136b.m68632a(activity, appBarLayout, collapsingToolbarLayout, toolbar, i);
        } else if (Build.VERSION.SDK_INT >= 19) {
            C1133a.m68638a(activity, appBarLayout, collapsingToolbarLayout, toolbar, i);
        }
    }

    @SuppressLint({"NewApi"})
    /* renamed from: b */
    public static void m68624b(Activity activity, int i) {
        if (Build.VERSION.SDK_INT < 19) {
            return;
        }
        if (m68622b(activity, true) || m68620c(activity, true)) {
            if (Build.VERSION.SDK_INT >= 21) {
                activity.getWindow().setStatusBarColor(i);
            } else if (Build.VERSION.SDK_INT >= 19) {
                m68628a(activity, i);
            }
        } else if (Build.VERSION.SDK_INT >= 23) {
            activity.getWindow().setBackgroundDrawableResource(17170445);
            activity.getWindow().getDecorView().setSystemUiVisibility(9216);
            activity.getWindow().setStatusBarColor(i);
            View childAt = ((ViewGroup) activity.getWindow().findViewById(16908290)).getChildAt(0);
            if (childAt != null) {
                childAt.setFitsSystemWindows(true);
                ViewCompat.requestApplyInsets(childAt);
            }
        }
    }

    /* renamed from: b */
    public static void m68623b(Activity activity, AppBarLayout appBarLayout, CollapsingToolbarLayout collapsingToolbarLayout, Toolbar toolbar, int i) {
        if (Build.VERSION.SDK_INT >= 21) {
            C1136b.m68630b(activity, appBarLayout, collapsingToolbarLayout, toolbar, i);
        } else if (Build.VERSION.SDK_INT >= 19) {
            C1133a.m68635b(activity, appBarLayout, collapsingToolbarLayout, toolbar, i);
        }
    }

    /* renamed from: b */
    public static boolean m68622b(Activity activity, boolean z) {
        try {
            Class<?> cls = Class.forName("android.view.MiuiWindowManager$LayoutParams");
            Window window = activity.getWindow();
            window.addFlags(Integer.MIN_VALUE);
            window.clearFlags(67108864);
            if (Build.VERSION.SDK_INT >= 23) {
                window.getDecorView().setSystemUiVisibility(8192);
            }
            Class<?> cls2 = activity.getWindow().getClass();
            int i = cls.getField("EXTRA_FLAG_STATUS_BAR_DARK_MODE").getInt(cls);
            Method method = cls2.getMethod("setExtraFlags", Integer.TYPE, Integer.TYPE);
            Window window2 = activity.getWindow();
            Object[] objArr = new Object[2];
            objArr[0] = Integer.valueOf(z ? i : 0);
            objArr[1] = Integer.valueOf(i);
            method.invoke(window2, objArr);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /* renamed from: c */
    public static boolean m68620c(Activity activity, boolean z) {
        try {
            WindowManager.LayoutParams attributes = activity.getWindow().getAttributes();
            Field declaredField = WindowManager.LayoutParams.class.getDeclaredField("MEIZU_FLAG_DARK_STATUS_BAR_ICON");
            Field declaredField2 = WindowManager.LayoutParams.class.getDeclaredField("meizuFlags");
            declaredField.setAccessible(true);
            declaredField2.setAccessible(true);
            int i = declaredField.getInt(null);
            int i2 = declaredField2.getInt(attributes);
            declaredField2.setInt(attributes, z ? i2 | i : (i ^ (-1)) & i2);
            activity.getWindow().setAttributes(attributes);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static void m68621c(Activity activity, int i) {
        ((ViewGroup) activity.getWindow().findViewById(16908290)).setPadding(0, i, 0, 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m68625a(Context context, float f) {
        return (int) TypedValue.applyDimension(1, f, context.getResources().getDisplayMetrics());
    }
}
