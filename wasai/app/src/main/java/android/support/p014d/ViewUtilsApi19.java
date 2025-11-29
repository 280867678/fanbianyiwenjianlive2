package android.support.p014d;

import android.util.Log;
import android.view.View;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: android.support.d.ae */
/* loaded from: classes.dex */
class ViewUtilsApi19 extends ViewUtilsBase {

    /* renamed from: a */
    private static Method f651a;

    /* renamed from: b */
    private static boolean f652b;

    /* renamed from: c */
    private static Method f653c;

    /* renamed from: d */
    private static boolean f654d;

    @Override // android.support.p014d.ViewUtilsBase
    /* renamed from: b */
    public void mo25785b(View view) {
    }

    @Override // android.support.p014d.ViewUtilsBase
    /* renamed from: c */
    public void mo25783c(View view) {
    }

    @Override // android.support.p014d.ViewUtilsBase
    /* renamed from: a */
    public void mo25788a(View view, float f) {
        m25794a();
        Method method = f651a;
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

    @Override // android.support.p014d.ViewUtilsBase
    /* renamed from: a */
    public float mo25789a(View view) {
        m25793b();
        Method method = f653c;
        if (method != null) {
            try {
                return ((Float) method.invoke(view, new Object[0])).floatValue();
            } catch (IllegalAccessException unused) {
            } catch (InvocationTargetException e) {
                throw new RuntimeException(e.getCause());
            }
        }
        return super.mo25789a(view);
    }

    /* renamed from: a */
    private void m25794a() {
        if (!f652b) {
            try {
                f651a = View.class.getDeclaredMethod("setTransitionAlpha", Float.TYPE);
                f651a.setAccessible(true);
            } catch (NoSuchMethodException e) {
                Log.i("ViewUtilsApi19", "Failed to retrieve setTransitionAlpha method", e);
            }
            f652b = true;
        }
    }

    /* renamed from: b */
    private void m25793b() {
        if (!f654d) {
            try {
                f653c = View.class.getDeclaredMethod("getTransitionAlpha", new Class[0]);
                f653c.setAccessible(true);
            } catch (NoSuchMethodException e) {
                Log.i("ViewUtilsApi19", "Failed to retrieve getTransitionAlpha method", e);
            }
            f654d = true;
        }
    }
}
