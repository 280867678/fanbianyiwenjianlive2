package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public final class zzbqk extends zzbpl {
    public final /* synthetic */ zzbqn zza;

    public /* synthetic */ zzbqk(zzbqn zzbqnVar, zzbqj zzbqjVar) {
        this.zza = zzbqnVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbpm
    public final void zze(zzbpc zzbpcVar, String str) {
        if (zzbqn.zza(this.zza) != null) {
            zzbqn.zza(this.zza).onCustomClick(zzbqn.zzc(this.zza, zzbpcVar), str);
        }
    }
}
