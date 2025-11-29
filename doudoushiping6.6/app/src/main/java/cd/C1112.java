package cd;

import android.support.annotation.RestrictTo;
import java.util.HashMap;
import java.util.Map;

@RestrictTo(̙̗̖ = {RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: cd.̙̖ */
/* loaded from: classes6.dex */
public class C1112<K, V> extends C22743<K, V> {

    /* renamed from: ̖̖ */
    private HashMap<K, C22823<K, V>> f3466 = new HashMap<>();

    @Override // cd.C22743
    /* renamed from: ̗ */
    protected C22823<K, V> mo68671(K k) {
        return this.f3466.get(k);
    }

    @Override // cd.C22743
    public V putIfAbsent(@AbstractC22905 K k, @AbstractC22905 V v) {
        C22823<K, V> r0 = mo68671((C1112<K, V>) k);
        if (r0 != null) {
            return r0.f69216;
        }
        this.f3466.put(k, m69128(k, v));
        return null;
    }

    @Override // cd.C22743
    public V remove(@AbstractC22905 K k) {
        V v = (V) super.remove(k);
        this.f3466.remove(k);
        return v;
    }

    public boolean contains(K k) {
        return this.f3466.containsKey(k);
    }

    /* renamed from: ̖ */
    public Map.Entry<K, V> m68672(K k) {
        if (contains(k)) {
            return this.f3466.get(k).f69214;
        }
        return null;
    }
}
