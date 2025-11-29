package androidx.core.app;

import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: androidx.core.app.i */
/* loaded from: classes.dex */
public final class BundleCompat {

    /* compiled from: BundleCompat.java */
    /* renamed from: androidx.core.app.i$a */
    /* loaded from: classes.dex */
    static class C0490a {

        /* renamed from: a */
        private static final String f4488a = "BundleCompatBaseImpl";

        /* renamed from: b */
        private static Method f4489b;

        /* renamed from: c */
        private static boolean f4490c;

        /* renamed from: d */
        private static Method f4491d;

        /* renamed from: e */
        private static boolean f4492e;

        private C0490a() {
        }

        /* renamed from: a */
        public static IBinder m39937a(Bundle bundle, String str) {
            if (!f4490c) {
                try {
                    f4489b = Bundle.class.getMethod("getIBinder", String.class);
                    f4489b.setAccessible(true);
                } catch (NoSuchMethodException e) {
                    Log.i(f4488a, "Failed to retrieve getIBinder method", e);
                }
                f4490c = true;
            }
            Method method = f4489b;
            if (method != null) {
                try {
                    return (IBinder) method.invoke(bundle, str);
                } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e2) {
                    Log.i(f4488a, "Failed to invoke getIBinder via reflection", e2);
                    f4489b = null;
                }
            }
            return null;
        }

        /* renamed from: a */
        public static void m39936a(Bundle bundle, String str, IBinder iBinder) {
            if (!f4492e) {
                try {
                    f4491d = Bundle.class.getMethod("putIBinder", String.class, IBinder.class);
                    f4491d.setAccessible(true);
                } catch (NoSuchMethodException e) {
                    Log.i(f4488a, "Failed to retrieve putIBinder method", e);
                }
                f4492e = true;
            }
            Method method = f4491d;
            if (method != null) {
                try {
                    method.invoke(bundle, str, iBinder);
                } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e2) {
                    Log.i(f4488a, "Failed to invoke putIBinder via reflection", e2);
                    f4491d = null;
                }
            }
        }
    }

    private BundleCompat() {
    }

    @Nullable
    /* renamed from: a */
    public static IBinder m39939a(@NonNull Bundle bundle, @Nullable String str) {
        if (Build.VERSION.SDK_INT >= 18) {
            return bundle.getBinder(str);
        }
        return C0490a.m39937a(bundle, str);
    }

    /* renamed from: a */
    public static void m39938a(@NonNull Bundle bundle, @Nullable String str, @Nullable IBinder iBinder) {
        if (Build.VERSION.SDK_INT >= 18) {
            bundle.putBinder(str, iBinder);
        } else {
            C0490a.m39936a(bundle, str, iBinder);
        }
    }
}
