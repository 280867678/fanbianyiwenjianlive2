package tencent.p092c9;

import java.util.Collection;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import tencent.p092c9.AbstractMapBasedMultimap;
import tencent.p682v7.AnimatorSetCompat;

/* compiled from: Maps.java */
/* renamed from: tencent.c9.b0 */
/* loaded from: classes.dex */
public abstract class AbstractC1283b0<K, V> extends AbstractC1333v0<Map.Entry<K, V>> {
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        AbstractMapBasedMultimap.C1286b.this.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public abstract boolean contains(Object obj);

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return AbstractMapBasedMultimap.C1286b.this.isEmpty();
    }

    @Override // tencent.p092c9.AbstractC1333v0, java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean removeAll(Collection<?> collection) {
        try {
            Objects.requireNonNull(collection);
            return super.removeAll(collection);
        } catch (UnsupportedOperationException unused) {
            return Collections2.m9454c(this, collection.iterator());
        }
    }

    @Override // tencent.p092c9.AbstractC1333v0, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean retainAll(Collection<?> collection) {
        int i;
        try {
            Objects.requireNonNull(collection);
            return super.retainAll(collection);
        } catch (UnsupportedOperationException unused) {
            int size = collection.size();
            if (size < 3) {
                AnimatorSetCompat.m2334k(size, "expectedSize");
                i = size + 1;
            } else {
                i = size < 1073741824 ? (int) ((size / 0.75f) + 1.0f) : Integer.MAX_VALUE;
            }
            HashSet hashSet = new HashSet(i);
            for (Object obj : collection) {
                if (contains(obj)) {
                    hashSet.add(((Map.Entry) obj).getKey());
                }
            }
            return AbstractMapBasedMultimap.C1286b.this.keySet().retainAll(hashSet);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return AbstractMapBasedMultimap.C1286b.this.size();
    }
}
