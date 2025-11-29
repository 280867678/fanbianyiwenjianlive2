package com.google.firebase.components;

import com.google.firebase.events.Publisher;
import com.google.firebase.events.Subscriber;
import com.google.firebase.inject.Provider;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;

/* compiled from: com.google.firebase:firebase-components@@16.0.0 */
/* loaded from: classes2.dex */
public class ComponentRuntime extends AbstractComponentContainer {

    /* renamed from: a */
    public static final Provider<Set<Object>> f26780a = ComponentRuntime$$Lambda$5.m16592a();

    /* renamed from: b */
    public final Map<Component<?>, Lazy<?>> f26781b = new HashMap();

    /* renamed from: c */
    public final Map<Class<?>, Lazy<?>> f26782c = new HashMap();

    /* renamed from: d */
    public final Map<Class<?>, Lazy<Set<?>>> f26783d = new HashMap();

    /* renamed from: e */
    public final EventBus f26784e;

    public ComponentRuntime(Executor executor, Iterable<ComponentRegistrar> iterable, Component<?>... componentArr) {
        this.f26784e = new EventBus(executor);
        ArrayList<Component<?>> arrayList = new ArrayList();
        arrayList.add(Component.m16626a(this.f26784e, EventBus.class, Subscriber.class, Publisher.class));
        for (ComponentRegistrar componentRegistrar : iterable) {
            arrayList.addAll(componentRegistrar.getComponents());
        }
        for (Component<?> component : componentArr) {
            if (component != null) {
                arrayList.add(component);
            }
        }
        CycleDetector.m16591a(arrayList);
        for (Component<?> component2 : arrayList) {
            this.f26781b.put(component2, new Lazy<>(ComponentRuntime$$Lambda$1.m16594a(this, component2)));
        }
        m16600a();
        m16596b();
    }

    /* renamed from: b */
    public final void m16596b() {
        HashMap hashMap = new HashMap();
        for (Map.Entry<Component<?>, Lazy<?>> entry : this.f26781b.entrySet()) {
            Component<?> key = entry.getKey();
            if (!key.m16617g()) {
                Lazy<?> value = entry.getValue();
                for (Class<? super Object> cls : key.m16622c()) {
                    if (!hashMap.containsKey(cls)) {
                        hashMap.put(cls, new HashSet());
                    }
                    ((Set) hashMap.get(cls)).add(value);
                }
            }
        }
        for (Map.Entry entry2 : hashMap.entrySet()) {
            this.f26783d.put((Class) entry2.getKey(), new Lazy<>(ComponentRuntime$$Lambda$4.m16593a((Set) entry2.getValue())));
        }
    }

    /* renamed from: c */
    public final void m16595c() {
        for (Component<?> component : this.f26781b.keySet()) {
            for (Dependency dependency : component.m16631a()) {
                if (dependency.m16576c() && !this.f26782c.containsKey(dependency.m16580a())) {
                    throw new MissingDependencyException(String.format("Unsatisfied dependency for component %s: %s", component, dependency.m16580a()));
                }
            }
        }
    }

    @Override // com.google.firebase.components.ComponentContainer
    /* renamed from: d */
    public <T> Provider<T> mo16561d(Class<T> cls) {
        Preconditions.m16567a(cls, "Null interface requested.");
        return this.f26782c.get(cls);
    }

    /* renamed from: a */
    public final void m16600a() {
        for (Map.Entry<Component<?>, Lazy<?>> entry : this.f26781b.entrySet()) {
            Component<?> key = entry.getKey();
            if (key.m16617g()) {
                Lazy<?> value = entry.getValue();
                for (Class<? super Object> cls : key.m16622c()) {
                    this.f26782c.put(cls, value);
                }
            }
        }
        m16595c();
    }

    /* renamed from: a */
    public static /* synthetic */ Set m16598a(Set set) {
        HashSet hashSet = new HashSet();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            hashSet.add(((Lazy) it.next()).get());
        }
        return Collections.unmodifiableSet(hashSet);
    }

    /* renamed from: a */
    public void m16597a(boolean z) {
        for (Map.Entry<Component<?>, Lazy<?>> entry : this.f26781b.entrySet()) {
            Component<?> key = entry.getKey();
            Lazy<?> value = entry.getValue();
            if (key.m16619e() || (key.m16618f() && z)) {
                value.get();
            }
        }
        this.f26784e.m16573a();
    }

    @Override // com.google.firebase.components.ComponentContainer
    /* renamed from: b */
    public <T> Provider<Set<T>> mo16563b(Class<T> cls) {
        Lazy<Set<?>> lazy = this.f26783d.get(cls);
        return lazy != null ? lazy : (Provider<Set<T>>) f26780a;
    }
}
