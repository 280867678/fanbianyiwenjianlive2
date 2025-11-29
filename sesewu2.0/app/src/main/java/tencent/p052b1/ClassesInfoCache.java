package tencent.p052b1;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p052b1.Lifecycle;
import tencent.p583s1.outline;

/* renamed from: tencent.b1.a */
/* loaded from: classes.dex */
public final class ClassesInfoCache {

    /* renamed from: c */
    public static ClassesInfoCache f5689c = new ClassesInfoCache();

    /* renamed from: a */
    public final Map<Class<?>, C0981a> f5690a = new HashMap();

    /* renamed from: b */
    public final Map<Class<?>, Boolean> f5691b = new HashMap();

    /* compiled from: ClassesInfoCache.java */
    /* renamed from: tencent.b1.a$a */
    /* loaded from: classes.dex */
    public static class C0981a {

        /* renamed from: a */
        public final Map<Lifecycle.EnumC0983a, List<C0982b>> f5692a = new HashMap();

        /* renamed from: b */
        public final Map<C0982b, Lifecycle.EnumC0983a> f5693b;

        public C0981a(Map<C0982b, Lifecycle.EnumC0983a> map) {
            this.f5693b = map;
            for (Map.Entry<C0982b, Lifecycle.EnumC0983a> entry : map.entrySet()) {
                Lifecycle.EnumC0983a value = entry.getValue();
                List<C0982b> list = this.f5692a.get(value);
                if (list == null) {
                    list = new ArrayList<>();
                    this.f5692a.put(value, list);
                }
                list.add(entry.getKey());
            }
        }

        /* renamed from: a */
        public static void m9818a(List<C0982b> list, LifecycleOwner gVar, Lifecycle.EnumC0983a aVar, Object obj) {
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    C0982b bVar = list.get(size);
                    Objects.requireNonNull(bVar);
                    try {
                        int i = bVar.f5694a;
                        if (i == 0) {
                            bVar.f5695b.invoke(obj, new Object[0]);
                        } else if (i == 1) {
                            bVar.f5695b.invoke(obj, gVar);
                        } else if (i == 2) {
                            bVar.f5695b.invoke(obj, gVar, aVar);
                        }
                    } catch (IllegalAccessException e) {
                        throw new RuntimeException(e);
                    } catch (InvocationTargetException e2) {
                        throw new RuntimeException("Failed to call observer method", e2.getCause());
                    }
                }
            }
        }
    }

    /* compiled from: ClassesInfoCache.java */
    /* renamed from: tencent.b1.a$b */
    /* loaded from: classes.dex */
    public static final class C0982b {

        /* renamed from: a */
        public final int f5694a;

        /* renamed from: b */
        public final Method f5695b;

        public C0982b(int i, Method method) {
            this.f5694a = i;
            this.f5695b = method;
            method.setAccessible(true);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0982b)) {
                return false;
            }
            C0982b bVar = (C0982b) obj;
            return this.f5694a == bVar.f5694a && this.f5695b.getName().equals(bVar.f5695b.getName());
        }

        public int hashCode() {
            return this.f5695b.getName().hashCode() + (this.f5694a * 31);
        }
    }

    /* renamed from: a */
    public final C0981a m9821a(Class<?> cls, Method[] methodArr) {
        int i;
        C0981a b;
        Class<?> superclass = cls.getSuperclass();
        HashMap hashMap = new HashMap();
        if (!(superclass == null || (b = m9820b(superclass)) == null)) {
            hashMap.putAll(b.f5693b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            for (Map.Entry<C0982b, Lifecycle.EnumC0983a> entry : m9820b(cls2).f5693b.entrySet()) {
                m9819c(hashMap, entry.getKey(), entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            try {
                methodArr = cls.getDeclaredMethods();
            } catch (NoClassDefFoundError e) {
                throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e);
            }
        }
        boolean z = false;
        for (Method method : methodArr) {
            OnLifecycleEvent nVar = (OnLifecycleEvent) method.getAnnotation(OnLifecycleEvent.class);
            if (nVar != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i = 0;
                } else if (parameterTypes[0].isAssignableFrom(LifecycleOwner.class)) {
                    i = 1;
                } else {
                    throw new IllegalArgumentException("invalid parameter type. Must be one and instanceof LifecycleOwner");
                }
                Lifecycle.EnumC0983a value = nVar.value();
                if (parameterTypes.length > 1) {
                    if (!parameterTypes[1].isAssignableFrom(Lifecycle.EnumC0983a.class)) {
                        throw new IllegalArgumentException("invalid parameter type. second arg must be an event");
                    } else if (value == Lifecycle.EnumC0983a.ON_ANY) {
                        i = 2;
                    } else {
                        throw new IllegalArgumentException("Second arg is supported only for ON_ANY value");
                    }
                }
                if (parameterTypes.length <= 2) {
                    m9819c(hashMap, new C0982b(i, method), value, cls);
                    z = true;
                } else {
                    throw new IllegalArgumentException("cannot have more than 2 params");
                }
            }
        }
        C0981a aVar = new C0981a(hashMap);
        this.f5690a.put(cls, aVar);
        this.f5691b.put(cls, Boolean.valueOf(z));
        return aVar;
    }

    /* renamed from: b */
    public C0981a m9820b(Class<?> cls) {
        C0981a aVar = this.f5690a.get(cls);
        return aVar != null ? aVar : m9821a(cls, null);
    }

    /* renamed from: c */
    public final void m9819c(Map<C0982b, Lifecycle.EnumC0983a> map, C0982b bVar, Lifecycle.EnumC0983a aVar, Class<?> cls) {
        Lifecycle.EnumC0983a aVar2 = map.get(bVar);
        if (aVar2 != null && aVar != aVar2) {
            Method method = bVar.f5695b;
            StringBuilder T = outline.m3646T("Method ");
            T.append(method.getName());
            T.append(" in ");
            T.append(cls.getName());
            T.append(" already declared with different @OnLifecycleEvent value: previous value ");
            T.append(aVar2);
            T.append(", new value ");
            T.append(aVar);
            throw new IllegalArgumentException(T.toString());
        } else if (aVar2 == null) {
            map.put(bVar, aVar);
        }
    }
}
