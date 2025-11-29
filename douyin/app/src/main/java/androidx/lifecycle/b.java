package androidx.lifecycle;

import androidx.annotation.Nullable;
import androidx.lifecycle.Lifecycle;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: ClassesInfoCache.java */
/* loaded from: classes.dex */
class b {

    /* renamed from: c  reason: collision with root package name */
    static b f1376c = new b();

    /* renamed from: d  reason: collision with root package name */
    private static final int f1377d = 0;
    private static final int e = 1;
    private static final int f = 2;

    /* renamed from: a  reason: collision with root package name */
    private final Map<Class, a> f1378a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    private final Map<Class, Boolean> f1379b = new HashMap();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ClassesInfoCache.java */
    /* renamed from: androidx.lifecycle.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0041b {

        /* renamed from: a  reason: collision with root package name */
        final int f1382a;

        /* renamed from: b  reason: collision with root package name */
        final Method f1383b;

        C0041b(int i, Method method) {
            this.f1382a = i;
            this.f1383b = method;
            this.f1383b.setAccessible(true);
        }

        void a(i iVar, Lifecycle.Event event, Object obj) {
            try {
                int i = this.f1382a;
                if (i == 0) {
                    this.f1383b.invoke(obj, new Object[0]);
                } else if (i == 1) {
                    this.f1383b.invoke(obj, iVar);
                } else if (i == 2) {
                    this.f1383b.invoke(obj, iVar, event);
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
            if (obj == null || C0041b.class != obj.getClass()) {
                return false;
            }
            C0041b bVar = (C0041b) obj;
            return this.f1382a == bVar.f1382a && this.f1383b.getName().equals(bVar.f1383b.getName());
        }

        public int hashCode() {
            return (this.f1382a * 31) + this.f1383b.getName().hashCode();
        }
    }

    b() {
    }

    private Method[] c(Class cls) {
        try {
            return cls.getDeclaredMethods();
        } catch (NoClassDefFoundError e2) {
            throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a a(Class cls) {
        a aVar = this.f1378a.get(cls);
        return aVar != null ? aVar : a(cls, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean b(Class cls) {
        Boolean bool = this.f1379b.get(cls);
        if (bool != null) {
            return bool.booleanValue();
        }
        Method[] c2 = c(cls);
        for (Method method : c2) {
            if (((OnLifecycleEvent) method.getAnnotation(OnLifecycleEvent.class)) != null) {
                a(cls, c2);
                return true;
            }
        }
        this.f1379b.put(cls, false);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ClassesInfoCache.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        final Map<Lifecycle.Event, List<C0041b>> f1380a = new HashMap();

        /* renamed from: b  reason: collision with root package name */
        final Map<C0041b, Lifecycle.Event> f1381b;

        a(Map<C0041b, Lifecycle.Event> map) {
            this.f1381b = map;
            for (Map.Entry<C0041b, Lifecycle.Event> entry : map.entrySet()) {
                Lifecycle.Event value = entry.getValue();
                List<C0041b> list = this.f1380a.get(value);
                if (list == null) {
                    list = new ArrayList<>();
                    this.f1380a.put(value, list);
                }
                list.add(entry.getKey());
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void a(i iVar, Lifecycle.Event event, Object obj) {
            a(this.f1380a.get(event), iVar, event, obj);
            a(this.f1380a.get(Lifecycle.Event.ON_ANY), iVar, event, obj);
        }

        private static void a(List<C0041b> list, i iVar, Lifecycle.Event event, Object obj) {
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    list.get(size).a(iVar, event, obj);
                }
            }
        }
    }

    private void a(Map<C0041b, Lifecycle.Event> map, C0041b bVar, Lifecycle.Event event, Class cls) {
        Lifecycle.Event event2 = map.get(bVar);
        if (event2 != null && event != event2) {
            Method method = bVar.f1383b;
            throw new IllegalArgumentException("Method " + method.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + event2 + ", new value " + event);
        } else if (event2 == null) {
            map.put(bVar, event);
        }
    }

    private a a(Class cls, @Nullable Method[] methodArr) {
        int i;
        a a2;
        Class superclass = cls.getSuperclass();
        HashMap hashMap = new HashMap();
        if (!(superclass == null || (a2 = a(superclass)) == null)) {
            hashMap.putAll(a2.f1381b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            for (Map.Entry<C0041b, Lifecycle.Event> entry : a(cls2).f1381b.entrySet()) {
                a(hashMap, entry.getKey(), entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            methodArr = c(cls);
        }
        boolean z = false;
        for (Method method : methodArr) {
            OnLifecycleEvent onLifecycleEvent = (OnLifecycleEvent) method.getAnnotation(OnLifecycleEvent.class);
            if (onLifecycleEvent != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i = 0;
                } else if (parameterTypes[0].isAssignableFrom(i.class)) {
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
                    a(hashMap, new C0041b(i, method), value, cls);
                    z = true;
                } else {
                    throw new IllegalArgumentException("cannot have more than 2 params");
                }
            }
        }
        a aVar = new a(hashMap);
        this.f1378a.put(cls, aVar);
        this.f1379b.put(cls, Boolean.valueOf(z));
        return aVar;
    }
}
