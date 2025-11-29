package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.5.0 */
/* loaded from: classes.dex */
public final class zzkb extends zzkh {

    /* renamed from: b */
    public final /* synthetic */ zzka f20762b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzkb(zzka zzkaVar) {
        super(zzkaVar, null);
        this.f20762b = zzkaVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzkh, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator<Map.Entry<K, V>> iterator() {
        return new zzkc(this.f20762b, null);
    }

    public /* synthetic */ zzkb(zzka zzkaVar, zzjz zzjzVar) {
        this(zzkaVar);
    }
}
