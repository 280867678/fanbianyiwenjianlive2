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
    static ClassesInfoCache f6973a = new ClassesInfoCache();

    /* renamed from: b */
    private static final int f6974b = 0;

    /* renamed from: c */
    private static final int f6975c = 1;

    /* renamed from: d */
    private static final int f6976d = 2;

    /* renamed from: e */
    private final Map<Class, C0808a> f6977e = new HashMap();

    /* renamed from: f */
    private final Map<Class, Boolean> f6978f = new HashMap();

    ClassesInfoCache() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m37174a(Class cls) {
        Boolean bool = this.f6978f.get(cls);
        if (bool != null) {
            return bool.booleanValue();
        }
        Method[] c = m37170c(cls);
        for (Method method : c) {
            if (((OnLifecycleEvent) method.getAnnotation(OnLifecycleEvent.class)) != null) {
                m37173a(cls, c);
                return true;
            }
        }
        this.f6978f.put(cls, false);
        return false;
    }

    /* renamed from: c */
    private Method[] m37170c(Class cls) {
        try {
            return cls.getDeclaredMethods();
        } catch (NoClassDefFoundError e) {
            throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public C0808a m37171b(Class cls) {
        C0808a aVar = this.f6977e.get(cls);
        return aVar != null ? aVar : m37173a(cls, null);
    }

    /* renamed from: a */
    private void m37172a(Map<C0809b, Lifecycle.Event> map, C0809b bVar, Lifecycle.Event event, Class cls) {
        Lifecycle.Event event2 = map.get(bVar);
        if (event2 != null && event != event2) {
            Method method = bVar.f6982b;
            throw new IllegalArgumentException("Method " + method.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + event2 + ", new value " + event);
        } else if (event2 == null) {
            map.put(bVar, event);
        }
    }

    /* renamed from: a */
    private C0808a m37173a(Class cls, @Nullable Method[] methodArr) {
        int i;
        C0808a b;
        Class superclass = cls.getSuperclass();
        HashMap hashMap = new HashMap();
        if (!(superclass == null || (b = m37171b(superclass)) == null)) {
            hashMap.putAll(b.f6980b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            for (Map.Entry<C0809b, Lifecycle.Event> entry : m37171b(cls2).f6980b.entrySet()) {
                m37172a(hashMap, entry.getKey(), entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            methodArr = m37170c(cls);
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
                    m37172a(hashMap, new C0809b(i, method), value, cls);
                    z = true;
                } else {
                    throw new IllegalArgumentException("cannot have more than 2 params");
                }
            }
        }
        C0808a aVar = new C0808a(hashMap);
        this.f6977e.put(cls, aVar);
        this.f6978f.put(cls, Boolean.valueOf(z));
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ClassesInfoCache.java */
    /* renamed from: androidx.lifecycle.b$a */
    /* loaded from: classes.dex */
    public static class C0808a {

        /* renamed from: a */
        final Map<Lifecycle.Event, List<C0809b>> f6979a = new HashMap();

        /* renamed from: b */
        final Map<C0809b, Lifecycle.Event> f6980b;

        C0808a(Map<C0809b, Lifecycle.Event> map) {
            this.f6980b = map;
            for (Map.Entry<C0809b, Lifecycle.Event> entry : map.entrySet()) {
                Lifecycle.Event value = entry.getValue();
                List<C0809b> list = this.f6979a.get(value);
                if (list == null) {
                    list = new ArrayList<>();
                    this.f6979a.put(value, list);
                }
                list.add(entry.getKey());
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public void m37169a(LifecycleOwner iVar, Lifecycle.Event event, Object obj) {
            m37168a(this.f6979a.get(event), iVar, event, obj);
            m37168a(this.f6979a.get(Lifecycle.Event.ON_ANY), iVar, event, obj);
        }

        /* renamed from: a */
        private static void m37168a(List<C0809b> list, LifecycleOwner iVar, Lifecycle.Event event, Object obj) {
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    list.get(size).m37167a(iVar, event, obj);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ClassesInfoCache.java */
    /* renamed from: androidx.lifecycle.b$b */
    /* loaded from: classes.dex */
    public static class C0809b {

        /* renamed from: a */
        final int f6981a;

        /* renamed from: b */
        final Method f6982b;

        C0809b(int i, Method method) {
            this.f6981a = i;
            this.f6982b = method;
            this.f6982b.setAccessible(true);
        }

        /* renamed from: a */
        void m37167a(LifecycleOwner iVar, Lifecycle.Event event, Object obj) {
            try {
                switch (this.f6981a) {
                    case 0:
                        this.f6982b.invoke(obj, new Object[0]);
                        return;
                    case 1:
                        this.f6982b.invoke(obj, iVar);
                        return;
                    case 2:
                        this.f6982b.invoke(obj, iVar, event);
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
            C0809b bVar = (C0809b) obj;
            return this.f6981a == bVar.f6981a && this.f6982b.getName().equals(bVar.f6982b.getName());
        }

        public int hashCode() {
            return (this.f6981a * 31) + this.f6982b.getName().hashCode();
        }
    }
}
