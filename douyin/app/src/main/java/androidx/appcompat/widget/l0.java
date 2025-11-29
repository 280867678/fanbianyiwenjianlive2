package androidx.appcompat.widget;

import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import androidx.annotation.RestrictTo;
import androidx.core.view.ViewCompat;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: ViewUtils.java */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* loaded from: classes.dex */
public class l0 {

    /* renamed from: a  reason: collision with root package name */
    private static final String f281a = "ViewUtils";

    /* renamed from: b  reason: collision with root package name */
    private static Method f282b;

    static {
        if (Build.VERSION.SDK_INT >= 18) {
            try {
                f282b = View.class.getDeclaredMethod("computeFitSystemWindows", Rect.class, Rect.class);
                if (!f282b.isAccessible()) {
                    f282b.setAccessible(true);
                }
            } catch (NoSuchMethodException unused) {
                Log.d(f281a, "Could not find method computeFitSystemWindows. Oh well.");
            }
        }
    }

    private l0() {
    }

    public static boolean a(View view) {
        return ViewCompat.y(view) == 1;
    }

    public static void b(View view) {
        if (Build.VERSION.SDK_INT >= 16) {
            try {
                Method method = view.getClass().getMethod("makeOptionalFitsSystemWindows", new Class[0]);
                if (!method.isAccessible()) {
                    method.setAccessible(true);
                }
                method.invoke(view, new Object[0]);
            } catch (IllegalAccessException e) {
                Log.d(f281a, "Could not invoke makeOptionalFitsSystemWindows", e);
            } catch (NoSuchMethodException unused) {
                Log.d(f281a, "Could not find method makeOptionalFitsSystemWindows. Oh well...");
            } catch (InvocationTargetException e2) {
                Log.d(f281a, "Could not invoke makeOptionalFitsSystemWindows", e2);
            }
        }
    }

    public static void a(View view, Rect rect, Rect rect2) {
        Method method = f282b;
        if (method != null) {
            try {
                method.invoke(view, rect, rect2);
            } catch (Exception e) {
                Log.d(f281a, "Could not invoke computeFitSystemWindows", e);
            }
        }
    }
}
