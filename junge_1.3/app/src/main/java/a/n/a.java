package a.n;

import a.n.d;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class a {

    /* renamed from: c  reason: collision with root package name */
    public static a f1139c = new a();

    /* renamed from: a  reason: collision with root package name */
    public final Map<Class, C0022a> f1140a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    public final Map<Class, Boolean> f1141b = new HashMap();

    /* renamed from: a.n.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0022a {

        /* renamed from: a  reason: collision with root package name */
        public final Map<d.a, List<b>> f1142a = new HashMap();

        /* renamed from: b  reason: collision with root package name */
        public final Map<b, d.a> f1143b;

        public C0022a(Map<b, d.a> map) {
            this.f1143b = map;
            for (Map.Entry<b, d.a> entry : map.entrySet()) {
                d.a value = entry.getValue();
                List<b> list = this.f1142a.get(value);
                if (list == null) {
                    list = new ArrayList<>();
                    this.f1142a.put(value, list);
                }
                list.add(entry.getKey());
            }
        }

        public static void a(List<b> list, g gVar, d.a aVar, Object obj) {
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    b bVar = list.get(size);
                    bVar.getClass();
                    try {
                        int i = bVar.f1144a;
                        if (i == 0) {
                            bVar.f1145b.invoke(obj, new Object[0]);
                        } else if (i == 1) {
                            bVar.f1145b.invoke(obj, gVar);
                        } else if (i == 2) {
                            bVar.f1145b.invoke(obj, gVar, aVar);
                        }
                    } catch (IllegalAccessException e2) {
                        throw new RuntimeException(e2);
                    } catch (InvocationTargetException e3) {
                        throw new RuntimeException("Failed to call observer method", e3.getCause());
                    }
                }
            }
        }
    }

    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public final int f1144a;

        /* renamed from: b  reason: collision with root package name */
        public final Method f1145b;

        public b(int i, Method method) {
            this.f1144a = i;
            this.f1145b = method;
            method.setAccessible(true);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || b.class != obj.getClass()) {
                return false;
            }
            b bVar = (b) obj;
            return this.f1144a == bVar.f1144a && this.f1145b.getName().equals(bVar.f1145b.getName());
        }

        public int hashCode() {
            return this.f1145b.getName().hashCode() + (this.f1144a * 31);
        }
    }

    public final C0022a a(Class cls, Method[] methodArr) {
        int i;
        C0022a b2;
        Class superclass = cls.getSuperclass();
        HashMap hashMap = new HashMap();
        if (!(superclass == null || (b2 = b(superclass)) == null)) {
            hashMap.putAll(b2.f1143b);
        }
        for (Class cls2 : cls.getInterfaces()) {
            for (Map.Entry<b, d.a> entry : b(cls2).f1143b.entrySet()) {
                c(hashMap, entry.getKey(), entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            try {
                methodArr = cls.getDeclaredMethods();
            } catch (NoClassDefFoundError e2) {
                throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e2);
            }
        }
        boolean z = false;
        for (Method method : methodArr) {
            n nVar = (n) method.getAnnotation(n.class);
            if (nVar != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i = 0;
                } else if (parameterTypes[0].isAssignableFrom(g.class)) {
                    i = 1;
                } else {
                    throw new IllegalArgumentException("invalid parameter type. Must be one and instanceof LifecycleOwner");
                }
                d.a value = nVar.value();
                if (parameterTypes.length > 1) {
                    if (!parameterTypes[1].isAssignableFrom(d.a.class)) {
                        throw new IllegalArgumentException("invalid parameter type. second arg must be an event");
                    } else if (value == d.a.ON_ANY) {
                        i = 2;
                    } else {
                        throw new IllegalArgumentException("Second arg is supported only for ON_ANY value");
                    }
                }
                if (parameterTypes.length <= 2) {
                    c(hashMap, new b(i, method), value, cls);
                    z = true;
                } else {
                    throw new IllegalArgumentException("cannot have more than 2 params");
                }
            }
        }
        C0022a aVar = new C0022a(hashMap);
        this.f1140a.put(cls, aVar);
        this.f1141b.put(cls, Boolean.valueOf(z));
        return aVar;
    }

    public C0022a b(Class cls) {
        C0022a aVar = this.f1140a.get(cls);
        return aVar != null ? aVar : a(cls, null);
    }

    public final void c(Map<b, d.a> map, b bVar, d.a aVar, Class cls) {
        d.a aVar2 = map.get(bVar);
        if (aVar2 != null && aVar != aVar2) {
            Method method = bVar.f1145b;
            StringBuilder i = b.a.a.a.a.i("Method ");
            i.append(method.getName());
            i.append(" in ");
            i.append(cls.getName());
            i.append(" already declared with different @OnLifecycleEvent value: previous value ");
            i.append(aVar2);
            i.append(", new value ");
            i.append(aVar);
            throw new IllegalArgumentException(i.toString());
        } else if (aVar2 == null) {
            map.put(bVar, aVar);
        }
    }
}
