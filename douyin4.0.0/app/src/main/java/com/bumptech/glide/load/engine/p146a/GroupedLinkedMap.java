package com.bumptech.glide.load.engine.p146a;

import androidx.annotation.Nullable;
import com.bumptech.glide.load.engine.p146a.Poolable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.bumptech.glide.load.engine.a.h */
/* loaded from: classes.dex */
class GroupedLinkedMap<K extends Poolable, V> {

    /* renamed from: a */
    private final C2130a<K, V> f13436a = new C2130a<>();

    /* renamed from: b */
    private final Map<K, C2130a<K, V>> f13437b = new HashMap();

    /* renamed from: a */
    public void m28241a(K k, V v) {
        C2130a<K, V> aVar = this.f13437b.get(k);
        if (aVar == null) {
            aVar = new C2130a<>(k);
            m28240b(aVar);
            this.f13437b.put(k, aVar);
        } else {
            k.mo28167a();
        }
        aVar.m28236a(v);
    }

    @Nullable
    /* renamed from: a */
    public V m28242a(K k) {
        C2130a<K, V> aVar = this.f13437b.get(k);
        if (aVar == null) {
            aVar = new C2130a<>(k);
            this.f13437b.put(k, aVar);
        } else {
            k.mo28167a();
        }
        m28243a(aVar);
        return aVar.m28237a();
    }

    @Nullable
    /* renamed from: a */
    public V m28244a() {
        for (C2130a aVar = this.f13436a.f13440c; !aVar.equals(this.f13436a); aVar = aVar.f13440c) {
            V v = (V) aVar.m28237a();
            if (v != null) {
                return v;
            }
            m28238d(aVar);
            this.f13437b.remove(aVar.f13438a);
            ((Poolable) aVar.f13438a).mo28167a();
        }
        return null;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("GroupedLinkedMap( ");
        boolean z = false;
        for (C2130a aVar = this.f13436a.f13439b; !aVar.equals(this.f13436a); aVar = aVar.f13439b) {
            z = true;
            sb.append('{');
            sb.append(aVar.f13438a);
            sb.append(':');
            sb.append(aVar.m28235b());
            sb.append("}, ");
        }
        if (z) {
            sb.delete(sb.length() - 2, sb.length());
        }
        sb.append(" )");
        return sb.toString();
    }

    /* renamed from: a */
    private void m28243a(C2130a<K, V> aVar) {
        m28238d(aVar);
        C2130a<K, V> aVar2 = this.f13436a;
        aVar.f13440c = aVar2;
        aVar.f13439b = aVar2.f13439b;
        m28239c(aVar);
    }

    /* renamed from: b */
    private void m28240b(C2130a<K, V> aVar) {
        m28238d(aVar);
        aVar.f13440c = this.f13436a.f13440c;
        aVar.f13439b = this.f13436a;
        m28239c(aVar);
    }

    /* renamed from: c */
    private static <K, V> void m28239c(C2130a<K, V> aVar) {
        aVar.f13439b.f13440c = aVar;
        aVar.f13440c.f13439b = aVar;
    }

    /* renamed from: d */
    private static <K, V> void m28238d(C2130a<K, V> aVar) {
        aVar.f13440c.f13439b = aVar.f13439b;
        aVar.f13439b.f13440c = aVar.f13440c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: GroupedLinkedMap.java */
    /* renamed from: com.bumptech.glide.load.engine.a.h$a */
    /* loaded from: classes.dex */
    public static class C2130a<K, V> {

        /* renamed from: a */
        final K f13438a;

        /* renamed from: b */
        C2130a<K, V> f13439b;

        /* renamed from: c */
        C2130a<K, V> f13440c;

        /* renamed from: d */
        private List<V> f13441d;

        C2130a() {
            this(null);
        }

        C2130a(K k) {
            this.f13440c = this;
            this.f13439b = this;
            this.f13438a = k;
        }

        @Nullable
        /* renamed from: a */
        public V m28237a() {
            int b = m28235b();
            if (b > 0) {
                return this.f13441d.remove(b - 1);
            }
            return null;
        }

        /* renamed from: b */
        public int m28235b() {
            List<V> list = this.f13441d;
            if (list != null) {
                return list.size();
            }
            return 0;
        }

        /* renamed from: a */
        public void m28236a(V v) {
            if (this.f13441d == null) {
                this.f13441d = new ArrayList();
            }
            this.f13441d.add(v);
        }
    }
}
