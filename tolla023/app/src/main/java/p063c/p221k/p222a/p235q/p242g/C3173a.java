package p063c.p221k.p222a.p235q.p242g;

import android.app.Activity;
import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: c.k.a.q.g.a */
/* loaded from: classes.dex */
public class C3173a {

    /* renamed from: a */
    private static Method f13187a;

    /* renamed from: b */
    private static Method f13188b;

    /* renamed from: c */
    private static Field f13189c;

    /* renamed from: d */
    private static int f13190d;

    static {
        try {
            f13187a = Activity.class.getMethod("setStatusBarDarkIcon", Integer.TYPE);
        } catch (NoSuchMethodException e) {
            e.printStackTrace();
        }
        try {
            f13188b = Activity.class.getMethod("setStatusBarDarkIcon", Boolean.TYPE);
        } catch (NoSuchMethodException e2) {
            e2.printStackTrace();
        }
        try {
            f13189c = WindowManager.LayoutParams.class.getField("statusBarColor");
        } catch (NoSuchFieldException e3) {
            e3.printStackTrace();
        }
        try {
            f13190d = View.class.getField("SYSTEM_UI_FLAG_LIGHT_STATUS_BAR").getInt(null);
        } catch (IllegalAccessException e4) {
            e4.printStackTrace();
        } catch (NoSuchFieldException e5) {
            e5.printStackTrace();
        }
    }

    /* renamed from: a */
    private static boolean m15977a(WindowManager.LayoutParams layoutParams, String str, boolean z) {
        try {
            Field declaredField = layoutParams.getClass().getDeclaredField(str);
            declaredField.setAccessible(true);
            int i = declaredField.getInt(layoutParams);
            Field declaredField2 = layoutParams.getClass().getDeclaredField("meizuFlags");
            declaredField2.setAccessible(true);
            int i2 = declaredField2.getInt(layoutParams);
            int i3 = z ? i | i2 : (~i) & i2;
            if (i2 == i3) {
                return false;
            }
            declaredField2.setInt(layoutParams, i3);
            return true;
        } catch (IllegalAccessException e) {
            e.printStackTrace();
            return false;
        } catch (IllegalArgumentException e2) {
            e2.printStackTrace();
            return false;
        } catch (NoSuchFieldException e3) {
            e3.printStackTrace();
            return false;
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    /* renamed from: b */
    private static void m15976b(Window window, int i) {
        WindowManager.LayoutParams attributes = window.getAttributes();
        Field field = f13189c;
        if (field != null) {
            try {
                if (field.getInt(attributes) == i) {
                    return;
                }
                f13189c.set(attributes, Integer.valueOf(i));
                window.setAttributes(attributes);
            } catch (IllegalAccessException e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: c */
    public static void m15975c(Activity activity, boolean z) {
        m15974d(activity, z, true);
    }

    /* renamed from: d */
    private static void m15974d(Activity activity, boolean z, boolean z2) {
        Method method = f13188b;
        if (method == null) {
            if (!z2) {
                return;
            }
            m15972f(activity.getWindow(), z);
            return;
        }
        try {
            method.invoke(activity, Boolean.valueOf(z));
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        } catch (InvocationTargetException e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: e */
    private static void m15973e(View view, boolean z) {
        int systemUiVisibility = view.getSystemUiVisibility();
        int i = z ? f13190d | systemUiVisibility : (~f13190d) & systemUiVisibility;
        if (i != systemUiVisibility) {
            view.setSystemUiVisibility(i);
        }
    }

    /* renamed from: f */
    public static void m15972f(Window window, boolean z) {
        if (Build.VERSION.SDK_INT < 23) {
            m15977a(window.getAttributes(), "MEIZU_FLAG_DARK_STATUS_BAR_ICON", z);
            return;
        }
        View decorView = window.getDecorView();
        if (decorView == null) {
            return;
        }
        m15973e(decorView, z);
        m15976b(window, 0);
    }
}
