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
    static class C0374a {

        /* renamed from: a */
        private static final String f3131a = "BundleCompatBaseImpl";

        /* renamed from: b */
        private static Method f3132b;

        /* renamed from: c */
        private static boolean f3133c;

        /* renamed from: d */
        private static Method f3134d;

        /* renamed from: e */
        private static boolean f3135e;

        private C0374a() {
        }

        /* renamed from: a */
        public static IBinder m36136a(Bundle bundle, String str) {
            if (!f3133c) {
                try {
                    f3132b = Bundle.class.getMethod("getIBinder", String.class);
                    f3132b.setAccessible(true);
                } catch (NoSuchMethodException e) {
                    Log.i(f3131a, "Failed to retrieve getIBinder method", e);
                }
                f3133c = true;
            }
            Method method = f3132b;
            if (method != null) {
                try {
                    return (IBinder) method.invoke(bundle, str);
                } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e2) {
                    Log.i(f3131a, "Failed to invoke getIBinder via reflection", e2);
                    f3132b = null;
                }
            }
            return null;
        }

        /* renamed from: a */
        public static void m36135a(Bundle bundle, String str, IBinder iBinder) {
            if (!f3135e) {
                try {
                    f3134d = Bundle.class.getMethod("putIBinder", String.class, IBinder.class);
                    f3134d.setAccessible(true);
                } catch (NoSuchMethodException e) {
                    Log.i(f3131a, "Failed to retrieve putIBinder method", e);
                }
                f3135e = true;
            }
            Method method = f3134d;
            if (method != null) {
                try {
                    method.invoke(bundle, str, iBinder);
                } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e2) {
                    Log.i(f3131a, "Failed to invoke putIBinder via reflection", e2);
                    f3134d = null;
                }
            }
        }
    }

    private BundleCompat() {
    }

    @Nullable
    /* renamed from: a */
    public static IBinder m36138a(@NonNull Bundle bundle, @Nullable String str) {
        if (Build.VERSION.SDK_INT >= 18) {
            return bundle.getBinder(str);
        }
        return C0374a.m36136a(bundle, str);
    }

    /* renamed from: a */
    public static void m36137a(@NonNull Bundle bundle, @Nullable String str, @Nullable IBinder iBinder) {
        if (Build.VERSION.SDK_INT >= 18) {
            bundle.putBinder(str, iBinder);
        } else {
            C0374a.m36135a(bundle, str, iBinder);
        }
    }
}
