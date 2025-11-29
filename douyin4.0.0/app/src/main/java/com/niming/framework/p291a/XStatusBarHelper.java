package com.niming.framework.p291a;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.annotation.ColorInt;
import androidx.annotation.FloatRange;
import androidx.core.view.ViewCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import com.niming.framework.C5124R;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.regex.Pattern;

/* renamed from: com.niming.framework.a.i */
/* loaded from: classes2.dex */
public class XStatusBarHelper {

    /* renamed from: a */
    private static float f28713a;

    /* renamed from: a */
    public static void m12161a(@FloatRange(from = 0.0d, m43839to = 1.0d) float f) {
        f28713a = f;
    }

    /* renamed from: a */
    public static void m12160a(Activity activity) {
        m12159a(activity, f28713a);
    }

    /* renamed from: a */
    public static void m12159a(Activity activity, @FloatRange(from = 0.0d, m43839to = 1.0d) float f) {
        m12146a(activity.getWindow(), f);
    }

    /* renamed from: a */
    public static void m12147a(Window window) {
        m12146a(window, f28713a);
    }

    /* renamed from: a */
    public static void m12146a(Window window, @FloatRange(from = 0.0d, m43839to = 1.0d) float f) {
        if (Build.VERSION.SDK_INT >= 19) {
            if (Build.VERSION.SDK_INT >= 21) {
                window.clearFlags(67108864);
                window.addFlags(Integer.MIN_VALUE);
                window.setStatusBarColor(0);
                window.getDecorView().setSystemUiVisibility(window.getDecorView().getSystemUiVisibility() | 1024 | 256);
            } else {
                window.addFlags(67108864);
            }
            ViewGroup viewGroup = (ViewGroup) window.getDecorView();
            View childAt = ((ViewGroup) window.getDecorView().findViewById(16908290)).getChildAt(0);
            int a = m12153a(window.getContext());
            if (childAt != null) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                ViewCompat.m39004b(childAt, true);
                layoutParams.topMargin = -a;
                childAt.setLayoutParams(layoutParams);
            }
            m12150a(viewGroup, f);
        }
    }

    /* renamed from: a */
    public static int m12153a(Context context) {
        int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            return context.getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    /* renamed from: a */
    public static void m12158a(Activity activity, @ColorInt int i) {
        m12157a(activity, i, f28713a);
    }

    /* renamed from: a */
    public static void m12157a(Activity activity, @ColorInt int i, @FloatRange(from = 0.0d, m43839to = 1.0d) float f) {
        m12144a(activity.getWindow(), i, f);
    }

    /* renamed from: a */
    public static void m12145a(Window window, @ColorInt int i) {
        m12144a(window, i, f28713a);
    }

    /* renamed from: a */
    public static void m12144a(Window window, @ColorInt int i, @FloatRange(from = 0.0d, m43839to = 1.0d) float f) {
        if (Build.VERSION.SDK_INT >= 19) {
            if (Build.VERSION.SDK_INT >= 21) {
                window.clearFlags(67108864);
                window.addFlags(Integer.MIN_VALUE);
                window.setStatusBarColor(0);
            } else {
                window.addFlags(67108864);
            }
            ViewGroup viewGroup = (ViewGroup) window.getDecorView();
            View childAt = ((ViewGroup) window.getDecorView().findViewById(16908290)).getChildAt(0);
            if (childAt != null) {
                ViewCompat.m39004b(childAt, true);
            }
            m12149a(viewGroup, i, true);
            m12150a(viewGroup, f);
        }
    }

    /* renamed from: a */
    public static void m12156a(Activity activity, DrawerLayout drawerLayout, @ColorInt int i) {
        m12155a(activity, drawerLayout, i, f28713a);
    }

    /* renamed from: a */
    public static void m12155a(Activity activity, DrawerLayout drawerLayout, @ColorInt int i, @FloatRange(from = 0.0d, m43839to = 1.0d) float f) {
        if (Build.VERSION.SDK_INT >= 19) {
            Window window = activity.getWindow();
            ViewGroup viewGroup = (ViewGroup) window.getDecorView();
            ViewGroup viewGroup2 = (ViewGroup) drawerLayout.getChildAt(0);
            if (Build.VERSION.SDK_INT >= 21) {
                window.clearFlags(67108864);
                window.addFlags(Integer.MIN_VALUE);
                window.setStatusBarColor(0);
                drawerLayout.setStatusBarBackgroundColor(i);
                window.getDecorView().setSystemUiVisibility(window.getDecorView().getSystemUiVisibility() | 1024 | 256);
            } else {
                window.addFlags(67108864);
            }
            m12148a(viewGroup, i, true, true);
            m12150a(viewGroup, f);
            drawerLayout.setFitsSystemWindows(false);
            viewGroup2.setFitsSystemWindows(true);
            ((ViewGroup) drawerLayout.getChildAt(1)).setFitsSystemWindows(false);
        }
    }

    /* renamed from: a */
    private static void m12148a(ViewGroup viewGroup, @ColorInt int i, boolean z, boolean z2) {
        if (Build.VERSION.SDK_INT >= 19) {
            View findViewById = viewGroup.findViewById(C5124R.C5126id.statusbar_view);
            int i2 = 0;
            if (findViewById == null) {
                findViewById = new View(viewGroup.getContext());
                findViewById.setId(C5124R.C5126id.statusbar_view);
                ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, m12153a(viewGroup.getContext()));
                if (z2) {
                    viewGroup.addView(findViewById, 0, layoutParams);
                } else {
                    viewGroup.addView(findViewById, layoutParams);
                }
            }
            findViewById.setBackgroundColor(i);
            if (!z) {
                i2 = 8;
            }
            findViewById.setVisibility(i2);
        }
    }

    /* renamed from: a */
    private static void m12149a(ViewGroup viewGroup, @ColorInt int i, boolean z) {
        m12148a(viewGroup, i, z, false);
    }

    /* renamed from: a */
    private static void m12150a(ViewGroup viewGroup, @FloatRange(from = 0.0d, m43839to = 1.0d) float f) {
        if (Build.VERSION.SDK_INT >= 19) {
            View findViewById = viewGroup.findViewById(C5124R.C5126id.translucent_view);
            if (findViewById == null) {
                findViewById = new View(viewGroup.getContext());
                findViewById.setId(C5124R.C5126id.translucent_view);
                viewGroup.addView(findViewById, new ViewGroup.LayoutParams(-1, m12153a(viewGroup.getContext())));
            }
            findViewById.setBackgroundColor(Color.argb((int) (f * 255.0f), 0, 0, 0));
        }
    }

    /* renamed from: a */
    public static void m12152a(Context context, View view) {
        if (Build.VERSION.SDK_INT >= 19) {
            view.getLayoutParams().height += m12153a(context);
            view.setPadding(view.getPaddingLeft(), view.getPaddingTop() + m12153a(context), view.getPaddingRight(), view.getPaddingBottom());
        }
    }

    /* renamed from: b */
    public static void m12140b(Context context, View view) {
        if (Build.VERSION.SDK_INT >= 19) {
            view.setPadding(view.getPaddingLeft(), view.getPaddingTop() + m12153a(context), view.getPaddingRight(), view.getPaddingBottom());
        }
    }

    /* renamed from: c */
    public static void m12136c(Context context, View view) {
        if (Build.VERSION.SDK_INT >= 19) {
            view.getLayoutParams().height += m12153a(context);
        }
    }

    /* renamed from: b */
    public static void m12141b(Activity activity) {
        m12139b(activity.getWindow());
    }

    /* renamed from: a */
    public static void m12154a(Activity activity, boolean z) {
        m12143a(activity.getWindow(), z);
    }

    /* renamed from: b */
    public static void m12139b(Window window) {
        if (Build.VERSION.SDK_INT >= 23) {
            m12135c(window);
        } else if (m12142b()) {
            m12134c(window, true);
        } else if (m12162a()) {
            m12138b(window, true);
        }
    }

    /* renamed from: a */
    public static void m12143a(Window window, boolean z) {
        if (Build.VERSION.SDK_INT >= 23) {
            m12135c(window);
        } else if (m12142b()) {
            m12134c(window, z);
        } else if (m12162a()) {
            m12138b(window, z);
        }
    }

    @TargetApi(23)
    /* renamed from: c */
    public static void m12135c(Window window) {
        window.clearFlags(67108864);
        window.addFlags(Integer.MIN_VALUE);
        window.setStatusBarColor(0);
        window.getDecorView().setSystemUiVisibility(window.getDecorView().getSystemUiVisibility() | 8192);
    }

    /* renamed from: b */
    public static boolean m12138b(Window window, boolean z) {
        if (window != null) {
            try {
                WindowManager.LayoutParams attributes = window.getAttributes();
                Field declaredField = WindowManager.LayoutParams.class.getDeclaredField("MEIZU_FLAG_DARK_STATUS_BAR_ICON");
                Field declaredField2 = WindowManager.LayoutParams.class.getDeclaredField("meizuFlags");
                declaredField.setAccessible(true);
                declaredField2.setAccessible(true);
                int i = declaredField.getInt(null);
                int i2 = declaredField2.getInt(attributes);
                declaredField2.setInt(attributes, z ? i2 | i : (~i) & i2);
                window.setAttributes(attributes);
                return true;
            } catch (Exception unused) {
                Log.e("StatusBar", "setStatusBarDarkIcon: failed");
            }
        }
        return false;
    }

    /* renamed from: c */
    public static void m12134c(Window window, boolean z) {
        Class<?> cls = window.getClass();
        try {
            Class<?> cls2 = Class.forName("android.view.MiuiWindowManager$LayoutParams");
            int i = cls2.getField("EXTRA_FLAG_STATUS_BAR_DARK_MODE").getInt(cls2);
            Method method = cls.getMethod("setExtraFlags", Integer.TYPE, Integer.TYPE);
            Object[] objArr = new Object[2];
            objArr[0] = Integer.valueOf(z ? i : 0);
            objArr[1] = Integer.valueOf(i);
            method.invoke(window, objArr);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    public static boolean m12162a() {
        return Build.FINGERPRINT.contains("Flyme_OS_4") || Build.VERSION.INCREMENTAL.contains("Flyme_OS_4") || Pattern.compile("Flyme OS [4|5]", 2).matcher(Build.DISPLAY).find();
    }

    /* renamed from: b */
    public static boolean m12142b() {
        try {
            return Integer.parseInt(((String) Class.forName("android.os.SystemProperties").getMethod("get", String.class).invoke(null, "ro.miui.ui.version.name")).replaceAll("[vV]", "")) >= 6;
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: c */
    public static void m12137c(Activity activity) {
        m12133d(activity.getWindow());
    }

    /* renamed from: d */
    public static void m12133d(Window window) {
        m12151a((ViewGroup) window.getDecorView().findViewById(16908290));
    }

    /* renamed from: a */
    public static void m12151a(ViewGroup viewGroup) {
        if (Build.VERSION.SDK_INT >= 19) {
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                if (childAt instanceof ViewGroup) {
                    m12151a((ViewGroup) childAt);
                } else if (ViewCompat.m39097U(childAt)) {
                    ViewCompat.m39004b(childAt, false);
                }
            }
        }
    }
}
