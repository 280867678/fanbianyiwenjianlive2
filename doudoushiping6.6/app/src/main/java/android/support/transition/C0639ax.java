package android.support.transition;

import android.graphics.Matrix;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0213ak;
import android.util.Log;
import android.view.View;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

@AbstractC0213ak(m72229a = 21)
/* renamed from: android.support.transition.ax */
/* loaded from: classes3.dex */
class C0639ax extends C0638aw {

    /* renamed from: a */
    private static final String f2685a = "ViewUtilsApi21";

    /* renamed from: b */
    private static Method f2686b;

    /* renamed from: c */
    private static boolean f2687c;

    /* renamed from: d */
    private static Method f2688d;

    /* renamed from: e */
    private static boolean f2689e;

    /* renamed from: f */
    private static Method f2690f;

    /* renamed from: g */
    private static boolean f2691g;

    @Override // android.support.transition.C0636au, android.support.transition.AbstractC0641az
    /* renamed from: a */
    public void mo70588a(@AbstractC0208af View view, @AbstractC0208af Matrix matrix) {
        m70595a();
        Method method = f2686b;
        if (method != null) {
            try {
                method.invoke(view, matrix);
            } catch (IllegalAccessException unused) {
            } catch (InvocationTargetException e) {
                throw new RuntimeException(e.getCause());
            }
        }
    }

    @Override // android.support.transition.C0636au, android.support.transition.AbstractC0641az
    /* renamed from: b */
    public void mo70586b(@AbstractC0208af View view, @AbstractC0208af Matrix matrix) {
        m70594b();
        Method method = f2688d;
        if (method != null) {
            try {
                method.invoke(view, matrix);
            } catch (IllegalAccessException unused) {
            } catch (InvocationTargetException e) {
                throw new RuntimeException(e.getCause());
            }
        }
    }

    @Override // android.support.transition.C0636au, android.support.transition.AbstractC0641az
    /* renamed from: c */
    public void mo70584c(@AbstractC0208af View view, Matrix matrix) {
        m70593c();
        Method method = f2690f;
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
    private void m70595a() {
        if (!f2687c) {
            try {
                f2686b = View.class.getDeclaredMethod("transformMatrixToGlobal", Matrix.class);
                f2686b.setAccessible(true);
            } catch (NoSuchMethodException e) {
                Log.i(f2685a, "Failed to retrieve transformMatrixToGlobal method", e);
            }
            f2687c = true;
        }
    }

    /* renamed from: b */
    private void m70594b() {
        if (!f2689e) {
            try {
                f2688d = View.class.getDeclaredMethod("transformMatrixToLocal", Matrix.class);
                f2688d.setAccessible(true);
            } catch (NoSuchMethodException e) {
                Log.i(f2685a, "Failed to retrieve transformMatrixToLocal method", e);
            }
            f2689e = true;
        }
    }

    /* renamed from: c */
    private void m70593c() {
        if (!f2691g) {
            try {
                f2690f = View.class.getDeclaredMethod("setAnimationMatrix", Matrix.class);
                f2690f.setAccessible(true);
            } catch (NoSuchMethodException e) {
                Log.i(f2685a, "Failed to retrieve setAnimationMatrix method", e);
            }
            f2691g = true;
        }
    }
}
