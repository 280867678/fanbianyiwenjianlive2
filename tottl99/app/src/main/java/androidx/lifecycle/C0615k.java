package androidx.lifecycle;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: androidx.lifecycle.k */
/* loaded from: classes.dex */
public class C0615k {

    /* renamed from: a */
    private static Map<Class<?>, Integer> f3337a = new HashMap();

    /* renamed from: b */
    private static Map<Class<?>, List<Constructor<? extends AbstractC0604d>>> f3338b = new HashMap();

    /* renamed from: a */
    private static AbstractC0604d m3293a(Constructor<? extends AbstractC0604d> constructor, Object obj) {
        try {
            return constructor.newInstance(obj);
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        } catch (InstantiationException e2) {
            throw new RuntimeException(e2);
        } catch (InvocationTargetException e3) {
            throw new RuntimeException(e3);
        }
    }

    /* renamed from: b */
    private static Constructor<? extends AbstractC0604d> m3294b(Class<?> cls) {
        try {
            Package r0 = cls.getPackage();
            String canonicalName = cls.getCanonicalName();
            String name = r0 != null ? r0.getName() : "";
            if (!name.isEmpty()) {
                canonicalName = canonicalName.substring(name.length() + 1);
            }
            String m3295c = m3295c(canonicalName);
            if (!name.isEmpty()) {
                m3295c = name + "." + m3295c;
            }
            Constructor declaredConstructor = Class.forName(m3295c).getDeclaredConstructor(cls);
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

    /* renamed from: c */
    public static String m3295c(String str) {
        return str.replace(".", "_") + "_LifecycleAdapter";
    }

    /* renamed from: d */
    private static int m3296d(Class<?> cls) {
        Integer num = f3337a.get(cls);
        if (num != null) {
            return num.intValue();
        }
        int m3299g = m3299g(cls);
        f3337a.put(cls, Integer.valueOf(m3299g));
        return m3299g;
    }

    /* renamed from: e */
    private static boolean m3297e(Class<?> cls) {
        return cls != null && AbstractC0609g.class.isAssignableFrom(cls);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public static AbstractC0608f m3298f(Object obj) {
        boolean z = obj instanceof AbstractC0608f;
        boolean z2 = obj instanceof AbstractC0603c;
        if (!z || !z2) {
            if (z2) {
                return new FullLifecycleObserverAdapter((AbstractC0603c) obj, null);
            }
            if (z) {
                return (AbstractC0608f) obj;
            }
            Class<?> cls = obj.getClass();
            if (m3296d(cls) != 2) {
                return new C7846x20fbdf84(obj);
            }
            List<Constructor<? extends AbstractC0604d>> list = f3338b.get(cls);
            if (list.size() == 1) {
                return new SingleGeneratedAdapterObserver(m3293a(list.get(0), obj));
            }
            AbstractC0604d[] abstractC0604dArr = new AbstractC0604d[list.size()];
            for (int i = 0; i < list.size(); i++) {
                abstractC0604dArr[i] = m3293a(list.get(i), obj);
            }
            return new C7845xb5bf9902(abstractC0604dArr);
        }
        return new FullLifecycleObserverAdapter((AbstractC0603c) obj, (AbstractC0608f) obj);
    }

    /* renamed from: g */
    private static int m3299g(Class<?> cls) {
        Class<?>[] interfaces;
        if (cls.getCanonicalName() == null) {
            return 1;
        }
        Constructor<? extends AbstractC0604d> m3294b = m3294b(cls);
        if (m3294b != null) {
            f3338b.put(cls, Collections.singletonList(m3294b));
            return 2;
        } else if (C0600b.f3318a.mo3566d(cls)) {
            return 1;
        } else {
            Class<? super Object> superclass = cls.getSuperclass();
            ArrayList arrayList = null;
            if (m3297e(superclass)) {
                if (m3296d(superclass) == 1) {
                    return 1;
                }
                arrayList = new ArrayList(f3338b.get(superclass));
            }
            for (Class<?> cls2 : cls.getInterfaces()) {
                if (m3297e(cls2)) {
                    if (m3296d(cls2) == 1) {
                        return 1;
                    }
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.addAll(f3338b.get(cls2));
                }
            }
            if (arrayList == null) {
                return 1;
            }
            f3338b.put(cls, arrayList);
            return 2;
        }
    }
}
