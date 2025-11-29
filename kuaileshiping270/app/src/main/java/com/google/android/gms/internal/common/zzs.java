package com.google.android.gms.internal.common;

/* loaded from: classes6.dex */
public final class zzs<E> extends zzn<E> {
    public final zzu<E> zza;

    public zzs(zzu<E> zzuVar, int i) {
        super(zzuVar.size(), i);
        this.zza = zzuVar;
    }

    @Override // com.google.android.gms.internal.common.zzn
    public final E zza(int i) {
        return this.zza.get(i);
    }
}
