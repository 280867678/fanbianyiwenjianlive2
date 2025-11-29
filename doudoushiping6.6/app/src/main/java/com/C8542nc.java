package com;

import arm.r9;
import arm.w9;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: ۖۖۖۢۖۢۢۖۖۖۢۢۢۢۢۢۖۖۖۢۖۖۢۖۢۖۖۖۢۖ */
/* renamed from: com.nc */
/* loaded from: classes6.dex */
public class C8542nc<K extends w9, V> {

    /* renamed from: a */
    public final r9.a<K, V> f27583a = new C8541nb(null);

    /* renamed from: b */
    public final Map<K, r9.a<K, V>> f27584b = new HashMap();

    /* renamed from: a */
    public V m42167a(K k) {
        r9.a<K, V> aVar = (C8541nb) this.f27584b.get(k);
        if (aVar == null) {
            aVar = new C8541nb<>(k);
            this.f27584b.put(k, aVar);
        } else {
            k.mo33572a();
        }
        r9.a<K, V> aVar2 = aVar.f27582d;
        aVar2.f27581c = aVar.f27581c;
        aVar.f27581c.f27582d = aVar2;
        r9.a<K, V> aVar3 = this.f27583a;
        aVar.f27582d = aVar3;
        r9.a<K, V> aVar4 = aVar3.f27581c;
        aVar.f27581c = aVar4;
        aVar4.f27582d = aVar;
        aVar.f27582d.f27581c = aVar;
        return (V) aVar.m42169a();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("GroupedLinkedMap( ");
        boolean z = false;
        for (C8541nb nbVar = this.f27583a.f27581c; !nbVar.equals(this.f27583a); nbVar = nbVar.f27581c) {
            z = true;
            sb.append('{');
            sb.append(nbVar.f27579a);
            sb.append(':');
            List<V> list = nbVar.f27580b;
            sb.append(list != null ? list.size() : 0);
            sb.append("}, ");
        }
        if (z) {
            sb.delete(sb.length() - 2, sb.length());
        }
        sb.append(" )");
        return sb.toString();
    }

    /* renamed from: a */
    public void m42166a(K k, V v) {
        r9.a<K, V> aVar = (C8541nb) this.f27584b.get(k);
        if (aVar == null) {
            aVar = new C8541nb<>(k);
            r9.a<K, V> aVar2 = aVar.f27582d;
            aVar2.f27581c = aVar.f27581c;
            aVar.f27581c.f27582d = aVar2;
            r9.a<K, V> aVar3 = this.f27583a;
            aVar.f27582d = aVar3.f27582d;
            aVar.f27581c = aVar3;
            aVar3.f27582d = aVar;
            aVar.f27582d.f27581c = aVar;
            this.f27584b.put(k, aVar);
        } else {
            k.mo33572a();
        }
        if (aVar.f27580b == null) {
            aVar.f27580b = new ArrayList();
        }
        aVar.f27580b.add(v);
    }

    /* renamed from: a */
    public V m42168a() {
        C8541nb nbVar = this.f27583a;
        while (true) {
            nbVar = nbVar.f27582d;
            if (nbVar.equals(this.f27583a)) {
                return null;
            }
            V v = (V) nbVar.m42169a();
            if (v != null) {
                return v;
            }
            r9.a<K, V> aVar = nbVar.f27582d;
            aVar.f27581c = nbVar.f27581c;
            nbVar.f27581c.f27582d = aVar;
            this.f27584b.remove(nbVar.f27579a);
            ((AbstractC11202oz) nbVar.f27579a).mo33572a();
        }
    }
}
