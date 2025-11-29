package androidx.core.widget;

import android.os.Build;
import android.util.Log;
import android.view.View;
import android.widget.PopupWindow;
import androidx.annotation.NonNull;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* renamed from: androidx.core.widget.j */
/* loaded from: classes.dex */
public final class PopupWindowCompat {

    /* renamed from: a */
    private static final String f4311a = "PopupWindowCompatApi21";

    /* renamed from: b */
    private static Method f4312b;

    /* renamed from: c */
    private static boolean f4313c;

    /* renamed from: d */
    private static Method f4314d;

    /* renamed from: e */
    private static boolean f4315e;

    /* renamed from: f */
    private static Field f4316f;

    /* renamed from: g */
    private static boolean f4317g;

    private PopupWindowCompat() {
    }

    /* renamed from: a */
    public static void m34461a(@NonNull PopupWindow popupWindow, @NonNull View view, int i, int i2, int i3) {
        if (Build.VERSION.SDK_INT >= 19) {
            popupWindow.showAsDropDown(view, i, i2, i3);
            return;
        }
        if ((GravityCompat.m34702a(i3, ViewCompat.m35191p(view)) & 7) == 5) {
            i -= popupWindow.getWidth() - view.getWidth();
        }
        popupWindow.showAsDropDown(view, i, i2);
    }

    /* renamed from: a */
    public static void m34460a(@NonNull PopupWindow popupWindow, boolean z) {
        if (Build.VERSION.SDK_INT >= 23) {
            popupWindow.setOverlapAnchor(z);
        } else if (Build.VERSION.SDK_INT >= 21) {
            if (!f4317g) {
                try {
                    f4316f = PopupWindow.class.getDeclaredField("mOverlapAnchor");
                    f4316f.setAccessible(true);
                } catch (NoSuchFieldException e) {
                    Log.i(f4311a, "Could not fetch mOverlapAnchor field from PopupWindow", e);
                }
                f4317g = true;
            }
            Field field = f4316f;
            if (field != null) {
                try {
                    field.set(popupWindow, Boolean.valueOf(z));
                } catch (IllegalAccessException e2) {
                    Log.i(f4311a, "Could not set overlap anchor field in PopupWindow", e2);
                }
            }
        }
    }

    /* renamed from: a */
    public static boolean m34463a(@NonNull PopupWindow popupWindow) {
        if (Build.VERSION.SDK_INT >= 23) {
            return popupWindow.getOverlapAnchor();
        }
        if (Build.VERSION.SDK_INT < 21) {
            return false;
        }
        if (!f4317g) {
            try {
                f4316f = PopupWindow.class.getDeclaredField("mOverlapAnchor");
                f4316f.setAccessible(true);
            } catch (NoSuchFieldException e) {
                Log.i(f4311a, "Could not fetch mOverlapAnchor field from PopupWindow", e);
            }
            f4317g = true;
        }
        Field field = f4316f;
        if (field == null) {
            return false;
        }
        try {
            return ((Boolean) field.get(popupWindow)).booleanValue();
        } catch (IllegalAccessException e2) {
            Log.i(f4311a, "Could not get overlap anchor field in PopupWindow", e2);
            return false;
        }
    }

    /* renamed from: a */
    public static void m34462a(@NonNull PopupWindow popupWindow, int i) {
        if (Build.VERSION.SDK_INT >= 23) {
            popupWindow.setWindowLayoutType(i);
            return;
        }
        if (!f4313c) {
            try {
                f4312b = PopupWindow.class.getDeclaredMethod("setWindowLayoutType", Integer.TYPE);
                f4312b.setAccessible(true);
            } catch (Exception unused) {
            }
            f4313c = true;
        }
        Method method = f4312b;
        if (method != null) {
            try {
                method.invoke(popupWindow, Integer.valueOf(i));
            } catch (Exception unused2) {
            }
        }
    }

    /* renamed from: b */
    public static int m34459b(@NonNull PopupWindow popupWindow) {
        if (Build.VERSION.SDK_INT >= 23) {
            return popupWindow.getWindowLayoutType();
        }
        if (!f4315e) {
            try {
                f4314d = PopupWindow.class.getDeclaredMethod("getWindowLayoutType", new Class[0]);
                f4314d.setAccessible(true);
            } catch (Exception unused) {
            }
            f4315e = true;
        }
        Method method = f4314d;
        if (method != null) {
            try {
                return ((Integer) method.invoke(popupWindow, new Object[0])).intValue();
            } catch (Exception unused2) {
            }
        }
        return 0;
    }
}
