package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

@GwtCompatible
/* loaded from: classes2.dex */
public interface Multiset<E> extends Collection<E> {

    /* loaded from: classes2.dex */
    public interface Entry<E> {
        /* renamed from: b */
        E mo17603b();

        int getCount();

        String toString();
    }

    /* renamed from: a */
    int mo17621a(Object obj);

    /* renamed from: a */
    int mo17620a(E e, int i);

    /* renamed from: a */
    boolean mo17619a(E e, int i, int i2);

    /* renamed from: b */
    int mo17613b(Object obj, int i);

    /* renamed from: c */
    int mo17611c(E e, int i);

    @Override // java.util.Collection, com.google.common.collect.Multiset
    boolean contains(Object obj);

    @Override // java.util.Collection
    boolean containsAll(Collection<?> collection);

    Set<Entry<E>> entrySet();

    @Override // com.google.common.collect.Multiset
    boolean equals(Object obj);

    /* renamed from: f */
    Set<E> mo17521f();

    @Override // com.google.common.collect.Multiset
    int hashCode();

    @Override // java.util.Collection, java.lang.Iterable, com.google.common.collect.Multiset
    Iterator<E> iterator();

    @Override // java.util.Collection, com.google.common.collect.Multiset
    boolean remove(Object obj);

    @Override // java.util.Collection, com.google.common.collect.Multiset
    int size();
}
