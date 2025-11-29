package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.base.Predicate;
import java.io.Serializable;
import java.lang.Comparable;

@GwtCompatible
/* loaded from: classes2.dex */
public final class Range<C extends Comparable> extends RangeGwtSerializationDependencies implements Predicate<C>, Serializable {

    /* renamed from: a */
    public static final Range<Comparable> f25443a = new Range<>(Cut.m18575d(), Cut.m18576c());

    /* renamed from: b */
    public final Cut<C> f25444b;

    /* renamed from: c */
    public final Cut<C> f25445c;

    /* renamed from: com.google.common.collect.Range$1 */
    /* loaded from: classes2.dex */
    static /* synthetic */ class C36721 {

        /* renamed from: a */
        public static final /* synthetic */ int[] f25446a = new int[BoundType.values().length];

        static {
            try {
                f25446a[BoundType.OPEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f25446a[BoundType.CLOSED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* loaded from: classes2.dex */
    static class LowerBoundFn implements Function<Range, Cut> {

        /* renamed from: a */
        public static final LowerBoundFn f25447a = new LowerBoundFn();

        /* renamed from: a */
        public Cut apply(Range range) {
            return range.f25444b;
        }
    }

    /* loaded from: classes2.dex */
    private static class RangeLexOrdering extends Ordering<Range<?>> implements Serializable {

        /* renamed from: a */
        public static final Ordering<Range<?>> f25448a = new RangeLexOrdering();

        /* renamed from: a */
        public int compare(Range<?> range, Range<?> range2) {
            return ComparisonChain.m18597e().mo18593a(range.f25444b, range2.f25444b).mo18593a(range.f25445c, range2.f25445c).mo18589d();
        }
    }

    /* loaded from: classes2.dex */
    static class UpperBoundFn implements Function<Range, Cut> {

        /* renamed from: a */
        public static final UpperBoundFn f25449a = new UpperBoundFn();

        /* renamed from: a */
        public Cut apply(Range range) {
            return range.f25445c;
        }
    }

    public Range(Cut<C> cut, Cut<C> cut2) {
        Preconditions.m19035a(cut);
        this.f25444b = cut;
        Preconditions.m19035a(cut2);
        this.f25445c = cut2;
        if (cut.mo18573a((Cut) cut2) > 0 || cut == Cut.m18576c() || cut2 == Cut.m18575d()) {
            throw new IllegalArgumentException("Invalid range: " + m17820b((Cut<?>) cut, (Cut<?>) cut2));
        }
    }

    /* renamed from: a */
    public static <C extends Comparable<?>> Range<C> m17828a(Cut<C> cut, Cut<C> cut2) {
        return new Range<>(cut, cut2);
    }

    /* renamed from: b */
    public static <C extends Comparable<?>> Range<C> m17817b(C c, BoundType boundType) {
        int i = C36721.f25446a[boundType.ordinal()];
        if (i == 1) {
            return m17808f(c);
        }
        if (i == 2) {
            return m17814c(c);
        }
        throw new AssertionError();
    }

    /* renamed from: c */
    public static <C extends Comparable<?>> Range<C> m17814c(C c) {
        return m17828a(Cut.m18575d(), Cut.m18578a(c));
    }

    /* renamed from: e */
    public static <C extends Comparable<?>> Range<C> m17810e(C c) {
        return m17828a(Cut.m18578a(c), Cut.m18576c());
    }

    /* renamed from: f */
    public static <C extends Comparable<?>> Function<Range<C>, Cut<C>> m17809f() {
        return LowerBoundFn.f25447a;
    }

    /* renamed from: i */
    public static <C extends Comparable<?>> Ordering<Range<C>> m17805i() {
        return (Ordering<Range<C>>) RangeLexOrdering.f25448a;
    }

    /* renamed from: j */
    public static <C extends Comparable<?>> Function<Range<C>, Cut<C>> m17804j() {
        return UpperBoundFn.f25449a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.base.Predicate
    @Deprecated
    public /* bridge */ /* synthetic */ boolean apply(Object obj) {
        return m17825a((Range<C>) ((Comparable) obj));
    }

    /* renamed from: d */
    public boolean m17813d() {
        return this.f25445c != Cut.m18576c();
    }

    @Override // com.google.common.base.Predicate
    public boolean equals(Object obj) {
        if (!(obj instanceof Range)) {
            return false;
        }
        Range range = (Range) obj;
        return this.f25444b.equals(range.f25444b) && this.f25445c.equals(range.f25445c);
    }

    /* renamed from: g */
    public BoundType m17807g() {
        return this.f25444b.mo18562f();
    }

    /* renamed from: h */
    public C m17806h() {
        return this.f25444b.mo18571e();
    }

    public int hashCode() {
        return (this.f25444b.hashCode() * 31) + this.f25445c.hashCode();
    }

    /* renamed from: l */
    public BoundType m17803l() {
        return this.f25445c.mo18561g();
    }

    /* renamed from: m */
    public C m17802m() {
        return this.f25445c.mo18571e();
    }

    public String toString() {
        return m17820b((Cut<?>) this.f25444b, (Cut<?>) this.f25445c);
    }

    /* renamed from: a */
    public static <C extends Comparable<?>> Range<C> m17823a(C c, BoundType boundType, C c2, BoundType boundType2) {
        Preconditions.m19035a(boundType);
        Preconditions.m19035a(boundType2);
        return m17828a(boundType == BoundType.OPEN ? Cut.m18578a(c) : Cut.m18577b(c), boundType2 == BoundType.OPEN ? Cut.m18577b(c2) : Cut.m18578a(c2));
    }

    /* renamed from: f */
    public static <C extends Comparable<?>> Range<C> m17808f(C c) {
        return m17828a(Cut.m18575d(), Cut.m18577b(c));
    }

    /* renamed from: c */
    public boolean m17816c() {
        return this.f25444b != Cut.m18575d();
    }

    /* renamed from: d */
    public boolean m17812d(C c) {
        Preconditions.m19035a(c);
        return this.f25444b.mo18563c((Cut<C>) c) && !this.f25445c.mo18563c((Cut<C>) c);
    }

    /* renamed from: e */
    public boolean m17811e() {
        return this.f25444b.equals(this.f25445c);
    }

    /* renamed from: c */
    public boolean m17815c(Range<C> range) {
        return this.f25444b.mo18573a((Cut) range.f25445c) <= 0 && range.f25444b.mo18573a((Cut) this.f25445c) <= 0;
    }

    /* renamed from: b */
    public static <C extends Comparable<?>> Range<C> m17818b(C c) {
        return m17828a(Cut.m18577b(c), Cut.m18576c());
    }

    /* renamed from: b */
    public static <C extends Comparable<?>> Range<C> m17821b() {
        return (Range<C>) f25443a;
    }

    /* renamed from: b */
    public Range<C> m17819b(Range<C> range) {
        int a = this.f25444b.mo18573a((Cut) range.f25444b);
        int a2 = this.f25445c.mo18573a((Cut) range.f25445c);
        if (a >= 0 && a2 <= 0) {
            return this;
        }
        if (a <= 0 && a2 >= 0) {
            return range;
        }
        return m17828a((Cut) (a >= 0 ? this.f25444b : range.f25444b), (Cut) (a2 <= 0 ? this.f25445c : range.f25445c));
    }

    /* renamed from: a */
    public static <C extends Comparable<?>> Range<C> m17824a(C c, BoundType boundType) {
        int i = C36721.f25446a[boundType.ordinal()];
        if (i == 1) {
            return m17810e(c);
        }
        if (i == 2) {
            return m17818b(c);
        }
        throw new AssertionError();
    }

    /* renamed from: b */
    public static String m17820b(Cut<?> cut, Cut<?> cut2) {
        StringBuilder sb = new StringBuilder(16);
        cut.mo18568a(sb);
        sb.append("..");
        cut2.mo18565b(sb);
        return sb.toString();
    }

    @Deprecated
    /* renamed from: a */
    public boolean m17825a(C c) {
        return m17812d(c);
    }

    /* renamed from: a */
    public boolean m17826a(Range<C> range) {
        return this.f25444b.mo18573a((Cut) range.f25444b) <= 0 && this.f25445c.mo18573a((Cut) range.f25445c) >= 0;
    }

    /* renamed from: a */
    public Range<C> m17827a(DiscreteDomain<C> discreteDomain) {
        Preconditions.m19035a(discreteDomain);
        Cut<C> a = this.f25444b.mo18572a(discreteDomain);
        Cut<C> a2 = this.f25445c.mo18572a(discreteDomain);
        return (a == this.f25444b && a2 == this.f25445c) ? this : m17828a((Cut) a, (Cut) a2);
    }

    /* renamed from: a */
    public static int m17822a(Comparable comparable, Comparable comparable2) {
        return comparable.compareTo(comparable2);
    }
}
