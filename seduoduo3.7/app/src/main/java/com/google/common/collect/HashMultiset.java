package com.google.common.collect;

import java.util.Collection;

/* loaded from: classes2.dex */
public class HashMultiset<E> extends AbstractMapBasedMultiset<E> {
    public HashMultiset(int i) {
        super(i);
    }

    /* renamed from: a */
    public static <E> HashMultiset<E> m18436a(Iterable<? extends E> iterable) {
        HashMultiset<E> e = m18435e(Multisets.m17908b(iterable));
        Iterables.m18302a((Collection) e, (Iterable) iterable);
        return e;
    }

    /* renamed from: e */
    public static <E> HashMultiset<E> m18435e(int i) {
        return new HashMultiset<>(i);
    }

    @Override // com.google.common.collect.AbstractMapBasedMultiset
    /* renamed from: d */
    public void mo18223d(int i) {
        this.f24796c = new ObjectCountHashMap<>(i);
    }
}
