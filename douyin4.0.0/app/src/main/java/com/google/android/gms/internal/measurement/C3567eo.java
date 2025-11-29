package com.google.android.gms.internal.measurement;

import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.eo */
/* loaded from: classes.dex */
final class C3567eo<K> implements Map.Entry<K, Object> {

    /* renamed from: a */
    private Map.Entry<K, C3566en> f22160a;

    private C3567eo(Map.Entry<K, C3566en> entry) {
        this.f22160a = entry;
    }

    @Override // java.util.Map.Entry
    public final K getKey() {
        return this.f22160a.getKey();
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        if (this.f22160a.getValue() == null) {
            return null;
        }
        return C3566en.m20528a();
    }

    /* renamed from: a */
    public final C3566en m20527a() {
        return this.f22160a.getValue();
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (obj instanceof AbstractC3591fl) {
            return this.f22160a.getValue().m20526a((AbstractC3591fl) obj);
        }
        throw new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
    }
}
