package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.io.Serializable;

/* loaded from: classes2.dex */
public final class ReverseOrdering<T> extends Ordering<T> implements Serializable {

    /* renamed from: a */
    public final Ordering<? super T> f25498a;

    public ReverseOrdering(Ordering<? super T> ordering) {
        Preconditions.m19035a(ordering);
        this.f25498a = ordering;
    }

    @Override // com.google.common.collect.Ordering
    /* renamed from: a */
    public <E extends T> E mo17755a(E e, E e2) {
        return (E) this.f25498a.mo17754b(e, e2);
    }

    @Override // com.google.common.collect.Ordering
    /* renamed from: b */
    public <E extends T> E mo17754b(E e, E e2) {
        return (E) this.f25498a.mo17755a(e, e2);
    }

    @Override // com.google.common.collect.Ordering, java.util.Comparator
    public int compare(T t, T t2) {
        return this.f25498a.compare(t2, t);
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ReverseOrdering) {
            return this.f25498a.equals(((ReverseOrdering) obj).f25498a);
        }
        return false;
    }

    @Override // com.google.common.collect.Ordering
    /* renamed from: f */
    public <S extends T> Ordering<S> mo17753f() {
        return (Ordering<? super T>) this.f25498a;
    }

    public int hashCode() {
        return -this.f25498a.hashCode();
    }

    public String toString() {
        return this.f25498a + ".reverse()";
    }
}
