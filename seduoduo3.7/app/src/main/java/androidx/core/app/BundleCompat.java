package androidx.core.app;

import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public final class BundleCompat {
    @Nullable
    /* renamed from: a */
    public static IBinder m40323a(@NonNull Bundle bundle, @Nullable String str) {
        if (Build.VERSION.SDK_INT >= 18) {
            return bundle.getBinder(str);
        }
        return BundleCompatBaseImpl.m40321a(bundle, str);
    }

    /* renamed from: a */
    public static void m40322a(@NonNull Bundle bundle, @Nullable String str, @Nullable IBinder iBinder) {
        if (Build.VERSION.SDK_INT >= 18) {
            bundle.putBinder(str, iBinder);
        } else {
            BundleCompatBaseImpl.m40320a(bundle, str, iBinder);
        }
    }

    /* loaded from: classes.dex */
    static class BundleCompatBaseImpl {

        /* renamed from: a */
        public static Method f2990a;

        /* renamed from: b */
        public static boolean f2991b;

        /* renamed from: c */
        public static Method f2992c;

        /* renamed from: d */
        public static boolean f2993d;

        /* renamed from: a */
        public static IBinder m40321a(Bundle bundle, String str) {
            if (!f2991b) {
                try {
                    f2990a = Bundle.class.getMethod("getIBinder", String.class);
                    f2990a.setAccessible(true);
                } catch (NoSuchMethodException e) {
                    Log.i("BundleCompatBaseImpl", "Failed to retrieve getIBinder method", e);
                }
                f2991b = true;
            }
            Method method = f2990a;
            if (method != null) {
                try {
                    return (IBinder) method.invoke(bundle, str);
                } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e2) {
                    Log.i("BundleCompatBaseImpl", "Failed to invoke getIBinder via reflection", e2);
                    f2990a = null;
                }
            }
            return null;
        }

        /* renamed from: a */
        public static void m40320a(Bundle bundle, String str, IBinder iBinder) {
            if (!f2993d) {
                try {
                    f2992c = Bundle.class.getMethod("putIBinder", String.class, IBinder.class);
                    f2992c.setAccessible(true);
                } catch (NoSuchMethodException e) {
                    Log.i("BundleCompatBaseImpl", "Failed to retrieve putIBinder method", e);
                }
                f2993d = true;
            }
            Method method = f2992c;
            if (method != null) {
                try {
                    method.invoke(bundle, str, iBinder);
                } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e2) {
                    Log.i("BundleCompatBaseImpl", "Failed to invoke putIBinder via reflection", e2);
                    f2992c = null;
                }
            }
        }
    }
}
