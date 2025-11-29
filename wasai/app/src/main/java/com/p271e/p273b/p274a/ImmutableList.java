package com.p271e.p273b.p274a;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.List;
import java.util.RandomAccess;

/* renamed from: com.e.b.a.a */
/* loaded from: classes.dex */
final class ImmutableList<T> extends AbstractList<T> implements Serializable, RandomAccess {

    /* renamed from: a */
    private final ArrayList<T> f14817a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ImmutableList(List<T> list) {
        this.f14817a = new ArrayList<>(list);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f14817a.size();
    }

    @Override // java.util.AbstractList, java.util.List
    public T get(int i) {
        return this.f14817a.get(i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray() {
        return this.f14817a.toArray();
    }
}
