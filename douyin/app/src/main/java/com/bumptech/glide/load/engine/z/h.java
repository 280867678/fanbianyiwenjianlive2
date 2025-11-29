package com.bumptech.glide.load.engine.z;

import androidx.annotation.Nullable;
import com.bumptech.glide.load.engine.z.m;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: GroupedLinkedMap.java */
/* loaded from: classes.dex */
class h<K extends m, V> {

    /* renamed from: a  reason: collision with root package name */
    private final a<K, V> f3874a = new a<>();

    /* renamed from: b  reason: collision with root package name */
    private final Map<K, a<K, V>> f3875b = new HashMap();

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: GroupedLinkedMap.java */
    /* loaded from: classes.dex */
    public static class a<K, V> {

        /* renamed from: a  reason: collision with root package name */
        final K f3876a;

        /* renamed from: b  reason: collision with root package name */
        private List<V> f3877b;

        /* renamed from: c  reason: collision with root package name */
        a<K, V> f3878c;

        /* renamed from: d  reason: collision with root package name */
        a<K, V> f3879d;

        a() {
            this(null);
        }

        @Nullable
        public V a() {
            int b2 = b();
            if (b2 > 0) {
                return this.f3877b.remove(b2 - 1);
            }
            return null;
        }

        public int b() {
            List<V> list = this.f3877b;
            if (list != null) {
                return list.size();
            }
            return 0;
        }

        a(K k) {
            this.f3879d = this;
            this.f3878c = this;
            this.f3876a = k;
        }

        public void a(V v) {
            if (this.f3877b == null) {
                this.f3877b = new ArrayList();
            }
            this.f3877b.add(v);
        }
    }

    private void b(a<K, V> aVar) {
        c(aVar);
        a<K, V> aVar2 = this.f3874a;
        aVar.f3879d = aVar2.f3879d;
        aVar.f3878c = aVar2;
        d(aVar);
    }

    private static <K, V> void c(a<K, V> aVar) {
        a<K, V> aVar2 = aVar.f3879d;
        aVar2.f3878c = aVar.f3878c;
        aVar.f3878c.f3879d = aVar2;
    }

    private static <K, V> void d(a<K, V> aVar) {
        aVar.f3878c.f3879d = aVar;
        aVar.f3879d.f3878c = aVar;
    }

    public void a(K k, V v) {
        a<K, V> aVar = this.f3875b.get(k);
        if (aVar == null) {
            aVar = new a<>(k);
            b(aVar);
            this.f3875b.put(k, aVar);
        } else {
            k.a();
        }
        aVar.a(v);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("GroupedLinkedMap( ");
        boolean z = false;
        for (a aVar = this.f3874a.f3878c; !aVar.equals(this.f3874a); aVar = aVar.f3878c) {
            z = true;
            sb.append('{');
            sb.append(aVar.f3876a);
            sb.append(':');
            sb.append(aVar.b());
            sb.append("}, ");
        }
        if (z) {
            sb.delete(sb.length() - 2, sb.length());
        }
        sb.append(" )");
        return sb.toString();
    }

    @Nullable
    public V a(K k) {
        a<K, V> aVar = this.f3875b.get(k);
        if (aVar == null) {
            aVar = new a<>(k);
            this.f3875b.put(k, aVar);
        } else {
            k.a();
        }
        a(aVar);
        return aVar.a();
    }

    @Nullable
    public V a() {
        for (a aVar = this.f3874a.f3879d; !aVar.equals(this.f3874a); aVar = aVar.f3879d) {
            V v = (V) aVar.a();
            if (v != null) {
                return v;
            }
            c(aVar);
            this.f3875b.remove(aVar.f3876a);
            ((m) aVar.f3876a).a();
        }
        return null;
    }

    private void a(a<K, V> aVar) {
        c(aVar);
        a<K, V> aVar2 = this.f3874a;
        aVar.f3879d = aVar2;
        aVar.f3878c = aVar2.f3878c;
        d(aVar);
    }
}
