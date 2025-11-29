package androidx.transition;

import android.util.Log;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: ViewGroupUtilsApi18.java */
@RequiresApi(18)
/* loaded from: classes.dex */
class e0 {

    /* renamed from: a  reason: collision with root package name */
    private static final String f1997a = "ViewUtilsApi18";

    /* renamed from: b  reason: collision with root package name */
    private static Method f1998b;

    /* renamed from: c  reason: collision with root package name */
    private static boolean f1999c;

    private e0() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(@NonNull ViewGroup viewGroup, boolean z) {
        a();
        Method method = f1998b;
        if (method != null) {
            try {
                method.invoke(viewGroup, Boolean.valueOf(z));
            } catch (IllegalAccessException e) {
                Log.i(f1997a, "Failed to invoke suppressLayout method", e);
            } catch (InvocationTargetException e2) {
                Log.i(f1997a, "Error invoking suppressLayout method", e2);
            }
        }
    }

    private static void a() {
        if (!f1999c) {
            try {
                f1998b = ViewGroup.class.getDeclaredMethod("suppressLayout", Boolean.TYPE);
                f1998b.setAccessible(true);
            } catch (NoSuchMethodException e) {
                Log.i(f1997a, "Failed to retrieve suppressLayout method", e);
            }
            f1999c = true;
        }
    }
}
