package com.google.common.base;

import com.google.common.annotations.GwtCompatible;
import java.io.Serializable;

@GwtCompatible
/* loaded from: classes.dex */
public abstract class Equivalence<T> {

    /* loaded from: classes.dex */
    static final class Equals extends Equivalence<Object> implements Serializable {

        /* renamed from: a */
        public static final Equals f24407a = new Equals();

        @Override // com.google.common.base.Equivalence
        /* renamed from: a */
        public boolean mo19044a(Object obj, Object obj2) {
            return obj.equals(obj2);
        }

        @Override // com.google.common.base.Equivalence
        /* renamed from: a */
        public int mo19045a(Object obj) {
            return obj.hashCode();
        }
    }

    /* loaded from: classes.dex */
    private static final class EquivalentToPredicate<T> implements Predicate<T>, Serializable {

        /* renamed from: a */
        public final Equivalence<T> f24408a;

        /* renamed from: b */
        public final T f24409b;

        @Override // com.google.common.base.Predicate
        public boolean apply(T t) {
            return this.f24408a.m19096b(t, this.f24409b);
        }

        @Override // com.google.common.base.Predicate
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof EquivalentToPredicate)) {
                return false;
            }
            EquivalentToPredicate equivalentToPredicate = (EquivalentToPredicate) obj;
            return this.f24408a.equals(equivalentToPredicate.f24408a) && Objects.m19052a(this.f24409b, equivalentToPredicate.f24409b);
        }

        public int hashCode() {
            return Objects.m19051a(this.f24408a, this.f24409b);
        }

        public String toString() {
            return this.f24408a + ".equivalentTo(" + this.f24409b + ")";
        }
    }

    /* loaded from: classes.dex */
    static final class Identity extends Equivalence<Object> implements Serializable {

        /* renamed from: a */
        public static final Identity f24410a = new Identity();

        @Override // com.google.common.base.Equivalence
        /* renamed from: a */
        public int mo19045a(Object obj) {
            return System.identityHashCode(obj);
        }

        @Override // com.google.common.base.Equivalence
        /* renamed from: a */
        public boolean mo19044a(Object obj, Object obj2) {
            return false;
        }
    }

    /* loaded from: classes.dex */
    public static final class Wrapper<T> implements Serializable {

        /* renamed from: a */
        public final Equivalence<? super T> f24411a;

        /* renamed from: b */
        public final T f24412b;

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Wrapper)) {
                return false;
            }
            Wrapper wrapper = (Wrapper) obj;
            if (this.f24411a.equals(wrapper.f24411a)) {
                return this.f24411a.m19096b((T) this.f24412b, (T) wrapper.f24412b);
            }
            return false;
        }

        public int hashCode() {
            return this.f24411a.m19097b((T) this.f24412b);
        }

        public String toString() {
            return this.f24411a + ".wrap(" + this.f24412b + ")";
        }
    }

    /* renamed from: c */
    public static Equivalence<Object> m19095c() {
        return Identity.f24410a;
    }

    /* renamed from: a */
    public abstract int mo19045a(T t);

    /* renamed from: a */
    public abstract boolean mo19044a(T t, T t2);

    /* renamed from: b */
    public final boolean m19096b(T t, T t2) {
        if (t == t2) {
            return true;
        }
        if (t == null || t2 == null) {
            return false;
        }
        return mo19044a(t, t2);
    }

    /* renamed from: b */
    public final int m19097b(T t) {
        if (t == null) {
            return 0;
        }
        return mo19045a(t);
    }

    /* renamed from: b */
    public static Equivalence<Object> m19098b() {
        return Equals.f24407a;
    }
}
