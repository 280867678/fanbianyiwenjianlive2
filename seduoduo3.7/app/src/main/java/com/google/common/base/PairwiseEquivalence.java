package com.google.common.base;

import java.io.Serializable;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class PairwiseEquivalence<T> extends Equivalence<Iterable<T>> implements Serializable {

    /* renamed from: a */
    public final Equivalence<? super T> f24451a;

    @Override // com.google.common.base.Equivalence
    /* renamed from: a */
    public /* bridge */ /* synthetic */ boolean mo19044a(Object obj, Object obj2) {
        return m19046a((Iterable) ((Iterable) obj), (Iterable) ((Iterable) obj2));
    }

    public boolean equals(Object obj) {
        if (obj instanceof PairwiseEquivalence) {
            return this.f24451a.equals(((PairwiseEquivalence) obj).f24451a);
        }
        return false;
    }

    public int hashCode() {
        return this.f24451a.hashCode() ^ 1185147655;
    }

    public String toString() {
        return this.f24451a + ".pairwise()";
    }

    @Override // com.google.common.base.Equivalence
    /* renamed from: a */
    public /* bridge */ /* synthetic */ int mo19045a(Object obj) {
        return m19047a((Iterable) ((Iterable) obj));
    }

    /* renamed from: a */
    public boolean m19046a(Iterable<T> iterable, Iterable<T> iterable2) {
        Iterator<T> it = iterable.iterator();
        Iterator<T> it2 = iterable2.iterator();
        while (it.hasNext() && it2.hasNext()) {
            if (!this.f24451a.m19096b(it.next(), it2.next())) {
                return false;
            }
        }
        return !it.hasNext() && !it2.hasNext();
    }

    /* renamed from: a */
    public int m19047a(Iterable<T> iterable) {
        int i = 78721;
        for (T t : iterable) {
            i = (i * 24943) + this.f24451a.m19097b(t);
        }
        return i;
    }
}
