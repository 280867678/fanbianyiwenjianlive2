package androidx.lifecycle;

import androidx.annotation.Nullable;
import androidx.lifecycle.Lifecycle;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class ClassesInfoCache {

    /* renamed from: a */
    public static ClassesInfoCache f4591a = new ClassesInfoCache();

    /* renamed from: b */
    public final Map<Class<?>, CallbackInfo> f4592b = new HashMap();

    /* renamed from: c */
    public final Map<Class<?>, Boolean> f4593c = new HashMap();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class MethodReference {

        /* renamed from: a */
        public final int f4596a;

        /* renamed from: b */
        public final Method f4597b;

        public MethodReference(int i, Method method) {
            this.f4596a = i;
            this.f4597b = method;
            this.f4597b.setAccessible(true);
        }

        /* renamed from: a */
        public void m38257a(LifecycleOwner lifecycleOwner, Lifecycle.Event event, Object obj) {
            try {
                int i = this.f4596a;
                if (i == 0) {
                    this.f4597b.invoke(obj, new Object[0]);
                } else if (i == 1) {
                    this.f4597b.invoke(obj, lifecycleOwner);
                } else if (i == 2) {
                    this.f4597b.invoke(obj, lifecycleOwner, event);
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
            if (!(obj instanceof MethodReference)) {
                return false;
            }
            MethodReference methodReference = (MethodReference) obj;
            return this.f4596a == methodReference.f4596a && this.f4597b.getName().equals(methodReference.f4597b.getName());
        }

        public int hashCode() {
            return (this.f4596a * 31) + this.f4597b.getName().hashCode();
        }
    }

    /* renamed from: a */
    public final Method[] m38264a(Class<?> cls) {
        try {
            return cls.getDeclaredMethods();
        } catch (NoClassDefFoundError e) {
            throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e);
        }
    }

    /* renamed from: b */
    public CallbackInfo m38261b(Class<?> cls) {
        CallbackInfo callbackInfo = this.f4592b.get(cls);
        return callbackInfo != null ? callbackInfo : m38263a(cls, null);
    }

    /* renamed from: c */
    public boolean m38260c(Class<?> cls) {
        Boolean bool = this.f4593c.get(cls);
        if (bool != null) {
            return bool.booleanValue();
        }
        Method[] a = m38264a(cls);
        for (Method method : a) {
            if (((OnLifecycleEvent) method.getAnnotation(OnLifecycleEvent.class)) != null) {
                m38263a(cls, a);
                return true;
            }
        }
        this.f4593c.put(cls, false);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class CallbackInfo {

        /* renamed from: a */
        public final Map<Lifecycle.Event, List<MethodReference>> f4594a = new HashMap();

        /* renamed from: b */
        public final Map<MethodReference, Lifecycle.Event> f4595b;

        public CallbackInfo(Map<MethodReference, Lifecycle.Event> map) {
            this.f4595b = map;
            for (Map.Entry<MethodReference, Lifecycle.Event> entry : map.entrySet()) {
                Lifecycle.Event value = entry.getValue();
                List<MethodReference> list = this.f4594a.get(value);
                if (list == null) {
                    list = new ArrayList<>();
                    this.f4594a.put(value, list);
                }
                list.add(entry.getKey());
            }
        }

        /* renamed from: a */
        public void m38259a(LifecycleOwner lifecycleOwner, Lifecycle.Event event, Object obj) {
            m38258a(this.f4594a.get(event), lifecycleOwner, event, obj);
            m38258a(this.f4594a.get(Lifecycle.Event.ON_ANY), lifecycleOwner, event, obj);
        }

        /* renamed from: a */
        public static void m38258a(List<MethodReference> list, LifecycleOwner lifecycleOwner, Lifecycle.Event event, Object obj) {
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    list.get(size).m38257a(lifecycleOwner, event, obj);
                }
            }
        }
    }

    /* renamed from: a */
    public final void m38262a(Map<MethodReference, Lifecycle.Event> map, MethodReference methodReference, Lifecycle.Event event, Class<?> cls) {
        Lifecycle.Event event2 = map.get(methodReference);
        if (event2 != null && event != event2) {
            Method method = methodReference.f4597b;
            throw new IllegalArgumentException("Method " + method.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + event2 + ", new value " + event);
        } else if (event2 == null) {
            map.put(methodReference, event);
        }
    }

    /* renamed from: a */
    public final CallbackInfo m38263a(Class<?> cls, @Nullable Method[] methodArr) {
        int i;
        CallbackInfo b;
        Class<? super Object> superclass = cls.getSuperclass();
        HashMap hashMap = new HashMap();
        if (!(superclass == null || (b = m38261b(superclass)) == null)) {
            hashMap.putAll(b.f4595b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            for (Map.Entry<MethodReference, Lifecycle.Event> entry : m38261b(cls2).f4595b.entrySet()) {
                m38262a(hashMap, entry.getKey(), entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            methodArr = m38264a(cls);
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
                    m38262a(hashMap, new MethodReference(i, method), value, cls);
                    z = true;
                } else {
                    throw new IllegalArgumentException("cannot have more than 2 params");
                }
            }
        }
        CallbackInfo callbackInfo = new CallbackInfo(hashMap);
        this.f4592b.put(cls, callbackInfo);
        this.f4593c.put(cls, Boolean.valueOf(z));
        return callbackInfo;
    }
}
