package com.google.android.gms.internal.measurement;

import java.util.NoSuchElementException;

/* loaded from: classes6.dex */
public final class zzgj extends zzgl {
    public final /* synthetic */ zzgr zza;
    public int zzb = 0;
    public final int zzc;

    public zzgj(zzgr zzgrVar) {
        this.zza = zzgrVar;
        this.zzc = this.zza.zzc();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zzb < this.zzc;
    }

    @Override // com.google.android.gms.internal.measurement.zzgn
    public final byte zza() {
        int i = this.zzb;
        if (i < this.zzc) {
            this.zzb = i + 1;
            return this.zza.zzb(i);
        }
        throw new NoSuchElementException();
    }
}
