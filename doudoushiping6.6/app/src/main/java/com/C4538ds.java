package com;

import arm.f;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* compiled from: ۢۢۢۢۖۖۖۖۖۖۢۢۖۖۖۢۖۖۖۖۖۢۖۖۖۖۢۖۖۖ */
/* renamed from: com.ds */
/* loaded from: classes6.dex */
public class C4538ds<K, V> implements Iterable<Map.Entry<K, V>> {

    /* renamed from: a */
    public f.c<K, V> f13209a;

    /* renamed from: b */
    public f.c<K, V> f13210b;

    /* renamed from: c */
    public WeakHashMap<f.f<K, V>, Boolean> f13211c = new WeakHashMap<>();

    /* renamed from: d */
    public int f13212d = 0;

    /* renamed from: a */
    public f.c<K, V> m55449a(K k) {
        f.c<K, V> cVar = this.f13209a;
        while (cVar != null && !cVar.f12848a.equals(k)) {
            cVar = cVar.f12850c;
        }
        return cVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0048, code lost:
        if (r3.hasNext() != false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0050, code lost:
        if (((com.AbstractC4382dV) r7).hasNext() != false) goto L27;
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
            if (r7 != r6) goto L4
            return r0
        L4:
            boolean r1 = r7 instanceof com.C4538ds
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.ds r7 = (com.C4538ds) r7
            int r1 = r6.f13212d
            int r3 = r7.f13212d
            if (r1 == r3) goto L13
            return r2
        L13:
            java.util.Iterator r1 = r6.iterator()
            java.util.Iterator r7 = r7.iterator()
        L1b:
            r3 = r1
            com.dV r3 = (com.AbstractC4382dV) r3
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L44
            r4 = r7
            com.dV r4 = (com.AbstractC4382dV) r4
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
            com.dV r7 = (com.AbstractC4382dV) r7
            boolean r7 = r7.hasNext()
            if (r7 != 0) goto L53
            goto L54
        L53:
            r0 = 0
        L54:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.C4538ds.equals(java.lang.Object):boolean");
    }

    public int hashCode() {
        Iterator<Map.Entry<K, V>> it2 = iterator();
        int i = 0;
        while (true) {
            AbstractC4382dV dVVar = (AbstractC4382dV) it2;
            if (!dVVar.hasNext()) {
                return i;
            }
            i += ((Map.Entry) dVVar.next()).hashCode();
        }
    }

    @Override // java.lang.Iterable
    public Iterator<Map.Entry<K, V>> iterator() {
        f.f<K, V> dWVar = new C4383dW<>(this.f13209a, this.f13210b);
        this.f13211c.put(dWVar, false);
        return dWVar;
    }

    public V remove(K k) {
        f.c<K, V> a = m55449a(k);
        if (a == null) {
            return null;
        }
        this.f13212d--;
        if (!this.f13211c.isEmpty()) {
            Iterator<f.f<K, V>> it2 = this.f13211c.keySet().iterator();
            while (it2.hasNext()) {
                it2.next().m55971a(a);
            }
        }
        f.c<K, V> cVar = a.f12851d;
        if (cVar != null) {
            cVar.f12850c = a.f12850c;
        } else {
            this.f13209a = a.f12850c;
        }
        f.c<K, V> cVar2 = a.f12850c;
        if (cVar2 != null) {
            cVar2.f12851d = a.f12851d;
        } else {
            this.f13210b = a.f12851d;
        }
        a.f12850c = null;
        a.f12851d = null;
        return a.f12849b;
    }

    public String toString() {
        StringBuilder a = C7565hQ.m44562a("[");
        Iterator<Map.Entry<K, V>> it2 = iterator();
        while (true) {
            AbstractC4382dV dVVar = (AbstractC4382dV) it2;
            if (dVVar.hasNext()) {
                a.append(((Map.Entry) dVVar.next()).toString());
                if (dVVar.hasNext()) {
                    a.append(", ");
                }
            } else {
                a.append("]");
                return a.toString();
            }
        }
    }
}
