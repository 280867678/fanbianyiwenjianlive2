package com.google.common.graph;

import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Iterators;
import com.google.common.collect.UnmodifiableIterator;
import java.util.AbstractSet;
import java.util.Map;

/* loaded from: classes2.dex */
public final class EdgesConnecting<E> extends AbstractSet<E> {

    /* renamed from: a */
    public final Map<?, E> f25758a;

    /* renamed from: b */
    public final Object f25759b;

    /* renamed from: a */
    public final E m17459a() {
        return this.f25758a.get(this.f25759b);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        E a = m17459a();
        return a != null && a.equals(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return m17459a() == null ? 0 : 1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public UnmodifiableIterator<E> iterator() {
        E a = m17459a();
        if (a == null) {
            return ImmutableSet.m18356q().iterator();
        }
        return Iterators.m18286a(a);
    }
}
