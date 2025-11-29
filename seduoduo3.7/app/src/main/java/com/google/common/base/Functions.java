package com.google.common.base;

import com.google.common.annotations.GwtCompatible;
import java.io.Serializable;
import java.util.Map;

@GwtCompatible
/* loaded from: classes.dex */
public final class Functions {

    /* loaded from: classes.dex */
    private static class ConstantFunction<E> implements Function<Object, E>, Serializable {

        /* renamed from: a */
        public final E f24421a;

        @Override // com.google.common.base.Function
        public E apply(Object obj) {
            return this.f24421a;
        }

        @Override // com.google.common.base.Function
        public boolean equals(Object obj) {
            if (obj instanceof ConstantFunction) {
                return Objects.m19052a(this.f24421a, ((ConstantFunction) obj).f24421a);
            }
            return false;
        }

        public int hashCode() {
            E e = this.f24421a;
            if (e == null) {
                return 0;
            }
            return e.hashCode();
        }

        public String toString() {
            return "Functions.constant(" + this.f24421a + ")";
        }
    }

    /* loaded from: classes.dex */
    private static class ForMapWithDefault<K, V> implements Function<K, V>, Serializable {

        /* renamed from: a */
        public final Map<K, ? extends V> f24422a;

        /* renamed from: b */
        public final V f24423b;

        @Override // com.google.common.base.Function
        public V apply(K k) {
            V v = this.f24422a.get(k);
            return (v != null || this.f24422a.containsKey(k)) ? v : this.f24423b;
        }

        @Override // com.google.common.base.Function
        public boolean equals(Object obj) {
            if (!(obj instanceof ForMapWithDefault)) {
                return false;
            }
            ForMapWithDefault forMapWithDefault = (ForMapWithDefault) obj;
            return this.f24422a.equals(forMapWithDefault.f24422a) && Objects.m19052a(this.f24423b, forMapWithDefault.f24423b);
        }

        public int hashCode() {
            return Objects.m19051a(this.f24422a, this.f24423b);
        }

        public String toString() {
            return "Functions.forMap(" + this.f24422a + ", defaultValue=" + this.f24423b + ")";
        }
    }

    /* loaded from: classes.dex */
    private static class FunctionComposition<A, B, C> implements Function<A, C>, Serializable {

        /* renamed from: a */
        public final Function<B, C> f24424a;

        /* renamed from: b */
        public final Function<A, ? extends B> f24425b;

        @Override // com.google.common.base.Function
        public C apply(A a) {
            return this.f24424a.apply(this.f24425b.apply(a));
        }

        @Override // com.google.common.base.Function
        public boolean equals(Object obj) {
            if (!(obj instanceof FunctionComposition)) {
                return false;
            }
            FunctionComposition functionComposition = (FunctionComposition) obj;
            return this.f24425b.equals(functionComposition.f24425b) && this.f24424a.equals(functionComposition.f24424a);
        }

        public int hashCode() {
            return this.f24425b.hashCode() ^ this.f24424a.hashCode();
        }

        public String toString() {
            return this.f24424a + "(" + this.f24425b + ")";
        }
    }

    /* loaded from: classes.dex */
    private static class FunctionForMapNoDefault<K, V> implements Function<K, V>, Serializable {

        /* renamed from: a */
        public final Map<K, V> f24426a;

        @Override // com.google.common.base.Function
        public V apply(K k) {
            V v = this.f24426a.get(k);
            Preconditions.m19026a(v != null || this.f24426a.containsKey(k), "Key '%s' not present in map", k);
            return v;
        }

        @Override // com.google.common.base.Function
        public boolean equals(Object obj) {
            if (obj instanceof FunctionForMapNoDefault) {
                return this.f24426a.equals(((FunctionForMapNoDefault) obj).f24426a);
            }
            return false;
        }

        public int hashCode() {
            return this.f24426a.hashCode();
        }

        public String toString() {
            return "Functions.forMap(" + this.f24426a + ")";
        }
    }

    /* loaded from: classes.dex */
    private enum IdentityFunction implements Function<Object, Object> {
        INSTANCE;

        @Override // com.google.common.base.Function
        public Object apply(Object obj) {
            return obj;
        }

        @Override // java.lang.Enum
        public String toString() {
            return "Functions.identity()";
        }
    }

    /* loaded from: classes.dex */
    private static class PredicateFunction<T> implements Function<T, Boolean>, Serializable {

        /* renamed from: a */
        public final Predicate<T> f24429a;

        @Override // com.google.common.base.Function
        public boolean equals(Object obj) {
            if (obj instanceof PredicateFunction) {
                return this.f24429a.equals(((PredicateFunction) obj).f24429a);
            }
            return false;
        }

        public int hashCode() {
            return this.f24429a.hashCode();
        }

        public String toString() {
            return "Functions.forPredicate(" + this.f24429a + ")";
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.common.base.Function
        public Boolean apply(T t) {
            return Boolean.valueOf(this.f24429a.apply(t));
        }
    }

    /* loaded from: classes.dex */
    private static class SupplierFunction<T> implements Function<Object, T>, Serializable {

        /* renamed from: a */
        public final Supplier<T> f24430a;

        @Override // com.google.common.base.Function
        public T apply(Object obj) {
            return this.f24430a.get();
        }

        @Override // com.google.common.base.Function
        public boolean equals(Object obj) {
            if (obj instanceof SupplierFunction) {
                return this.f24430a.equals(((SupplierFunction) obj).f24430a);
            }
            return false;
        }

        public int hashCode() {
            return this.f24430a.hashCode();
        }

        public String toString() {
            return "Functions.forSupplier(" + this.f24430a + ")";
        }
    }

    /* loaded from: classes.dex */
    private enum ToStringFunction implements Function<Object, String> {
        INSTANCE;

        @Override // java.lang.Enum
        public String toString() {
            return "Functions.toStringFunction()";
        }

        @Override // com.google.common.base.Function
        public String apply(Object obj) {
            Preconditions.m19035a(obj);
            return obj.toString();
        }
    }
}
