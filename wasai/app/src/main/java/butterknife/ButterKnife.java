package butterknife;

import android.app.Activity;
import android.util.Log;
import android.view.View;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class ButterKnife {

    /* renamed from: a */
    static final Map<Class<?>, Constructor<? extends Unbinder>> f4396a = new LinkedHashMap();

    /* renamed from: b */
    private static boolean f4397b = false;

    /* loaded from: classes.dex */
    public interface Action<T extends View> {
    }

    /* loaded from: classes.dex */
    public interface Setter<T extends View, V> {
    }

    private ButterKnife() {
        throw new AssertionError("No instances.");
    }

    /* renamed from: a */
    public static Unbinder m21584a(Activity activity) {
        return m21581b(activity, activity.getWindow().getDecorView());
    }

    /* renamed from: a */
    public static Unbinder m21582a(Object obj, View view) {
        return m21581b(obj, view);
    }

    /* renamed from: b */
    private static Unbinder m21581b(Object obj, View view) {
        Class<?> cls = obj.getClass();
        if (f4397b) {
            Log.d("ButterKnife", "Looking up binding for " + cls.getName());
        }
        Constructor<? extends Unbinder> a = m21583a(cls);
        if (a == null) {
            return Unbinder.f4409a;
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

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    private static Constructor<? extends Unbinder> m21583a(Class<?> cls) {
        Constructor<? extends Unbinder> constructor;
        Constructor<? extends Unbinder> constructor2 = f4396a.get(cls);
        if (constructor2 != null) {
            if (f4397b) {
                Log.d("ButterKnife", "HIT: Cached in binding map.");
            }
            return constructor2;
        }
        String name = cls.getName();
        if (!name.startsWith("android.") && !name.startsWith("java.")) {
            try {
                constructor = Class.forName(name + "_ViewBinding").getConstructor(cls, View.class);
                if (f4397b) {
                    Log.d("ButterKnife", "HIT: Loaded binding class and constructor.");
                }
            } catch (ClassNotFoundException unused) {
                if (f4397b) {
                    Log.d("ButterKnife", "Not found. Trying superclass " + cls.getSuperclass().getName());
                }
                constructor = m21583a(cls.getSuperclass());
            } catch (NoSuchMethodException e) {
                throw new RuntimeException("Unable to find binding constructor for " + name, e);
            }
            f4396a.put(cls, constructor);
            return constructor;
        } else if (!f4397b) {
            return null;
        } else {
            Log.d("ButterKnife", "MISS: Reached framework class. Abandoning search.");
            return null;
        }
    }
}
