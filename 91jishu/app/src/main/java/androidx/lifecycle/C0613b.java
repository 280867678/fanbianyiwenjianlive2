package androidx.lifecycle;

import androidx.lifecycle.AbstractC0618e;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: androidx.lifecycle.b */
/* loaded from: classes.dex */
class C0613b {

    /* renamed from: a */
    static C0613b f3319a = new C0613b();

    /* renamed from: b */
    private final Map<Class<?>, C0614a> f3320b = new HashMap();

    /* renamed from: c */
    private final Map<Class<?>, Boolean> f3321c = new HashMap();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.lifecycle.b$a */
    /* loaded from: classes.dex */
    public static class C0614a {

        /* renamed from: a */
        final Map<AbstractC0618e.EnumC0619a, List<C0615b>> f3322a = new HashMap();

        /* renamed from: b */
        final Map<C0615b, AbstractC0618e.EnumC0619a> f3323b;

        C0614a(Map<C0615b, AbstractC0618e.EnumC0619a> map) {
            this.f3323b = map;
            for (Map.Entry<C0615b, AbstractC0618e.EnumC0619a> entry : map.entrySet()) {
                AbstractC0618e.EnumC0619a value = entry.getValue();
                List<C0615b> list = this.f3322a.get(value);
                if (list == null) {
                    list = new ArrayList<>();
                    this.f3322a.put(value, list);
                }
                list.add(entry.getKey());
            }
        }

        /* renamed from: b */
        private static void m23971b(List<C0615b> list, AbstractC0623h abstractC0623h, AbstractC0618e.EnumC0619a enumC0619a, Object obj) {
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    list.get(size).m23970a(abstractC0623h, enumC0619a, obj);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public void m23972a(AbstractC0623h abstractC0623h, AbstractC0618e.EnumC0619a enumC0619a, Object obj) {
            m23971b(this.f3322a.get(enumC0619a), abstractC0623h, enumC0619a, obj);
            m23971b(this.f3322a.get(AbstractC0618e.EnumC0619a.ON_ANY), abstractC0623h, enumC0619a, obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.lifecycle.b$b */
    /* loaded from: classes.dex */
    public static class C0615b {

        /* renamed from: a */
        final int f3324a;

        /* renamed from: b */
        final Method f3325b;

        C0615b(int i, Method method) {
            this.f3324a = i;
            this.f3325b = method;
            method.setAccessible(true);
        }

        /* renamed from: a */
        void m23970a(AbstractC0623h abstractC0623h, AbstractC0618e.EnumC0619a enumC0619a, Object obj) {
            try {
                int i = this.f3324a;
                if (i == 0) {
                    this.f3325b.invoke(obj, new Object[0]);
                } else if (i == 1) {
                    this.f3325b.invoke(obj, abstractC0623h);
                } else if (i != 2) {
                } else {
                    this.f3325b.invoke(obj, abstractC0623h, enumC0619a);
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
            if (obj == null || C0615b.class != obj.getClass()) {
                return false;
            }
            C0615b c0615b = (C0615b) obj;
            return this.f3324a == c0615b.f3324a && this.f3325b.getName().equals(c0615b.f3325b.getName());
        }

        public int hashCode() {
            return (this.f3324a * 31) + this.f3325b.getName().hashCode();
        }
    }

    C0613b() {
    }

    /* renamed from: a */
    private C0614a m23977a(Class<?> cls, Method[] methodArr) {
        int i;
        C0614a m23975c;
        Class<? super Object> superclass = cls.getSuperclass();
        HashMap hashMap = new HashMap();
        if (superclass != null && (m23975c = m23975c(superclass)) != null) {
            hashMap.putAll(m23975c.f3323b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            for (Map.Entry<C0615b, AbstractC0618e.EnumC0619a> entry : m23975c(cls2).f3323b.entrySet()) {
                m23973e(hashMap, entry.getKey(), entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            methodArr = m23976b(cls);
        }
        boolean z = false;
        for (Method method : methodArr) {
            AbstractC0632o abstractC0632o = (AbstractC0632o) method.getAnnotation(AbstractC0632o.class);
            if (abstractC0632o != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i = 0;
                } else if (!parameterTypes[0].isAssignableFrom(AbstractC0623h.class)) {
                    throw new IllegalArgumentException("invalid parameter type. Must be one and instanceof LifecycleOwner");
                } else {
                    i = 1;
                }
                AbstractC0618e.EnumC0619a value = abstractC0632o.value();
                if (parameterTypes.length > 1) {
                    if (!parameterTypes[1].isAssignableFrom(AbstractC0618e.EnumC0619a.class)) {
                        throw new IllegalArgumentException("invalid parameter type. second arg must be an event");
                    }
                    if (value != AbstractC0618e.EnumC0619a.ON_ANY) {
                        throw new IllegalArgumentException("Second arg is supported only for ON_ANY value");
                    }
                    i = 2;
                }
                if (parameterTypes.length > 2) {
                    throw new IllegalArgumentException("cannot have more than 2 params");
                }
                m23973e(hashMap, new C0615b(i, method), value, cls);
                z = true;
            }
        }
        C0614a c0614a = new C0614a(hashMap);
        this.f3320b.put(cls, c0614a);
        this.f3321c.put(cls, Boolean.valueOf(z));
        return c0614a;
    }

    /* renamed from: b */
    private Method[] m23976b(Class<?> cls) {
        try {
            return cls.getDeclaredMethods();
        } catch (NoClassDefFoundError e) {
            throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e);
        }
    }

    /* renamed from: e */
    private void m23973e(Map<C0615b, AbstractC0618e.EnumC0619a> map, C0615b c0615b, AbstractC0618e.EnumC0619a enumC0619a, Class<?> cls) {
        AbstractC0618e.EnumC0619a enumC0619a2 = map.get(c0615b);
        if (enumC0619a2 == null || enumC0619a == enumC0619a2) {
            if (enumC0619a2 != null) {
                return;
            }
            map.put(c0615b, enumC0619a);
            return;
        }
        Method method = c0615b.f3325b;
        throw new IllegalArgumentException("Method " + method.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + enumC0619a2 + ", new value " + enumC0619a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public C0614a m23975c(Class<?> cls) {
        C0614a c0614a = this.f3320b.get(cls);
        return c0614a != null ? c0614a : m23977a(cls, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public boolean m23974d(Class<?> cls) {
        Boolean bool = this.f3321c.get(cls);
        if (bool != null) {
            return bool.booleanValue();
        }
        Method[] m23976b = m23976b(cls);
        for (Method method : m23976b) {
            if (((AbstractC0632o) method.getAnnotation(AbstractC0632o.class)) != null) {
                m23977a(cls, m23976b);
                return true;
            }
        }
        this.f3321c.put(cls, Boolean.FALSE);
        return false;
    }
}
