package androidx.lifecycle;

import androidx.lifecycle.AbstractC0605e;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: androidx.lifecycle.b */
/* loaded from: classes.dex */
class C0600b {

    /* renamed from: a */
    static C0600b f3318a = new C0600b();

    /* renamed from: b */
    private final Map<Class<?>, C0601a> f3319b = new HashMap();

    /* renamed from: c */
    private final Map<Class<?>, Boolean> f3320c = new HashMap();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.lifecycle.b$a */
    /* loaded from: classes.dex */
    public static class C0601a {

        /* renamed from: a */
        final Map<AbstractC0605e.EnumC0606a, List<C0602b>> f3321a = new HashMap();

        /* renamed from: b */
        final Map<C0602b, AbstractC0605e.EnumC0606a> f3322b;

        C0601a(Map<C0602b, AbstractC0605e.EnumC0606a> map) {
            this.f3322b = map;
            for (Map.Entry<C0602b, AbstractC0605e.EnumC0606a> entry : map.entrySet()) {
                AbstractC0605e.EnumC0606a value = entry.getValue();
                List<C0602b> list = this.f3321a.get(value);
                if (list == null) {
                    list = new ArrayList<>();
                    this.f3321a.put(value, list);
                }
                list.add(entry.getKey());
            }
        }

        /* renamed from: b */
        private static void m3260b(List<C0602b> list, AbstractC0610h abstractC0610h, AbstractC0605e.EnumC0606a enumC0606a, Object obj) {
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    list.get(size).mo3568a(abstractC0610h, enumC0606a, obj);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public void mo3567a(AbstractC0610h abstractC0610h, AbstractC0605e.EnumC0606a enumC0606a, Object obj) {
            m3260b(this.f3321a.get(enumC0606a), abstractC0610h, enumC0606a, obj);
            m3260b(this.f3321a.get(AbstractC0605e.EnumC0606a.ON_ANY), abstractC0610h, enumC0606a, obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.lifecycle.b$b */
    /* loaded from: classes.dex */
    public static class C0602b {

        /* renamed from: a */
        final int f3323a;

        /* renamed from: b */
        final Method f3324b;

        C0602b(int i, Method method) {
            this.f3323a = i;
            this.f3324b = method;
            method.setAccessible(true);
        }

        /* renamed from: a */
        void mo3568a(AbstractC0610h abstractC0610h, AbstractC0605e.EnumC0606a enumC0606a, Object obj) {
            try {
                int i = this.f3323a;
                if (i == 0) {
                    this.f3324b.invoke(obj, new Object[0]);
                } else if (i == 1) {
                    this.f3324b.invoke(obj, abstractC0610h);
                } else if (i != 2) {
                } else {
                    this.f3324b.invoke(obj, abstractC0610h, enumC0606a);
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
            if (obj == null || C0602b.class != obj.getClass()) {
                return false;
            }
            C0602b c0602b = (C0602b) obj;
            return this.f3323a == c0602b.f3323a && this.f3324b.getName().equals(c0602b.f3324b.getName());
        }

        public int hashCode() {
            return (this.f3323a * 31) + this.f3324b.getName().hashCode();
        }
    }

    C0600b() {
    }

    /* renamed from: a */
    private C0601a m3255a(Class<?> cls, Method[] methodArr) {
        int i;
        C0601a mo3565c;
        Class<? super Object> superclass = cls.getSuperclass();
        HashMap hashMap = new HashMap();
        if (superclass != null && (mo3565c = mo3565c(superclass)) != null) {
            hashMap.putAll(mo3565c.f3322b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            for (Map.Entry<C0602b, AbstractC0605e.EnumC0606a> entry : mo3565c(cls2).f3322b.entrySet()) {
                m3257e(hashMap, entry.getKey(), entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            methodArr = m3256b(cls);
        }
        boolean z = false;
        for (Method method : methodArr) {
            AbstractC0619o abstractC0619o = (AbstractC0619o) method.getAnnotation(AbstractC0619o.class);
            if (abstractC0619o != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i = 0;
                } else if (!parameterTypes[0].isAssignableFrom(AbstractC0610h.class)) {
                    throw new IllegalArgumentException("invalid parameter type. Must be one and instanceof LifecycleOwner");
                } else {
                    i = 1;
                }
                AbstractC0605e.EnumC0606a value = abstractC0619o.value();
                if (parameterTypes.length > 1) {
                    if (!parameterTypes[1].isAssignableFrom(AbstractC0605e.EnumC0606a.class)) {
                        throw new IllegalArgumentException("invalid parameter type. second arg must be an event");
                    }
                    if (value != AbstractC0605e.EnumC0606a.ON_ANY) {
                        throw new IllegalArgumentException("Second arg is supported only for ON_ANY value");
                    }
                    i = 2;
                }
                if (parameterTypes.length > 2) {
                    throw new IllegalArgumentException("cannot have more than 2 params");
                }
                m3257e(hashMap, new C0602b(i, method), value, cls);
                z = true;
            }
        }
        C0601a c0601a = new C0601a(hashMap);
        this.f3319b.put(cls, c0601a);
        this.f3320c.put(cls, Boolean.valueOf(z));
        return c0601a;
    }

    /* renamed from: b */
    private Method[] m3256b(Class<?> cls) {
        try {
            return cls.getDeclaredMethods();
        } catch (NoClassDefFoundError e) {
            throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e);
        }
    }

    /* renamed from: e */
    private void m3257e(Map<C0602b, AbstractC0605e.EnumC0606a> map, C0602b c0602b, AbstractC0605e.EnumC0606a enumC0606a, Class<?> cls) {
        AbstractC0605e.EnumC0606a enumC0606a2 = map.get(c0602b);
        if (enumC0606a2 == null || enumC0606a == enumC0606a2) {
            if (enumC0606a2 != null) {
                return;
            }
            map.put(c0602b, enumC0606a);
            return;
        }
        Method method = c0602b.f3324b;
        throw new IllegalArgumentException("Method " + method.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + enumC0606a2 + ", new value " + enumC0606a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public C0601a mo3565c(Class<?> cls) {
        C0601a c0601a = this.f3319b.get(cls);
        return c0601a != null ? c0601a : m3255a(cls, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public boolean mo3566d(Class<?> cls) {
        Boolean bool = this.f3320c.get(cls);
        if (bool != null) {
            return bool.booleanValue();
        }
        Method[] m3256b = m3256b(cls);
        for (Method method : m3256b) {
            if (((AbstractC0619o) method.getAnnotation(AbstractC0619o.class)) != null) {
                m3255a(cls, m3256b);
                return true;
            }
        }
        this.f3320c.put(cls, Boolean.FALSE);
        return false;
    }
}
