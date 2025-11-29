package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public final class zzmi {
    public final zzlh[] zza;
    public final zzmx zzb;
    public final zzmz zzc;

    public zzmi(zzlh... zzlhVarArr) {
        zzmx zzmxVar = new zzmx();
        zzmz zzmzVar = new zzmz();
        zzlh[] zzlhVarArr2 = new zzlh[2];
        this.zza = zzlhVarArr2;
        System.arraycopy(zzlhVarArr, 0, zzlhVarArr2, 0, 0);
        this.zzb = zzmxVar;
        this.zzc = zzmzVar;
        zzlh[] zzlhVarArr3 = this.zza;
        zzlhVarArr3[0] = zzmxVar;
        zzlhVarArr3[1] = zzmzVar;
    }

    public final long zza(long j) {
        return this.zzc.zzi(j);
    }

    public final long zzb() {
        return this.zzb.zzo();
    }

    public final zzbn zzc(zzbn zzbnVar) {
        this.zzc.zzk(zzbnVar.zzc);
        this.zzc.zzj(zzbnVar.zzd);
        return zzbnVar;
    }

    public final boolean zzd(boolean z) {
        this.zzb.zzp(z);
        return z;
    }

    public final zzlh[] zze() {
        return this.zza;
    }
}
