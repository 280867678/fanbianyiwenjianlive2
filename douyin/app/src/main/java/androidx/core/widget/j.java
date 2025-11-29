package androidx.core.widget;

import android.os.Build;
import android.util.Log;
import android.view.View;
import android.widget.PopupWindow;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import androidx.core.view.h;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* compiled from: PopupWindowCompat.java */
/* loaded from: classes.dex */
public final class j {

    /* renamed from: a  reason: collision with root package name */
    private static final String f1226a = "PopupWindowCompatApi21";

    /* renamed from: b  reason: collision with root package name */
    private static Method f1227b;

    /* renamed from: c  reason: collision with root package name */
    private static boolean f1228c;

    /* renamed from: d  reason: collision with root package name */
    private static Method f1229d;
    private static boolean e;
    private static Field f;
    private static boolean g;

    private j() {
    }

    public static void a(@NonNull PopupWindow popupWindow, @NonNull View view, int i, int i2, int i3) {
        if (Build.VERSION.SDK_INT >= 19) {
            popupWindow.showAsDropDown(view, i, i2, i3);
            return;
        }
        if ((h.a(i3, ViewCompat.y(view)) & 7) == 5) {
            i -= popupWindow.getWidth() - view.getWidth();
        }
        popupWindow.showAsDropDown(view, i, i2);
    }

    public static int b(@NonNull PopupWindow popupWindow) {
        if (Build.VERSION.SDK_INT >= 23) {
            return popupWindow.getWindowLayoutType();
        }
        if (!e) {
            try {
                f1229d = PopupWindow.class.getDeclaredMethod("getWindowLayoutType", new Class[0]);
                f1229d.setAccessible(true);
            } catch (Exception unused) {
            }
            e = true;
        }
        Method method = f1229d;
        if (method != null) {
            try {
                return ((Integer) method.invoke(popupWindow, new Object[0])).intValue();
            } catch (Exception unused2) {
            }
        }
        return 0;
    }

    public static void a(@NonNull PopupWindow popupWindow, boolean z) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 23) {
            popupWindow.setOverlapAnchor(z);
        } else if (i >= 21) {
            if (!g) {
                try {
                    f = PopupWindow.class.getDeclaredField("mOverlapAnchor");
                    f.setAccessible(true);
                } catch (NoSuchFieldException e2) {
                    Log.i(f1226a, "Could not fetch mOverlapAnchor field from PopupWindow", e2);
                }
                g = true;
            }
            Field field = f;
            if (field != null) {
                try {
                    field.set(popupWindow, Boolean.valueOf(z));
                } catch (IllegalAccessException e3) {
                    Log.i(f1226a, "Could not set overlap anchor field in PopupWindow", e3);
                }
            }
        }
    }

    public static boolean a(@NonNull PopupWindow popupWindow) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 23) {
            return popupWindow.getOverlapAnchor();
        }
        if (i < 21) {
            return false;
        }
        if (!g) {
            try {
                f = PopupWindow.class.getDeclaredField("mOverlapAnchor");
                f.setAccessible(true);
            } catch (NoSuchFieldException e2) {
                Log.i(f1226a, "Could not fetch mOverlapAnchor field from PopupWindow", e2);
            }
            g = true;
        }
        Field field = f;
        if (field == null) {
            return false;
        }
        try {
            return ((Boolean) field.get(popupWindow)).booleanValue();
        } catch (IllegalAccessException e3) {
            Log.i(f1226a, "Could not get overlap anchor field in PopupWindow", e3);
            return false;
        }
    }

    public static void a(@NonNull PopupWindow popupWindow, int i) {
        if (Build.VERSION.SDK_INT >= 23) {
            popupWindow.setWindowLayoutType(i);
            return;
        }
        if (!f1228c) {
            try {
                f1227b = PopupWindow.class.getDeclaredMethod("setWindowLayoutType", Integer.TYPE);
                f1227b.setAccessible(true);
            } catch (Exception unused) {
            }
            f1228c = true;
        }
        Method method = f1227b;
        if (method != null) {
            try {
                method.invoke(popupWindow, Integer.valueOf(i));
            } catch (Exception unused2) {
            }
        }
    }
}
