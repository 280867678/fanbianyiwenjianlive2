package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import com.google.common.primitives.Booleans;
import java.io.Serializable;
import java.lang.Comparable;
import java.util.NoSuchElementException;

@GwtCompatible
/* loaded from: classes2.dex */
public abstract class Cut<C extends Comparable> implements Comparable<Cut<C>>, Serializable {

    /* renamed from: a */
    public final C f24900a;

    /* renamed from: com.google.common.collect.Cut$1 */
    /* loaded from: classes2.dex */
    static /* synthetic */ class C35481 {

        /* renamed from: a */
        public static final /* synthetic */ int[] f24901a = new int[BoundType.values().length];

        static {
            try {
                f24901a[BoundType.CLOSED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f24901a[BoundType.OPEN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static final class AboveAll extends Cut<Comparable<?>> {

        /* renamed from: b */
        public static final AboveAll f24902b = new AboveAll();

        public AboveAll() {
            super(null);
        }

        @Override // com.google.common.collect.Cut
        /* renamed from: a */
        public int compareTo(Cut<Comparable<?>> cut) {
            return cut == this ? 0 : 1;
        }

        @Override // com.google.common.collect.Cut
        /* renamed from: a */
        public Cut<Comparable<?>> mo18569a(BoundType boundType, DiscreteDomain<Comparable<?>> discreteDomain) {
            throw new AssertionError("this statement should be unreachable");
        }

        @Override // com.google.common.collect.Cut
        /* renamed from: b */
        public Cut<Comparable<?>> mo18567b(BoundType boundType, DiscreteDomain<Comparable<?>> discreteDomain) {
            throw new IllegalStateException();
        }

        @Override // com.google.common.collect.Cut
        /* renamed from: c */
        public Comparable<?> mo18564c(DiscreteDomain<Comparable<?>> discreteDomain) {
            throw new AssertionError();
        }

        @Override // com.google.common.collect.Cut
        /* renamed from: c */
        public boolean mo18563c(Comparable<?> comparable) {
            return false;
        }

        @Override // com.google.common.collect.Cut
        /* renamed from: e */
        public Comparable<?> mo18571e() {
            throw new IllegalStateException("range unbounded on this side");
        }

        @Override // com.google.common.collect.Cut
        /* renamed from: f */
        public BoundType mo18562f() {
            throw new AssertionError("this statement should be unreachable");
        }

        @Override // com.google.common.collect.Cut
        /* renamed from: g */
        public BoundType mo18561g() {
            throw new IllegalStateException();
        }

        @Override // com.google.common.collect.Cut
        public int hashCode() {
            return System.identityHashCode(this);
        }

        public String toString() {
            return "+∞";
        }

        @Override // com.google.common.collect.Cut
        /* renamed from: a */
        public void mo18568a(StringBuilder sb) {
            throw new AssertionError();
        }

        @Override // com.google.common.collect.Cut
        /* renamed from: b */
        public void mo18565b(StringBuilder sb) {
            sb.append("+∞)");
        }

        @Override // com.google.common.collect.Cut
        /* renamed from: b */
        public Comparable<?> mo18566b(DiscreteDomain<Comparable<?>> discreteDomain) {
            return discreteDomain.mo18535b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static final class AboveValue<C extends Comparable> extends Cut<C> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AboveValue(C c) {
            super(c);
            Preconditions.m19035a(c);
        }

        @Override // com.google.common.collect.Cut
        /* renamed from: a */
        public Cut<C> mo18569a(BoundType boundType, DiscreteDomain<C> discreteDomain) {
            int i = C35481.f24901a[boundType.ordinal()];
            if (i == 1) {
                C a = discreteDomain.mo18541a(this.f24900a);
                return a == null ? Cut.m18575d() : Cut.m18577b(a);
            } else if (i == 2) {
                return this;
            } else {
                throw new AssertionError();
            }
        }

        @Override // com.google.common.collect.Cut
        /* renamed from: b */
        public Cut<C> mo18567b(BoundType boundType, DiscreteDomain<C> discreteDomain) {
            int i = C35481.f24901a[boundType.ordinal()];
            if (i == 1) {
                return this;
            }
            if (i == 2) {
                C a = discreteDomain.mo18541a(this.f24900a);
                return a == null ? Cut.m18576c() : Cut.m18577b(a);
            }
            throw new AssertionError();
        }

        @Override // com.google.common.collect.Cut
        /* renamed from: c */
        public boolean mo18563c(C c) {
            return Range.m17822a(this.f24900a, c) < 0;
        }

        @Override // com.google.common.collect.Cut, java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(Object obj) {
            return Cut.super.mo18573a((Cut) ((Cut) obj));
        }

        @Override // com.google.common.collect.Cut
        /* renamed from: f */
        public BoundType mo18562f() {
            return BoundType.OPEN;
        }

        @Override // com.google.common.collect.Cut
        /* renamed from: g */
        public BoundType mo18561g() {
            return BoundType.CLOSED;
        }

        @Override // com.google.common.collect.Cut
        public int hashCode() {
            return ~this.f24900a.hashCode();
        }

        public String toString() {
            return "/" + this.f24900a + "\\";
        }

        @Override // com.google.common.collect.Cut
        /* renamed from: c */
        public C mo18564c(DiscreteDomain<C> discreteDomain) {
            return discreteDomain.mo18541a(this.f24900a);
        }

        @Override // com.google.common.collect.Cut
        /* renamed from: a */
        public void mo18568a(StringBuilder sb) {
            sb.append('(');
            sb.append(this.f24900a);
        }

        @Override // com.google.common.collect.Cut
        /* renamed from: b */
        public void mo18565b(StringBuilder sb) {
            sb.append(this.f24900a);
            sb.append(']');
        }

        @Override // com.google.common.collect.Cut
        /* renamed from: a */
        public Cut<C> mo18572a(DiscreteDomain<C> discreteDomain) {
            C c = mo18564c(discreteDomain);
            return c != null ? Cut.m18577b(c) : Cut.m18576c();
        }

        @Override // com.google.common.collect.Cut
        /* renamed from: b */
        public C mo18566b(DiscreteDomain<C> discreteDomain) {
            return this.f24900a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static final class BelowAll extends Cut<Comparable<?>> {

        /* renamed from: b */
        public static final BelowAll f24903b = new BelowAll();

        public BelowAll() {
            super(null);
        }

        @Override // com.google.common.collect.Cut
        /* renamed from: a */
        public int compareTo(Cut<Comparable<?>> cut) {
            return cut == this ? 0 : -1;
        }

        @Override // com.google.common.collect.Cut
        /* renamed from: a */
        public Cut<Comparable<?>> mo18569a(BoundType boundType, DiscreteDomain<Comparable<?>> discreteDomain) {
            throw new IllegalStateException();
        }

        @Override // com.google.common.collect.Cut
        /* renamed from: b */
        public Cut<Comparable<?>> mo18567b(BoundType boundType, DiscreteDomain<Comparable<?>> discreteDomain) {
            throw new AssertionError("this statement should be unreachable");
        }

        @Override // com.google.common.collect.Cut
        /* renamed from: c */
        public Comparable<?> mo18564c(DiscreteDomain<Comparable<?>> discreteDomain) {
            return discreteDomain.mo18532c();
        }

        @Override // com.google.common.collect.Cut
        /* renamed from: c */
        public boolean mo18563c(Comparable<?> comparable) {
            return true;
        }

        @Override // com.google.common.collect.Cut
        /* renamed from: e */
        public Comparable<?> mo18571e() {
            throw new IllegalStateException("range unbounded on this side");
        }

        @Override // com.google.common.collect.Cut
        /* renamed from: f */
        public BoundType mo18562f() {
            throw new IllegalStateException();
        }

        @Override // com.google.common.collect.Cut
        /* renamed from: g */
        public BoundType mo18561g() {
            throw new AssertionError("this statement should be unreachable");
        }

        @Override // com.google.common.collect.Cut
        public int hashCode() {
            return System.identityHashCode(this);
        }

        public String toString() {
            return "-∞";
        }

        @Override // com.google.common.collect.Cut
        /* renamed from: a */
        public void mo18568a(StringBuilder sb) {
            sb.append("(-∞");
        }

        @Override // com.google.common.collect.Cut
        /* renamed from: b */
        public void mo18565b(StringBuilder sb) {
            throw new AssertionError();
        }

        @Override // com.google.common.collect.Cut
        /* renamed from: a */
        public Cut<Comparable<?>> mo18572a(DiscreteDomain<Comparable<?>> discreteDomain) {
            try {
                return Cut.m18577b(discreteDomain.mo18532c());
            } catch (NoSuchElementException unused) {
                return this;
            }
        }

        @Override // com.google.common.collect.Cut
        /* renamed from: b */
        public Comparable<?> mo18566b(DiscreteDomain<Comparable<?>> discreteDomain) {
            throw new AssertionError();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static final class BelowValue<C extends Comparable> extends Cut<C> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BelowValue(C c) {
            super(c);
            Preconditions.m19035a(c);
        }

        @Override // com.google.common.collect.Cut
        /* renamed from: a */
        public Cut<C> mo18569a(BoundType boundType, DiscreteDomain<C> discreteDomain) {
            int i = C35481.f24901a[boundType.ordinal()];
            if (i == 1) {
                return this;
            }
            if (i == 2) {
                C b = discreteDomain.mo18534b(this.f24900a);
                return b == null ? Cut.m18575d() : new AboveValue(b);
            }
            throw new AssertionError();
        }

        @Override // com.google.common.collect.Cut
        /* renamed from: b */
        public Cut<C> mo18567b(BoundType boundType, DiscreteDomain<C> discreteDomain) {
            int i = C35481.f24901a[boundType.ordinal()];
            if (i == 1) {
                C b = discreteDomain.mo18534b(this.f24900a);
                return b == null ? Cut.m18576c() : new AboveValue(b);
            } else if (i == 2) {
                return this;
            } else {
                throw new AssertionError();
            }
        }

        @Override // com.google.common.collect.Cut
        /* renamed from: c */
        public boolean mo18563c(C c) {
            return Range.m17822a(this.f24900a, c) <= 0;
        }

        @Override // com.google.common.collect.Cut, java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(Object obj) {
            return Cut.super.mo18573a((Cut) ((Cut) obj));
        }

        @Override // com.google.common.collect.Cut
        /* renamed from: f */
        public BoundType mo18562f() {
            return BoundType.CLOSED;
        }

        @Override // com.google.common.collect.Cut
        /* renamed from: g */
        public BoundType mo18561g() {
            return BoundType.OPEN;
        }

        @Override // com.google.common.collect.Cut
        public int hashCode() {
            return this.f24900a.hashCode();
        }

        public String toString() {
            return "\\" + this.f24900a + "/";
        }

        @Override // com.google.common.collect.Cut
        /* renamed from: c */
        public C mo18564c(DiscreteDomain<C> discreteDomain) {
            return this.f24900a;
        }

        @Override // com.google.common.collect.Cut
        /* renamed from: a */
        public void mo18568a(StringBuilder sb) {
            sb.append('[');
            sb.append(this.f24900a);
        }

        @Override // com.google.common.collect.Cut
        /* renamed from: b */
        public void mo18565b(StringBuilder sb) {
            sb.append(this.f24900a);
            sb.append(')');
        }

        @Override // com.google.common.collect.Cut
        /* renamed from: b */
        public C mo18566b(DiscreteDomain<C> discreteDomain) {
            return discreteDomain.mo18534b(this.f24900a);
        }
    }

    public Cut(C c) {
        this.f24900a = c;
    }

    /* renamed from: b */
    public static <C extends Comparable> Cut<C> m18577b(C c) {
        return new BelowValue(c);
    }

    /* renamed from: c */
    public static <C extends Comparable> Cut<C> m18576c() {
        return AboveAll.f24902b;
    }

    /* renamed from: d */
    public static <C extends Comparable> Cut<C> m18575d() {
        return BelowAll.f24903b;
    }

    /* renamed from: a */
    public int mo18573a(Cut<C> cut) {
        if (cut == m18575d()) {
            return 1;
        }
        if (cut == m18576c()) {
            return -1;
        }
        int a = Range.m17822a(this.f24900a, cut.f24900a);
        return a != 0 ? a : Booleans.m17199a(this instanceof AboveValue, cut instanceof AboveValue);
    }

    /* renamed from: a */
    public abstract Cut<C> mo18569a(BoundType boundType, DiscreteDomain<C> discreteDomain);

    /* renamed from: a */
    public Cut<C> mo18572a(DiscreteDomain<C> discreteDomain) {
        return this;
    }

    /* renamed from: a */
    public abstract void mo18568a(StringBuilder sb);

    /* renamed from: b */
    public abstract Cut<C> mo18567b(BoundType boundType, DiscreteDomain<C> discreteDomain);

    /* renamed from: b */
    public abstract C mo18566b(DiscreteDomain<C> discreteDomain);

    /* renamed from: b */
    public abstract void mo18565b(StringBuilder sb);

    /* renamed from: c */
    public abstract C mo18564c(DiscreteDomain<C> discreteDomain);

    /* renamed from: c */
    public abstract boolean mo18563c(C c);

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return mo18573a((Cut) ((Cut) obj));
    }

    /* renamed from: e */
    public C mo18571e() {
        return this.f24900a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Cut)) {
            return false;
        }
        try {
            return mo18573a((Cut) ((Cut) obj)) == 0;
        } catch (ClassCastException unused) {
            return false;
        }
    }

    /* renamed from: f */
    public abstract BoundType mo18562f();

    /* renamed from: g */
    public abstract BoundType mo18561g();

    public abstract int hashCode();

    /* renamed from: a */
    public static <C extends Comparable> Cut<C> m18578a(C c) {
        return new AboveValue(c);
    }
}
