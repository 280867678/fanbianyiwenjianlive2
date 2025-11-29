package com.google.android.gms.internal.measurement;

import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzfn<K, V> extends zzff<Map.Entry<K, V>> {

    /* renamed from: c */
    public final transient zzfb<K, V> f20478c;

    /* renamed from: d */
    public final transient Object[] f20479d;

    /* renamed from: e */
    public final transient int f20480e = 0;

    /* renamed from: f */
    public final transient int f20481f;

    public zzfn(zzfb<K, V> zzfbVar, Object[] objArr, int i, int i2) {
        this.f20478c = zzfbVar;
        this.f20479d = objArr;
        this.f20481f = i2;
    }

    @Override // com.google.android.gms.internal.measurement.zzex
    /* renamed from: a */
    public final int mo23823a(Object[] objArr, int i) {
        return mo23829m().mo23823a(objArr, i);
    }

    @Override // com.google.android.gms.internal.measurement.zzex, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.f20478c.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.zzex
    /* renamed from: j */
    public final boolean mo23821j() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.zzex
    /* renamed from: l */
    public final zzfs<Map.Entry<K, V>> iterator() {
        return (zzfs) mo23829m().iterator();
    }

    @Override // com.google.android.gms.internal.measurement.zzff
    /* renamed from: n */
    public final zzew<Map.Entry<K, V>> mo23819n() {
        return new zzfm(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f20481f;
    }
}
