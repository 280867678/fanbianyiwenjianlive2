package tencent.p550r;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
import tencent.p583s1.outline;

/* renamed from: tencent.r.b */
/* loaded from: classes.dex */
public class SafeIterableMap<K, V> implements Iterable<Map.Entry<K, V>> {

    /* renamed from: a */
    public C4720c<K, V> f18434a;

    /* renamed from: b */
    public C4720c<K, V> f18435b;

    /* renamed from: c */
    public WeakHashMap<AbstractC4723f<K, V>, Boolean> f18436c = new WeakHashMap<>();

    /* renamed from: d */
    public int f18437d = 0;

    /* compiled from: SafeIterableMap.java */
    /* renamed from: tencent.r.b$a */
    /* loaded from: classes.dex */
    public static class C4718a<K, V> extends AbstractC4722e<K, V> {
        public C4718a(C4720c<K, V> cVar, C4720c<K, V> cVar2) {
            super(cVar, cVar2);
        }

        @Override // tencent.p550r.SafeIterableMap.AbstractC4722e
        /* renamed from: b */
        public C4720c<K, V> mo4462b(C4720c<K, V> cVar) {
            return cVar.f18441d;
        }

        @Override // tencent.p550r.SafeIterableMap.AbstractC4722e
        /* renamed from: c */
        public C4720c<K, V> mo4461c(C4720c<K, V> cVar) {
            return cVar.f18440c;
        }
    }

    /* compiled from: SafeIterableMap.java */
    /* renamed from: tencent.r.b$b */
    /* loaded from: classes.dex */
    public static class C4719b<K, V> extends AbstractC4722e<K, V> {
        public C4719b(C4720c<K, V> cVar, C4720c<K, V> cVar2) {
            super(cVar, cVar2);
        }

        @Override // tencent.p550r.SafeIterableMap.AbstractC4722e
        /* renamed from: b */
        public C4720c<K, V> mo4462b(C4720c<K, V> cVar) {
            return cVar.f18440c;
        }

        @Override // tencent.p550r.SafeIterableMap.AbstractC4722e
        /* renamed from: c */
        public C4720c<K, V> mo4461c(C4720c<K, V> cVar) {
            return cVar.f18441d;
        }
    }

    /* compiled from: SafeIterableMap.java */
    /* renamed from: tencent.r.b$c */
    /* loaded from: classes.dex */
    public static class C4720c<K, V> implements Map.Entry<K, V> {

        /* renamed from: a */
        public final K f18438a;

        /* renamed from: b */
        public final V f18439b;

        /* renamed from: c */
        public C4720c<K, V> f18440c;

        /* renamed from: d */
        public C4720c<K, V> f18441d;

        public C4720c(K k, V v) {
            this.f18438a = k;
            this.f18439b = v;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof C4720c)) {
                return false;
            }
            C4720c cVar = (C4720c) obj;
            return this.f18438a.equals(cVar.f18438a) && this.f18439b.equals(cVar.f18439b);
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.f18438a;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.f18439b;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            return this.f18438a.hashCode() ^ this.f18439b.hashCode();
        }

        @Override // java.util.Map.Entry
        public V setValue(V v) {
            throw new UnsupportedOperationException("An entry modification is not supported");
        }

        public String toString() {
            return this.f18438a + "=" + this.f18439b;
        }
    }

    /* compiled from: SafeIterableMap.java */
    /* renamed from: tencent.r.b$d */
    /* loaded from: classes.dex */
    public class C4721d implements Iterator<Map.Entry<K, V>>, AbstractC4723f<K, V> {

        /* renamed from: a */
        public C4720c<K, V> f18442a;

        /* renamed from: b */
        public boolean f18443b = true;

        public C4721d() {
        }

        @Override // tencent.p550r.SafeIterableMap.AbstractC4723f
        /* renamed from: a */
        public void mo4460a(C4720c<K, V> cVar) {
            C4720c<K, V> cVar2 = this.f18442a;
            if (cVar == cVar2) {
                C4720c<K, V> cVar3 = cVar2.f18441d;
                this.f18442a = cVar3;
                this.f18443b = cVar3 == null;
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f18443b) {
                return SafeIterableMap.this.f18434a != null;
            }
            C4720c<K, V> cVar = this.f18442a;
            return (cVar == null || cVar.f18440c == null) ? false : true;
        }

        @Override // java.util.Iterator
        public Object next() {
            if (this.f18443b) {
                this.f18443b = false;
                this.f18442a = SafeIterableMap.this.f18434a;
            } else {
                C4720c<K, V> cVar = this.f18442a;
                this.f18442a = cVar != null ? cVar.f18440c : null;
            }
            return this.f18442a;
        }
    }

    /* compiled from: SafeIterableMap.java */
    /* renamed from: tencent.r.b$e */
    /* loaded from: classes.dex */
    public static abstract class AbstractC4722e<K, V> implements Iterator<Map.Entry<K, V>>, AbstractC4723f<K, V> {

        /* renamed from: a */
        public C4720c<K, V> f18444a;

        /* renamed from: b */
        public C4720c<K, V> f18445b;

        public AbstractC4722e(C4720c<K, V> cVar, C4720c<K, V> cVar2) {
            this.f18444a = cVar2;
            this.f18445b = cVar;
        }

        @Override // tencent.p550r.SafeIterableMap.AbstractC4723f
        /* renamed from: a */
        public void mo4460a(C4720c<K, V> cVar) {
            C4720c<K, V> cVar2 = null;
            if (this.f18444a == cVar && cVar == this.f18445b) {
                this.f18445b = null;
                this.f18444a = null;
            }
            C4720c<K, V> cVar3 = this.f18444a;
            if (cVar3 == cVar) {
                this.f18444a = mo4462b(cVar3);
            }
            C4720c<K, V> cVar4 = this.f18445b;
            if (cVar4 == cVar) {
                C4720c<K, V> cVar5 = this.f18444a;
                if (!(cVar4 == cVar5 || cVar5 == null)) {
                    cVar2 = mo4461c(cVar4);
                }
                this.f18445b = cVar2;
            }
        }

        /* renamed from: b */
        public abstract C4720c<K, V> mo4462b(C4720c<K, V> cVar);

        /* renamed from: c */
        public abstract C4720c<K, V> mo4461c(C4720c<K, V> cVar);

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f18445b != null;
        }

        @Override // java.util.Iterator
        public Object next() {
            C4720c<K, V> cVar = this.f18445b;
            C4720c<K, V> cVar2 = this.f18444a;
            this.f18445b = (cVar == cVar2 || cVar2 == null) ? null : mo4461c(cVar);
            return cVar;
        }
    }

    /* compiled from: SafeIterableMap.java */
    /* renamed from: tencent.r.b$f */
    /* loaded from: classes.dex */
    public interface AbstractC4723f<K, V> {
        /* renamed from: a */
        void mo4460a(C4720c<K, V> cVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0048, code lost:
        if (r3.hasNext() != false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0050, code lost:
        if (((tencent.p550r.SafeIterableMap.AbstractC4722e) r7).hasNext() != false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0054, code lost:
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:?, code lost:
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean equals(java.lang.Object r7) {
        /*
            r6 = this;
            r0 = 1
            if (r7 != r6) goto L4
            return r0
        L4:
            boolean r1 = r7 instanceof tencent.p550r.SafeIterableMap
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            tencent.r.b r7 = (tencent.p550r.SafeIterableMap) r7
            int r1 = r6.f18437d
            int r3 = r7.f18437d
            if (r1 == r3) goto L13
            return r2
        L13:
            java.util.Iterator r1 = r6.iterator()
            java.util.Iterator r7 = r7.iterator()
        L1b:
            r3 = r1
            tencent.r.b$e r3 = (tencent.p550r.SafeIterableMap.AbstractC4722e) r3
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L44
            r4 = r7
            tencent.r.b$e r4 = (tencent.p550r.SafeIterableMap.AbstractC4722e) r4
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L44
            java.lang.Object r3 = r3.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r4 = r4.next()
            if (r3 != 0) goto L3b
            if (r4 != 0) goto L43
        L3b:
            if (r3 == 0) goto L1b
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L1b
        L43:
            return r2
        L44:
            boolean r1 = r3.hasNext()
            if (r1 != 0) goto L53
            tencent.r.b$e r7 = (tencent.p550r.SafeIterableMap.AbstractC4722e) r7
            boolean r7 = r7.hasNext()
            if (r7 != 0) goto L53
            goto L54
        L53:
            r0 = r2
        L54:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p550r.SafeIterableMap.equals(java.lang.Object):boolean");
    }

    /* renamed from: f */
    public C4720c<K, V> mo4467f(K k) {
        C4720c<K, V> cVar = this.f18434a;
        while (cVar != null && !cVar.f18438a.equals(k)) {
            cVar = cVar.f18440c;
        }
        return cVar;
    }

    /* renamed from: g */
    public SafeIterableMap<K, V>.C4721d m4466g() {
        SafeIterableMap<K, V>.C4721d dVar = new C4721d();
        this.f18436c.put(dVar, Boolean.FALSE);
        return dVar;
    }

    /* renamed from: h */
    public C4720c<K, V> m4465h(K k, V v) {
        C4720c<K, V> cVar = new C4720c<>(k, v);
        this.f18437d++;
        C4720c<K, V> cVar2 = this.f18435b;
        if (cVar2 == null) {
            this.f18434a = cVar;
            this.f18435b = cVar;
            return cVar;
        }
        cVar2.f18440c = cVar;
        cVar.f18441d = cVar2;
        this.f18435b = cVar;
        return cVar;
    }

    public int hashCode() {
        Iterator<Map.Entry<K, V>> it = iterator();
        int i = 0;
        while (true) {
            AbstractC4722e eVar = (AbstractC4722e) it;
            if (!eVar.hasNext()) {
                return i;
            }
            i += ((Map.Entry) eVar.next()).hashCode();
        }
    }

    /* renamed from: i */
    public V mo4464i(K k, V v) {
        C4720c<K, V> f = mo4467f(k);
        if (f != null) {
            return f.f18439b;
        }
        m4465h(k, v);
        return null;
    }

    @Override // java.lang.Iterable
    public Iterator<Map.Entry<K, V>> iterator() {
        C4718a aVar = new C4718a(this.f18434a, this.f18435b);
        this.f18436c.put(aVar, Boolean.FALSE);
        return aVar;
    }

    /* renamed from: j */
    public V mo4463j(K k) {
        C4720c<K, V> f = mo4467f(k);
        if (f == null) {
            return null;
        }
        this.f18437d--;
        if (!this.f18436c.isEmpty()) {
            for (AbstractC4723f<K, V> fVar : this.f18436c.keySet()) {
                fVar.mo4460a(f);
            }
        }
        C4720c<K, V> cVar = f.f18441d;
        if (cVar != null) {
            cVar.f18440c = f.f18440c;
        } else {
            this.f18434a = f.f18440c;
        }
        C4720c<K, V> cVar2 = f.f18440c;
        if (cVar2 != null) {
            cVar2.f18441d = cVar;
        } else {
            this.f18435b = cVar;
        }
        f.f18440c = null;
        f.f18441d = null;
        return f.f18439b;
    }

    public String toString() {
        StringBuilder T = outline.m3646T("[");
        Iterator<Map.Entry<K, V>> it = iterator();
        while (true) {
            AbstractC4722e eVar = (AbstractC4722e) it;
            if (eVar.hasNext()) {
                T.append(((Map.Entry) eVar.next()).toString());
                if (eVar.hasNext()) {
                    T.append(", ");
                }
            } else {
                T.append("]");
                return T.toString();
            }
        }
    }
}
