package android.databinding;

import android.databinding.AbstractC0193u;
import android.support.p019v4.util.ArrayMap;
import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes3.dex */
public class ObservableArrayMap<K, V> extends ArrayMap<K, V> implements AbstractC0193u<K, V> {

    /* renamed from: a */
    private transient C0187r f116a;

    @Override // android.databinding.AbstractC0193u
    /* renamed from: a */
    public void mo72253a(AbstractC0193u.AbstractC0194a<? extends AbstractC0193u<K, V>, K, V> aVar) {
        if (this.f116a == null) {
            this.f116a = new C0187r();
        }
        this.f116a.m72304a((C0187r) aVar);
    }

    @Override // android.databinding.AbstractC0193u
    /* renamed from: b */
    public void mo72252b(AbstractC0193u.AbstractC0194a<? extends AbstractC0193u<K, V>, K, V> aVar) {
        C0187r rVar = this.f116a;
        if (rVar != null) {
            rVar.m72298b((C0187r) aVar);
        }
    }

    @Override // android.support.p019v4.util.SimpleArrayMap, java.util.Map
    public void clear() {
        if (!isEmpty()) {
            super.clear();
            m72482a((Object) null);
        }
    }

    @Override // android.support.p019v4.util.SimpleArrayMap, java.util.Map
    public V put(K k, V v) {
        super.put(k, v);
        m72482a(k);
        return v;
    }

    @Override // android.support.p019v4.util.ArrayMap
    public boolean removeAll(Collection<?> collection) {
        Iterator<?> it2 = collection.iterator();
        boolean z = false;
        while (it2.hasNext()) {
            int indexOfKey = indexOfKey(it2.next());
            if (indexOfKey >= 0) {
                z = true;
                removeAt(indexOfKey);
            }
        }
        return z;
    }

    @Override // android.support.p019v4.util.ArrayMap
    public boolean retainAll(Collection<?> collection) {
        boolean z = false;
        for (int size = size() - 1; size >= 0; size--) {
            if (!collection.contains(keyAt(size))) {
                removeAt(size);
                z = true;
            }
        }
        return z;
    }

    @Override // android.support.p019v4.util.SimpleArrayMap
    public V removeAt(int i) {
        K keyAt = keyAt(i);
        V v = (V) super.removeAt(i);
        if (v != null) {
            m72482a(keyAt);
        }
        return v;
    }

    @Override // android.support.p019v4.util.SimpleArrayMap
    public V setValueAt(int i, V v) {
        K keyAt = keyAt(i);
        V v2 = (V) super.setValueAt(i, v);
        m72482a(keyAt);
        return v2;
    }

    /* renamed from: a */
    private void m72482a(Object obj) {
        C0187r rVar = this.f116a;
        if (rVar != null) {
            rVar.mo72265a(this, 0, obj);
        }
    }
}
