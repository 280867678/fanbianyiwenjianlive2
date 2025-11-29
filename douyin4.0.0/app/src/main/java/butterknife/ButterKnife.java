package butterknife;

import android.app.Activity;
import android.app.Dialog;
import android.util.Log;
import android.view.View;
import androidx.annotation.CheckResult;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.UiThread;
import androidx.annotation.VisibleForTesting;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class ButterKnife {
    @VisibleForTesting

    /* renamed from: a */
    static final Map<Class<?>, Constructor<? extends Unbinder>> f10074a = new LinkedHashMap();

    /* renamed from: b */
    private static final String f10075b = "ButterKnife";

    /* renamed from: c */
    private static boolean f10076c;

    private ButterKnife() {
        throw new AssertionError("No instances.");
    }

    /* renamed from: a */
    public static void m34322a(boolean z) {
        f10076c = z;
    }

    @NonNull
    @UiThread
    /* renamed from: a */
    public static Unbinder m34329a(@NonNull Activity activity) {
        return m34323a(activity, activity.getWindow().getDecorView());
    }

    @NonNull
    @UiThread
    /* renamed from: a */
    public static Unbinder m34327a(@NonNull View view) {
        return m34323a(view, view);
    }

    @NonNull
    @UiThread
    /* renamed from: a */
    public static Unbinder m34328a(@NonNull Dialog dialog) {
        return m34323a(dialog, dialog.getWindow().getDecorView());
    }

    @NonNull
    @UiThread
    /* renamed from: a */
    public static Unbinder m34325a(@NonNull Object obj, @NonNull Activity activity) {
        return m34323a(obj, activity.getWindow().getDecorView());
    }

    @NonNull
    @UiThread
    /* renamed from: a */
    public static Unbinder m34324a(@NonNull Object obj, @NonNull Dialog dialog) {
        return m34323a(obj, dialog.getWindow().getDecorView());
    }

    @NonNull
    @UiThread
    /* renamed from: a */
    public static Unbinder m34323a(@NonNull Object obj, @NonNull View view) {
        Class<?> cls = obj.getClass();
        if (f10076c) {
            Log.d(f10075b, "Looking up binding for " + cls.getName());
        }
        Constructor<? extends Unbinder> a = m34326a(cls);
        if (a == null) {
            return Unbinder.f10080a;
        }
        try {
            return (Unbinder) a.newInstance(obj, view);
        } catch (IllegalAccessException e) {
            throw new RuntimeException("Unable to invoke " + a, e);
        } catch (InstantiationException e2) {
            throw new RuntimeException("Unable to invoke " + a, e2);
        } catch (InvocationTargetException e3) {
            Throwable cause = e3.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            } else if (cause instanceof Error) {
                throw ((Error) cause);
            } else {
                throw new RuntimeException("Unable to create binding instance.", cause);
            }
        }
    }

    @Nullable
    @CheckResult
    @UiThread
    /* renamed from: a */
    private static Constructor<? extends Unbinder> m34326a(Class<?> cls) {
        Constructor<? extends Unbinder> constructor;
        Constructor<? extends Unbinder> constructor2 = f10074a.get(cls);
        if (constructor2 != null || f10074a.containsKey(cls)) {
            if (f10076c) {
                Log.d(f10075b, "HIT: Cached in binding map.");
            }
            return constructor2;
        }
        String name = cls.getName();
        if (!name.startsWith("android.") && !name.startsWith("java.") && !name.startsWith("androidx.")) {
            try {
                ClassLoader classLoader = cls.getClassLoader();
                constructor = classLoader.loadClass(name + "_ViewBinding").getConstructor(cls, View.class);
                if (f10076c) {
                    Log.d(f10075b, "HIT: Loaded binding class and constructor.");
                }
            } catch (ClassNotFoundException unused) {
                if (f10076c) {
                    Log.d(f10075b, "Not found. Trying superclass " + cls.getSuperclass().getName());
                }
                constructor = m34326a(cls.getSuperclass());
            } catch (NoSuchMethodException e) {
                throw new RuntimeException("Unable to find binding constructor for " + name, e);
            }
            f10074a.put(cls, constructor);
            return constructor;
        } else if (!f10076c) {
            return null;
        } else {
            Log.d(f10075b, "MISS: Reached framework class. Abandoning search.");
            return null;
        }
    }
}
