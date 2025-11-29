package com.google.common.eventbus;

import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.cache.CacheBuilder;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.LoadingCache;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Maps;
import com.google.common.reflect.TypeToken;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes2.dex */
public final class SubscriberRegistry {

    /* renamed from: a */
    public static final LoadingCache<Class<?>, ImmutableList<Method>> f25722a = CacheBuilder.m18917o().m18916p().m18933a(new CacheLoader<Class<?>, ImmutableList<Method>>() { // from class: com.google.common.eventbus.SubscriberRegistry.1
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public ImmutableList<Method> mo17481a(Class<?> cls) throws Exception {
            return SubscriberRegistry.m17484b(cls);
        }
    });

    /* renamed from: b */
    public static final LoadingCache<Class<?>, ImmutableSet<Class<?>>> f25723b = CacheBuilder.m18917o().m18916p().m18933a(new CacheLoader<Class<?>, ImmutableSet<Class<?>>>() { // from class: com.google.common.eventbus.SubscriberRegistry.2
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public ImmutableSet<Class<?>> mo17481a(Class<?> cls) {
            return ImmutableSet.m18364a((Collection) TypeToken.m17022a((Class) cls).m17009i().mo16989t());
        }
    });

    /* renamed from: c */
    public final ConcurrentMap<Class<?>, CopyOnWriteArraySet<Subscriber>> f25724c = Maps.m18044b();

    /* renamed from: d */
    public final EventBus f25725d;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static final class MethodIdentifier {

        /* renamed from: a */
        public final String f25726a;

        /* renamed from: b */
        public final List<Class<?>> f25727b;

        public MethodIdentifier(Method method) {
            this.f25726a = method.getName();
            this.f25727b = Arrays.asList(method.getParameterTypes());
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof MethodIdentifier)) {
                return false;
            }
            MethodIdentifier methodIdentifier = (MethodIdentifier) obj;
            return this.f25726a.equals(methodIdentifier.f25726a) && this.f25727b.equals(methodIdentifier.f25727b);
        }

        public int hashCode() {
            return Objects.m19051a(this.f25726a, this.f25727b);
        }
    }

    public SubscriberRegistry(EventBus eventBus) {
        Preconditions.m19035a(eventBus);
        this.f25725d = eventBus;
    }

    /* renamed from: b */
    public static ImmutableList<Method> m17484b(Class<?> cls) {
        Method[] declaredMethods;
        Set<Class> t = TypeToken.m17022a((Class) cls).m17009i().mo16989t();
        HashMap c = Maps.m18032c();
        for (Class cls2 : t) {
            for (Method method : cls2.getDeclaredMethods()) {
                if (method.isAnnotationPresent(Subscribe.class) && !method.isSynthetic()) {
                    Class<?>[] parameterTypes = method.getParameterTypes();
                    boolean z = true;
                    if (parameterTypes.length != 1) {
                        z = false;
                    }
                    Preconditions.m19025a(z, "Method %s has @Subscribe annotation but has %s parameters.Subscriber methods must have exactly 1 parameter.", method, parameterTypes.length);
                    MethodIdentifier methodIdentifier = new MethodIdentifier(method);
                    if (!c.containsKey(methodIdentifier)) {
                        c.put(methodIdentifier, method);
                    }
                }
            }
        }
        return ImmutableList.m18421a(c.values());
    }
}
