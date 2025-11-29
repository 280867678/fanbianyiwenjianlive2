package android.arch.p001a.p003b;

import android.arch.p001a.p003b.C0008b;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.RestrictTo;
import java.util.HashMap;
import java.util.Map;

@RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: android.arch.a.b.a */
/* loaded from: classes3.dex */
public class C0007a<K, V> extends C0008b<K, V> {

    /* renamed from: a */
    private HashMap<K, C0008b.C0012c<K, V>> f27a = new HashMap<>();

    @Override // android.arch.p001a.p003b.C0008b
    /* renamed from: a */
    protected C0008b.C0012c<K, V> mo72581a(K k) {
        return this.f27a.get(k);
    }

    @Override // android.arch.p001a.p003b.C0008b
    /* renamed from: a */
    public V mo72580a(@AbstractC0208af K k, @AbstractC0208af V v) {
        C0008b.C0012c<K, V> a = mo72581a((C0007a<K, V>) k);
        if (a != null) {
            return a.f33b;
        }
        this.f27a.put(k, m72577b(k, v));
        return null;
    }

    @Override // android.arch.p001a.p003b.C0008b
    /* renamed from: b */
    public V mo72578b(@AbstractC0208af K k) {
        V v = (V) super.mo72578b(k);
        this.f27a.remove(k);
        return v;
    }

    /* renamed from: c */
    public boolean m72585c(K k) {
        return this.f27a.containsKey(k);
    }

    /* renamed from: d */
    public Map.Entry<K, V> m72584d(K k) {
        if (m72585c(k)) {
            return this.f27a.get(k).f35d;
        }
        return null;
    }
}
