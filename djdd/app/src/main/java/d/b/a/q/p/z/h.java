package d.b.a.q.p.z;

import a.b.a.h0;
import d.b.a.q.p.z.m;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: GroupedLinkedMap.java */
/* loaded from: classes.dex */
class h<K extends m, V> {

    /* renamed from: a  reason: collision with root package name */
    private final a<K, V> f6762a = new a<>();

    /* renamed from: b  reason: collision with root package name */
    private final Map<K, a<K, V>> f6763b = new HashMap();

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: GroupedLinkedMap.java */
    /* loaded from: classes.dex */
    public static class a<K, V> {

        /* renamed from: a  reason: collision with root package name */
        final K f6764a;

        /* renamed from: b  reason: collision with root package name */
        private List<V> f6765b;

        /* renamed from: c  reason: collision with root package name */
        a<K, V> f6766c;

        /* renamed from: d  reason: collision with root package name */
        a<K, V> f6767d;

        a() {
            this(null);
        }

        @h0
        public V a() {
            int b2 = b();
            if (b2 > 0) {
                return this.f6765b.remove(b2 - 1);
            }
            return null;
        }

        public int b() {
            List<V> list = this.f6765b;
            if (list != null) {
                return list.size();
            }
            return 0;
        }

        a(K k2) {
            this.f6767d = this;
            this.f6766c = this;
            this.f6764a = k2;
        }

        public void a(V v) {
            if (this.f6765b == null) {
                this.f6765b = new ArrayList();
            }
            this.f6765b.add(v);
        }
    }

    private void b(a<K, V> aVar) {
        c(aVar);
        a<K, V> aVar2 = this.f6762a;
        aVar.f6767d = aVar2.f6767d;
        aVar.f6766c = aVar2;
        d(aVar);
    }

    private static <K, V> void c(a<K, V> aVar) {
        a<K, V> aVar2 = aVar.f6767d;
        aVar2.f6766c = aVar.f6766c;
        aVar.f6766c.f6767d = aVar2;
    }

    private static <K, V> void d(a<K, V> aVar) {
        aVar.f6766c.f6767d = aVar;
        aVar.f6767d.f6766c = aVar;
    }

    public void a(K k2, V v) {
        a<K, V> aVar = this.f6763b.get(k2);
        if (aVar == null) {
            aVar = new a<>(k2);
            b(aVar);
            this.f6763b.put(k2, aVar);
        } else {
            k2.a();
        }
        aVar.a(v);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("GroupedLinkedMap( ");
        boolean z = false;
        for (a aVar = this.f6762a.f6766c; !aVar.equals(this.f6762a); aVar = aVar.f6766c) {
            z = true;
            sb.append('{');
            sb.append(aVar.f6764a);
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

    @h0
    public V a(K k2) {
        a<K, V> aVar = this.f6763b.get(k2);
        if (aVar == null) {
            aVar = new a<>(k2);
            this.f6763b.put(k2, aVar);
        } else {
            k2.a();
        }
        a(aVar);
        return aVar.a();
    }

    @h0
    public V a() {
        for (a aVar = this.f6762a.f6767d; !aVar.equals(this.f6762a); aVar = aVar.f6767d) {
            V v = (V) aVar.a();
            if (v != null) {
                return v;
            }
            c(aVar);
            this.f6763b.remove(aVar.f6764a);
            ((m) aVar.f6764a).a();
        }
        return null;
    }

    private void a(a<K, V> aVar) {
        c(aVar);
        a<K, V> aVar2 = this.f6762a;
        aVar.f6767d = aVar2;
        aVar.f6766c = aVar2.f6766c;
        d(aVar);
    }
}
