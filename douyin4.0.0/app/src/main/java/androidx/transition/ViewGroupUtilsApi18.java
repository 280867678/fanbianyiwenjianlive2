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
    private static final String f8738a = "ViewUtilsApi18";

    /* renamed from: b */
    private static Method f8739b;

    /* renamed from: c */
    private static boolean f8740c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m35516a(@NonNull ViewGroup viewGroup, boolean z) {
        m35517a();
        Method method = f8739b;
        if (method != null) {
            try {
                method.invoke(viewGroup, Boolean.valueOf(z));
            } catch (IllegalAccessException e) {
                Log.i(f8738a, "Failed to invoke suppressLayout method", e);
            } catch (InvocationTargetException e2) {
                Log.i(f8738a, "Error invoking suppressLayout method", e2);
            }
        }
    }

    /* renamed from: a */
    private static void m35517a() {
        if (!f8740c) {
            try {
                f8739b = ViewGroup.class.getDeclaredMethod("suppressLayout", Boolean.TYPE);
                f8739b.setAccessible(true);
            } catch (NoSuchMethodException e) {
                Log.i(f8738a, "Failed to retrieve suppressLayout method", e);
            }
            f8740c = true;
        }
    }

    private ViewGroupUtilsApi18() {
    }
}
