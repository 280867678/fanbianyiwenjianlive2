package com.google.firebase.components;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* compiled from: com.google.firebase:firebase-components@@16.0.0 */
/* loaded from: classes2.dex */
public final class Component<T> {

    /* renamed from: a */
    public final Set<Class<? super T>> f26762a;

    /* renamed from: b */
    public final Set<Dependency> f26763b;

    /* renamed from: c */
    public final int f26764c;

    /* renamed from: d */
    public final int f26765d;

    /* renamed from: e */
    public final ComponentFactory<T> f26766e;

    /* renamed from: f */
    public final Set<Class<?>> f26767f;

    /* compiled from: com.google.firebase:firebase-components@@16.0.0 */
    /* loaded from: classes2.dex */
    public static class Builder<T> {

        /* renamed from: a */
        public final Set<Class<? super T>> f26768a;

        /* renamed from: b */
        public final Set<Dependency> f26769b;

        /* renamed from: c */
        public int f26770c;

        /* renamed from: d */
        public int f26771d;

        /* renamed from: e */
        public ComponentFactory<T> f26772e;

        /* renamed from: f */
        public Set<Class<?>> f26773f;

        /* renamed from: b */
        public Builder<T> m16608b() {
            m16613a(2);
            return this;
        }

        /* renamed from: c */
        public final Builder<T> m16607c() {
            this.f26771d = 1;
            return this;
        }

        @SafeVarargs
        public Builder(Class<T> cls, Class<? super T>... clsArr) {
            this.f26768a = new HashSet();
            this.f26769b = new HashSet();
            this.f26770c = 0;
            this.f26771d = 0;
            this.f26773f = new HashSet();
            Preconditions.m16567a(cls, "Null interface");
            this.f26768a.add(cls);
            for (Class<? super T> cls2 : clsArr) {
                Preconditions.m16567a(cls2, "Null interface");
            }
            Collections.addAll(this.f26768a, clsArr);
        }

        /* renamed from: a */
        public Builder<T> m16610a(Dependency dependency) {
            Preconditions.m16567a(dependency, "Null dependency");
            m16609a(dependency.m16580a());
            this.f26769b.add(dependency);
            return this;
        }

        /* renamed from: a */
        public final Builder<T> m16613a(int i) {
            Preconditions.m16565b(this.f26770c == 0, "Instantiation type has already been set.");
            this.f26770c = i;
            return this;
        }

        /* renamed from: a */
        public final void m16609a(Class<?> cls) {
            Preconditions.m16566a(!this.f26768a.contains(cls), "Components are not allowed to depend on interfaces they themselves provide.");
        }

        /* renamed from: a */
        public Builder<T> m16611a(ComponentFactory<T> componentFactory) {
            Preconditions.m16567a(componentFactory, "Null factory");
            this.f26772e = componentFactory;
            return this;
        }

        /* renamed from: a */
        public Component<T> m16614a() {
            Preconditions.m16565b(this.f26772e != null, "Missing required property: factory.");
            return new Component<>(new HashSet(this.f26768a), new HashSet(this.f26769b), this.f26770c, this.f26771d, this.f26772e, this.f26773f);
        }
    }

    /* renamed from: a */
    public static /* synthetic */ Object m16628a(Object obj, ComponentContainer componentContainer) {
        return obj;
    }

    /* renamed from: b */
    public static /* synthetic */ Object m16623b(Object obj, ComponentContainer componentContainer) {
        return obj;
    }

    /* renamed from: c */
    public static /* synthetic */ Object m16621c(Object obj, ComponentContainer componentContainer) {
        return obj;
    }

    /* renamed from: a */
    public Set<Dependency> m16631a() {
        return this.f26763b;
    }

    /* renamed from: b */
    public ComponentFactory<T> m16625b() {
        return this.f26766e;
    }

    /* renamed from: c */
    public Set<Class<? super T>> m16622c() {
        return this.f26762a;
    }

    /* renamed from: d */
    public Set<Class<?>> m16620d() {
        return this.f26767f;
    }

    /* renamed from: e */
    public boolean m16619e() {
        return this.f26764c == 1;
    }

    /* renamed from: f */
    public boolean m16618f() {
        return this.f26764c == 2;
    }

    /* renamed from: g */
    public boolean m16617g() {
        return this.f26765d == 0;
    }

    public String toString() {
        return "Component<" + Arrays.toString(this.f26762a.toArray()) + ">{" + this.f26764c + ", type=" + this.f26765d + ", deps=" + Arrays.toString(this.f26763b.toArray()) + "}";
    }

    public Component(Set<Class<? super T>> set, Set<Dependency> set2, int i, int i2, ComponentFactory<T> componentFactory, Set<Class<?>> set3) {
        this.f26762a = Collections.unmodifiableSet(set);
        this.f26763b = Collections.unmodifiableSet(set2);
        this.f26764c = i;
        this.f26765d = i2;
        this.f26766e = componentFactory;
        this.f26767f = Collections.unmodifiableSet(set3);
    }

    /* renamed from: a */
    public static <T> Builder<T> m16630a(Class<T> cls) {
        return new Builder<>(cls, new Class[0]);
    }

    /* renamed from: b */
    public static <T> Builder<T> m16624b(Class<T> cls) {
        Builder<T> a = m16630a(cls);
        a.m16607c();
        return a;
    }

    @SafeVarargs
    /* renamed from: a */
    public static <T> Builder<T> m16629a(Class<T> cls, Class<? super T>... clsArr) {
        return new Builder<>(cls, clsArr);
    }

    @SafeVarargs
    /* renamed from: a */
    public static <T> Component<T> m16626a(T t, Class<T> cls, Class<? super T>... clsArr) {
        return m16629a(cls, clsArr).m16611a(Component$$Lambda$2.m16616a(t)).m16614a();
    }

    /* renamed from: a */
    public static <T> Component<T> m16627a(T t, Class<T> cls) {
        return m16624b(cls).m16611a(Component$$Lambda$3.m16615a(t)).m16614a();
    }
}
