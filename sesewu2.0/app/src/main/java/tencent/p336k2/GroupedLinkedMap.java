package tencent.p336k2;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import tencent.p336k2.Poolable;

/* renamed from: tencent.k2.g */
/* loaded from: classes.dex */
public class GroupedLinkedMap<K extends Poolable, V> {

    /* renamed from: a */
    public final C2815a<K, V> f12339a = new C2815a<>(null);

    /* renamed from: b */
    public final Map<K, C2815a<K, V>> f12340b = new HashMap();

    /* compiled from: GroupedLinkedMap.java */
    /* renamed from: tencent.k2.g$a */
    /* loaded from: classes.dex */
    public static class C2815a<K, V> {

        /* renamed from: a */
        public final K f12341a;

        /* renamed from: b */
        public List<V> f12342b;

        /* renamed from: c */
        public C2815a<K, V> f12343c;

        /* renamed from: d */
        public C2815a<K, V> f12344d;

        public C2815a() {
            this(null);
        }

        /* renamed from: a */
        public V m7545a() {
            List<V> list = this.f12342b;
            int size = list != null ? list.size() : 0;
            if (size > 0) {
                return this.f12342b.remove(size - 1);
            }
            return null;
        }

        public C2815a(K k) {
            this.f12344d = this;
            this.f12343c = this;
            this.f12341a = k;
        }
    }

    /* renamed from: a */
    public V m7548a(K k) {
        C2815a<K, V> aVar = this.f12340b.get(k);
        if (aVar == null) {
            aVar = new C2815a<>(k);
            this.f12340b.put(k, aVar);
        } else {
            k.mo7516a();
        }
        C2815a<K, V> aVar2 = aVar.f12344d;
        aVar2.f12343c = aVar.f12343c;
        aVar.f12343c.f12344d = aVar2;
        C2815a<K, V> aVar3 = this.f12339a;
        aVar.f12344d = aVar3;
        C2815a<K, V> aVar4 = aVar3.f12343c;
        aVar.f12343c = aVar4;
        aVar4.f12344d = aVar;
        aVar.f12344d.f12343c = aVar;
        return aVar.m7545a();
    }

    /* renamed from: b */
    public void m7547b(K k, V v) {
        C2815a<K, V> aVar = this.f12340b.get(k);
        if (aVar == null) {
            aVar = new C2815a<>(k);
            C2815a<K, V> aVar2 = aVar.f12344d;
            aVar2.f12343c = aVar.f12343c;
            aVar.f12343c.f12344d = aVar2;
            C2815a<K, V> aVar3 = this.f12339a;
            aVar.f12344d = aVar3.f12344d;
            aVar.f12343c = aVar3;
            aVar3.f12344d = aVar;
            aVar.f12344d.f12343c = aVar;
            this.f12340b.put(k, aVar);
        } else {
            k.mo7516a();
        }
        if (aVar.f12342b == null) {
            aVar.f12342b = new ArrayList();
        }
        aVar.f12342b.add(v);
    }

    /* renamed from: c */
    public V m7546c() {
        for (C2815a aVar = this.f12339a.f12344d; !aVar.equals(this.f12339a); aVar = aVar.f12344d) {
            V v = (V) aVar.m7545a();
            if (v != null) {
                return v;
            }
            C2815a<K, V> aVar2 = aVar.f12344d;
            aVar2.f12343c = aVar.f12343c;
            aVar.f12343c.f12344d = aVar2;
            this.f12340b.remove(aVar.f12341a);
            ((Poolable) aVar.f12341a).mo7516a();
        }
        return null;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("GroupedLinkedMap( ");
        boolean z = false;
        for (C2815a aVar = this.f12339a.f12343c; !aVar.equals(this.f12339a); aVar = aVar.f12343c) {
            z = true;
            sb.append('{');
            sb.append(aVar.f12341a);
            sb.append(':');
            List<V> list = aVar.f12342b;
            sb.append(list != null ? list.size() : 0);
            sb.append("}, ");
        }
        if (z) {
            sb.delete(sb.length() - 2, sb.length());
        }
        sb.append(" )");
        return sb.toString();
    }
}
