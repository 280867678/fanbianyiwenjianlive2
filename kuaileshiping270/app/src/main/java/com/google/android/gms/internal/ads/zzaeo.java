package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public final class zzaeo {
    public final zzadr zza;
    public final zzfk zzb;
    public final zzfc zzc = new zzfc(new byte[64], 64);
    public boolean zzd;
    public boolean zze;
    public boolean zzf;

    public zzaeo(zzadr zzadrVar, zzfk zzfkVar) {
        this.zza = zzadrVar;
        this.zzb = zzfkVar;
    }

    public final void zza(zzfd zzfdVar) throws zzbj {
        long j;
        zzfdVar.zzB(this.zzc.zza, 0, 3);
        this.zzc.zzh(0);
        this.zzc.zzj(8);
        this.zzd = this.zzc.zzl();
        this.zze = this.zzc.zzl();
        this.zzc.zzj(6);
        zzfdVar.zzB(this.zzc.zza, 0, this.zzc.zzc(8));
        this.zzc.zzh(0);
        if (this.zzd) {
            this.zzc.zzj(4);
            int zzc = this.zzc.zzc(3);
            this.zzc.zzj(1);
            int zzc2 = this.zzc.zzc(15);
            this.zzc.zzj(1);
            long zzc3 = (zzc << 30) | (zzc2 << 15) | this.zzc.zzc(15);
            this.zzc.zzj(1);
            if (!this.zzf && this.zze) {
                this.zzc.zzj(4);
                int zzc4 = this.zzc.zzc(3);
                this.zzc.zzj(1);
                int zzc5 = this.zzc.zzc(15);
                this.zzc.zzj(1);
                int zzc6 = this.zzc.zzc(15);
                this.zzc.zzj(1);
                this.zzb.zzb((zzc5 << 15) | (zzc4 << 30) | zzc6);
                this.zzf = true;
            }
            j = this.zzb.zzb(zzc3);
        } else {
            j = 0;
        }
        this.zza.zzd(j, 4);
        this.zza.zza(zzfdVar);
        this.zza.zzc();
    }

    public final void zzb() {
        this.zzf = false;
        this.zza.zze();
    }
}
