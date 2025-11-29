package android.arch.lifecycle;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: android.arch.lifecycle.h */
/* loaded from: classes.dex */
public class Lifecycling {

    /* renamed from: a */
    private static Map<Class, Integer> f74a = new HashMap();

    /* renamed from: b */
    private static Map<Class, List<Constructor<? extends GeneratedAdapter>>> f75b = new HashMap();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static GenericLifecycleObserver m26199a(Object obj) {
        if (obj instanceof FullLifecycleObserver) {
            return new FullLifecycleObserverAdapter((FullLifecycleObserver) obj);
        }
        if (obj instanceof GenericLifecycleObserver) {
            return (GenericLifecycleObserver) obj;
        }
        Class<?> cls = obj.getClass();
        if (m26196b(cls) != 2) {
            return new ReflectiveGenericLifecycleObserver(obj);
        }
        List<Constructor<? extends GeneratedAdapter>> list = f75b.get(cls);
        if (list.size() == 1) {
            return new SingleGeneratedAdapterObserver(m26197a(list.get(0), obj));
        }
        GeneratedAdapter[] bVarArr = new GeneratedAdapter[list.size()];
        for (int i = 0; i < list.size(); i++) {
            bVarArr[i] = m26197a(list.get(i), obj);
        }
        return new CompositeGeneratedAdaptersObserver(bVarArr);
    }

    /* renamed from: a */
    private static GeneratedAdapter m26197a(Constructor<? extends GeneratedAdapter> constructor, Object obj) {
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

    /* renamed from: a */
    private static Constructor<? extends GeneratedAdapter> m26200a(Class<?> cls) {
        try {
            Package r0 = cls.getPackage();
            String canonicalName = cls.getCanonicalName();
            String name = r0 != null ? r0.getName() : "";
            if (!name.isEmpty()) {
                canonicalName = canonicalName.substring(name.length() + 1);
            }
            String a = m26198a(canonicalName);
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
    private static int m26196b(Class<?> cls) {
        if (f74a.containsKey(cls)) {
            return f74a.get(cls).intValue();
        }
        int c = m26195c(cls);
        f74a.put(cls, Integer.valueOf(c));
        return c;
    }

    /* renamed from: c */
    private static int m26195c(Class<?> cls) {
        Class<?>[] interfaces;
        if (cls.getCanonicalName() == null) {
            return 1;
        }
        Constructor<? extends GeneratedAdapter> a = m26200a(cls);
        if (a != null) {
            f75b.put(cls, Collections.singletonList(a));
            return 2;
        } else if (ClassesInfoCache.f50a.m26229a(cls)) {
            return 1;
        } else {
            Class<? super Object> superclass = cls.getSuperclass();
            ArrayList arrayList = null;
            if (m26194d(superclass)) {
                if (m26196b(superclass) == 1) {
                    return 1;
                }
                arrayList = new ArrayList(f75b.get(superclass));
            }
            for (Class<?> cls2 : cls.getInterfaces()) {
                if (m26194d(cls2)) {
                    if (m26196b(cls2) == 1) {
                        return 1;
                    }
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.addAll(f75b.get(cls2));
                }
            }
            if (arrayList == null) {
                return 1;
            }
            f75b.put(cls, arrayList);
            return 2;
        }
    }

    /* renamed from: d */
    private static boolean m26194d(Class<?> cls) {
        return cls != null && LifecycleObserver.class.isAssignableFrom(cls);
    }

    /* renamed from: a */
    public static String m26198a(String str) {
        return str.replace(".", "_") + "_LifecycleAdapter";
    }
}
