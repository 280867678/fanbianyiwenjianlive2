package com.google.android.gms.internal.measurement;

import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.eo */
/* loaded from: classes.dex */
final class C3204eo<K> implements Map.Entry<K, Object> {

    /* renamed from: a */
    private Map.Entry<K, C3203en> f20134a;

    private C3204eo(Map.Entry<K, C3203en> entry) {
        this.f20134a = entry;
    }

    @Override // java.util.Map.Entry
    public final K getKey() {
        return this.f20134a.getKey();
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        if (this.f20134a.getValue() == null) {
            return null;
        }
        return C3203en.m17943a();
    }

    /* renamed from: a */
    public final C3203en m17942a() {
        return this.f20134a.getValue();
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (obj instanceof AbstractC3228fl) {
            return this.f20134a.getValue().m17941a((AbstractC3228fl) obj);
        }
        throw new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
    }
}
