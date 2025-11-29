package androidx.transition;

import android.annotation.SuppressLint;
import android.util.Log;
import android.view.View;
import androidx.annotation.RequiresApi;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

@RequiresApi(22)
/* renamed from: androidx.transition.am */
/* loaded from: classes.dex */
class ViewUtilsApi22 extends ViewUtilsApi21 {

    /* renamed from: a */
    private static final String f8767a = "ViewUtilsApi22";

    /* renamed from: b */
    private static Method f8768b;

    /* renamed from: c */
    private static boolean f8769c;

    @Override // androidx.transition.ViewUtilsBase
    /* renamed from: a */
    public void mo35475a(View view, int i, int i2, int i3, int i4) {
        m35478a();
        Method method = f8768b;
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
    private void m35478a() {
        if (!f8769c) {
            try {
                f8768b = View.class.getDeclaredMethod("setLeftTopRightBottom", Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE);
                f8768b.setAccessible(true);
            } catch (NoSuchMethodException e) {
                Log.i(f8767a, "Failed to retrieve setLeftTopRightBottom method", e);
            }
            f8769c = true;
        }
    }
}
