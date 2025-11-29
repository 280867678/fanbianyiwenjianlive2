package com.bumptech.glide.load.engine.p139a;

import androidx.annotation.Nullable;
import com.bumptech.glide.load.engine.p139a.Poolable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.bumptech.glide.load.engine.a.h */
/* loaded from: classes.dex */
class GroupedLinkedMap<K extends Poolable, V> {

    /* renamed from: a */
    private final C1845a<K, V> f11692a = new C1845a<>();

    /* renamed from: b */
    private final Map<K, C1845a<K, V>> f11693b = new HashMap();

    /* renamed from: a */
    public void m25108a(K k, V v) {
        C1845a<K, V> aVar = this.f11693b.get(k);
        if (aVar == null) {
            aVar = new C1845a<>(k);
            m25107b(aVar);
            this.f11693b.put(k, aVar);
        } else {
            k.mo25034a();
        }
        aVar.m25103a(v);
    }

    @Nullable
    /* renamed from: a */
    public V m25109a(K k) {
        C1845a<K, V> aVar = this.f11693b.get(k);
        if (aVar == null) {
            aVar = new C1845a<>(k);
            this.f11693b.put(k, aVar);
        } else {
            k.mo25034a();
        }
        m25110a(aVar);
        return aVar.m25104a();
    }

    @Nullable
    /* renamed from: a */
    public V m25111a() {
        for (C1845a aVar = this.f11692a.f11696c; !aVar.equals(this.f11692a); aVar = aVar.f11696c) {
            V v = (V) aVar.m25104a();
            if (v != null) {
                return v;
            }
            m25105d(aVar);
            this.f11693b.remove(aVar.f11694a);
            ((Poolable) aVar.f11694a).mo25034a();
        }
        return null;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("GroupedLinkedMap( ");
        boolean z = false;
        for (C1845a aVar = this.f11692a.f11695b; !aVar.equals(this.f11692a); aVar = aVar.f11695b) {
            z = true;
            sb.append('{');
            sb.append(aVar.f11694a);
            sb.append(':');
            sb.append(aVar.m25102b());
            sb.append("}, ");
        }
        if (z) {
            sb.delete(sb.length() - 2, sb.length());
        }
        sb.append(" )");
        return sb.toString();
    }

    /* renamed from: a */
    private void m25110a(C1845a<K, V> aVar) {
        m25105d(aVar);
        C1845a<K, V> aVar2 = this.f11692a;
        aVar.f11696c = aVar2;
        aVar.f11695b = aVar2.f11695b;
        m25106c(aVar);
    }

    /* renamed from: b */
    private void m25107b(C1845a<K, V> aVar) {
        m25105d(aVar);
        aVar.f11696c = this.f11692a.f11696c;
        aVar.f11695b = this.f11692a;
        m25106c(aVar);
    }

    /* renamed from: c */
    private static <K, V> void m25106c(C1845a<K, V> aVar) {
        aVar.f11695b.f11696c = aVar;
        aVar.f11696c.f11695b = aVar;
    }

    /* renamed from: d */
    private static <K, V> void m25105d(C1845a<K, V> aVar) {
        aVar.f11696c.f11695b = aVar.f11695b;
        aVar.f11695b.f11696c = aVar.f11696c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: GroupedLinkedMap.java */
    /* renamed from: com.bumptech.glide.load.engine.a.h$a */
    /* loaded from: classes.dex */
    public static class C1845a<K, V> {

        /* renamed from: a */
        final K f11694a;

        /* renamed from: b */
        C1845a<K, V> f11695b;

        /* renamed from: c */
        C1845a<K, V> f11696c;

        /* renamed from: d */
        private List<V> f11697d;

        C1845a() {
            this(null);
        }

        C1845a(K k) {
            this.f11696c = this;
            this.f11695b = this;
            this.f11694a = k;
        }

        @Nullable
        /* renamed from: a */
        public V m25104a() {
            int b = m25102b();
            if (b > 0) {
                return this.f11697d.remove(b - 1);
            }
            return null;
        }

        /* renamed from: b */
        public int m25102b() {
            List<V> list = this.f11697d;
            if (list != null) {
                return list.size();
            }
            return 0;
        }

        /* renamed from: a */
        public void m25103a(V v) {
            if (this.f11697d == null) {
                this.f11697d = new ArrayList();
            }
            this.f11697d.add(v);
        }
    }
}
