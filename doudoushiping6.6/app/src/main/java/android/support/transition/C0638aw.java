package android.support.transition;

import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0213ak;
import android.util.Log;
import android.view.View;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

@AbstractC0213ak(m72229a = 19)
/* renamed from: android.support.transition.aw */
/* loaded from: classes3.dex */
class C0638aw extends C0637av {

    /* renamed from: a */
    private static final String f2680a = "ViewUtilsApi19";

    /* renamed from: b */
    private static Method f2681b;

    /* renamed from: c */
    private static boolean f2682c;

    /* renamed from: d */
    private static Method f2683d;

    /* renamed from: e */
    private static boolean f2684e;

    @Override // android.support.transition.C0636au, android.support.transition.AbstractC0641az
    /* renamed from: d */
    public void mo70583d(@AbstractC0208af View view) {
    }

    @Override // android.support.transition.C0636au, android.support.transition.AbstractC0641az
    /* renamed from: e */
    public void mo70582e(@AbstractC0208af View view) {
    }

    @Override // android.support.transition.C0636au, android.support.transition.AbstractC0641az
    /* renamed from: a */
    public void mo70590a(@AbstractC0208af View view, float f) {
        m70597a();
        Method method = f2681b;
        if (method != null) {
            try {
                method.invoke(view, Float.valueOf(f));
            } catch (IllegalAccessException unused) {
            } catch (InvocationTargetException e) {
                throw new RuntimeException(e.getCause());
            }
        } else {
            view.setAlpha(f);
        }
    }

    @Override // android.support.transition.C0636au, android.support.transition.AbstractC0641az
    /* renamed from: c */
    public float mo70585c(@AbstractC0208af View view) {
        m70596b();
        Method method = f2683d;
        if (method != null) {
            try {
                return ((Float) method.invoke(view, new Object[0])).floatValue();
            } catch (IllegalAccessException unused) {
            } catch (InvocationTargetException e) {
                throw new RuntimeException(e.getCause());
            }
        }
        return super.mo70585c(view);
    }

    /* renamed from: a */
    private void m70597a() {
        if (!f2682c) {
            try {
                f2681b = View.class.getDeclaredMethod("setTransitionAlpha", Float.TYPE);
                f2681b.setAccessible(true);
            } catch (NoSuchMethodException e) {
                Log.i(f2680a, "Failed to retrieve setTransitionAlpha method", e);
            }
            f2682c = true;
        }
    }

    /* renamed from: b */
    private void m70596b() {
        if (!f2684e) {
            try {
                f2683d = View.class.getDeclaredMethod("getTransitionAlpha", new Class[0]);
                f2683d.setAccessible(true);
            } catch (NoSuchMethodException e) {
                Log.i(f2680a, "Failed to retrieve getTransitionAlpha method", e);
            }
            f2684e = true;
        }
    }
}
