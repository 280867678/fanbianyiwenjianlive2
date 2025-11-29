package com.trend.lazyinject.lib.component;

import com.trend.lazyinject.annotation.DebugLog;
import com.trend.lazyinject.annotation.NoCache;
import com.trend.lazyinject.lib.exception.ComponentBuildException;
import com.trend.lazyinject.lib.log.LOG;
import com.trend.lazyinject.lib.p379di.DIImpl;
import com.trend.lazyinject.lib.thread.ThreadPool;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes2.dex */
public class ComponentBuilder {

    /* renamed from: a */
    public static Map<Class, Method> f33961a = new ConcurrentHashMap();

    /* renamed from: b */
    public static Map<Class, Method> f33962b = new ConcurrentHashMap();

    @DebugLog
    /* renamed from: a */
    public static <T> BuildWrapper<T> m7438a(Class<T> cls) {
        Method method = f33962b.get(m7437b(cls));
        if (method == null) {
            LOG.m7410a("ComponentBuilder", "can not find component type: " + cls.getName() + " ,did you register?");
            return null;
        }
        try {
            Object invoke = method.invoke(null, new Object[0]);
            if (invoke == null) {
                return null;
            }
            return new BuildWrapper<>(invoke, method.isAnnotationPresent(NoCache.class));
        } catch (Exception e) {
            throw new ComponentBuildException("build component " + cls.getName() + " error!", e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static <T> Class<? extends T> m7437b(Class<T> cls) {
        if (ComponentManager.f33964a.containsKey(cls) || f33962b.containsKey(cls) || cls == Object.class) {
            return cls;
        }
        for (Class<? extends T> cls2 : f33962b.keySet()) {
            if (cls.isAssignableFrom(cls2)) {
                return cls2;
            }
        }
        return cls;
    }

    /* renamed from: c */
    public static void m7436c(final Class cls) {
        ThreadPool.f34009a.m7401a(new Runnable() { // from class: com.trend.lazyinject.lib.component.ComponentBuilder.1
            @Override // java.lang.Runnable
            public void run() {
                DIImpl.m7424b(cls);
            }
        });
    }
}
