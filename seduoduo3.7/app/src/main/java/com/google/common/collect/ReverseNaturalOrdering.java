package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.io.Serializable;

/* loaded from: classes2.dex */
public final class ReverseNaturalOrdering extends Ordering<Comparable> implements Serializable {

    /* renamed from: a */
    public static final ReverseNaturalOrdering f25497a = new ReverseNaturalOrdering();

    /* renamed from: c */
    public <E extends Comparable> E mo17754b(E e, E e2) {
        return (E) NaturalOrdering.f25421a.mo17755a(e, e2);
    }

    @Override // com.google.common.collect.Ordering
    /* renamed from: f */
    public <S extends Comparable> Ordering<S> mo17753f() {
        return Ordering.m17845b();
    }

    public String toString() {
        return "Ordering.natural().reverse()";
    }

    /* renamed from: a */
    public int compare(Comparable comparable, Comparable comparable2) {
        Preconditions.m19035a(comparable);
        if (comparable == comparable2) {
            return 0;
        }
        return comparable2.compareTo(comparable);
    }

    /* renamed from: b */
    public <E extends Comparable> E mo17755a(E e, E e2) {
        return (E) NaturalOrdering.f25421a.mo17754b(e, e2);
    }
}
