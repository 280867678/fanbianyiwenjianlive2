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
    private static final String f5716a = "PopupWindowCompatApi21";

    /* renamed from: b */
    private static Method f5717b;

    /* renamed from: c */
    private static boolean f5718c;

    /* renamed from: d */
    private static Method f5719d;

    /* renamed from: e */
    private static boolean f5720e;

    /* renamed from: f */
    private static Field f5721f;

    /* renamed from: g */
    private static boolean f5722g;

    private PopupWindowCompat() {
    }

    /* renamed from: a */
    public static void m38165a(@NonNull PopupWindow popupWindow, @NonNull View view, int i, int i2, int i3) {
        if (Build.VERSION.SDK_INT >= 19) {
            popupWindow.showAsDropDown(view, i, i2, i3);
            return;
        }
        if ((GravityCompat.m38406a(i3, ViewCompat.m38953p(view)) & 7) == 5) {
            i -= popupWindow.getWidth() - view.getWidth();
        }
        popupWindow.showAsDropDown(view, i, i2);
    }

    /* renamed from: a */
    public static void m38164a(@NonNull PopupWindow popupWindow, boolean z) {
        if (Build.VERSION.SDK_INT >= 23) {
            popupWindow.setOverlapAnchor(z);
        } else if (Build.VERSION.SDK_INT >= 21) {
            if (!f5722g) {
                try {
                    f5721f = PopupWindow.class.getDeclaredField("mOverlapAnchor");
                    f5721f.setAccessible(true);
                } catch (NoSuchFieldException e) {
                    Log.i(f5716a, "Could not fetch mOverlapAnchor field from PopupWindow", e);
                }
                f5722g = true;
            }
            Field field = f5721f;
            if (field != null) {
                try {
                    field.set(popupWindow, Boolean.valueOf(z));
                } catch (IllegalAccessException e2) {
                    Log.i(f5716a, "Could not set overlap anchor field in PopupWindow", e2);
                }
            }
        }
    }

    /* renamed from: a */
    public static boolean m38167a(@NonNull PopupWindow popupWindow) {
        if (Build.VERSION.SDK_INT >= 23) {
            return popupWindow.getOverlapAnchor();
        }
        if (Build.VERSION.SDK_INT < 21) {
            return false;
        }
        if (!f5722g) {
            try {
                f5721f = PopupWindow.class.getDeclaredField("mOverlapAnchor");
                f5721f.setAccessible(true);
            } catch (NoSuchFieldException e) {
                Log.i(f5716a, "Could not fetch mOverlapAnchor field from PopupWindow", e);
            }
            f5722g = true;
        }
        Field field = f5721f;
        if (field == null) {
            return false;
        }
        try {
            return ((Boolean) field.get(popupWindow)).booleanValue();
        } catch (IllegalAccessException e2) {
            Log.i(f5716a, "Could not get overlap anchor field in PopupWindow", e2);
            return false;
        }
    }

    /* renamed from: a */
    public static void m38166a(@NonNull PopupWindow popupWindow, int i) {
        if (Build.VERSION.SDK_INT >= 23) {
            popupWindow.setWindowLayoutType(i);
            return;
        }
        if (!f5718c) {
            try {
                f5717b = PopupWindow.class.getDeclaredMethod("setWindowLayoutType", Integer.TYPE);
                f5717b.setAccessible(true);
            } catch (Exception unused) {
            }
            f5718c = true;
        }
        Method method = f5717b;
        if (method != null) {
            try {
                method.invoke(popupWindow, Integer.valueOf(i));
            } catch (Exception unused2) {
            }
        }
    }

    /* renamed from: b */
    public static int m38163b(@NonNull PopupWindow popupWindow) {
        if (Build.VERSION.SDK_INT >= 23) {
            return popupWindow.getWindowLayoutType();
        }
        if (!f5720e) {
            try {
                f5719d = PopupWindow.class.getDeclaredMethod("getWindowLayoutType", new Class[0]);
                f5719d.setAccessible(true);
            } catch (Exception unused) {
            }
            f5720e = true;
        }
        Method method = f5719d;
        if (method != null) {
            try {
                return ((Integer) method.invoke(popupWindow, new Object[0])).intValue();
            } catch (Exception unused2) {
            }
        }
        return 0;
    }
}
