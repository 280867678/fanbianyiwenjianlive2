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
    private static final String f8760a = "ViewUtilsApi21";

    /* renamed from: b */
    private static Method f8761b;

    /* renamed from: c */
    private static boolean f8762c;

    /* renamed from: d */
    private static Method f8763d;

    /* renamed from: e */
    private static boolean f8764e;

    /* renamed from: f */
    private static Method f8765f;

    /* renamed from: g */
    private static boolean f8766g;

    @Override // androidx.transition.ViewUtilsBase
    /* renamed from: a */
    public void mo35474a(@NonNull View view, @NonNull Matrix matrix) {
        m35481a();
        Method method = f8761b;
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
    public void mo35472b(@NonNull View view, @NonNull Matrix matrix) {
        m35480b();
        Method method = f8763d;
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
    public void mo35470c(@NonNull View view, Matrix matrix) {
        m35479c();
        Method method = f8765f;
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
    private void m35481a() {
        if (!f8762c) {
            try {
                f8761b = View.class.getDeclaredMethod("transformMatrixToGlobal", Matrix.class);
                f8761b.setAccessible(true);
            } catch (NoSuchMethodException e) {
                Log.i(f8760a, "Failed to retrieve transformMatrixToGlobal method", e);
            }
            f8762c = true;
        }
    }

    /* renamed from: b */
    private void m35480b() {
        if (!f8764e) {
            try {
                f8763d = View.class.getDeclaredMethod("transformMatrixToLocal", Matrix.class);
                f8763d.setAccessible(true);
            } catch (NoSuchMethodException e) {
                Log.i(f8760a, "Failed to retrieve transformMatrixToLocal method", e);
            }
            f8764e = true;
        }
    }

    /* renamed from: c */
    private void m35479c() {
        if (!f8766g) {
            try {
                f8765f = View.class.getDeclaredMethod("setAnimationMatrix", Matrix.class);
                f8765f.setAccessible(true);
            } catch (NoSuchMethodException e) {
                Log.i(f8760a, "Failed to retrieve setAnimationMatrix method", e);
            }
            f8766g = true;
        }
    }
}
