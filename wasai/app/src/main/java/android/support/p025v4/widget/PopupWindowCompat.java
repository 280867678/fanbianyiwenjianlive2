package android.support.p025v4.widget;

import android.os.Build;
import android.support.p025v4.view.GravityCompat;
import android.support.p025v4.view.ViewCompat;
import android.util.Log;
import android.view.View;
import android.widget.PopupWindow;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* renamed from: android.support.v4.widget.l */
/* loaded from: classes.dex */
public final class PopupWindowCompat {

    /* renamed from: a */
    private static Method f2606a;

    /* renamed from: b */
    private static boolean f2607b;

    /* renamed from: c */
    private static Field f2608c;

    /* renamed from: d */
    private static boolean f2609d;

    /* renamed from: a */
    public static void m23471a(PopupWindow popupWindow, View view, int i, int i2, int i3) {
        if (Build.VERSION.SDK_INT >= 19) {
            popupWindow.showAsDropDown(view, i, i2, i3);
            return;
        }
        if ((GravityCompat.m23753a(i3, ViewCompat.m23671f(view)) & 7) == 5) {
            i -= popupWindow.getWidth() - view.getWidth();
        }
        popupWindow.showAsDropDown(view, i, i2);
    }

    /* renamed from: a */
    public static void m23470a(PopupWindow popupWindow, boolean z) {
        if (Build.VERSION.SDK_INT >= 23) {
            popupWindow.setOverlapAnchor(z);
        } else if (Build.VERSION.SDK_INT >= 21) {
            if (!f2609d) {
                try {
                    f2608c = PopupWindow.class.getDeclaredField("mOverlapAnchor");
                    f2608c.setAccessible(true);
                } catch (NoSuchFieldException e) {
                    Log.i("PopupWindowCompatApi21", "Could not fetch mOverlapAnchor field from PopupWindow", e);
                }
                f2609d = true;
            }
            Field field = f2608c;
            if (field != null) {
                try {
                    field.set(popupWindow, Boolean.valueOf(z));
                } catch (IllegalAccessException e2) {
                    Log.i("PopupWindowCompatApi21", "Could not set overlap anchor field in PopupWindow", e2);
                }
            }
        }
    }

    /* renamed from: a */
    public static void m23472a(PopupWindow popupWindow, int i) {
        if (Build.VERSION.SDK_INT >= 23) {
            popupWindow.setWindowLayoutType(i);
            return;
        }
        if (!f2607b) {
            try {
                f2606a = PopupWindow.class.getDeclaredMethod("setWindowLayoutType", Integer.TYPE);
                f2606a.setAccessible(true);
            } catch (Exception unused) {
            }
            f2607b = true;
        }
        Method method = f2606a;
        if (method != null) {
            try {
                method.invoke(popupWindow, Integer.valueOf(i));
            } catch (Exception unused2) {
            }
        }
    }
}
