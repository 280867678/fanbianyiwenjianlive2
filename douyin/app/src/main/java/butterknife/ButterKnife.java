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

    /* renamed from: a  reason: collision with root package name */
    private static final String f2565a = "ButterKnife";

    /* renamed from: b  reason: collision with root package name */
    private static boolean f2566b;
    @VisibleForTesting

    /* renamed from: c  reason: collision with root package name */
    static final Map<Class<?>, Constructor<? extends Unbinder>> f2567c = new LinkedHashMap();

    private ButterKnife() {
        throw new AssertionError("No instances.");
    }

    public static void a(boolean z) {
        f2566b = z;
    }

    @NonNull
    @UiThread
    public static Unbinder a(@NonNull Activity activity) {
        return a(activity, activity.getWindow().getDecorView());
    }

    @NonNull
    @UiThread
    public static Unbinder a(@NonNull View view) {
        return a(view, view);
    }

    @NonNull
    @UiThread
    public static Unbinder a(@NonNull Dialog dialog) {
        return a(dialog, dialog.getWindow().getDecorView());
    }

    @NonNull
    @UiThread
    public static Unbinder a(@NonNull Object obj, @NonNull Activity activity) {
        return a(obj, activity.getWindow().getDecorView());
    }

    @NonNull
    @UiThread
    public static Unbinder a(@NonNull Object obj, @NonNull Dialog dialog) {
        return a(obj, dialog.getWindow().getDecorView());
    }

    @NonNull
    @UiThread
    public static Unbinder a(@NonNull Object obj, @NonNull View view) {
        Class<?> cls = obj.getClass();
        if (f2566b) {
            Log.d(f2565a, "Looking up binding for " + cls.getName());
        }
        Constructor<? extends Unbinder> a2 = a(cls);
        if (a2 == null) {
            return Unbinder.f2568a;
        }
        try {
            return (Unbinder) a2.newInstance(obj, view);
        } catch (IllegalAccessException e) {
            throw new RuntimeException("Unable to invoke " + a2, e);
        } catch (InstantiationException e2) {
            throw new RuntimeException("Unable to invoke " + a2, e2);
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
    private static Constructor<? extends Unbinder> a(Class<?> cls) {
        Constructor<? extends Unbinder> constructor;
        Constructor<? extends Unbinder> constructor2 = f2567c.get(cls);
        if (constructor2 != null || f2567c.containsKey(cls)) {
            if (f2566b) {
                Log.d(f2565a, "HIT: Cached in binding map.");
            }
            return constructor2;
        }
        String name = cls.getName();
        if (!name.startsWith("android.") && !name.startsWith("java.") && !name.startsWith("androidx.")) {
            try {
                ClassLoader classLoader = cls.getClassLoader();
                constructor = classLoader.loadClass(name + "_ViewBinding").getConstructor(cls, View.class);
                if (f2566b) {
                    Log.d(f2565a, "HIT: Loaded binding class and constructor.");
                }
            } catch (ClassNotFoundException unused) {
                if (f2566b) {
                    Log.d(f2565a, "Not found. Trying superclass " + cls.getSuperclass().getName());
                }
                constructor = a(cls.getSuperclass());
            } catch (NoSuchMethodException e) {
                throw new RuntimeException("Unable to find binding constructor for " + name, e);
            }
            f2567c.put(cls, constructor);
            return constructor;
        } else if (!f2566b) {
            return null;
        } else {
            Log.d(f2565a, "MISS: Reached framework class. Abandoning search.");
            return null;
        }
    }
}
