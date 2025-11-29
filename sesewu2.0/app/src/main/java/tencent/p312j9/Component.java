package tencent.p312j9;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/* renamed from: tencent.j9.n */
/* loaded from: classes.dex */
public final class Component<T> {

    /* renamed from: a */
    public final Set<Class<? super T>> f11705a;

    /* renamed from: b */
    public final Set<Dependency> f11706b;

    /* renamed from: c */
    public final int f11707c;

    /* renamed from: d */
    public final int f11708d;

    /* renamed from: e */
    public final ComponentFactory<T> f11709e;

    /* renamed from: f */
    public final Set<Class<?>> f11710f;

    /* compiled from: Component.java */
    /* renamed from: tencent.j9.n$b */
    /* loaded from: classes.dex */
    public static class C2632b<T> {

        /* renamed from: a */
        public final Set<Class<? super T>> f11711a;

        /* renamed from: e */
        public ComponentFactory<T> f11715e;

        /* renamed from: b */
        public final Set<Dependency> f11712b = new HashSet();

        /* renamed from: c */
        public int f11713c = 0;

        /* renamed from: d */
        public int f11714d = 0;

        /* renamed from: f */
        public Set<Class<?>> f11716f = new HashSet();

        public C2632b(Class cls, Class[] clsArr, C2631a aVar) {
            HashSet hashSet = new HashSet();
            this.f11711a = hashSet;
            Objects.requireNonNull(cls, "Null interface");
            hashSet.add(cls);
            for (Class cls2 : clsArr) {
                Objects.requireNonNull(cls2, "Null interface");
            }
            Collections.addAll(this.f11711a, clsArr);
        }

        /* renamed from: a */
        public C2632b<T> m7757a(Dependency vVar) {
            if (!this.f11711a.contains(vVar.f11729a)) {
                this.f11712b.add(vVar);
                return this;
            }
            throw new IllegalArgumentException("Components are not allowed to depend on interfaces they themselves provide.");
        }

        /* renamed from: b */
        public Component<T> m7756b() {
            if (this.f11715e != null) {
                return new Component<>(new HashSet(this.f11711a), new HashSet(this.f11712b), this.f11713c, this.f11714d, this.f11715e, this.f11716f, null);
            }
            throw new IllegalStateException("Missing required property: factory.");
        }

        /* renamed from: c */
        public C2632b<T> m7755c() {
            if (this.f11713c == 0) {
                this.f11713c = 2;
                return this;
            }
            throw new IllegalStateException("Instantiation type has already been set.");
        }

        /* renamed from: d */
        public C2632b<T> m7754d(ComponentFactory<T> pVar) {
            this.f11715e = pVar;
            return this;
        }
    }

    public Component(Set set, Set set2, int i, int i2, ComponentFactory pVar, Set set3, C2631a aVar) {
        this.f11705a = Collections.unmodifiableSet(set);
        this.f11706b = Collections.unmodifiableSet(set2);
        this.f11707c = i;
        this.f11708d = i2;
        this.f11709e = pVar;
        this.f11710f = Collections.unmodifiableSet(set3);
    }

    /* renamed from: a */
    public static <T> C2632b<T> m7760a(Class<T> cls) {
        return new C2632b<>(cls, new Class[0], null);
    }

    @SafeVarargs
    /* renamed from: c */
    public static <T> Component<T> m7758c(final T t, Class<T> cls, Class<? super T>... clsArr) {
        C2632b bVar = new C2632b(cls, clsArr, null);
        bVar.m7754d(new ComponentFactory() { // from class: tencent.j9.b
            @Override // tencent.p312j9.ComponentFactory
            /* renamed from: a */
            public final Object mo6791a(ComponentContainer oVar) {
                return t;
            }
        });
        return bVar.m7756b();
    }

    /* renamed from: b */
    public boolean m7759b() {
        return this.f11708d == 0;
    }

    public String toString() {
        return "Component<" + Arrays.toString(this.f11705a.toArray()) + ">{" + this.f11707c + ", type=" + this.f11708d + ", deps=" + Arrays.toString(this.f11706b.toArray()) + "}";
    }
}
