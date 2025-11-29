package androidx.transition;

import android.annotation.SuppressLint;
import android.util.Log;
import android.view.View;
import androidx.annotation.RequiresApi;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: ViewUtilsApi22.java */
@RequiresApi(22)
/* loaded from: classes.dex */
class l0 extends k0 {
    private static final String n = "ViewUtilsApi22";
    private static Method o;
    private static boolean p;

    @Override // androidx.transition.m0
    public void a(View view, int i, int i2, int i3, int i4) {
        a();
        Method method = o;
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
    private void a() {
        if (!p) {
            try {
                o = View.class.getDeclaredMethod("setLeftTopRightBottom", Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE);
                o.setAccessible(true);
            } catch (NoSuchMethodException e) {
                Log.i(n, "Failed to retrieve setLeftTopRightBottom method", e);
            }
            p = true;
        }
    }
}
