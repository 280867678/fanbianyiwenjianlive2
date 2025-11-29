package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.util.Iterator;

/* loaded from: classes6.dex */
final class ReverseNaturalOrdering extends Ordering<Comparable> implements Serializable {
    static final ReverseNaturalOrdering INSTANCE = new ReverseNaturalOrdering();
    private static final long serialVersionUID = 0;

    public String toString() {
        return "Ordering.natural().reverse()";
    }

    @Override // com.google.common.collect.Ordering
    /* renamed from: max  reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Object mo1048max(Iterable iterable) {
        return mo1048max((Iterable<Comparable>) iterable);
    }

    @Override // com.google.common.collect.Ordering
    /* renamed from: max  reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Object mo1049max(Iterator it) {
        return mo1049max((Iterator<Comparable>) it);
    }

    @Override // com.google.common.collect.Ordering
    /* renamed from: min  reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Object mo1050min(Iterable iterable) {
        return mo1050min((Iterable<Comparable>) iterable);
    }

    @Override // com.google.common.collect.Ordering
    /* renamed from: min  reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Object mo1051min(Iterator it) {
        return mo1051min((Iterator<Comparable>) it);
    }

    @Override // com.google.common.collect.Ordering, java.util.Comparator
    public int compare(Comparable comparable, Comparable comparable2) {
        Preconditions.checkNotNull(comparable);
        if (comparable == comparable2) {
            return 0;
        }
        return comparable2.compareTo(comparable);
    }

    @Override // com.google.common.collect.Ordering
    public <S extends Comparable> Ordering<S> reverse() {
        return Ordering.natural();
    }

    @Override // com.google.common.collect.Ordering
    public <E extends Comparable> E min(E e, E e2) {
        return (E) NaturalOrdering.INSTANCE.max(e, e2);
    }

    @Override // com.google.common.collect.Ordering
    public <E extends Comparable> E min(E e, E e2, E e3, E... eArr) {
        return (E) NaturalOrdering.INSTANCE.max(e, e2, e3, eArr);
    }

    @Override // com.google.common.collect.Ordering
    /* renamed from: min */
    public <E extends Comparable> E mo1051min(Iterator<E> it) {
        return (E) NaturalOrdering.INSTANCE.max(it);
    }

    @Override // com.google.common.collect.Ordering
    /* renamed from: min */
    public <E extends Comparable> E mo1050min(Iterable<E> iterable) {
        return (E) NaturalOrdering.INSTANCE.max(iterable);
    }

    @Override // com.google.common.collect.Ordering
    public <E extends Comparable> E max(E e, E e2) {
        return (E) NaturalOrdering.INSTANCE.min(e, e2);
    }

    @Override // com.google.common.collect.Ordering
    public <E extends Comparable> E max(E e, E e2, E e3, E... eArr) {
        return (E) NaturalOrdering.INSTANCE.min(e, e2, e3, eArr);
    }

    @Override // com.google.common.collect.Ordering
    /* renamed from: max */
    public <E extends Comparable> E mo1049max(Iterator<E> it) {
        return (E) NaturalOrdering.INSTANCE.min(it);
    }

    @Override // com.google.common.collect.Ordering
    /* renamed from: max */
    public <E extends Comparable> E mo1048max(Iterable<E> iterable) {
        return (E) NaturalOrdering.INSTANCE.min(iterable);
    }

    private Object readResolve() {
        return INSTANCE;
    }

    private ReverseNaturalOrdering() {
    }
}
