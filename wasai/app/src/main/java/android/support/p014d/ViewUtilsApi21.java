package android.support.p014d;

import android.graphics.Matrix;
import android.util.Log;
import android.view.View;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: android.support.d.af */
/* loaded from: classes.dex */
class ViewUtilsApi21 extends ViewUtilsApi19 {

    /* renamed from: a */
    private static Method f655a;

    /* renamed from: b */
    private static boolean f656b;

    /* renamed from: c */
    private static Method f657c;

    /* renamed from: d */
    private static boolean f658d;

    @Override // android.support.p014d.ViewUtilsBase
    /* renamed from: a */
    public void mo25786a(View view, Matrix matrix) {
        m25792a();
        Method method = f655a;
        if (method != null) {
            try {
                method.invoke(view, matrix);
            } catch (IllegalAccessException unused) {
            } catch (InvocationTargetException e) {
                throw new RuntimeException(e.getCause());
            }
        }
    }

    @Override // android.support.p014d.ViewUtilsBase
    /* renamed from: b */
    public void mo25784b(View view, Matrix matrix) {
        m25791b();
        Method method = f657c;
        if (method != null) {
            try {
                method.invoke(view, matrix);
            } catch (IllegalAccessException unused) {
            } catch (InvocationTargetException e) {
                throw new RuntimeException(e.getCause());
            }
        }
    }

    /* renamed from: a */
    private void m25792a() {
        if (!f656b) {
            try {
                f655a = View.class.getDeclaredMethod("transformMatrixToGlobal", Matrix.class);
                f655a.setAccessible(true);
            } catch (NoSuchMethodException e) {
                Log.i("ViewUtilsApi21", "Failed to retrieve transformMatrixToGlobal method", e);
            }
            f656b = true;
        }
    }

    /* renamed from: b */
    private void m25791b() {
        if (!f658d) {
            try {
                f657c = View.class.getDeclaredMethod("transformMatrixToLocal", Matrix.class);
                f657c.setAccessible(true);
            } catch (NoSuchMethodException e) {
                Log.i("ViewUtilsApi21", "Failed to retrieve transformMatrixToLocal method", e);
            }
            f658d = true;
        }
    }
}
