package com;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* compiled from: ۢۖۖۖۢۢۖۢۖۖۖۖۢۢۢۖۖۢۖۢۢۖۖۖۖۢۖۖۢۖ */
/* renamed from: com.bZ */
/* loaded from: classes6.dex */
public class C3485bZ extends AbstractSet<Map.Entry<K, V>> {

    /* renamed from: a */
    public final /* synthetic */ C3963cd f10388a;

    public C3485bZ(C3963cd cdVar) {
        this.f10388a = cdVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        this.f10388a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return (obj instanceof Map.Entry) && this.f10388a.findByEntry((Map.Entry) obj) != null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator<Map.Entry<K, V>> iterator() {
        return new C3484bY(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        C3962cc findByEntry;
        if (!(obj instanceof Map.Entry) || (findByEntry = this.f10388a.findByEntry((Map.Entry) obj)) == null) {
            return false;
        }
        this.f10388a.removeInternal(findByEntry, true);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.f10388a.size;
    }
}
