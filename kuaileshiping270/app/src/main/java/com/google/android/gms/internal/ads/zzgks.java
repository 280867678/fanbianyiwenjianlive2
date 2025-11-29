package com.google.android.gms.internal.ads;

import java.util.AbstractList;
import java.util.List;

/* loaded from: classes6.dex */
public final class zzgks<F, T> extends AbstractList<T> {
    public final List<F> zza;
    public final zzgkr<F, T> zzb;

    public zzgks(List<F> list, zzgkr<F, T> zzgkrVar) {
        this.zza = list;
        this.zzb = zzgkrVar;
    }

    @Override // java.util.AbstractList, java.util.List
    public final T get(int i) {
        T t = (T) zzbbu.zzb(((Integer) this.zza.get(i)).intValue());
        return t == null ? (T) zzbbu.AD_FORMAT_TYPE_UNSPECIFIED : t;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zza.size();
    }
}
