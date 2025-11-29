package android.support.p025v4.app;

import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: android.support.v4.app.e */
/* loaded from: classes.dex */
public final class BundleCompat {

    /* compiled from: BundleCompat.java */
    /* renamed from: android.support.v4.app.e$a */
    /* loaded from: classes.dex */
    static class C0253a {

        /* renamed from: a */
        private static Method f1637a;

        /* renamed from: b */
        private static boolean f1638b;

        /* renamed from: c */
        private static Method f1639c;

        /* renamed from: d */
        private static boolean f1640d;

        /* renamed from: a */
        public static IBinder m24798a(Bundle bundle, String str) {
            if (!f1638b) {
                try {
                    f1637a = Bundle.class.getMethod("getIBinder", String.class);
                    f1637a.setAccessible(true);
                } catch (NoSuchMethodException e) {
                    Log.i("BundleCompatBaseImpl", "Failed to retrieve getIBinder method", e);
                }
                f1638b = true;
            }
            Method method = f1637a;
            if (method != null) {
                try {
                    return (IBinder) method.invoke(bundle, str);
                } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e2) {
                    Log.i("BundleCompatBaseImpl", "Failed to invoke getIBinder via reflection", e2);
                    f1637a = null;
                }
            }
            return null;
        }

        /* renamed from: a */
        public static void m24797a(Bundle bundle, String str, IBinder iBinder) {
            if (!f1640d) {
                try {
                    f1639c = Bundle.class.getMethod("putIBinder", String.class, IBinder.class);
                    f1639c.setAccessible(true);
                } catch (NoSuchMethodException e) {
                    Log.i("BundleCompatBaseImpl", "Failed to retrieve putIBinder method", e);
                }
                f1640d = true;
            }
            Method method = f1639c;
            if (method != null) {
                try {
                    method.invoke(bundle, str, iBinder);
                } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e2) {
                    Log.i("BundleCompatBaseImpl", "Failed to invoke putIBinder via reflection", e2);
                    f1639c = null;
                }
            }
        }
    }

    /* renamed from: a */
    public static IBinder m24800a(Bundle bundle, String str) {
        if (Build.VERSION.SDK_INT >= 18) {
            return bundle.getBinder(str);
        }
        return C0253a.m24798a(bundle, str);
    }

    /* renamed from: a */
    public static void m24799a(Bundle bundle, String str, IBinder iBinder) {
        if (Build.VERSION.SDK_INT >= 18) {
            bundle.putBinder(str, iBinder);
        } else {
            C0253a.m24797a(bundle, str, iBinder);
        }
    }
}
