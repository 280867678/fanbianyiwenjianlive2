package androidx.core.app;

import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: BundleCompat.java */
/* loaded from: classes.dex */
public final class i {
    private i() {
    }

    @Nullable
    public static IBinder a(@NonNull Bundle bundle, @Nullable String str) {
        if (Build.VERSION.SDK_INT >= 18) {
            return bundle.getBinder(str);
        }
        return a.a(bundle, str);
    }

    public static void a(@NonNull Bundle bundle, @Nullable String str, @Nullable IBinder iBinder) {
        if (Build.VERSION.SDK_INT >= 18) {
            bundle.putBinder(str, iBinder);
        } else {
            a.a(bundle, str, iBinder);
        }
    }

    /* compiled from: BundleCompat.java */
    /* loaded from: classes.dex */
    static class a {

        /* renamed from: a  reason: collision with root package name */
        private static final String f755a = "BundleCompatBaseImpl";

        /* renamed from: b  reason: collision with root package name */
        private static Method f756b;

        /* renamed from: c  reason: collision with root package name */
        private static boolean f757c;

        /* renamed from: d  reason: collision with root package name */
        private static Method f758d;
        private static boolean e;

        private a() {
        }

        public static IBinder a(Bundle bundle, String str) {
            if (!f757c) {
                try {
                    f756b = Bundle.class.getMethod("getIBinder", String.class);
                    f756b.setAccessible(true);
                } catch (NoSuchMethodException e2) {
                    Log.i(f755a, "Failed to retrieve getIBinder method", e2);
                }
                f757c = true;
            }
            Method method = f756b;
            if (method != null) {
                try {
                    return (IBinder) method.invoke(bundle, str);
                } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e3) {
                    Log.i(f755a, "Failed to invoke getIBinder via reflection", e3);
                    f756b = null;
                }
            }
            return null;
        }

        public static void a(Bundle bundle, String str, IBinder iBinder) {
            if (!e) {
                try {
                    f758d = Bundle.class.getMethod("putIBinder", String.class, IBinder.class);
                    f758d.setAccessible(true);
                } catch (NoSuchMethodException e2) {
                    Log.i(f755a, "Failed to retrieve putIBinder method", e2);
                }
                e = true;
            }
            Method method = f758d;
            if (method != null) {
                try {
                    method.invoke(bundle, str, iBinder);
                } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e3) {
                    Log.i(f755a, "Failed to invoke putIBinder via reflection", e3);
                    f758d = null;
                }
            }
        }
    }
}
