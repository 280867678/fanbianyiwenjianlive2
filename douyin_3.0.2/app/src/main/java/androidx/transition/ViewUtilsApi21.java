package androidx.transition;

import android.graphics.Matrix;
import android.util.Log;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

@RequiresApi(21)
/* renamed from: androidx.transition.al */
/* loaded from: classes.dex */
class ViewUtilsApi21 extends ViewUtilsApi19 {

    /* renamed from: a */
    private static final String f7374a = "ViewUtilsApi21";

    /* renamed from: b */
    private static Method f7375b;

    /* renamed from: c */
    private static boolean f7376c;

    /* renamed from: d */
    private static Method f7377d;

    /* renamed from: e */
    private static boolean f7378e;

    /* renamed from: f */
    private static Method f7379f;

    /* renamed from: g */
    private static boolean f7380g;

    @Override // androidx.transition.ViewUtilsBase
    /* renamed from: a */
    public void mo31488a(@NonNull View view, @NonNull Matrix matrix) {
        m31495a();
        Method method = f7375b;
        if (method != null) {
            try {
                method.invoke(view, matrix);
            } catch (IllegalAccessException unused) {
            } catch (InvocationTargetException e) {
                throw new RuntimeException(e.getCause());
            }
        }
    }

    @Override // androidx.transition.ViewUtilsBase
    /* renamed from: b */
    public void mo31486b(@NonNull View view, @NonNull Matrix matrix) {
        m31494b();
        Method method = f7377d;
        if (method != null) {
            try {
                method.invoke(view, matrix);
            } catch (IllegalAccessException unused) {
            } catch (InvocationTargetException e) {
                throw new RuntimeException(e.getCause());
            }
        }
    }

    @Override // androidx.transition.ViewUtilsBase
    /* renamed from: c */
    public void mo31484c(@NonNull View view, Matrix matrix) {
        m31493c();
        Method method = f7379f;
        if (method != null) {
            try {
                method.invoke(view, matrix);
            } catch (IllegalAccessException e) {
                throw new RuntimeException(e.getCause());
            } catch (InvocationTargetException unused) {
            }
        }
    }

    /* renamed from: a */
    private void m31495a() {
        if (!f7376c) {
            try {
                f7375b = View.class.getDeclaredMethod("transformMatrixToGlobal", Matrix.class);
                f7375b.setAccessible(true);
            } catch (NoSuchMethodException e) {
                Log.i(f7374a, "Failed to retrieve transformMatrixToGlobal method", e);
            }
            f7376c = true;
        }
    }

    /* renamed from: b */
    private void m31494b() {
        if (!f7378e) {
            try {
                f7377d = View.class.getDeclaredMethod("transformMatrixToLocal", Matrix.class);
                f7377d.setAccessible(true);
            } catch (NoSuchMethodException e) {
                Log.i(f7374a, "Failed to retrieve transformMatrixToLocal method", e);
            }
            f7378e = true;
        }
    }

    /* renamed from: c */
    private void m31493c() {
        if (!f7380g) {
            try {
                f7379f = View.class.getDeclaredMethod("setAnimationMatrix", Matrix.class);
                f7379f.setAccessible(true);
            } catch (NoSuchMethodException e) {
                Log.i(f7374a, "Failed to retrieve setAnimationMatrix method", e);
            }
            f7380g = true;
        }
    }
}
