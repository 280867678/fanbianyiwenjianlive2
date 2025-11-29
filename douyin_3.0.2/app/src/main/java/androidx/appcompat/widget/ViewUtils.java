package androidx.appcompat.widget;

import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import androidx.annotation.RestrictTo;
import androidx.core.view.ViewCompat;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* renamed from: androidx.appcompat.widget.al */
/* loaded from: classes.dex */
public class ViewUtils {

    /* renamed from: a */
    private static final String f1531a = "ViewUtils";

    /* renamed from: b */
    private static Method f1532b;

    static {
        if (Build.VERSION.SDK_INT >= 18) {
            try {
                f1532b = View.class.getDeclaredMethod("computeFitSystemWindows", Rect.class, Rect.class);
                if (!f1532b.isAccessible()) {
                    f1532b.setAccessible(true);
                }
            } catch (NoSuchMethodException unused) {
                Log.d(f1531a, "Could not find method computeFitSystemWindows. Oh well.");
            }
        }
    }

    private ViewUtils() {
    }

    /* renamed from: a */
    public static boolean m37740a(View view) {
        return ViewCompat.m35191p(view) == 1;
    }

    /* renamed from: a */
    public static void m37739a(View view, Rect rect, Rect rect2) {
        Method method = f1532b;
        if (method != null) {
            try {
                method.invoke(view, rect, rect2);
            } catch (Exception e) {
                Log.d(f1531a, "Could not invoke computeFitSystemWindows", e);
            }
        }
    }

    /* renamed from: b */
    public static void m37738b(View view) {
        if (Build.VERSION.SDK_INT >= 16) {
            try {
                Method method = view.getClass().getMethod("makeOptionalFitsSystemWindows", new Class[0]);
                if (!method.isAccessible()) {
                    method.setAccessible(true);
                }
                method.invoke(view, new Object[0]);
            } catch (IllegalAccessException e) {
                Log.d(f1531a, "Could not invoke makeOptionalFitsSystemWindows", e);
            } catch (NoSuchMethodException unused) {
                Log.d(f1531a, "Could not find method makeOptionalFitsSystemWindows. Oh well...");
            } catch (InvocationTargetException e2) {
                Log.d(f1531a, "Could not invoke makeOptionalFitsSystemWindows", e2);
            }
        }
    }
}
