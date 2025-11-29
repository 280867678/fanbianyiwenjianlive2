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
    static final Map<Class<?>, Constructor<? extends Unbinder>> f8550a = new LinkedHashMap();

    /* renamed from: b */
    private static final String f8551b = "ButterKnife";

    /* renamed from: c */
    private static boolean f8552c;

    private ButterKnife() {
        throw new AssertionError("No instances.");
    }

    /* renamed from: a */
    public static void m30465a(boolean z) {
        f8552c = z;
    }

    @NonNull
    @UiThread
    /* renamed from: a */
    public static Unbinder m30472a(@NonNull Activity activity) {
        return m30466a(activity, activity.getWindow().getDecorView());
    }

    @NonNull
    @UiThread
    /* renamed from: a */
    public static Unbinder m30470a(@NonNull View view) {
        return m30466a(view, view);
    }

    @NonNull
    @UiThread
    /* renamed from: a */
    public static Unbinder m30471a(@NonNull Dialog dialog) {
        return m30466a(dialog, dialog.getWindow().getDecorView());
    }

    @NonNull
    @UiThread
    /* renamed from: a */
    public static Unbinder m30468a(@NonNull Object obj, @NonNull Activity activity) {
        return m30466a(obj, activity.getWindow().getDecorView());
    }

    @NonNull
    @UiThread
    /* renamed from: a */
    public static Unbinder m30467a(@NonNull Object obj, @NonNull Dialog dialog) {
        return m30466a(obj, dialog.getWindow().getDecorView());
    }

    @NonNull
    @UiThread
    /* renamed from: a */
    public static Unbinder m30466a(@NonNull Object obj, @NonNull View view) {
        Class<?> cls = obj.getClass();
        if (f8552c) {
            Log.d(f8551b, "Looking up binding for " + cls.getName());
        }
        Constructor<? extends Unbinder> a = m30469a(cls);
        if (a == null) {
            return Unbinder.f8556a;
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
    private static Constructor<? extends Unbinder> m30469a(Class<?> cls) {
        Constructor<? extends Unbinder> constructor;
        Constructor<? extends Unbinder> constructor2 = f8550a.get(cls);
        if (constructor2 != null || f8550a.containsKey(cls)) {
            if (f8552c) {
                Log.d(f8551b, "HIT: Cached in binding map.");
            }
            return constructor2;
        }
        String name = cls.getName();
        if (!name.startsWith("android.") && !name.startsWith("java.") && !name.startsWith("androidx.")) {
            try {
                ClassLoader classLoader = cls.getClassLoader();
                constructor = classLoader.loadClass(name + "_ViewBinding").getConstructor(cls, View.class);
                if (f8552c) {
                    Log.d(f8551b, "HIT: Loaded binding class and constructor.");
                }
            } catch (ClassNotFoundException unused) {
                if (f8552c) {
                    Log.d(f8551b, "Not found. Trying superclass " + cls.getSuperclass().getName());
                }
                constructor = m30469a(cls.getSuperclass());
            } catch (NoSuchMethodException e) {
                throw new RuntimeException("Unable to find binding constructor for " + name, e);
            }
            f8550a.put(cls, constructor);
            return constructor;
        } else if (!f8552c) {
            return null;
        } else {
            Log.d(f8551b, "MISS: Reached framework class. Abandoning search.");
            return null;
        }
    }
}
