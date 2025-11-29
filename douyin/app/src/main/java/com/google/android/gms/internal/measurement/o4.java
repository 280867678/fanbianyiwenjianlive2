package com.google.android.gms.internal.measurement;

import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* loaded from: classes.dex */
final class o4<K> implements Map.Entry<K, Object> {
    private Map.Entry<K, n4> o0;

    private o4(Map.Entry<K, n4> entry) {
        this.o0 = entry;
    }

    public final n4 a() {
        return this.o0.getValue();
    }

    @Override // java.util.Map.Entry
    public final K getKey() {
        return this.o0.getKey();
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        if (this.o0.getValue() == null) {
            return null;
        }
        return n4.c();
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (obj instanceof l5) {
            return this.o0.getValue().a((l5) obj);
        }
        throw new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
    }
}
