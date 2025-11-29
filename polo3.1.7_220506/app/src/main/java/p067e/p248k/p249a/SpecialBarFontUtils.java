package p067e.p248k.p249a;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.os.Build;
import android.support.p004v7.widget.helper.ItemTouchHelper;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: e.k.a.q */
/* loaded from: classes.dex */
public class SpecialBarFontUtils {

    /* renamed from: a */
    public static Method f17140a;

    /* renamed from: b */
    public static Method f17141b;

    /* renamed from: c */
    public static Field f17142c;

    /* renamed from: d */
    public static int f17143d;

    static {
        try {
            f17140a = Activity.class.getMethod("setStatusBarDarkIcon", Integer.TYPE);
        } catch (NoSuchMethodException unused) {
        }
        try {
            f17141b = Activity.class.getMethod("setStatusBarDarkIcon", Boolean.TYPE);
        } catch (NoSuchMethodException unused2) {
        }
        try {
            f17142c = WindowManager.LayoutParams.class.getField("statusBarColor");
        } catch (NoSuchFieldException unused3) {
        }
        try {
            f17143d = View.class.getField("SYSTEM_UI_FLAG_LIGHT_STATUS_BAR").getInt(null);
        } catch (IllegalAccessException | NoSuchFieldException unused4) {
        }
    }

    /* renamed from: a */
    public static int m4998a(int i) {
        return (((((i & ItemTouchHelper.ACTION_MODE_DRAG_MASK) >> 16) * 38) + (((65280 & i) >> 8) * 75)) + ((i & 255) * 15)) >> 7;
    }

    /* renamed from: a */
    public static boolean m4997a(int i, int i2) {
        return m4998a(i) < i2;
    }

    /* renamed from: b */
    public static void m4988b(Window window, int i) {
        try {
            m4992a(window, i);
            if (Build.VERSION.SDK_INT > 22) {
                m4993a(window.getDecorView(), true);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    public static void m4996a(Activity activity, int i) {
        Method method = f17140a;
        if (method != null) {
            try {
                method.invoke(activity, Integer.valueOf(i));
            } catch (IllegalAccessException e) {
                e.printStackTrace();
            } catch (InvocationTargetException e2) {
                e2.printStackTrace();
            }
        } else {
            boolean a = m4997a(i, 50);
            if (f17142c != null) {
                m4994a(activity, a, a);
                m4988b(activity.getWindow(), i);
                return;
            }
            m4995a(activity, a);
        }
    }

    /* renamed from: a */
    public static void m4995a(Activity activity, boolean z) {
        m4994a(activity, z, true);
    }

    /* renamed from: a */
    public static boolean m4989a(WindowManager.LayoutParams layoutParams, String str, boolean z) {
        try {
            Field declaredField = layoutParams.getClass().getDeclaredField(str);
            declaredField.setAccessible(true);
            int i = declaredField.getInt(layoutParams);
            Field declaredField2 = layoutParams.getClass().getDeclaredField("meizuFlags");
            declaredField2.setAccessible(true);
            int i2 = declaredField2.getInt(layoutParams);
            int i3 = z ? i | i2 : (i ^ (-1)) & i2;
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

    /* renamed from: a */
    public static void m4993a(View view, boolean z) {
        int i;
        int systemUiVisibility = view.getSystemUiVisibility();
        if (z) {
            i = f17143d | systemUiVisibility;
        } else {
            i = (f17143d ^ (-1)) & systemUiVisibility;
        }
        if (i != systemUiVisibility) {
            view.setSystemUiVisibility(i);
        }
    }

    /* renamed from: a */
    public static void m4992a(Window window, int i) {
        WindowManager.LayoutParams attributes = window.getAttributes();
        Field field = f17142c;
        if (field != null) {
            try {
                if (field.getInt(attributes) != i) {
                    f17142c.set(attributes, Integer.valueOf(i));
                    window.setAttributes(attributes);
                }
            } catch (IllegalAccessException e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    public static void m4990a(Window window, boolean z) {
        if (Build.VERSION.SDK_INT < 23) {
            m4989a(window.getAttributes(), "MEIZU_FLAG_DARK_STATUS_BAR_ICON", z);
            return;
        }
        m4993a(window.getDecorView(), z);
        m4992a(window, 0);
    }

    /* renamed from: a */
    public static void m4994a(Activity activity, boolean z, boolean z2) {
        Method method = f17141b;
        if (method != null) {
            try {
                method.invoke(activity, Boolean.valueOf(z));
            } catch (IllegalAccessException e) {
                e.printStackTrace();
            } catch (InvocationTargetException e2) {
                e2.printStackTrace();
            }
        } else if (z2) {
            m4990a(activity.getWindow(), z);
        }
    }

    @SuppressLint({"PrivateApi"})
    /* renamed from: a */
    public static void m4991a(Window window, String str, boolean z) {
        if (window != null) {
            Class<?> cls = window.getClass();
            try {
                Class<?> cls2 = Class.forName("android.view.MiuiWindowManager$LayoutParams");
                int i = cls2.getField(str).getInt(cls2);
                Method method = cls.getMethod("setExtraFlags", Integer.TYPE, Integer.TYPE);
                if (z) {
                    method.invoke(window, Integer.valueOf(i), Integer.valueOf(i));
                } else {
                    method.invoke(window, 0, Integer.valueOf(i));
                }
            } catch (Exception unused) {
            }
        }
    }
}
