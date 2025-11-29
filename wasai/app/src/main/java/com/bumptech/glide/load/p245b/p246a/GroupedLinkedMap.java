package com.bumptech.glide.load.p245b.p246a;

import com.bumptech.glide.load.p245b.p246a.Poolable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.bumptech.glide.load.b.a.h */
/* loaded from: classes.dex */
class GroupedLinkedMap<K extends Poolable, V> {

    /* renamed from: a */
    private final C2753a<K, V> f13781a = new C2753a<>();

    /* renamed from: b */
    private final Map<K, C2753a<K, V>> f13782b = new HashMap();

    /* renamed from: a */
    public void m11053a(K k, V v) {
        C2753a<K, V> aVar = this.f13782b.get(k);
        if (aVar == null) {
            aVar = new C2753a<>(k);
            m11052b(aVar);
            this.f13782b.put(k, aVar);
        } else {
            k.mo10992a();
        }
        aVar.m11048a(v);
    }

    /* renamed from: a */
    public V m11054a(K k) {
        C2753a<K, V> aVar = this.f13782b.get(k);
        if (aVar == null) {
            aVar = new C2753a<>(k);
            this.f13782b.put(k, aVar);
        } else {
            k.mo10992a();
        }
        m11055a(aVar);
        return aVar.m11049a();
    }

    /* renamed from: a */
    public V m11056a() {
        for (C2753a aVar = this.f13781a.f13785c; !aVar.equals(this.f13781a); aVar = aVar.f13785c) {
            V v = (V) aVar.m11049a();
            if (v != null) {
                return v;
            }
            m11050d(aVar);
            this.f13782b.remove(aVar.f13783a);
            ((Poolable) aVar.f13783a).mo10992a();
        }
        return null;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("GroupedLinkedMap( ");
        boolean z = false;
        for (C2753a aVar = this.f13781a.f13784b; !aVar.equals(this.f13781a); aVar = aVar.f13784b) {
            z = true;
            sb.append('{');
            sb.append(aVar.f13783a);
            sb.append(':');
            sb.append(aVar.m11047b());
            sb.append("}, ");
        }
        if (z) {
            sb.delete(sb.length() - 2, sb.length());
        }
        sb.append(" )");
        return sb.toString();
    }

    /* renamed from: a */
    private void m11055a(C2753a<K, V> aVar) {
        m11050d(aVar);
        C2753a<K, V> aVar2 = this.f13781a;
        aVar.f13785c = aVar2;
        aVar.f13784b = aVar2.f13784b;
        m11051c(aVar);
    }

    /* renamed from: b */
    private void m11052b(C2753a<K, V> aVar) {
        m11050d(aVar);
        aVar.f13785c = this.f13781a.f13785c;
        aVar.f13784b = this.f13781a;
        m11051c(aVar);
    }

    /* renamed from: c */
    private static <K, V> void m11051c(C2753a<K, V> aVar) {
        aVar.f13784b.f13785c = aVar;
        aVar.f13785c.f13784b = aVar;
    }

    /* renamed from: d */
    private static <K, V> void m11050d(C2753a<K, V> aVar) {
        aVar.f13785c.f13784b = aVar.f13784b;
        aVar.f13784b.f13785c = aVar.f13785c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: GroupedLinkedMap.java */
    /* renamed from: com.bumptech.glide.load.b.a.h$a */
    /* loaded from: classes.dex */
    public static class C2753a<K, V> {

        /* renamed from: a */
        final K f13783a;

        /* renamed from: b */
        C2753a<K, V> f13784b;

        /* renamed from: c */
        C2753a<K, V> f13785c;

        /* renamed from: d */
        private List<V> f13786d;

        C2753a() {
            this(null);
        }

        C2753a(K k) {
            this.f13785c = this;
            this.f13784b = this;
            this.f13783a = k;
        }

        /* renamed from: a */
        public V m11049a() {
            int b = m11047b();
            if (b > 0) {
                return this.f13786d.remove(b - 1);
            }
            return null;
        }

        /* renamed from: b */
        public int m11047b() {
            List<V> list = this.f13786d;
            if (list != null) {
                return list.size();
            }
            return 0;
        }

        /* renamed from: a */
        public void m11048a(V v) {
            if (this.f13786d == null) {
                this.f13786d = new ArrayList();
            }
            this.f13786d.add(v);
        }
    }
}
