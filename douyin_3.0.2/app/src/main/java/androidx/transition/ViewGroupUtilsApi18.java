package androidx.transition;

import android.util.Log;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

@RequiresApi(18)
/* renamed from: androidx.transition.af */
/* loaded from: classes.dex */
class ViewGroupUtilsApi18 {

    /* renamed from: a */
    private static final String f7352a = "ViewUtilsApi18";

    /* renamed from: b */
    private static Method f7353b;

    /* renamed from: c */
    private static boolean f7354c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m31530a(@NonNull ViewGroup viewGroup, boolean z) {
        m31531a();
        Method method = f7353b;
        if (method != null) {
            try {
                method.invoke(viewGroup, Boolean.valueOf(z));
            } catch (IllegalAccessException e) {
                Log.i(f7352a, "Failed to invoke suppressLayout method", e);
            } catch (InvocationTargetException e2) {
                Log.i(f7352a, "Error invoking suppressLayout method", e2);
            }
        }
    }

    /* renamed from: a */
    private static void m31531a() {
        if (!f7354c) {
            try {
                f7353b = ViewGroup.class.getDeclaredMethod("suppressLayout", Boolean.TYPE);
                f7353b.setAccessible(true);
            } catch (NoSuchMethodException e) {
                Log.i(f7352a, "Failed to retrieve suppressLayout method", e);
            }
            f7354c = true;
        }
    }

    private ViewGroupUtilsApi18() {
    }
}
