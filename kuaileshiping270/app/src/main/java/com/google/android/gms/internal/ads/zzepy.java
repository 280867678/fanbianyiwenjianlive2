package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.ViewGroup;

/* loaded from: classes6.dex */
public final class zzepy implements zzgpr<zzepw> {
    public final zzgqe<zzfxb> zza;
    public final zzgqe<Context> zzb;
    public final zzgqe<zzfef> zzc;
    public final zzgqe<ViewGroup> zzd;

    public zzepy(zzgqe<zzfxb> zzgqeVar, zzgqe<Context> zzgqeVar2, zzgqe<zzfef> zzgqeVar3, zzgqe<ViewGroup> zzgqeVar4) {
        this.zza = zzgqeVar;
        this.zzb = zzgqeVar2;
        this.zzc = zzgqeVar3;
        this.zzd = zzgqeVar4;
    }

    @Override // com.google.android.gms.internal.ads.zzgqe
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzepw(this.zza.zzb(), ((zzffh) this.zzb).zza(), ((zzdei) this.zzc).zza(), ((zzcyu) this.zzd).zza());
    }
}
