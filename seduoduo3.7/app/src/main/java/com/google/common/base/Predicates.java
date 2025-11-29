package com.google.common.base;

import com.google.common.annotations.GwtIncompatible;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

/* loaded from: classes.dex */
public final class Predicates {

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class AndPredicate<T> implements Predicate<T>, Serializable {

        /* renamed from: a */
        public final List<? extends Predicate<? super T>> f24454a;

        @Override // com.google.common.base.Predicate
        public boolean apply(T t) {
            for (int i = 0; i < this.f24454a.size(); i++) {
                if (!this.f24454a.get(i).apply(t)) {
                    return false;
                }
            }
            return true;
        }

        @Override // com.google.common.base.Predicate
        public boolean equals(Object obj) {
            if (obj instanceof AndPredicate) {
                return this.f24454a.equals(((AndPredicate) obj).f24454a);
            }
            return false;
        }

        public int hashCode() {
            return this.f24454a.hashCode() + 306654252;
        }

        public String toString() {
            return Predicates.m19002b("and", this.f24454a);
        }

        public AndPredicate(List<? extends Predicate<? super T>> list) {
            this.f24454a = list;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class CompositionPredicate<A, B> implements Predicate<A>, Serializable {

        /* renamed from: a */
        public final Predicate<B> f24455a;

        /* renamed from: b */
        public final Function<A, ? extends B> f24456b;

        @Override // com.google.common.base.Predicate
        public boolean apply(A a) {
            return this.f24455a.apply(this.f24456b.apply(a));
        }

        @Override // com.google.common.base.Predicate
        public boolean equals(Object obj) {
            if (!(obj instanceof CompositionPredicate)) {
                return false;
            }
            CompositionPredicate compositionPredicate = (CompositionPredicate) obj;
            return this.f24456b.equals(compositionPredicate.f24456b) && this.f24455a.equals(compositionPredicate.f24455a);
        }

        public int hashCode() {
            return this.f24456b.hashCode() ^ this.f24455a.hashCode();
        }

        public String toString() {
            return this.f24455a + "(" + this.f24456b + ")";
        }

        public CompositionPredicate(Predicate<B> predicate, Function<A, ? extends B> function) {
            Preconditions.m19035a(predicate);
            this.f24455a = predicate;
            Preconditions.m19035a(function);
            this.f24456b = function;
        }
    }

    @GwtIncompatible
    /* loaded from: classes.dex */
    private static class ContainsPatternFromStringPredicate extends ContainsPatternPredicate {
        @Override // com.google.common.base.Predicates.ContainsPatternPredicate
        public String toString() {
            return "Predicates.containsPattern(" + this.f24457a.mo19084c() + ")";
        }
    }

    @GwtIncompatible
    /* loaded from: classes.dex */
    private static class ContainsPatternPredicate implements Predicate<CharSequence>, Serializable {

        /* renamed from: a */
        public final CommonPattern f24457a;

        /* renamed from: a */
        public boolean apply(CharSequence charSequence) {
            return this.f24457a.mo19086a(charSequence).mo19081b();
        }

        @Override // com.google.common.base.Predicate
        public boolean equals(Object obj) {
            if (!(obj instanceof ContainsPatternPredicate)) {
                return false;
            }
            ContainsPatternPredicate containsPatternPredicate = (ContainsPatternPredicate) obj;
            return Objects.m19052a(this.f24457a.mo19084c(), containsPatternPredicate.f24457a.mo19084c()) && this.f24457a.mo19085b() == containsPatternPredicate.f24457a.mo19085b();
        }

        public int hashCode() {
            return Objects.m19051a(this.f24457a.mo19084c(), Integer.valueOf(this.f24457a.mo19085b()));
        }

        public String toString() {
            String toStringHelper = MoreObjects.m19062a(this.f24457a).m19055a("pattern", this.f24457a.mo19084c()).m19057a("pattern.flags", this.f24457a.mo19085b()).toString();
            return "Predicates.contains(" + toStringHelper + ")";
        }
    }

    /* loaded from: classes.dex */
    private static class InPredicate<T> implements Predicate<T>, Serializable {

        /* renamed from: a */
        public final Collection<?> f24458a;

        @Override // com.google.common.base.Predicate
        public boolean apply(T t) {
            try {
                return this.f24458a.contains(t);
            } catch (ClassCastException | NullPointerException unused) {
                return false;
            }
        }

        @Override // com.google.common.base.Predicate
        public boolean equals(Object obj) {
            if (obj instanceof InPredicate) {
                return this.f24458a.equals(((InPredicate) obj).f24458a);
            }
            return false;
        }

        public int hashCode() {
            return this.f24458a.hashCode();
        }

        public String toString() {
            return "Predicates.in(" + this.f24458a + ")";
        }

        public InPredicate(Collection<?> collection) {
            Preconditions.m19035a(collection);
            this.f24458a = collection;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @GwtIncompatible
    /* loaded from: classes.dex */
    public static class InstanceOfPredicate implements Predicate<Object>, Serializable {

        /* renamed from: a */
        public final Class<?> f24459a;

        @Override // com.google.common.base.Predicate
        public boolean apply(Object obj) {
            return this.f24459a.isInstance(obj);
        }

        @Override // com.google.common.base.Predicate
        public boolean equals(Object obj) {
            return (obj instanceof InstanceOfPredicate) && this.f24459a == ((InstanceOfPredicate) obj).f24459a;
        }

        public int hashCode() {
            return this.f24459a.hashCode();
        }

        public String toString() {
            return "Predicates.instanceOf(" + this.f24459a.getName() + ")";
        }

        public InstanceOfPredicate(Class<?> cls) {
            Preconditions.m19035a(cls);
            this.f24459a = cls;
        }
    }

    /* loaded from: classes.dex */
    private static class IsEqualToPredicate<T> implements Predicate<T>, Serializable {

        /* renamed from: a */
        public final T f24460a;

        @Override // com.google.common.base.Predicate
        public boolean apply(T t) {
            return this.f24460a.equals(t);
        }

        @Override // com.google.common.base.Predicate
        public boolean equals(Object obj) {
            if (obj instanceof IsEqualToPredicate) {
                return this.f24460a.equals(((IsEqualToPredicate) obj).f24460a);
            }
            return false;
        }

        public int hashCode() {
            return this.f24460a.hashCode();
        }

        public String toString() {
            return "Predicates.equalTo(" + this.f24460a + ")";
        }

        public IsEqualToPredicate(T t) {
            this.f24460a = t;
        }
    }

    /* loaded from: classes.dex */
    private static class NotPredicate<T> implements Predicate<T>, Serializable {

        /* renamed from: a */
        public final Predicate<T> f24461a;

        public NotPredicate(Predicate<T> predicate) {
            Preconditions.m19035a(predicate);
            this.f24461a = predicate;
        }

        @Override // com.google.common.base.Predicate
        public boolean apply(T t) {
            return !this.f24461a.apply(t);
        }

        @Override // com.google.common.base.Predicate
        public boolean equals(Object obj) {
            if (obj instanceof NotPredicate) {
                return this.f24461a.equals(((NotPredicate) obj).f24461a);
            }
            return false;
        }

        public int hashCode() {
            return ~this.f24461a.hashCode();
        }

        public String toString() {
            return "Predicates.not(" + this.f24461a + ")";
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public enum ObjectPredicate implements Predicate<Object> {
        ALWAYS_TRUE { // from class: com.google.common.base.Predicates.ObjectPredicate.1
            @Override // com.google.common.base.Predicate
            public boolean apply(Object obj) {
                return true;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "Predicates.alwaysTrue()";
            }
        },
        ALWAYS_FALSE { // from class: com.google.common.base.Predicates.ObjectPredicate.2
            @Override // com.google.common.base.Predicate
            public boolean apply(Object obj) {
                return false;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "Predicates.alwaysFalse()";
            }
        },
        IS_NULL { // from class: com.google.common.base.Predicates.ObjectPredicate.3
            @Override // com.google.common.base.Predicate
            public boolean apply(Object obj) {
                return obj == null;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "Predicates.isNull()";
            }
        },
        NOT_NULL { // from class: com.google.common.base.Predicates.ObjectPredicate.4
            @Override // com.google.common.base.Predicate
            public boolean apply(Object obj) {
                return obj != null;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "Predicates.notNull()";
            }
        };

        /* renamed from: c */
        public <T> Predicate<T> m19000c() {
            return this;
        }
    }

    /* loaded from: classes.dex */
    private static class OrPredicate<T> implements Predicate<T>, Serializable {

        /* renamed from: a */
        public final List<? extends Predicate<? super T>> f24467a;

        @Override // com.google.common.base.Predicate
        public boolean apply(T t) {
            for (int i = 0; i < this.f24467a.size(); i++) {
                if (this.f24467a.get(i).apply(t)) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.google.common.base.Predicate
        public boolean equals(Object obj) {
            if (obj instanceof OrPredicate) {
                return this.f24467a.equals(((OrPredicate) obj).f24467a);
            }
            return false;
        }

        public int hashCode() {
            return this.f24467a.hashCode() + 87855567;
        }

        public String toString() {
            return Predicates.m19002b("or", this.f24467a);
        }
    }

    @GwtIncompatible
    /* loaded from: classes.dex */
    private static class SubtypeOfPredicate implements Predicate<Class<?>>, Serializable {

        /* renamed from: a */
        public final Class<?> f24468a;

        /* renamed from: a */
        public boolean apply(Class<?> cls) {
            return this.f24468a.isAssignableFrom(cls);
        }

        @Override // com.google.common.base.Predicate
        public boolean equals(Object obj) {
            return (obj instanceof SubtypeOfPredicate) && this.f24468a == ((SubtypeOfPredicate) obj).f24468a;
        }

        public int hashCode() {
            return this.f24468a.hashCode();
        }

        public String toString() {
            return "Predicates.subtypeOf(" + this.f24468a.getName() + ")";
        }
    }

    /* renamed from: b */
    public static <T> Predicate<T> m19004b() {
        return ObjectPredicate.IS_NULL.m19000c();
    }

    /* renamed from: a */
    public static <T> Predicate<T> m19012a() {
        return ObjectPredicate.ALWAYS_TRUE.m19000c();
    }

    /* renamed from: b */
    public static String m19002b(String str, Iterable<?> iterable) {
        StringBuilder sb = new StringBuilder("Predicates.");
        sb.append(str);
        sb.append('(');
        boolean z = true;
        for (Object obj : iterable) {
            if (!z) {
                sb.append(',');
            }
            sb.append(obj);
            z = false;
        }
        sb.append(')');
        return sb.toString();
    }

    /* renamed from: a */
    public static <T> Predicate<T> m19011a(Predicate<T> predicate) {
        return new NotPredicate(predicate);
    }

    /* renamed from: a */
    public static <T> Predicate<T> m19009a(Predicate<? super T> predicate, Predicate<? super T> predicate2) {
        Preconditions.m19035a(predicate);
        Preconditions.m19035a(predicate2);
        return new AndPredicate(m19003b(predicate, predicate2));
    }

    /* renamed from: a */
    public static <T> Predicate<T> m19007a(T t) {
        return t == null ? m19004b() : new IsEqualToPredicate(t);
    }

    @GwtIncompatible
    /* renamed from: a */
    public static Predicate<Object> m19008a(Class<?> cls) {
        return new InstanceOfPredicate(cls);
    }

    /* renamed from: a */
    public static <T> Predicate<T> m19005a(Collection<? extends T> collection) {
        return new InPredicate(collection);
    }

    /* renamed from: b */
    public static <T> List<Predicate<? super T>> m19003b(Predicate<? super T> predicate, Predicate<? super T> predicate2) {
        return Arrays.asList(predicate, predicate2);
    }

    /* renamed from: a */
    public static <A, B> Predicate<A> m19010a(Predicate<B> predicate, Function<A, ? extends B> function) {
        return new CompositionPredicate(predicate, function);
    }
}
