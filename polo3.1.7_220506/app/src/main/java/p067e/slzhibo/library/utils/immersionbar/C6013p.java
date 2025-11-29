package p067e.slzhibo.library.utils.immersionbar;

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

/* compiled from: SpecialBarFontUtils.java */
/* renamed from: e.t.a.i.j0.p */
/* loaded from: classes2.dex */
public class C6013p {

    /* renamed from: a */
    public static Method f20177a;

    /* renamed from: b */
    public static Method f20178b;

    /* renamed from: c */
    public static Field f20179c;

    /* renamed from: d */
    public static int f20180d;

    static {
        try {
            f20177a = Activity.class.getMethod("setStatusBarDarkIcon", Integer.TYPE);
        } catch (NoSuchMethodException unused) {
        }
        try {
            f20178b = Activity.class.getMethod("setStatusBarDarkIcon", Boolean.TYPE);
        } catch (NoSuchMethodException unused2) {
        }
        try {
            f20179c = WindowManager.LayoutParams.class.getField("statusBarColor");
        } catch (NoSuchFieldException unused3) {
        }
        try {
            f20180d = View.class.getField("SYSTEM_UI_FLAG_LIGHT_STATUS_BAR").getInt(null);
        } catch (IllegalAccessException | NoSuchFieldException unused4) {
        }
    }

    /* renamed from: a */
    public static int m1387a(int i) {
        return (((((i & ItemTouchHelper.ACTION_MODE_DRAG_MASK) >> 16) * 38) + (((65280 & i) >> 8) * 75)) + ((i & 255) * 15)) >> 7;
    }

    /* renamed from: a */
    public static boolean m1386a(int i, int i2) {
        return m1387a(i) < i2;
    }

    /* renamed from: b */
    public static void m1377b(Window window, int i) {
        try {
            m1381a(window, i);
            if (Build.VERSION.SDK_INT > 22) {
                m1382a(window.getDecorView(), true);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    public static void m1385a(Activity activity, int i) {
        Method method = f20177a;
        if (method != null) {
            try {
                method.invoke(activity, Integer.valueOf(i));
            } catch (IllegalAccessException e) {
                e.printStackTrace();
            } catch (InvocationTargetException e2) {
                e2.printStackTrace();
            }
        } else {
            boolean a = m1386a(i, 50);
            if (f20179c != null) {
                m1383a(activity, a, a);
                m1377b(activity.getWindow(), i);
                return;
            }
            m1384a(activity, a);
        }
    }

    /* renamed from: a */
    public static void m1384a(Activity activity, boolean z) {
        m1383a(activity, z, true);
    }

    /* renamed from: a */
    public static boolean m1378a(WindowManager.LayoutParams layoutParams, String str, boolean z) {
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
    public static void m1382a(View view, boolean z) {
        int i;
        int systemUiVisibility = view.getSystemUiVisibility();
        if (z) {
            i = f20180d | systemUiVisibility;
        } else {
            i = (f20180d ^ (-1)) & systemUiVisibility;
        }
        if (i != systemUiVisibility) {
            view.setSystemUiVisibility(i);
        }
    }

    /* renamed from: a */
    public static void m1381a(Window window, int i) {
        WindowManager.LayoutParams attributes = window.getAttributes();
        Field field = f20179c;
        if (field != null) {
            try {
                if (field.getInt(attributes) != i) {
                    f20179c.set(attributes, Integer.valueOf(i));
                    window.setAttributes(attributes);
                }
            } catch (IllegalAccessException e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    public static void m1379a(Window window, boolean z) {
        if (Build.VERSION.SDK_INT < 23) {
            m1378a(window.getAttributes(), "MEIZU_FLAG_DARK_STATUS_BAR_ICON", z);
            return;
        }
        m1382a(window.getDecorView(), z);
        m1381a(window, 0);
    }

    /* renamed from: a */
    public static void m1383a(Activity activity, boolean z, boolean z2) {
        Method method = f20178b;
        if (method != null) {
            try {
                method.invoke(activity, Boolean.valueOf(z));
            } catch (IllegalAccessException e) {
                e.printStackTrace();
            } catch (InvocationTargetException e2) {
                e2.printStackTrace();
            }
        } else if (z2) {
            m1379a(activity.getWindow(), z);
        }
    }

    @SuppressLint({"PrivateApi"})
    /* renamed from: a */
    public static void m1380a(Window window, String str, boolean z) {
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
