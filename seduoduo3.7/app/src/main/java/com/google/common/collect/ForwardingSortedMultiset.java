package com.google.common.collect;

import com.google.common.annotations.Beta;
import com.google.common.collect.Multiset;
import com.google.common.collect.SortedMultisets;
import java.util.Comparator;
import java.util.NavigableSet;

@Beta
/* loaded from: classes2.dex */
public abstract class ForwardingSortedMultiset<E> extends ForwardingMultiset<E> implements SortedMultiset<E> {

    /* loaded from: classes2.dex */
    protected abstract class StandardDescendingMultiset extends DescendingMultiset<E> {
        public final /* synthetic */ ForwardingSortedMultiset this$0;

        @Override // com.google.common.collect.DescendingMultiset
        /* renamed from: v */
        public SortedMultiset<E> mo18483v() {
            return this.this$0;
        }
    }

    /* loaded from: classes2.dex */
    protected class StandardElementSet extends SortedMultisets.NavigableElementSet<E> {
    }

    @Override // com.google.common.collect.SortedMultiset
    /* renamed from: a */
    public SortedMultiset<E> mo17524a(E e, BoundType boundType) {
        return mo16793q().mo17524a((SortedMultiset<E>) e, boundType);
    }

    @Override // com.google.common.collect.SortedMultiset
    /* renamed from: b */
    public SortedMultiset<E> mo17522b(E e, BoundType boundType) {
        return mo16793q().mo17522b((SortedMultiset<E>) e, boundType);
    }

    @Override // com.google.common.collect.SortedMultiset, com.google.common.collect.SortedIterable
    public Comparator<? super E> comparator() {
        return mo16793q().comparator();
    }

    @Override // com.google.common.collect.SortedMultiset
    public Multiset.Entry<E> firstEntry() {
        return mo16793q().firstEntry();
    }

    @Override // com.google.common.collect.SortedMultiset
    /* renamed from: g */
    public SortedMultiset<E> mo17520g() {
        return mo16793q().mo17520g();
    }

    @Override // com.google.common.collect.SortedMultiset
    public Multiset.Entry<E> lastEntry() {
        return mo16793q().lastEntry();
    }

    @Override // com.google.common.collect.SortedMultiset
    public Multiset.Entry<E> pollFirstEntry() {
        return mo16793q().pollFirstEntry();
    }

    @Override // com.google.common.collect.SortedMultiset
    public Multiset.Entry<E> pollLastEntry() {
        return mo16793q().pollLastEntry();
    }

    @Override // com.google.common.collect.ForwardingMultiset, com.google.common.collect.ForwardingCollection, com.google.common.collect.ForwardingObject
    /* renamed from: q */
    public abstract SortedMultiset<E> mo16793q();

    @Override // com.google.common.collect.SortedMultiset
    /* renamed from: a */
    public SortedMultiset<E> mo17523a(E e, BoundType boundType, E e2, BoundType boundType2) {
        return mo16793q().mo17523a(e, boundType, e2, boundType2);
    }

    @Override // com.google.common.collect.ForwardingMultiset, com.google.common.collect.Multiset
    /* renamed from: f */
    public NavigableSet<E> mo17521f() {
        return mo16793q().mo17521f();
    }
}
