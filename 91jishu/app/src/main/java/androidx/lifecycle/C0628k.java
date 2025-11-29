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
public class C0628k {

    /* renamed from: a */
    private static Map<Class<?>, Integer> f3338a = new HashMap();

    /* renamed from: b */
    private static Map<Class<?>, List<Constructor<? extends AbstractC0617d>>> f3339b = new HashMap();

    /* renamed from: a */
    private static AbstractC0617d m23943a(Constructor<? extends AbstractC0617d> constructor, Object obj) {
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
    private static Constructor<? extends AbstractC0617d> m23942b(Class<?> cls) {
        try {
            Package r0 = cls.getPackage();
            String canonicalName = cls.getCanonicalName();
            String name = r0 != null ? r0.getName() : "";
            if (!name.isEmpty()) {
                canonicalName = canonicalName.substring(name.length() + 1);
            }
            String m23941c = m23941c(canonicalName);
            if (!name.isEmpty()) {
                m23941c = name + "." + m23941c;
            }
            Constructor declaredConstructor = Class.forName(m23941c).getDeclaredConstructor(cls);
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
    public static String m23941c(String str) {
        return str.replace(".", "_") + "_LifecycleAdapter";
    }

    /* renamed from: d */
    private static int m23940d(Class<?> cls) {
        Integer num = f3338a.get(cls);
        if (num != null) {
            return num.intValue();
        }
        int m23937g = m23937g(cls);
        f3338a.put(cls, Integer.valueOf(m23937g));
        return m23937g;
    }

    /* renamed from: e */
    private static boolean m23939e(Class<?> cls) {
        return cls != null && AbstractC0622g.class.isAssignableFrom(cls);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public static AbstractC0621f m23938f(Object obj) {
        boolean z = obj instanceof AbstractC0621f;
        boolean z2 = obj instanceof AbstractC0616c;
        if (!z || !z2) {
            if (z2) {
                return new FullLifecycleObserverAdapter((AbstractC0616c) obj, null);
            }
            if (z) {
                return (AbstractC0621f) obj;
            }
            Class<?> cls = obj.getClass();
            if (m23940d(cls) != 2) {
                return new C0609x20fbdf84(obj);
            }
            List<Constructor<? extends AbstractC0617d>> list = f3339b.get(cls);
            if (list.size() == 1) {
                return new SingleGeneratedAdapterObserver(m23943a(list.get(0), obj));
            }
            AbstractC0617d[] abstractC0617dArr = new AbstractC0617d[list.size()];
            for (int i = 0; i < list.size(); i++) {
                abstractC0617dArr[i] = m23943a(list.get(i), obj);
            }
            return new C0605xb5bf9902(abstractC0617dArr);
        }
        return new FullLifecycleObserverAdapter((AbstractC0616c) obj, (AbstractC0621f) obj);
    }

    /* renamed from: g */
    private static int m23937g(Class<?> cls) {
        Class<?>[] interfaces;
        if (cls.getCanonicalName() == null) {
            return 1;
        }
        Constructor<? extends AbstractC0617d> m23942b = m23942b(cls);
        if (m23942b != null) {
            f3339b.put(cls, Collections.singletonList(m23942b));
            return 2;
        } else if (C0613b.f3319a.m23974d(cls)) {
            return 1;
        } else {
            Class<? super Object> superclass = cls.getSuperclass();
            ArrayList arrayList = null;
            if (m23939e(superclass)) {
                if (m23940d(superclass) == 1) {
                    return 1;
                }
                arrayList = new ArrayList(f3339b.get(superclass));
            }
            for (Class<?> cls2 : cls.getInterfaces()) {
                if (m23939e(cls2)) {
                    if (m23940d(cls2) == 1) {
                        return 1;
                    }
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.addAll(f3339b.get(cls2));
                }
            }
            if (arrayList == null) {
                return 1;
            }
            f3339b.put(cls, arrayList);
            return 2;
        }
    }
}
