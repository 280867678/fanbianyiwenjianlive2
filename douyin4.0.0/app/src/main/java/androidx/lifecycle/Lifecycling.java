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
/* renamed from: androidx.lifecycle.l */
/* loaded from: classes.dex */
public class Lifecycling {

    /* renamed from: a */
    private static final int f6997a = 1;

    /* renamed from: b */
    private static final int f6998b = 2;

    /* renamed from: c */
    private static Map<Class, Integer> f6999c = new HashMap();

    /* renamed from: d */
    private static Map<Class, List<Constructor<? extends GeneratedAdapter>>> f7000d = new HashMap();

    @NonNull
    @Deprecated
    /* renamed from: a */
    static GenericLifecycleObserver m37137a(Object obj) {
        final LifecycleEventObserver b = m37133b(obj);
        return new GenericLifecycleObserver() { // from class: androidx.lifecycle.Lifecycling$1
            @Override // androidx.lifecycle.LifecycleEventObserver
            public void onStateChanged(@NonNull LifecycleOwner iVar, @NonNull Lifecycle.Event event) {
                LifecycleEventObserver.this.onStateChanged(iVar, event);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @NonNull
    /* renamed from: b */
    public static LifecycleEventObserver m37133b(Object obj) {
        boolean z = obj instanceof LifecycleEventObserver;
        boolean z2 = obj instanceof FullLifecycleObserver;
        if (z && z2) {
            return new FullLifecycleObserverAdapter((FullLifecycleObserver) obj, (LifecycleEventObserver) obj);
        }
        if (z2) {
            return new FullLifecycleObserverAdapter((FullLifecycleObserver) obj, null);
        }
        if (z) {
            return (LifecycleEventObserver) obj;
        }
        Class<?> cls = obj.getClass();
        if (m37134b(cls) != 2) {
            return new ReflectiveGenericLifecycleObserver(obj);
        }
        List<Constructor<? extends GeneratedAdapter>> list = f7000d.get(cls);
        if (list.size() == 1) {
            return new SingleGeneratedAdapterObserver(m37135a(list.get(0), obj));
        }
        GeneratedAdapter[] eVarArr = new GeneratedAdapter[list.size()];
        for (int i = 0; i < list.size(); i++) {
            eVarArr[i] = m37135a(list.get(i), obj);
        }
        return new CompositeGeneratedAdaptersObserver(eVarArr);
    }

    /* renamed from: a */
    private static GeneratedAdapter m37135a(Constructor<? extends GeneratedAdapter> constructor, Object obj) {
        try {
            return (GeneratedAdapter) constructor.newInstance(obj);
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        } catch (InstantiationException e2) {
            throw new RuntimeException(e2);
        } catch (InvocationTargetException e3) {
            throw new RuntimeException(e3);
        }
    }

    @Nullable
    /* renamed from: a */
    private static Constructor<? extends GeneratedAdapter> m37138a(Class<?> cls) {
        try {
            Package r0 = cls.getPackage();
            String canonicalName = cls.getCanonicalName();
            String name = r0 != null ? r0.getName() : "";
            if (!name.isEmpty()) {
                canonicalName = canonicalName.substring(name.length() + 1);
            }
            String a = m37136a(canonicalName);
            if (!name.isEmpty()) {
                a = name + "." + a;
            }
            Constructor declaredConstructor = Class.forName(a).getDeclaredConstructor(cls);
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

    /* renamed from: b */
    private static int m37134b(Class<?> cls) {
        Integer num = f6999c.get(cls);
        if (num != null) {
            return num.intValue();
        }
        int c = m37132c(cls);
        f6999c.put(cls, Integer.valueOf(c));
        return c;
    }

    /* renamed from: c */
    private static int m37132c(Class<?> cls) {
        Class<?>[] interfaces;
        if (cls.getCanonicalName() == null) {
            return 1;
        }
        Constructor<? extends GeneratedAdapter> a = m37138a(cls);
        if (a != null) {
            f7000d.put(cls, Collections.singletonList(a));
            return 2;
        } else if (ClassesInfoCache.f6973a.m37174a(cls)) {
            return 1;
        } else {
            Class<? super Object> superclass = cls.getSuperclass();
            ArrayList arrayList = null;
            if (m37131d(superclass)) {
                if (m37134b((Class<?>) superclass) == 1) {
                    return 1;
                }
                arrayList = new ArrayList(f7000d.get(superclass));
            }
            for (Class<?> cls2 : cls.getInterfaces()) {
                if (m37131d(cls2)) {
                    if (m37134b(cls2) == 1) {
                        return 1;
                    }
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.addAll(f7000d.get(cls2));
                }
            }
            if (arrayList == null) {
                return 1;
            }
            f7000d.put(cls, arrayList);
            return 2;
        }
    }

    /* renamed from: d */
    private static boolean m37131d(Class<?> cls) {
        return cls != null && LifecycleObserver.class.isAssignableFrom(cls);
    }

    /* renamed from: a */
    public static String m37136a(String str) {
        return str.replace(".", "_") + "_LifecycleAdapter";
    }

    private Lifecycling() {
    }
}
