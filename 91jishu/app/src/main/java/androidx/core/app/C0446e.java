package androidx.core.app;

import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: androidx.core.app.e */
/* loaded from: classes.dex */
public final class C0446e {

    /* renamed from: androidx.core.app.e$a */
    /* loaded from: classes.dex */
    static class C0447a {

        /* renamed from: a */
        private static Method f2708a;

        /* renamed from: b */
        private static boolean f2709b;

        /* renamed from: a */
        public static IBinder m24710a(Bundle bundle, String str) {
            if (!f2709b) {
                try {
                    Method method = Bundle.class.getMethod("getIBinder", String.class);
                    f2708a = method;
                    method.setAccessible(true);
                } catch (NoSuchMethodException e) {
                    Log.i("BundleCompatBaseImpl", "Failed to retrieve getIBinder method", e);
                }
                f2709b = true;
            }
            Method method2 = f2708a;
            if (method2 != null) {
                try {
                    return (IBinder) method2.invoke(bundle, str);
                } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e2) {
                    Log.i("BundleCompatBaseImpl", "Failed to invoke getIBinder via reflection", e2);
                    f2708a = null;
                }
            }
            return null;
        }
    }

    /* renamed from: a */
    public static IBinder m24711a(Bundle bundle, String str) {
        return Build.VERSION.SDK_INT >= 18 ? bundle.getBinder(str) : C0447a.m24710a(bundle, str);
    }
}
