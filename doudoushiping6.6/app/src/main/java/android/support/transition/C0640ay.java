package android.support.transition;

import android.annotation.SuppressLint;
import android.support.annotation.AbstractC0213ak;
import android.util.Log;
import android.view.View;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

@AbstractC0213ak(m72229a = 22)
/* renamed from: android.support.transition.ay */
/* loaded from: classes3.dex */
class C0640ay extends C0639ax {

    /* renamed from: a */
    private static final String f2692a = "ViewUtilsApi22";

    /* renamed from: b */
    private static Method f2693b;

    /* renamed from: c */
    private static boolean f2694c;

    @Override // android.support.transition.C0636au, android.support.transition.AbstractC0641az
    /* renamed from: a */
    public void mo70589a(View view, int i, int i2, int i3, int i4) {
        m70592a();
        Method method = f2693b;
        if (method != null) {
            try {
                method.invoke(view, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4));
            } catch (IllegalAccessException unused) {
            } catch (InvocationTargetException e) {
                throw new RuntimeException(e.getCause());
            }
        }
    }

    @SuppressLint({"PrivateApi"})
    /* renamed from: a */
    private void m70592a() {
        if (!f2694c) {
            try {
                f2693b = View.class.getDeclaredMethod("setLeftTopRightBottom", Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE);
                f2693b.setAccessible(true);
            } catch (NoSuchMethodException e) {
                Log.i(f2692a, "Failed to retrieve setLeftTopRightBottom method", e);
            }
            f2694c = true;
        }
    }
}
