package com.google.common.collect;

import com.google.common.base.Function;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import java.io.Serializable;

/* loaded from: classes2.dex */
public final class ByFunctionOrdering<F, T> extends Ordering<F> implements Serializable {

    /* renamed from: a */
    public final Function<F, ? extends T> f24832a;

    /* renamed from: b */
    public final Ordering<T> f24833b;

    public ByFunctionOrdering(Function<F, ? extends T> function, Ordering<T> ordering) {
        Preconditions.m19035a(function);
        this.f24832a = function;
        Preconditions.m19035a(ordering);
        this.f24833b = ordering;
    }

    @Override // com.google.common.collect.Ordering, java.util.Comparator
    public int compare(F f, F f2) {
        return this.f24833b.compare(this.f24832a.apply(f), this.f24832a.apply(f2));
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ByFunctionOrdering)) {
            return false;
        }
        ByFunctionOrdering byFunctionOrdering = (ByFunctionOrdering) obj;
        return this.f24832a.equals(byFunctionOrdering.f24832a) && this.f24833b.equals(byFunctionOrdering.f24833b);
    }

    public int hashCode() {
        return Objects.m19051a(this.f24832a, this.f24833b);
    }

    public String toString() {
        return this.f24833b + ".onResultOf(" + this.f24832a + ")";
    }
}
