package androidx.lifecycle;

import androidx.annotation.Nullable;
import androidx.lifecycle.Lifecycle;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: androidx.lifecycle.b */
/* loaded from: classes.dex */
class ClassesInfoCache {

    /* renamed from: a */
    static ClassesInfoCache f5518a = new ClassesInfoCache();

    /* renamed from: b */
    private static final int f5519b = 0;

    /* renamed from: c */
    private static final int f5520c = 1;

    /* renamed from: d */
    private static final int f5521d = 2;

    /* renamed from: e */
    private final Map<Class, C0673a> f5522e = new HashMap();

    /* renamed from: f */
    private final Map<Class, Boolean> f5523f = new HashMap();

    ClassesInfoCache() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m33494a(Class cls) {
        Boolean bool = this.f5523f.get(cls);
        if (bool != null) {
            return bool.booleanValue();
        }
        Method[] c = m33490c(cls);
        for (Method method : c) {
            if (((OnLifecycleEvent) method.getAnnotation(OnLifecycleEvent.class)) != null) {
                m33493a(cls, c);
                return true;
            }
        }
        this.f5523f.put(cls, false);
        return false;
    }

    /* renamed from: c */
    private Method[] m33490c(Class cls) {
        try {
            return cls.getDeclaredMethods();
        } catch (NoClassDefFoundError e) {
            throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public C0673a m33491b(Class cls) {
        C0673a aVar = this.f5522e.get(cls);
        return aVar != null ? aVar : m33493a(cls, null);
    }

    /* renamed from: a */
    private void m33492a(Map<C0674b, Lifecycle.Event> map, C0674b bVar, Lifecycle.Event event, Class cls) {
        Lifecycle.Event event2 = map.get(bVar);
        if (event2 != null && event != event2) {
            Method method = bVar.f5527b;
            throw new IllegalArgumentException("Method " + method.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + event2 + ", new value " + event);
        } else if (event2 == null) {
            map.put(bVar, event);
        }
    }

    /* renamed from: a */
    private C0673a m33493a(Class cls, @Nullable Method[] methodArr) {
        int i;
        C0673a b;
        Class superclass = cls.getSuperclass();
        HashMap hashMap = new HashMap();
        if (!(superclass == null || (b = m33491b(superclass)) == null)) {
            hashMap.putAll(b.f5525b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            for (Map.Entry<C0674b, Lifecycle.Event> entry : m33491b(cls2).f5525b.entrySet()) {
                m33492a(hashMap, entry.getKey(), entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            methodArr = m33490c(cls);
        }
        boolean z = false;
        for (Method method : methodArr) {
            OnLifecycleEvent onLifecycleEvent = (OnLifecycleEvent) method.getAnnotation(OnLifecycleEvent.class);
            if (onLifecycleEvent != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i = 0;
                } else if (parameterTypes[0].isAssignableFrom(LifecycleOwner.class)) {
                    i = 1;
                } else {
                    throw new IllegalArgumentException("invalid parameter type. Must be one and instanceof LifecycleOwner");
                }
                Lifecycle.Event value = onLifecycleEvent.value();
                if (parameterTypes.length > 1) {
                    if (!parameterTypes[1].isAssignableFrom(Lifecycle.Event.class)) {
                        throw new IllegalArgumentException("invalid parameter type. second arg must be an event");
                    } else if (value == Lifecycle.Event.ON_ANY) {
                        i = 2;
                    } else {
                        throw new IllegalArgumentException("Second arg is supported only for ON_ANY value");
                    }
                }
                if (parameterTypes.length <= 2) {
                    m33492a(hashMap, new C0674b(i, method), value, cls);
                    z = true;
                } else {
                    throw new IllegalArgumentException("cannot have more than 2 params");
                }
            }
        }
        C0673a aVar = new C0673a(hashMap);
        this.f5522e.put(cls, aVar);
        this.f5523f.put(cls, Boolean.valueOf(z));
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ClassesInfoCache.java */
    /* renamed from: androidx.lifecycle.b$a */
    /* loaded from: classes.dex */
    public static class C0673a {

        /* renamed from: a */
        final Map<Lifecycle.Event, List<C0674b>> f5524a = new HashMap();

        /* renamed from: b */
        final Map<C0674b, Lifecycle.Event> f5525b;

        C0673a(Map<C0674b, Lifecycle.Event> map) {
            this.f5525b = map;
            for (Map.Entry<C0674b, Lifecycle.Event> entry : map.entrySet()) {
                Lifecycle.Event value = entry.getValue();
                List<C0674b> list = this.f5524a.get(value);
                if (list == null) {
                    list = new ArrayList<>();
                    this.f5524a.put(value, list);
                }
                list.add(entry.getKey());
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public void m33489a(LifecycleOwner kVar, Lifecycle.Event event, Object obj) {
            m33488a(this.f5524a.get(event), kVar, event, obj);
            m33488a(this.f5524a.get(Lifecycle.Event.ON_ANY), kVar, event, obj);
        }

        /* renamed from: a */
        private static void m33488a(List<C0674b> list, LifecycleOwner kVar, Lifecycle.Event event, Object obj) {
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    list.get(size).m33487a(kVar, event, obj);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ClassesInfoCache.java */
    /* renamed from: androidx.lifecycle.b$b */
    /* loaded from: classes.dex */
    public static class C0674b {

        /* renamed from: a */
        final int f5526a;

        /* renamed from: b */
        final Method f5527b;

        C0674b(int i, Method method) {
            this.f5526a = i;
            this.f5527b = method;
            this.f5527b.setAccessible(true);
        }

        /* renamed from: a */
        void m33487a(LifecycleOwner kVar, Lifecycle.Event event, Object obj) {
            try {
                switch (this.f5526a) {
                    case 0:
                        this.f5527b.invoke(obj, new Object[0]);
                        return;
                    case 1:
                        this.f5527b.invoke(obj, kVar);
                        return;
                    case 2:
                        this.f5527b.invoke(obj, kVar, event);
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
            C0674b bVar = (C0674b) obj;
            return this.f5526a == bVar.f5526a && this.f5527b.getName().equals(bVar.f5527b.getName());
        }

        public int hashCode() {
            return (this.f5526a * 31) + this.f5527b.getName().hashCode();
        }
    }
}
