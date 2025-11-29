package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.io.Serializable;

/* loaded from: classes2.dex */
public final class NaturalOrdering extends Ordering<Comparable> implements Serializable {

    /* renamed from: a */
    public static final NaturalOrdering f25421a = new NaturalOrdering();

    /* renamed from: b */
    public transient Ordering<Comparable> f25422b;

    /* renamed from: c */
    public transient Ordering<Comparable> f25423c;

    /* renamed from: a */
    public int compare(Comparable comparable, Comparable comparable2) {
        Preconditions.m19035a(comparable);
        Preconditions.m19035a(comparable2);
        return comparable.compareTo(comparable2);
    }

    @Override // com.google.common.collect.Ordering
    /* renamed from: c */
    public <S extends Comparable> Ordering<S> mo17844c() {
        Ordering<S> ordering = (Ordering<S>) this.f25422b;
        if (ordering != null) {
            return ordering;
        }
        Ordering<S> c = super.mo17844c();
        this.f25422b = c;
        return c;
    }

    @Override // com.google.common.collect.Ordering
    /* renamed from: d */
    public <S extends Comparable> Ordering<S> mo17843d() {
        Ordering<S> ordering = (Ordering<S>) this.f25423c;
        if (ordering != null) {
            return ordering;
        }
        Ordering<S> d = super.mo17843d();
        this.f25423c = d;
        return d;
    }

    @Override // com.google.common.collect.Ordering
    /* renamed from: f */
    public <S extends Comparable> Ordering<S> mo17753f() {
        return ReverseNaturalOrdering.f25497a;
    }

    public String toString() {
        return "Ordering.natural()";
    }
}
