package androidx.transition;

import android.graphics.Matrix;
import android.util.Log;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: ViewUtilsApi21.java */
@RequiresApi(21)
/* loaded from: classes.dex */
class k0 extends j0 {
    private static final String g = "ViewUtilsApi21";
    private static Method h;
    private static boolean i;
    private static Method j;
    private static boolean k;
    private static Method l;
    private static boolean m;

    @Override // androidx.transition.m0
    public void a(@NonNull View view, Matrix matrix) {
        a();
        Method method = l;
        if (method != null) {
            try {
                method.invoke(view, matrix);
            } catch (IllegalAccessException e) {
                throw new RuntimeException(e.getCause());
            } catch (InvocationTargetException unused) {
            }
        }
    }

    @Override // androidx.transition.m0
    public void b(@NonNull View view, @NonNull Matrix matrix) {
        b();
        Method method = h;
        if (method != null) {
            try {
                method.invoke(view, matrix);
            } catch (IllegalAccessException unused) {
            } catch (InvocationTargetException e) {
                throw new RuntimeException(e.getCause());
            }
        }
    }

    @Override // androidx.transition.m0
    public void c(@NonNull View view, @NonNull Matrix matrix) {
        c();
        Method method = j;
        if (method != null) {
            try {
                method.invoke(view, matrix);
            } catch (IllegalAccessException unused) {
            } catch (InvocationTargetException e) {
                throw new RuntimeException(e.getCause());
            }
        }
    }

    private void a() {
        if (!m) {
            try {
                l = View.class.getDeclaredMethod("setAnimationMatrix", Matrix.class);
                l.setAccessible(true);
            } catch (NoSuchMethodException e) {
                Log.i(g, "Failed to retrieve setAnimationMatrix method", e);
            }
            m = true;
        }
    }

    private void b() {
        if (!i) {
            try {
                h = View.class.getDeclaredMethod("transformMatrixToGlobal", Matrix.class);
                h.setAccessible(true);
            } catch (NoSuchMethodException e) {
                Log.i(g, "Failed to retrieve transformMatrixToGlobal method", e);
            }
            i = true;
        }
    }

    private void c() {
        if (!k) {
            try {
                j = View.class.getDeclaredMethod("transformMatrixToLocal", Matrix.class);
                j.setAccessible(true);
            } catch (NoSuchMethodException e) {
                Log.i(g, "Failed to retrieve transformMatrixToLocal method", e);
            }
            k = true;
        }
    }
}
