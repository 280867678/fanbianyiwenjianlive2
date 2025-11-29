package com.p271e.p273b.p274a;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.List;
import java.util.RandomAccess;

/* renamed from: com.e.b.a.c */
/* loaded from: classes.dex */
final class MutableOnWriteList<T> extends AbstractList<T> implements Serializable, RandomAccess {

    /* renamed from: a */
    List<T> f14818a;

    /* renamed from: b */
    private final List<T> f14819b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public MutableOnWriteList(List<T> list) {
        this.f14819b = list;
        this.f14818a = list;
    }

    @Override // java.util.AbstractList, java.util.List
    public T get(int i) {
        return this.f14818a.get(i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f14818a.size();
    }

    @Override // java.util.AbstractList, java.util.List
    public T set(int i, T t) {
        List<T> list = this.f14818a;
        List<T> list2 = this.f14819b;
        if (list == list2) {
            this.f14818a = new ArrayList(list2);
        }
        return this.f14818a.set(i, t);
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i, T t) {
        List<T> list = this.f14818a;
        List<T> list2 = this.f14819b;
        if (list == list2) {
            this.f14818a = new ArrayList(list2);
        }
        this.f14818a.add(i, t);
    }

    @Override // java.util.AbstractList, java.util.List
    public T remove(int i) {
        List<T> list = this.f14818a;
        List<T> list2 = this.f14819b;
        if (list == list2) {
            this.f14818a = new ArrayList(list2);
        }
        return this.f14818a.remove(i);
    }
}
