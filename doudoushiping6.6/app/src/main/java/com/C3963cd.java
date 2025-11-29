package com;

import arm.ci;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* compiled from: ۖۢۖۖۖۢۢۢۖۖۖۖۢۢۖۖۖۖۢۢۢۖۢۖۖۢۖۖۢۢ */
/* renamed from: com.cd */
/* loaded from: classes6.dex */
public final class C3963cd<K, V> extends AbstractMap<K, V> implements Serializable {
    public static final /* synthetic */ boolean $assertionsDisabled = false;

    /* renamed from: a */
    public static final Comparator<Comparable> f11647a = new C3482bW();
    public Comparator<? super K> comparator;
    public ci<K, V>.b entrySet;
    public final ci.e<K, V> header;
    public ci<K, V>.c keySet;
    public int modCount;
    public ci.e<K, V> root;
    public int size;

    public C3963cd() {
        this(f11647a);
    }

    public C3963cd(Comparator<? super K> comparator) {
        this.size = 0;
        this.modCount = 0;
        this.header = new C3962cc();
        this.comparator = comparator == null ? f11647a : comparator;
    }

    private Object writeReplace() {
        return new LinkedHashMap(this);
    }

    /* renamed from: a */
    public final void m57200a(ci.e<K, V> eVar) {
        ci.e<K, V> eVar2 = eVar.f11640b;
        ci.e<K, V> eVar3 = eVar.f11641c;
        ci.e<K, V> eVar4 = eVar3.f11640b;
        ci.e<K, V> eVar5 = eVar3.f11641c;
        eVar.f11641c = eVar4;
        if (eVar4 != null) {
            eVar4.f11639a = eVar;
        }
        m57199a((C3962cc) eVar, (C3962cc) eVar3);
        eVar3.f11640b = eVar;
        eVar.f11639a = eVar3;
        int i = 0;
        int max = Math.max(eVar2 != null ? eVar2.f11646h : 0, eVar4 != null ? eVar4.f11646h : 0) + 1;
        eVar.f11646h = max;
        if (eVar5 != null) {
            i = eVar5.f11646h;
        }
        eVar3.f11646h = Math.max(max, i) + 1;
    }

    /* renamed from: a */
    public final void m57199a(ci.e<K, V> eVar, ci.e<K, V> eVar2) {
        ci.e<K, V> eVar3 = eVar.f11639a;
        eVar.f11639a = null;
        if (eVar2 != null) {
            eVar2.f11639a = eVar3;
        }
        if (eVar3 == null) {
            this.root = eVar2;
        } else if (eVar3.f11640b == eVar) {
            eVar3.f11640b = eVar2;
        } else {
            eVar3.f11641c = eVar2;
        }
    }

    /* renamed from: a */
    public final void m57198a(ci.e<K, V> eVar, boolean z) {
        while (eVar != null) {
            ci.e<K, V> eVar2 = eVar.f11640b;
            ci.e<K, V> eVar3 = eVar.f11641c;
            int i = 0;
            int i2 = eVar2 != null ? eVar2.f11646h : 0;
            int i3 = eVar3 != null ? eVar3.f11646h : 0;
            int i4 = i2 - i3;
            if (i4 == -2) {
                ci.e<K, V> eVar4 = eVar3.f11640b;
                ci.e<K, V> eVar5 = eVar3.f11641c;
                int i5 = eVar5 != null ? eVar5.f11646h : 0;
                if (eVar4 != null) {
                    i = eVar4.f11646h;
                }
                int i6 = i - i5;
                if (i6 != -1 && (i6 != 0 || z)) {
                    m57197b(eVar3);
                }
                m57200a(eVar);
                if (z) {
                    return;
                }
            } else if (i4 == 2) {
                ci.e<K, V> eVar6 = eVar2.f11640b;
                ci.e<K, V> eVar7 = eVar2.f11641c;
                int i7 = eVar7 != null ? eVar7.f11646h : 0;
                if (eVar6 != null) {
                    i = eVar6.f11646h;
                }
                int i8 = i - i7;
                if (i8 != 1 && (i8 != 0 || z)) {
                    m57200a(eVar2);
                }
                m57197b(eVar);
                if (z) {
                    return;
                }
            } else if (i4 == 0) {
                eVar.f11646h = i2 + 1;
                if (z) {
                    return;
                }
            } else {
                eVar.f11646h = Math.max(i2, i3) + 1;
                if (!z) {
                    return;
                }
            }
            eVar = eVar.f11639a;
        }
    }

    /* renamed from: b */
    public final void m57197b(ci.e<K, V> eVar) {
        ci.e<K, V> eVar2 = eVar.f11640b;
        ci.e<K, V> eVar3 = eVar.f11641c;
        ci.e<K, V> eVar4 = eVar2.f11640b;
        ci.e<K, V> eVar5 = eVar2.f11641c;
        eVar.f11640b = eVar5;
        if (eVar5 != null) {
            eVar5.f11639a = eVar;
        }
        m57199a((C3962cc) eVar, (C3962cc) eVar2);
        eVar2.f11641c = eVar;
        eVar.f11639a = eVar2;
        int i = 0;
        int max = Math.max(eVar3 != null ? eVar3.f11646h : 0, eVar5 != null ? eVar5.f11646h : 0) + 1;
        eVar.f11646h = max;
        if (eVar4 != null) {
            i = eVar4.f11646h;
        }
        eVar2.f11646h = Math.max(max, i) + 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        this.root = null;
        this.size = 0;
        this.modCount++;
        ci.e<K, V> eVar = this.header;
        eVar.f11643e = eVar;
        eVar.f11642d = eVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return findByObject(obj) != null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        ci<K, V>.b bVar = this.entrySet;
        if (bVar != null) {
            return bVar;
        }
        C3485bZ bZVar = new C3485bZ(this);
        this.entrySet = bZVar;
        return bZVar;
    }

    public ci.e<K, V> find(K k, boolean z) {
        int i;
        C3962cc ccVar;
        Comparator<? super K> comparator = this.comparator;
        ci.e<K, V> eVar = this.root;
        if (eVar != null) {
            Comparable comparable = comparator == f11647a ? (Comparable) k : null;
            while (true) {
                Object obj = (K) eVar.f11644f;
                i = comparable != null ? comparable.compareTo(obj) : comparator.compare(k, obj);
                if (i == 0) {
                    return eVar;
                }
                ci.e<K, V> eVar2 = i < 0 ? eVar.f11640b : eVar.f11641c;
                if (eVar2 == null) {
                    break;
                }
                eVar = eVar2;
            }
        } else {
            i = 0;
        }
        if (!z) {
            return null;
        }
        ci.e<K, V> eVar3 = this.header;
        if (eVar != null) {
            ccVar = new C3962cc(eVar, k, eVar3, eVar3.f11643e);
            if (i < 0) {
                eVar.f11640b = ccVar;
            } else {
                eVar.f11641c = ccVar;
            }
            m57198a((C3962cc) eVar, true);
        } else if (comparator != f11647a || (k instanceof Comparable)) {
            ccVar = new C3962cc(eVar, k, eVar3, eVar3.f11643e);
            this.root = ccVar;
        } else {
            throw new ClassCastException(k.getClass().getName() + " is not Comparable");
        }
        this.size++;
        this.modCount++;
        return ccVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0020, code lost:
        if ((r3 == r5 || (r3 != null && r3.equals(r5))) != false) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public arm.ci.e<K, V> findByEntry(java.util.Map.Entry<?, ?> r5) {
        /*
            r4 = this;
            java.lang.Object r0 = r5.getKey()
            com.cc r0 = r4.findByObject(r0)
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L23
            V r3 = r0.f11645g
            java.lang.Object r5 = r5.getValue()
            if (r3 == r5) goto L1f
            if (r3 == 0) goto L1d
            boolean r5 = r3.equals(r5)
            if (r5 == 0) goto L1d
            goto L1f
        L1d:
            r5 = 0
            goto L20
        L1f:
            r5 = 1
        L20:
            if (r5 == 0) goto L23
            goto L24
        L23:
            r1 = 0
        L24:
            if (r1 == 0) goto L27
            goto L28
        L27:
            r0 = 0
        L28:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.C3963cd.findByEntry(java.util.Map$Entry):com.cc");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ci.e<K, V> findByObject(Object obj) {
        if (obj == 0) {
            return null;
        }
        try {
            return find(obj, false);
        } catch (ClassCastException unused) {
            return null;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        ci.e<K, V> findByObject = findByObject(obj);
        if (findByObject != null) {
            return findByObject.f11645g;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        ci<K, V>.c cVar = this.keySet;
        if (cVar != null) {
            return cVar;
        }
        C3961cb cbVar = new C3961cb(this);
        this.keySet = cbVar;
        return cbVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k, V v) {
        if (k != null) {
            ci.e<K, V> find = find(k, true);
            V v2 = find.f11645g;
            find.f11645g = v;
            return v2;
        }
        throw new NullPointerException("key == null");
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        ci.e<K, V> removeInternalByKey = removeInternalByKey(obj);
        if (removeInternalByKey != null) {
            return removeInternalByKey.f11645g;
        }
        return null;
    }

    public void removeInternal(ci.e<K, V> eVar, boolean z) {
        C3962cc ccVar;
        int i;
        if (z) {
            ci.e<K, V> eVar2 = eVar.f11643e;
            eVar2.f11642d = eVar.f11642d;
            eVar.f11642d.f11643e = eVar2;
        }
        C3962cc ccVar2 = eVar.f11640b;
        C3962cc ccVar3 = eVar.f11641c;
        ci.e<K, V> eVar3 = eVar.f11639a;
        int i2 = 0;
        if (ccVar2 == null || ccVar3 == null) {
            if (ccVar2 != null) {
                m57199a((C3962cc) eVar, ccVar2);
                eVar.f11640b = null;
            } else if (ccVar3 != null) {
                m57199a((C3962cc) eVar, ccVar3);
                eVar.f11641c = null;
            } else {
                m57199a((C3962cc) eVar, (C3962cc) null);
            }
            m57198a((C3962cc) eVar3, false);
            this.size--;
            this.modCount++;
            return;
        }
        if (ccVar2.f11646h > ccVar3.f11646h) {
            do {
                ccVar = ccVar2;
                ccVar2 = ccVar2.f11641c;
            } while (ccVar2 != null);
        } else {
            do {
                C3962cc ccVar4 = ccVar3.f11640b;
                ccVar = ccVar3;
                ccVar3 = ccVar4;
            } while (ccVar3 != null);
        }
        removeInternal(ccVar, false);
        ci.e<K, V> eVar4 = eVar.f11640b;
        if (eVar4 != null) {
            i = eVar4.f11646h;
            ccVar.f11640b = eVar4;
            eVar4.f11639a = ccVar;
            eVar.f11640b = null;
        } else {
            i = 0;
        }
        ci.e<K, V> eVar5 = eVar.f11641c;
        if (eVar5 != null) {
            i2 = eVar5.f11646h;
            ccVar.f11641c = eVar5;
            eVar5.f11639a = ccVar;
            eVar.f11641c = null;
        }
        ccVar.f11646h = Math.max(i, i2) + 1;
        m57199a((C3962cc) eVar, ccVar);
    }

    public ci.e<K, V> removeInternalByKey(Object obj) {
        ci.e<K, V> findByObject = findByObject(obj);
        if (findByObject != null) {
            removeInternal(findByObject, true);
        }
        return findByObject;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.size;
    }
}
