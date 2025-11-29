package com.google.common.collect;

import com.google.common.collect.Multiset;
import java.util.Comparator;
import java.util.NavigableSet;
import java.util.Set;

/* loaded from: classes2.dex */
public interface SortedMultiset<E> extends SortedMultisetBridge<E>, SortedIterable<E> {
    /* renamed from: a */
    SortedMultiset<E> mo17524a(E e, BoundType boundType);

    /* renamed from: a */
    SortedMultiset<E> mo17523a(E e, BoundType boundType, E e2, BoundType boundType2);

    /* renamed from: b */
    SortedMultiset<E> mo17522b(E e, BoundType boundType);

    Comparator<? super E> comparator();

    @Override // com.google.common.collect.Multiset
    Set<Multiset.Entry<E>> entrySet();

    @Override // com.google.common.collect.Multiset
    /* renamed from: f */
    NavigableSet<E> mo17521f();

    Multiset.Entry<E> firstEntry();

    /* renamed from: g */
    SortedMultiset<E> mo17520g();

    Multiset.Entry<E> lastEntry();

    Multiset.Entry<E> pollFirstEntry();

    Multiset.Entry<E> pollLastEntry();
}
