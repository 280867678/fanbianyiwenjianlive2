package android.support.transition;

import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0213ak;
import android.util.Log;
import android.view.ViewGroup;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

@AbstractC0213ak(m72229a = 18)
/* renamed from: android.support.transition.ap */
/* loaded from: classes3.dex */
class C0629ap extends C0627ao {

    /* renamed from: a */
    private static final String f2668a = "ViewUtilsApi18";

    /* renamed from: b */
    private static Method f2669b;

    /* renamed from: c */
    private static boolean f2670c;

    @Override // android.support.transition.C0627ao, android.support.transition.AbstractC0630aq
    /* renamed from: a */
    public AbstractC0625am mo70618a(@AbstractC0208af ViewGroup viewGroup) {
        return new C0624al(viewGroup);
    }

    @Override // android.support.transition.C0627ao, android.support.transition.AbstractC0630aq
    /* renamed from: a */
    public void mo70617a(@AbstractC0208af ViewGroup viewGroup, boolean z) {
        m70619a();
        Method method = f2669b;
        if (method != null) {
            try {
                method.invoke(viewGroup, Boolean.valueOf(z));
            } catch (IllegalAccessException e) {
                Log.i(f2668a, "Failed to invoke suppressLayout method", e);
            } catch (InvocationTargetException e2) {
                Log.i(f2668a, "Error invoking suppressLayout method", e2);
            }
        }
    }

    /* renamed from: a */
    private void m70619a() {
        if (!f2670c) {
            try {
                f2669b = ViewGroup.class.getDeclaredMethod("suppressLayout", Boolean.TYPE);
                f2669b.setAccessible(true);
            } catch (NoSuchMethodException e) {
                Log.i(f2668a, "Failed to retrieve suppressLayout method", e);
            }
            f2670c = true;
        }
    }
}
