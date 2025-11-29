package a.c.a.b;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class b<K, V> implements Iterable<Map.Entry<K, V>> {

    /* renamed from: b  reason: collision with root package name */
    public c<K, V> f527b;

    /* renamed from: c  reason: collision with root package name */
    public c<K, V> f528c;

    /* renamed from: d  reason: collision with root package name */
    public WeakHashMap<f<K, V>, Boolean> f529d = new WeakHashMap<>();

    /* renamed from: e  reason: collision with root package name */
    public int f530e = 0;

    /* loaded from: classes.dex */
    public static class a<K, V> extends e<K, V> {
        public a(c<K, V> cVar, c<K, V> cVar2) {
            super(cVar, cVar2);
        }

        @Override // a.c.a.b.b.e
        public c<K, V> b(c<K, V> cVar) {
            return cVar.f534e;
        }

        @Override // a.c.a.b.b.e
        public c<K, V> c(c<K, V> cVar) {
            return cVar.f533d;
        }
    }

    /* renamed from: a.c.a.b.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0010b<K, V> extends e<K, V> {
        public C0010b(c<K, V> cVar, c<K, V> cVar2) {
            super(cVar, cVar2);
        }

        @Override // a.c.a.b.b.e
        public c<K, V> b(c<K, V> cVar) {
            return cVar.f533d;
        }

        @Override // a.c.a.b.b.e
        public c<K, V> c(c<K, V> cVar) {
            return cVar.f534e;
        }
    }

    /* loaded from: classes.dex */
    public static class c<K, V> implements Map.Entry<K, V> {

        /* renamed from: b  reason: collision with root package name */
        public final K f531b;

        /* renamed from: c  reason: collision with root package name */
        public final V f532c;

        /* renamed from: d  reason: collision with root package name */
        public c<K, V> f533d;

        /* renamed from: e  reason: collision with root package name */
        public c<K, V> f534e;

        public c(K k, V v) {
            this.f531b = k;
            this.f532c = v;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.f531b.equals(cVar.f531b) && this.f532c.equals(cVar.f532c);
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.f531b;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.f532c;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            return this.f531b.hashCode() ^ this.f532c.hashCode();
        }

        @Override // java.util.Map.Entry
        public V setValue(V v) {
            throw new UnsupportedOperationException("An entry modification is not supported");
        }

        public String toString() {
            return this.f531b + "=" + this.f532c;
        }
    }

    /* loaded from: classes.dex */
    public class d implements Iterator<Map.Entry<K, V>>, f<K, V> {

        /* renamed from: b  reason: collision with root package name */
        public c<K, V> f535b;

        /* renamed from: c  reason: collision with root package name */
        public boolean f536c = true;

        public d() {
        }

        @Override // a.c.a.b.b.f
        public void a(c<K, V> cVar) {
            c<K, V> cVar2 = this.f535b;
            if (cVar == cVar2) {
                c<K, V> cVar3 = cVar2.f534e;
                this.f535b = cVar3;
                this.f536c = cVar3 == null;
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f536c) {
                return b.this.f527b != null;
            }
            c<K, V> cVar = this.f535b;
            return (cVar == null || cVar.f533d == null) ? false : true;
        }

        @Override // java.util.Iterator
        public Object next() {
            c<K, V> cVar;
            if (this.f536c) {
                this.f536c = false;
                cVar = b.this.f527b;
            } else {
                c<K, V> cVar2 = this.f535b;
                cVar = cVar2 != null ? cVar2.f533d : null;
            }
            this.f535b = cVar;
            return cVar;
        }
    }

    /* loaded from: classes.dex */
    public static abstract class e<K, V> implements Iterator<Map.Entry<K, V>>, f<K, V> {

        /* renamed from: b  reason: collision with root package name */
        public c<K, V> f538b;

        /* renamed from: c  reason: collision with root package name */
        public c<K, V> f539c;

        public e(c<K, V> cVar, c<K, V> cVar2) {
            this.f538b = cVar2;
            this.f539c = cVar;
        }

        @Override // a.c.a.b.b.f
        public void a(c<K, V> cVar) {
            c<K, V> cVar2 = null;
            if (this.f538b == cVar && cVar == this.f539c) {
                this.f539c = null;
                this.f538b = null;
            }
            c<K, V> cVar3 = this.f538b;
            if (cVar3 == cVar) {
                this.f538b = b(cVar3);
            }
            c<K, V> cVar4 = this.f539c;
            if (cVar4 == cVar) {
                c<K, V> cVar5 = this.f538b;
                if (!(cVar4 == cVar5 || cVar5 == null)) {
                    cVar2 = c(cVar4);
                }
                this.f539c = cVar2;
            }
        }

        public abstract c<K, V> b(c<K, V> cVar);

        public abstract c<K, V> c(c<K, V> cVar);

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f539c != null;
        }

        @Override // java.util.Iterator
        public Object next() {
            c<K, V> cVar = this.f539c;
            c<K, V> cVar2 = this.f538b;
            this.f539c = (cVar == cVar2 || cVar2 == null) ? null : c(cVar);
            return cVar;
        }
    }

    /* loaded from: classes.dex */
    public interface f<K, V> {
        void a(c<K, V> cVar);
    }

    public c<K, V> a(K k) {
        c<K, V> cVar = this.f527b;
        while (cVar != null && !cVar.f531b.equals(k)) {
            cVar = cVar.f533d;
        }
        return cVar;
    }

    public b<K, V>.d b() {
        b<K, V>.d dVar = new d();
        this.f529d.put(dVar, Boolean.FALSE);
        return dVar;
    }

    public c<K, V> c(K k, V v) {
        c<K, V> cVar = new c<>(k, v);
        this.f530e++;
        c<K, V> cVar2 = this.f528c;
        if (cVar2 == null) {
            this.f527b = cVar;
        } else {
            cVar2.f533d = cVar;
            cVar.f534e = cVar2;
        }
        this.f528c = cVar;
        return cVar;
    }

    public V d(K k) {
        c<K, V> a2 = a(k);
        if (a2 == null) {
            return null;
        }
        this.f530e--;
        if (!this.f529d.isEmpty()) {
            for (f<K, V> fVar : this.f529d.keySet()) {
                fVar.a(a2);
            }
        }
        c<K, V> cVar = a2.f534e;
        c<K, V> cVar2 = a2.f533d;
        if (cVar != null) {
            cVar.f533d = cVar2;
        } else {
            this.f527b = cVar2;
        }
        c<K, V> cVar3 = a2.f533d;
        if (cVar3 != null) {
            cVar3.f534e = cVar;
        } else {
            this.f528c = cVar;
        }
        a2.f533d = null;
        a2.f534e = null;
        return a2.f532c;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0048, code lost:
        if (r3.hasNext() != false) goto L_0x0053;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0050, code lost:
        if (((a.c.a.b.b.e) r7).hasNext() != false) goto L_0x0053;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0053, code lost:
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:?, code lost:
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
            if (r7 != r6) goto L_0x0004
            return r0
        L_0x0004:
            boolean r1 = r7 instanceof a.c.a.b.b
            r2 = 0
            if (r1 != 0) goto L_0x000a
            return r2
        L_0x000a:
            a.c.a.b.b r7 = (a.c.a.b.b) r7
            int r1 = r6.f530e
            int r3 = r7.f530e
            if (r1 == r3) goto L_0x0013
            return r2
        L_0x0013:
            java.util.Iterator r1 = r6.iterator()
            java.util.Iterator r7 = r7.iterator()
        L_0x001b:
            r3 = r1
            a.c.a.b.b$e r3 = (a.c.a.b.b.e) r3
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x0044
            r4 = r7
            a.c.a.b.b$e r4 = (a.c.a.b.b.e) r4
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x0044
            java.lang.Object r3 = r3.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r4 = r4.next()
            if (r3 != 0) goto L_0x003b
            if (r4 != 0) goto L_0x0043
        L_0x003b:
            if (r3 == 0) goto L_0x001b
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L_0x001b
        L_0x0043:
            return r2
        L_0x0044:
            boolean r1 = r3.hasNext()
            if (r1 != 0) goto L_0x0053
            a.c.a.b.b$e r7 = (a.c.a.b.b.e) r7
            boolean r7 = r7.hasNext()
            if (r7 != 0) goto L_0x0053
            goto L_0x0054
        L_0x0053:
            r0 = 0
        L_0x0054:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: a.c.a.b.b.equals(java.lang.Object):boolean");
    }

    public int hashCode() {
        Iterator<Map.Entry<K, V>> it = iterator();
        int i = 0;
        while (true) {
            e eVar = (e) it;
            if (!eVar.hasNext()) {
                return i;
            }
            i += ((Map.Entry) eVar.next()).hashCode();
        }
    }

    @Override // java.lang.Iterable
    public Iterator<Map.Entry<K, V>> iterator() {
        a aVar = new a(this.f527b, this.f528c);
        this.f529d.put(aVar, Boolean.FALSE);
        return aVar;
    }

    public String toString() {
        StringBuilder i = b.a.a.a.a.i("[");
        Iterator<Map.Entry<K, V>> it = iterator();
        while (true) {
            e eVar = (e) it;
            if (eVar.hasNext()) {
                i.append(((Map.Entry) eVar.next()).toString());
                if (eVar.hasNext()) {
                    i.append(", ");
                }
            } else {
                i.append("]");
                return i.toString();
            }
        }
    }
}
