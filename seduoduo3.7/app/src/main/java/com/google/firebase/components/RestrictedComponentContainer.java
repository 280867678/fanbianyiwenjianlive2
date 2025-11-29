package com.google.firebase.components;

import com.google.firebase.events.Publisher;
import com.google.firebase.inject.Provider;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* compiled from: com.google.firebase:firebase-components@@16.0.0 */
/* loaded from: classes2.dex */
public final class RestrictedComponentContainer extends AbstractComponentContainer {

    /* renamed from: a */
    public final Set<Class<?>> f26806a;

    /* renamed from: b */
    public final Set<Class<?>> f26807b;

    /* renamed from: c */
    public final Set<Class<?>> f26808c;

    /* renamed from: d */
    public final Set<Class<?>> f26809d;

    /* renamed from: e */
    public final Set<Class<?>> f26810e;

    /* renamed from: f */
    public final ComponentContainer f26811f;

    /* compiled from: com.google.firebase:firebase-components@@16.0.0 */
    /* loaded from: classes2.dex */
    private static class RestrictedPublisher implements Publisher {

        /* renamed from: a */
        public final Set<Class<?>> f26812a;

        /* renamed from: b */
        public final Publisher f26813b;

        public RestrictedPublisher(Set<Class<?>> set, Publisher publisher) {
            this.f26812a = set;
            this.f26813b = publisher;
        }
    }

    public RestrictedComponentContainer(Component<?> component, ComponentContainer componentContainer) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        for (Dependency dependency : component.m16631a()) {
            if (dependency.m16578b()) {
                if (dependency.m16574d()) {
                    hashSet3.add(dependency.m16580a());
                } else {
                    hashSet.add(dependency.m16580a());
                }
            } else if (dependency.m16574d()) {
                hashSet4.add(dependency.m16580a());
            } else {
                hashSet2.add(dependency.m16580a());
            }
        }
        if (!component.m16620d().isEmpty()) {
            hashSet.add(Publisher.class);
        }
        this.f26806a = Collections.unmodifiableSet(hashSet);
        this.f26807b = Collections.unmodifiableSet(hashSet2);
        this.f26808c = Collections.unmodifiableSet(hashSet3);
        this.f26809d = Collections.unmodifiableSet(hashSet4);
        this.f26810e = component.m16620d();
        this.f26811f = componentContainer;
    }

    @Override // com.google.firebase.components.AbstractComponentContainer, com.google.firebase.components.ComponentContainer
    /* renamed from: a */
    public <T> T mo16564a(Class<T> cls) {
        if (this.f26806a.contains(cls)) {
            T t = (T) this.f26811f.mo16564a(cls);
            return !cls.equals(Publisher.class) ? t : (T) new RestrictedPublisher(this.f26810e, (Publisher) t);
        }
        throw new IllegalArgumentException(String.format("Attempting to request an undeclared dependency %s.", cls));
    }

    @Override // com.google.firebase.components.ComponentContainer
    /* renamed from: b */
    public <T> Provider<Set<T>> mo16563b(Class<T> cls) {
        if (this.f26809d.contains(cls)) {
            return this.f26811f.mo16563b(cls);
        }
        throw new IllegalArgumentException(String.format("Attempting to request an undeclared dependency Provider<Set<%s>>.", cls));
    }

    @Override // com.google.firebase.components.AbstractComponentContainer, com.google.firebase.components.ComponentContainer
    /* renamed from: c */
    public <T> Set<T> mo16562c(Class<T> cls) {
        if (this.f26808c.contains(cls)) {
            return this.f26811f.mo16562c(cls);
        }
        throw new IllegalArgumentException(String.format("Attempting to request an undeclared dependency Set<%s>.", cls));
    }

    @Override // com.google.firebase.components.ComponentContainer
    /* renamed from: d */
    public <T> Provider<T> mo16561d(Class<T> cls) {
        if (this.f26807b.contains(cls)) {
            return this.f26811f.mo16561d(cls);
        }
        throw new IllegalArgumentException(String.format("Attempting to request an undeclared dependency Provider<%s>.", cls));
    }
}
