package com.google.common.collect;

import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.util.Comparator;

/* loaded from: classes2.dex */
public final class GeneralRange<T> implements Serializable {

    /* renamed from: a */
    public final Comparator<? super T> f24958a;

    /* renamed from: b */
    public final boolean f24959b;

    /* renamed from: c */
    public final T f24960c;

    /* renamed from: d */
    public final BoundType f24961d;

    /* renamed from: e */
    public final boolean f24962e;

    /* renamed from: f */
    public final T f24963f;

    /* renamed from: g */
    public final BoundType f24964g;

    /* JADX WARN: Multi-variable type inference failed */
    public GeneralRange(Comparator<? super T> comparator, boolean z, T t, BoundType boundType, boolean z2, T t2, BoundType boundType2) {
        Preconditions.m19035a(comparator);
        this.f24958a = comparator;
        this.f24959b = z;
        this.f24962e = z2;
        this.f24960c = t;
        Preconditions.m19035a(boundType);
        this.f24961d = boundType;
        this.f24963f = t2;
        Preconditions.m19035a(boundType2);
        this.f24964g = boundType2;
        if (z) {
            comparator.compare(t, t);
        }
        if (z2) {
            comparator.compare(t2, t2);
        }
        if (z && z2) {
            int compare = comparator.compare(t, t2);
            boolean z3 = true;
            Preconditions.m19024a(compare <= 0, "lowerEndpoint (%s) > upperEndpoint (%s)", t, t2);
            if (compare == 0) {
                Preconditions.m19032a((boundType != BoundType.OPEN) | (boundType2 == BoundType.OPEN ? false : z3));
            }
        }
    }

    /* renamed from: a */
    public static <T> GeneralRange<T> m18480a(Comparator<? super T> comparator, T t, BoundType boundType) {
        return new GeneralRange<>(comparator, true, t, boundType, false, null, BoundType.OPEN);
    }

    /* renamed from: b */
    public static <T> GeneralRange<T> m18477b(Comparator<? super T> comparator, T t, BoundType boundType) {
        return new GeneralRange<>(comparator, false, null, BoundType.OPEN, true, t, boundType);
    }

    /* renamed from: c */
    public boolean m18475c(T t) {
        if (!m18471g()) {
            return false;
        }
        int compare = this.f24958a.compare(t, m18474d());
        boolean z = true;
        boolean z2 = compare < 0;
        boolean z3 = compare == 0;
        if (m18476c() != BoundType.OPEN) {
            z = false;
        }
        return (z3 & z) | z2;
    }

    /* renamed from: d */
    public T m18474d() {
        return this.f24960c;
    }

    /* renamed from: e */
    public BoundType m18473e() {
        return this.f24964g;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof GeneralRange)) {
            return false;
        }
        GeneralRange generalRange = (GeneralRange) obj;
        return this.f24958a.equals(generalRange.f24958a) && this.f24959b == generalRange.f24959b && this.f24962e == generalRange.f24962e && m18476c().equals(generalRange.m18476c()) && m18473e().equals(generalRange.m18473e()) && Objects.m19052a(m18474d(), generalRange.m18474d()) && Objects.m19052a(m18472f(), generalRange.m18472f());
    }

    /* renamed from: f */
    public T m18472f() {
        return this.f24963f;
    }

    /* renamed from: g */
    public boolean m18471g() {
        return this.f24959b;
    }

    /* renamed from: h */
    public boolean m18470h() {
        return this.f24962e;
    }

    public int hashCode() {
        return Objects.m19051a(this.f24958a, m18474d(), m18476c(), m18472f(), m18473e());
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f24958a);
        sb.append(":");
        sb.append(this.f24961d == BoundType.CLOSED ? '[' : '(');
        sb.append(this.f24959b ? this.f24960c : "-∞");
        sb.append(',');
        sb.append(this.f24962e ? this.f24963f : "∞");
        sb.append(this.f24964g == BoundType.CLOSED ? ']' : ')');
        return sb.toString();
    }

    /* renamed from: a */
    public boolean m18481a(T t) {
        return !m18475c(t) && !m18478b(t);
    }

    /* renamed from: b */
    public Comparator<? super T> m18479b() {
        return this.f24958a;
    }

    /* renamed from: a */
    public GeneralRange<T> m18482a(GeneralRange<T> generalRange) {
        BoundType boundType;
        BoundType boundType2;
        T t;
        int compare;
        BoundType boundType3;
        int compare2;
        int compare3;
        Preconditions.m19035a(generalRange);
        Preconditions.m19032a(this.f24958a.equals(generalRange.f24958a));
        boolean z = this.f24959b;
        T d = m18474d();
        BoundType c = m18476c();
        if (!m18471g()) {
            z = generalRange.f24959b;
            d = generalRange.m18474d();
            c = generalRange.m18476c();
        } else if (generalRange.m18471g() && ((compare3 = this.f24958a.compare(m18474d(), generalRange.m18474d())) < 0 || (compare3 == 0 && generalRange.m18476c() == BoundType.OPEN))) {
            d = generalRange.m18474d();
            c = generalRange.m18476c();
        }
        boolean z2 = z;
        boolean z3 = this.f24962e;
        T f = m18472f();
        BoundType e = m18473e();
        if (!m18470h()) {
            z3 = generalRange.f24962e;
            f = generalRange.m18472f();
            e = generalRange.m18473e();
        } else if (generalRange.m18470h() && ((compare2 = this.f24958a.compare(m18472f(), generalRange.m18472f())) > 0 || (compare2 == 0 && generalRange.m18473e() == BoundType.OPEN))) {
            f = generalRange.m18472f();
            e = generalRange.m18473e();
        }
        boolean z4 = z3;
        T t2 = f;
        if (!z2 || !z4 || ((compare = this.f24958a.compare(d, t2)) <= 0 && !(compare == 0 && c == (boundType3 = BoundType.OPEN) && e == boundType3))) {
            boundType2 = c;
            boundType = e;
            t = d;
        } else {
            boundType2 = BoundType.OPEN;
            boundType = BoundType.CLOSED;
            t = t2;
        }
        return new GeneralRange<>(this.f24958a, z2, t, boundType2, z4, t2, boundType);
    }

    /* renamed from: b */
    public boolean m18478b(T t) {
        if (!m18470h()) {
            return false;
        }
        int compare = this.f24958a.compare(t, m18472f());
        boolean z = true;
        boolean z2 = compare > 0;
        boolean z3 = compare == 0;
        if (m18473e() != BoundType.OPEN) {
            z = false;
        }
        return (z3 & z) | z2;
    }

    /* renamed from: c */
    public BoundType m18476c() {
        return this.f24961d;
    }
}
