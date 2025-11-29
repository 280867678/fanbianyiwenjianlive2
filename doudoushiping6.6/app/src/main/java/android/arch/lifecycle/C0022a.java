package android.arch.lifecycle;

import android.arch.lifecycle.Lifecycle;
import android.support.annotation.AbstractC0209ag;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: android.arch.lifecycle.a */
/* loaded from: classes3.dex */
class C0022a {

    /* renamed from: a */
    static C0022a f59a = new C0022a();

    /* renamed from: b */
    private static final int f60b = 0;

    /* renamed from: c */
    private static final int f61c = 1;

    /* renamed from: d */
    private static final int f62d = 2;

    /* renamed from: e */
    private final Map<Class, C0023a> f63e = new HashMap();

    /* renamed from: f */
    private final Map<Class, Boolean> f64f = new HashMap();

    C0022a() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m72544a(Class cls) {
        if (this.f64f.containsKey(cls)) {
            return this.f64f.get(cls).booleanValue();
        }
        Method[] c = m72540c(cls);
        for (Method method : c) {
            if (((AbstractC0045m) method.getAnnotation(AbstractC0045m.class)) != null) {
                m72543a(cls, c);
                return true;
            }
        }
        this.f64f.put(cls, false);
        return false;
    }

    /* renamed from: c */
    private Method[] m72540c(Class cls) {
        try {
            return cls.getDeclaredMethods();
        } catch (NoClassDefFoundError e) {
            throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public C0023a m72541b(Class cls) {
        C0023a aVar = this.f63e.get(cls);
        return aVar != null ? aVar : m72543a(cls, null);
    }

    /* renamed from: a */
    private void m72542a(Map<C0024b, Lifecycle.Event> map, C0024b bVar, Lifecycle.Event event, Class cls) {
        Lifecycle.Event event2 = map.get(bVar);
        if (event2 != null && event != event2) {
            Method method = bVar.f68b;
            throw new IllegalArgumentException("Method " + method.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + event2 + ", new value " + event);
        } else if (event2 == null) {
            map.put(bVar, event);
        }
    }

    /* renamed from: a */
    private C0023a m72543a(Class cls, @AbstractC0209ag Method[] methodArr) {
        int i;
        C0023a b;
        Class superclass = cls.getSuperclass();
        HashMap hashMap = new HashMap();
        if (!(superclass == null || (b = m72541b(superclass)) == null)) {
            hashMap.putAll(b.f66b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            for (Map.Entry<C0024b, Lifecycle.Event> entry : m72541b(cls2).f66b.entrySet()) {
                m72542a(hashMap, entry.getKey(), entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            methodArr = m72540c(cls);
        }
        boolean z = false;
        for (Method method : methodArr) {
            AbstractC0045m mVar = (AbstractC0045m) method.getAnnotation(AbstractC0045m.class);
            if (mVar != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i = 0;
                } else if (parameterTypes[0].isAssignableFrom(AbstractC0034e.class)) {
                    i = 1;
                } else {
                    throw new IllegalArgumentException("invalid parameter type. Must be one and instanceof LifecycleOwner");
                }
                Lifecycle.Event a = mVar.m72496a();
                if (parameterTypes.length > 1) {
                    if (!parameterTypes[1].isAssignableFrom(Lifecycle.Event.class)) {
                        throw new IllegalArgumentException("invalid parameter type. second arg must be an event");
                    } else if (a == Lifecycle.Event.ON_ANY) {
                        i = 2;
                    } else {
                        throw new IllegalArgumentException("Second arg is supported only for ON_ANY value");
                    }
                }
                if (parameterTypes.length <= 2) {
                    m72542a(hashMap, new C0024b(i, method), a, cls);
                    z = true;
                } else {
                    throw new IllegalArgumentException("cannot have more than 2 params");
                }
            }
        }
        C0023a aVar = new C0023a(hashMap);
        this.f63e.put(cls, aVar);
        this.f64f.put(cls, Boolean.valueOf(z));
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: android.arch.lifecycle.a$a */
    /* loaded from: classes3.dex */
    public static class C0023a {

        /* renamed from: a */
        final Map<Lifecycle.Event, List<C0024b>> f65a = new HashMap();

        /* renamed from: b */
        final Map<C0024b, Lifecycle.Event> f66b;

        C0023a(Map<C0024b, Lifecycle.Event> map) {
            this.f66b = map;
            for (Map.Entry<C0024b, Lifecycle.Event> entry : map.entrySet()) {
                Lifecycle.Event value = entry.getValue();
                List<C0024b> list = this.f65a.get(value);
                if (list == null) {
                    list = new ArrayList<>();
                    this.f65a.put(value, list);
                }
                list.add(entry.getKey());
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public void m72539a(AbstractC0034e eVar, Lifecycle.Event event, Object obj) {
            m72538a(this.f65a.get(event), eVar, event, obj);
            m72538a(this.f65a.get(Lifecycle.Event.ON_ANY), eVar, event, obj);
        }

        /* renamed from: a */
        private static void m72538a(List<C0024b> list, AbstractC0034e eVar, Lifecycle.Event event, Object obj) {
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    list.get(size).m72537a(eVar, event, obj);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: android.arch.lifecycle.a$b */
    /* loaded from: classes3.dex */
    public static class C0024b {

        /* renamed from: a */
        final int f67a;

        /* renamed from: b */
        final Method f68b;

        C0024b(int i, Method method) {
            this.f67a = i;
            this.f68b = method;
            this.f68b.setAccessible(true);
        }

        /* renamed from: a */
        void m72537a(AbstractC0034e eVar, Lifecycle.Event event, Object obj) {
            try {
                int i = this.f67a;
                if (i == 0) {
                    this.f68b.invoke(obj, new Object[0]);
                } else if (i == 1) {
                    this.f68b.invoke(obj, eVar);
                } else if (i == 2) {
                    this.f68b.invoke(obj, eVar, event);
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
            C0024b bVar = (C0024b) obj;
            return this.f67a == bVar.f67a && this.f68b.getName().equals(bVar.f68b.getName());
        }

        public int hashCode() {
            return (this.f67a * 31) + this.f68b.getName().hashCode();
        }
    }
}
