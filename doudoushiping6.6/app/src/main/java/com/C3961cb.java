package com;

import java.util.AbstractSet;
import java.util.Iterator;

/* compiled from: ۖۢۖۢۖۢۖۖۢۖۖۢۢۢۖۢۖۢۢۖۖۖۖۖۢۖۢۖۢۢ */
/* renamed from: com.cb */
/* loaded from: classes6.dex */
public final class C3961cb extends AbstractSet<K> {

    /* renamed from: a */
    public final /* synthetic */ C3963cd f11638a;

    public C3961cb(C3963cd cdVar) {
        this.f11638a = cdVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        this.f11638a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return this.f11638a.containsKey(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator<K> iterator() {
        return new C3960ca(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        return this.f11638a.removeInternalByKey(obj) != null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.f11638a.size;
    }
}
