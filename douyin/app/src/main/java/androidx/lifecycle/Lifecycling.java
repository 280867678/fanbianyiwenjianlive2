package androidx.lifecycle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.lifecycle.Lifecycle;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* loaded from: classes.dex */
public class Lifecycling {

    /* renamed from: a  reason: collision with root package name */
    private static final int f1367a = 1;

    /* renamed from: b  reason: collision with root package name */
    private static final int f1368b = 2;

    /* renamed from: c  reason: collision with root package name */
    private static Map<Class, Integer> f1369c = new HashMap();

    /* renamed from: d  reason: collision with root package name */
    private static Map<Class, List<Constructor<? extends e>>> f1370d = new HashMap();

    private Lifecycling() {
    }

    @NonNull
    @Deprecated
    static f a(Object obj) {
        final g b2 = b(obj);
        return new f() { // from class: androidx.lifecycle.Lifecycling.1
            @Override // androidx.lifecycle.g
            public void onStateChanged(@NonNull i iVar, @NonNull Lifecycle.Event event) {
                g.this.onStateChanged(iVar, event);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @NonNull
    public static g b(Object obj) {
        boolean z = obj instanceof g;
        boolean z2 = obj instanceof d;
        if (z && z2) {
            return new FullLifecycleObserverAdapter((d) obj, (g) obj);
        }
        if (z2) {
            return new FullLifecycleObserverAdapter((d) obj, null);
        }
        if (z) {
            return (g) obj;
        }
        Class<?> cls = obj.getClass();
        if (b(cls) != 2) {
            return new ReflectiveGenericLifecycleObserver(obj);
        }
        List<Constructor<? extends e>> list = f1370d.get(cls);
        if (list.size() == 1) {
            return new SingleGeneratedAdapterObserver(a(list.get(0), obj));
        }
        e[] eVarArr = new e[list.size()];
        for (int i = 0; i < list.size(); i++) {
            eVarArr[i] = a(list.get(i), obj);
        }
        return new CompositeGeneratedAdaptersObserver(eVarArr);
    }

    private static boolean c(Class<?> cls) {
        return cls != null && h.class.isAssignableFrom(cls);
    }

    private static int d(Class<?> cls) {
        Class<?>[] interfaces;
        if (cls.getCanonicalName() == null) {
            return 1;
        }
        Constructor<? extends e> a2 = a(cls);
        if (a2 != null) {
            f1370d.put(cls, Collections.singletonList(a2));
            return 2;
        } else if (b.f1376c.b(cls)) {
            return 1;
        } else {
            Class<? super Object> superclass = cls.getSuperclass();
            ArrayList arrayList = null;
            if (c(superclass)) {
                if (b((Class<?>) superclass) == 1) {
                    return 1;
                }
                arrayList = new ArrayList(f1370d.get(superclass));
            }
            for (Class<?> cls2 : cls.getInterfaces()) {
                if (c(cls2)) {
                    if (b(cls2) == 1) {
                        return 1;
                    }
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.addAll(f1370d.get(cls2));
                }
            }
            if (arrayList == null) {
                return 1;
            }
            f1370d.put(cls, arrayList);
            return 2;
        }
    }

    private static e a(Constructor<? extends e> constructor, Object obj) {
        try {
            return (e) constructor.newInstance(obj);
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        } catch (InstantiationException e2) {
            throw new RuntimeException(e2);
        } catch (InvocationTargetException e3) {
            throw new RuntimeException(e3);
        }
    }

    @Nullable
    private static Constructor<? extends e> a(Class<?> cls) {
        try {
            Package r0 = cls.getPackage();
            String canonicalName = cls.getCanonicalName();
            String name = r0 != null ? r0.getName() : "";
            if (!name.isEmpty()) {
                canonicalName = canonicalName.substring(name.length() + 1);
            }
            String a2 = a(canonicalName);
            if (!name.isEmpty()) {
                a2 = name + "." + a2;
            }
            Constructor declaredConstructor = Class.forName(a2).getDeclaredConstructor(cls);
            if (!declaredConstructor.isAccessible()) {
                declaredConstructor.setAccessible(true);
            }
            return declaredConstructor;
        } catch (ClassNotFoundException unused) {
            return null;
        } catch (NoSuchMethodException e) {
            throw new RuntimeException(e);
        }
    }

    public static String a(String str) {
        return str.replace(".", "_") + "_LifecycleAdapter";
    }

    private static int b(Class<?> cls) {
        Integer num = f1369c.get(cls);
        if (num != null) {
            return num.intValue();
        }
        int d2 = d(cls);
        f1369c.put(cls, Integer.valueOf(d2));
        return d2;
    }
}
