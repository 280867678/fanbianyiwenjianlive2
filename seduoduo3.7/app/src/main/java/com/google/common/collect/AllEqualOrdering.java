package com.google.common.collect;

import java.io.Serializable;

/* loaded from: classes2.dex */
public final class AllEqualOrdering extends Ordering<Object> implements Serializable {

    /* renamed from: a */
    public static final AllEqualOrdering f24812a = new AllEqualOrdering();

    @Override // com.google.common.collect.Ordering
    /* renamed from: a */
    public <E> ImmutableList<E> mo17847a(Iterable<E> iterable) {
        return ImmutableList.m18426a(iterable);
    }

    @Override // com.google.common.collect.Ordering, java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return 0;
    }

    @Override // com.google.common.collect.Ordering
    /* renamed from: f */
    public <S> Ordering<S> mo17753f() {
        return this;
    }

    public String toString() {
        return "Ordering.allEqual()";
    }
}
