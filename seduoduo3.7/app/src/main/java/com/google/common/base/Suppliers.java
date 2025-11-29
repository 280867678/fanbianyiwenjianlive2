package com.google.common.base;

import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.VisibleForTesting;
import java.io.Serializable;

@GwtCompatible
/* loaded from: classes.dex */
public final class Suppliers {

    @VisibleForTesting
    /* loaded from: classes.dex */
    static class ExpiringMemoizingSupplier<T> implements Supplier<T>, Serializable {

        /* renamed from: a */
        public final Supplier<T> f24523a;

        /* renamed from: b */
        public final long f24524b;

        /* renamed from: c */
        public volatile transient T f24525c;

        /* renamed from: d */
        public volatile transient long f24526d;

        @Override // com.google.common.base.Supplier
        public T get() {
            long j = this.f24526d;
            long b = Platform.m19040b();
            if (j == 0 || b - j >= 0) {
                synchronized (this) {
                    if (j == this.f24526d) {
                        T t = this.f24523a.get();
                        this.f24525c = t;
                        long j2 = b + this.f24524b;
                        if (j2 == 0) {
                            j2 = 1;
                        }
                        this.f24526d = j2;
                        return t;
                    }
                }
            }
            return this.f24525c;
        }

        public String toString() {
            return "Suppliers.memoizeWithExpiration(" + this.f24523a + ", " + this.f24524b + ", NANOS)";
        }
    }

    @VisibleForTesting
    /* loaded from: classes.dex */
    static class MemoizingSupplier<T> implements Supplier<T>, Serializable {

        /* renamed from: a */
        public final Supplier<T> f24527a;

        /* renamed from: b */
        public volatile transient boolean f24528b;

        /* renamed from: c */
        public transient T f24529c;

        @Override // com.google.common.base.Supplier
        public T get() {
            if (!this.f24528b) {
                synchronized (this) {
                    if (!this.f24528b) {
                        T t = this.f24527a.get();
                        this.f24529c = t;
                        this.f24528b = true;
                        return t;
                    }
                }
            }
            return this.f24529c;
        }

        public String toString() {
            Object obj;
            StringBuilder sb = new StringBuilder();
            sb.append("Suppliers.memoize(");
            if (this.f24528b) {
                obj = "<supplier that returned " + this.f24529c + ">";
            } else {
                obj = this.f24527a;
            }
            sb.append(obj);
            sb.append(")");
            return sb.toString();
        }
    }

    @VisibleForTesting
    /* loaded from: classes.dex */
    static class NonSerializableMemoizingSupplier<T> implements Supplier<T> {

        /* renamed from: a */
        public volatile Supplier<T> f24530a;

        /* renamed from: b */
        public volatile boolean f24531b;

        /* renamed from: c */
        public T f24532c;

        @Override // com.google.common.base.Supplier
        public T get() {
            if (!this.f24531b) {
                synchronized (this) {
                    if (!this.f24531b) {
                        T t = this.f24530a.get();
                        this.f24532c = t;
                        this.f24531b = true;
                        this.f24530a = null;
                        return t;
                    }
                }
            }
            return this.f24532c;
        }

        public String toString() {
            Object obj = this.f24530a;
            StringBuilder sb = new StringBuilder();
            sb.append("Suppliers.memoize(");
            if (obj == null) {
                obj = "<supplier that returned " + this.f24532c + ">";
            }
            sb.append(obj);
            sb.append(")");
            return sb.toString();
        }
    }

    /* loaded from: classes.dex */
    private static class SupplierComposition<F, T> implements Supplier<T>, Serializable {

        /* renamed from: a */
        public final Function<? super F, T> f24533a;

        /* renamed from: b */
        public final Supplier<F> f24534b;

        public boolean equals(Object obj) {
            if (!(obj instanceof SupplierComposition)) {
                return false;
            }
            SupplierComposition supplierComposition = (SupplierComposition) obj;
            return this.f24533a.equals(supplierComposition.f24533a) && this.f24534b.equals(supplierComposition.f24534b);
        }

        @Override // com.google.common.base.Supplier
        public T get() {
            return this.f24533a.apply((F) this.f24534b.get());
        }

        public int hashCode() {
            return Objects.m19051a(this.f24533a, this.f24534b);
        }

        public String toString() {
            return "Suppliers.compose(" + this.f24533a + ", " + this.f24534b + ")";
        }
    }

    /* loaded from: classes.dex */
    private interface SupplierFunction<T> extends Function<Supplier<T>, T> {
    }

    /* loaded from: classes.dex */
    private enum SupplierFunctionImpl implements SupplierFunction<Object> {
        INSTANCE;

        /* renamed from: a */
        public Object apply(Supplier<Object> supplier) {
            return supplier.get();
        }

        @Override // java.lang.Enum
        public String toString() {
            return "Suppliers.supplierFunction()";
        }
    }

    /* loaded from: classes.dex */
    private static class SupplierOfInstance<T> implements Supplier<T>, Serializable {

        /* renamed from: a */
        public final T f24537a;

        public SupplierOfInstance(T t) {
            this.f24537a = t;
        }

        public boolean equals(Object obj) {
            if (obj instanceof SupplierOfInstance) {
                return Objects.m19052a(this.f24537a, ((SupplierOfInstance) obj).f24537a);
            }
            return false;
        }

        @Override // com.google.common.base.Supplier
        public T get() {
            return this.f24537a;
        }

        public int hashCode() {
            return Objects.m19051a(this.f24537a);
        }

        public String toString() {
            return "Suppliers.ofInstance(" + this.f24537a + ")";
        }
    }

    /* loaded from: classes.dex */
    private static class ThreadSafeSupplier<T> implements Supplier<T>, Serializable {

        /* renamed from: a */
        public final Supplier<T> f24538a;

        @Override // com.google.common.base.Supplier
        public T get() {
            T t;
            synchronized (this.f24538a) {
                t = this.f24538a.get();
            }
            return t;
        }

        public String toString() {
            return "Suppliers.synchronizedSupplier(" + this.f24538a + ")";
        }
    }

    /* renamed from: a */
    public static <T> Supplier<T> m18957a(T t) {
        return new SupplierOfInstance(t);
    }
}
