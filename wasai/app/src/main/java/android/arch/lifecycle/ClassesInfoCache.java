package android.arch.lifecycle;

import android.arch.lifecycle.Lifecycle;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: android.arch.lifecycle.a */
/* loaded from: classes.dex */
class ClassesInfoCache {

    /* renamed from: a */
    static ClassesInfoCache f50a = new ClassesInfoCache();

    /* renamed from: b */
    private final Map<Class, C0013a> f51b = new HashMap();

    /* renamed from: c */
    private final Map<Class, Boolean> f52c = new HashMap();

    ClassesInfoCache() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m26229a(Class cls) {
        if (this.f52c.containsKey(cls)) {
            return this.f52c.get(cls).booleanValue();
        }
        Method[] c = m26225c(cls);
        for (Method method : c) {
            if (((OnLifecycleEvent) method.getAnnotation(OnLifecycleEvent.class)) != null) {
                m26228a(cls, c);
                return true;
            }
        }
        this.f52c.put(cls, false);
        return false;
    }

    /* renamed from: c */
    private Method[] m26225c(Class cls) {
        try {
            return cls.getDeclaredMethods();
        } catch (NoClassDefFoundError e) {
            throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public C0013a m26226b(Class cls) {
        C0013a aVar = this.f51b.get(cls);
        return aVar != null ? aVar : m26228a(cls, null);
    }

    /* renamed from: a */
    private void m26227a(Map<C0014b, Lifecycle.EnumC0015a> map, C0014b bVar, Lifecycle.EnumC0015a aVar, Class cls) {
        Lifecycle.EnumC0015a aVar2 = map.get(bVar);
        if (aVar2 != null && aVar != aVar2) {
            Method method = bVar.f56b;
            throw new IllegalArgumentException("Method " + method.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + aVar2 + ", new value " + aVar);
        } else if (aVar2 == null) {
            map.put(bVar, aVar);
        }
    }

    /* renamed from: a */
    private C0013a m26228a(Class cls, Method[] methodArr) {
        int i;
        C0013a b;
        Class superclass = cls.getSuperclass();
        HashMap hashMap = new HashMap();
        if (!(superclass == null || (b = m26226b(superclass)) == null)) {
            hashMap.putAll(b.f54b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            for (Map.Entry<C0014b, Lifecycle.EnumC0015a> entry : m26226b(cls2).f54b.entrySet()) {
                m26227a(hashMap, entry.getKey(), entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            methodArr = m26225c(cls);
        }
        boolean z = false;
        for (Method method : methodArr) {
            OnLifecycleEvent lVar = (OnLifecycleEvent) method.getAnnotation(OnLifecycleEvent.class);
            if (lVar != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i = 0;
                } else if (parameterTypes[0].isAssignableFrom(LifecycleOwner.class)) {
                    i = 1;
                } else {
                    throw new IllegalArgumentException("invalid parameter type. Must be one and instanceof LifecycleOwner");
                }
                Lifecycle.EnumC0015a a = lVar.m26192a();
                if (parameterTypes.length > 1) {
                    if (!parameterTypes[1].isAssignableFrom(Lifecycle.EnumC0015a.class)) {
                        throw new IllegalArgumentException("invalid parameter type. second arg must be an event");
                    } else if (a == Lifecycle.EnumC0015a.ON_ANY) {
                        i = 2;
                    } else {
                        throw new IllegalArgumentException("Second arg is supported only for ON_ANY value");
                    }
                }
                if (parameterTypes.length <= 2) {
                    m26227a(hashMap, new C0014b(i, method), a, cls);
                    z = true;
                } else {
                    throw new IllegalArgumentException("cannot have more than 2 params");
                }
            }
        }
        C0013a aVar = new C0013a(hashMap);
        this.f51b.put(cls, aVar);
        this.f52c.put(cls, Boolean.valueOf(z));
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ClassesInfoCache.java */
    /* renamed from: android.arch.lifecycle.a$a */
    /* loaded from: classes.dex */
    public static class C0013a {

        /* renamed from: a */
        final Map<Lifecycle.EnumC0015a, List<C0014b>> f53a = new HashMap();

        /* renamed from: b */
        final Map<C0014b, Lifecycle.EnumC0015a> f54b;

        C0013a(Map<C0014b, Lifecycle.EnumC0015a> map) {
            this.f54b = map;
            for (Map.Entry<C0014b, Lifecycle.EnumC0015a> entry : map.entrySet()) {
                Lifecycle.EnumC0015a value = entry.getValue();
                List<C0014b> list = this.f53a.get(value);
                if (list == null) {
                    list = new ArrayList<>();
                    this.f53a.put(value, list);
                }
                list.add(entry.getKey());
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public void m26224a(LifecycleOwner eVar, Lifecycle.EnumC0015a aVar, Object obj) {
            m26223a(this.f53a.get(aVar), eVar, aVar, obj);
            m26223a(this.f53a.get(Lifecycle.EnumC0015a.ON_ANY), eVar, aVar, obj);
        }

        /* renamed from: a */
        private static void m26223a(List<C0014b> list, LifecycleOwner eVar, Lifecycle.EnumC0015a aVar, Object obj) {
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    list.get(size).m26222a(eVar, aVar, obj);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ClassesInfoCache.java */
    /* renamed from: android.arch.lifecycle.a$b */
    /* loaded from: classes.dex */
    public static class C0014b {

        /* renamed from: a */
        final int f55a;

        /* renamed from: b */
        final Method f56b;

        C0014b(int i, Method method) {
            this.f55a = i;
            this.f56b = method;
            this.f56b.setAccessible(true);
        }

        /* renamed from: a */
        void m26222a(LifecycleOwner eVar, Lifecycle.EnumC0015a aVar, Object obj) {
            try {
                switch (this.f55a) {
                    case 0:
                        this.f56b.invoke(obj, new Object[0]);
                        return;
                    case 1:
                        this.f56b.invoke(obj, eVar);
                        return;
                    case 2:
                        this.f56b.invoke(obj, eVar, aVar);
                        return;
                    default:
                        return;
                }
            } catch (IllegalAccessException e) {
                throw new RuntimeException(e);
            } catch (InvocationTargetException e2) {
                throw new RuntimeException("Failed to call observer method", e2.getCause());
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            C0014b bVar = (C0014b) obj;
            return this.f55a == bVar.f55a && this.f56b.getName().equals(bVar.f56b.getName());
        }

        public int hashCode() {
            return (this.f55a * 31) + this.f56b.getName().hashCode();
        }
    }
}
