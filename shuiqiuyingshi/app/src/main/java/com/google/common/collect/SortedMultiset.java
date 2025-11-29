package com.google.common.collect;

import com.google.common.collect.Multiset;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.Set;

/* loaded from: classes6.dex */
public interface SortedMultiset<E> extends SortedMultisetBridge<E>, SortedIterable<E> {
    Comparator<? super E> comparator();

    /* renamed from: descendingMultiset */
    SortedMultiset<E> mo868descendingMultiset();

    @Override // com.google.common.collect.SortedMultisetBridge, com.google.common.collect.Multiset
    /* renamed from: elementSet */
    NavigableSet<E> mo1162elementSet();

    @Override // com.google.common.collect.Multiset
    /* renamed from: entrySet */
    Set<Multiset.Entry<E>> mo800entrySet();

    Multiset.Entry<E> firstEntry();

    /* renamed from: headMultiset */
    SortedMultiset<E> mo1041headMultiset(E e, BoundType boundType);

    @Override // com.google.common.collect.Multiset, java.util.Collection, java.lang.Iterable
    /* renamed from: iterator */
    Iterator<E> mo1021iterator();

    Multiset.Entry<E> lastEntry();

    Multiset.Entry<E> pollFirstEntry();

    Multiset.Entry<E> pollLastEntry();

    /* renamed from: subMultiset */
    SortedMultiset<E> mo872subMultiset(E e, BoundType boundType, E e2, BoundType boundType2);

    /* renamed from: tailMultiset */
    SortedMultiset<E> mo1042tailMultiset(E e, BoundType boundType);
}
