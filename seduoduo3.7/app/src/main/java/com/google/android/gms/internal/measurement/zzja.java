package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.5.0 */
/* loaded from: classes.dex */
public final class zzja<K, V> extends LinkedHashMap<K, V> {

    /* renamed from: a */
    public static final zzja f20711a;

    /* renamed from: b */
    public boolean f20712b = true;

    static {
        zzja zzjaVar = new zzja();
        f20711a = zzjaVar;
        zzjaVar.f20712b = false;
    }

    public zzja() {
    }

    /* renamed from: b */
    public static <K, V> zzja<K, V> m23489b() {
        return f20711a;
    }

    /* renamed from: a */
    public final void m23491a(zzja<K, V> zzjaVar) {
        m23485f();
        if (!zzjaVar.isEmpty()) {
            putAll(zzjaVar);
        }
    }

    /* renamed from: c */
    public final zzja<K, V> m23488c() {
        return isEmpty() ? new zzja<>() : new zzja<>(this);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void clear() {
        m23485f();
        super.clear();
    }

    /* renamed from: d */
    public final void m23487d() {
        this.f20712b = false;
    }

    /* renamed from: e */
    public final boolean m23486e() {
        return this.f20712b;
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        return isEmpty() ? Collections.emptySet() : super.entrySet();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x005c A[RETURN] */
    @Override // java.util.AbstractMap, java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean equals(java.lang.Object r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof java.util.Map
            r1 = 0
            if (r0 == 0) goto L5d
            java.util.Map r7 = (java.util.Map) r7
            r0 = 1
            if (r6 == r7) goto L59
            int r2 = r6.size()
            int r3 = r7.size()
            if (r2 == r3) goto L16
        L14:
            r7 = 0
            goto L5a
        L16:
            java.util.Set r2 = r6.entrySet()
            java.util.Iterator r2 = r2.iterator()
        L1e:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L59
            java.lang.Object r3 = r2.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r4 = r3.getKey()
            boolean r4 = r7.containsKey(r4)
            if (r4 != 0) goto L35
            goto L14
        L35:
            java.lang.Object r4 = r3.getValue()
            java.lang.Object r3 = r3.getKey()
            java.lang.Object r3 = r7.get(r3)
            boolean r5 = r4 instanceof byte[]
            if (r5 == 0) goto L52
            boolean r5 = r3 instanceof byte[]
            if (r5 == 0) goto L52
            byte[] r4 = (byte[]) r4
            byte[] r3 = (byte[]) r3
            boolean r3 = java.util.Arrays.equals(r4, r3)
            goto L56
        L52:
            boolean r3 = r4.equals(r3)
        L56:
            if (r3 != 0) goto L1e
            goto L14
        L59:
            r7 = 1
        L5a:
            if (r7 == 0) goto L5d
            return r0
        L5d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzja.equals(java.lang.Object):boolean");
    }

    /* renamed from: f */
    public final void m23485f() {
        if (!this.f20712b) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int i = 0;
        for (Map.Entry<K, V> entry : entrySet()) {
            i += m23490a(entry.getValue()) ^ m23490a(entry.getKey());
        }
        return i;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final V put(K k, V v) {
        m23485f();
        zzhx.m23543a(k);
        zzhx.m23543a(v);
        return (V) super.put(k, v);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void putAll(Map<? extends K, ? extends V> map) {
        m23485f();
        for (K k : map.keySet()) {
            zzhx.m23543a(k);
            zzhx.m23543a(map.get(k));
        }
        super.putAll(map);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final V remove(Object obj) {
        m23485f();
        return (V) super.remove(obj);
    }

    public zzja(Map<K, V> map) {
        super(map);
    }

    /* renamed from: a */
    public static int m23490a(Object obj) {
        if (obj instanceof byte[]) {
            return zzhx.m23537c((byte[]) obj);
        }
        if (!(obj instanceof zzia)) {
            return obj.hashCode();
        }
        throw new UnsupportedOperationException();
    }
}
