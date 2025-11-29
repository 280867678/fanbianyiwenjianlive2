package com.google.android.gms.internal.measurement;

import java.io.Serializable;
import java.util.Collection;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public class zzfd<K, V> extends zzej<K, V> implements Serializable {

    /* renamed from: b */
    public final transient zzfb<K, ? extends zzex<V>> f20464b;

    /* renamed from: c */
    public final transient int f20465c;

    public zzfd(zzfb<K, ? extends zzex<V>> zzfbVar, int i) {
        this.f20464b = zzfbVar;
        this.f20465c = i;
    }

    @Override // com.google.android.gms.internal.measurement.zzeg
    /* renamed from: a */
    public final boolean mo23842a(Object obj) {
        return obj != null && super.mo23842a(obj);
    }

    @Override // com.google.android.gms.internal.measurement.zzeg, com.google.android.gms.internal.measurement.zzfj
    /* renamed from: b */
    public final /* synthetic */ Map mo23837b() {
        return this.f20464b;
    }

    @Override // com.google.android.gms.internal.measurement.zzeg
    /* renamed from: c */
    public final Map<K, Collection<V>> mo23841c() {
        throw new AssertionError("should never be called");
    }
}
