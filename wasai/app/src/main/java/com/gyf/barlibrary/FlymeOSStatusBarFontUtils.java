package com.gyf.barlibrary;

import android.app.Activity;
import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.tencent.imsdk.TIMImageElem;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: com.gyf.barlibrary.d */
/* loaded from: classes.dex */
public class FlymeOSStatusBarFontUtils {

    /* renamed from: a */
    private static Method f15116a;

    /* renamed from: b */
    private static Method f15117b;

    /* renamed from: c */
    private static Field f15118c;

    /* renamed from: d */
    private static int f15119d;

    /* renamed from: a */
    public static int m9697a(int i) {
        return (((((i & 16711680) >> 16) * 38) + (((65280 & i) >> 8) * 75)) + ((i & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN) * 15)) >> 7;
    }

    static {
        try {
            f15116a = Activity.class.getMethod("setStatusBarDarkIcon", Integer.TYPE);
        } catch (NoSuchMethodException unused) {
        }
        try {
            f15117b = Activity.class.getMethod("setStatusBarDarkIcon", Boolean.TYPE);
        } catch (NoSuchMethodException unused2) {
        }
        try {
            f15118c = WindowManager.LayoutParams.class.getField("statusBarColor");
        } catch (NoSuchFieldException unused3) {
        }
        try {
            f15119d = View.class.getField("SYSTEM_UI_FLAG_LIGHT_STATUS_BAR").getInt(null);
        } catch (IllegalAccessException | NoSuchFieldException unused4) {
        }
    }

    /* renamed from: a */
    public static boolean m9696a(int i, int i2) {
        return m9697a(i) < i2;
    }

    /* renamed from: a */
    public static void m9695a(Activity activity, int i) {
        Method method = f15116a;
        if (method != null) {
            try {
                method.invoke(activity, Integer.valueOf(i));
            } catch (IllegalAccessException e) {
                e.printStackTrace();
            } catch (InvocationTargetException e2) {
                e2.printStackTrace();
            }
        } else {
            boolean a = m9696a(i, 50);
            if (f15118c != null) {
                m9693a(activity, a, a);
                m9691a(activity.getWindow(), i);
                return;
            }
            m9694a(activity, a);
        }
    }

    /* renamed from: a */
    public static void m9691a(Window window, int i) {
        try {
            m9688b(window, i);
            if (Build.VERSION.SDK_INT > 22) {
                m9692a(window.getDecorView(), true);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    public static void m9694a(Activity activity, boolean z) {
        m9693a(activity, z, true);
    }

    /* renamed from: a */
    private static boolean m9689a(WindowManager.LayoutParams layoutParams, String str, boolean z) {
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

    /* renamed from: a */
    private static void m9692a(View view, boolean z) {
        int i;
        int systemUiVisibility = view.getSystemUiVisibility();
        if (z) {
            i = f15119d | systemUiVisibility;
        } else {
            i = (~f15119d) & systemUiVisibility;
        }
        if (i != systemUiVisibility) {
            view.setSystemUiVisibility(i);
        }
    }

    /* renamed from: b */
    private static void m9688b(Window window, int i) {
        WindowManager.LayoutParams attributes = window.getAttributes();
        Field field = f15118c;
        if (field != null) {
            try {
                if (field.getInt(attributes) != i) {
                    f15118c.set(attributes, Integer.valueOf(i));
                    window.setAttributes(attributes);
                }
            } catch (IllegalAccessException e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    public static void m9690a(Window window, boolean z) {
        if (Build.VERSION.SDK_INT < 23) {
            m9689a(window.getAttributes(), "MEIZU_FLAG_DARK_STATUS_BAR_ICON", z);
            return;
        }
        View decorView = window.getDecorView();
        if (decorView != null) {
            m9692a(decorView, z);
            m9688b(window, 0);
        }
    }

    /* renamed from: a */
    private static void m9693a(Activity activity, boolean z, boolean z2) {
        Method method = f15117b;
        if (method != null) {
            try {
                method.invoke(activity, Boolean.valueOf(z));
            } catch (IllegalAccessException e) {
                e.printStackTrace();
            } catch (InvocationTargetException e2) {
                e2.printStackTrace();
            }
        } else if (z2) {
            m9690a(activity.getWindow(), z);
        }
    }
}
