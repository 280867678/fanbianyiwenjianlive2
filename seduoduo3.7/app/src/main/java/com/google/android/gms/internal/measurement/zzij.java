package com.google.android.gms.internal.measurement;

import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.5.0 */
/* loaded from: classes.dex */
public final class zzij<K> implements Map.Entry<K, Object> {

    /* renamed from: a */
    public Map.Entry<K, zzih> f20689a;

    public zzij(Map.Entry<K, zzih> entry) {
        this.f20689a = entry;
    }

    /* renamed from: a */
    public final zzih m23515a() {
        return this.f20689a.getValue();
    }

    @Override // java.util.Map.Entry
    public final K getKey() {
        return this.f20689a.getKey();
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        if (this.f20689a.getValue() == null) {
            return null;
        }
        zzih.m23517c();
        throw null;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (obj instanceof zzjg) {
            return this.f20689a.getValue().m23513a((zzjg) obj);
        }
        throw new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
    }
}
