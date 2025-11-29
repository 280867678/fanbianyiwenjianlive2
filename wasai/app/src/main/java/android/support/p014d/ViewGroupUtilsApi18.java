package android.support.p014d;

import android.util.Log;
import android.view.ViewGroup;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: android.support.d.z */
/* loaded from: classes.dex */
class ViewGroupUtilsApi18 {

    /* renamed from: a */
    private static Method f819a;

    /* renamed from: b */
    private static boolean f820b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m25653a(ViewGroup viewGroup, boolean z) {
        m25654a();
        Method method = f819a;
        if (method != null) {
            try {
                method.invoke(viewGroup, Boolean.valueOf(z));
            } catch (IllegalAccessException e) {
                Log.i("ViewUtilsApi18", "Failed to invoke suppressLayout method", e);
            } catch (InvocationTargetException e2) {
                Log.i("ViewUtilsApi18", "Error invoking suppressLayout method", e2);
            }
        }
    }

    /* renamed from: a */
    private static void m25654a() {
        if (!f820b) {
            try {
                f819a = ViewGroup.class.getDeclaredMethod("suppressLayout", Boolean.TYPE);
                f819a.setAccessible(true);
            } catch (NoSuchMethodException e) {
                Log.i("ViewUtilsApi18", "Failed to retrieve suppressLayout method", e);
            }
            f820b = true;
        }
    }
}
