package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public final class zzabo {
    public final int zza;
    public int zzb;
    public int zzc;
    public long zzd;
    public final boolean zze;
    public final zzfd zzf;
    public final zzfd zzg;
    public int zzh;
    public int zzi;

    public zzabo(zzfd zzfdVar, zzfd zzfdVar2, boolean z) throws zzbj {
        this.zzg = zzfdVar;
        this.zzf = zzfdVar2;
        this.zze = z;
        zzfdVar2.zzF(12);
        this.zza = zzfdVar2.zzn();
        zzfdVar.zzF(12);
        this.zzi = zzfdVar.zzn();
        zzwt.zzb(zzfdVar.zze() != 1 ? false : true, "first_chunk must be 1");
        this.zzb = -1;
    }

    public final boolean zza() {
        int i = this.zzb + 1;
        this.zzb = i;
        if (i == this.zza) {
            return false;
        }
        this.zzd = this.zze ? this.zzf.zzt() : this.zzf.zzs();
        if (this.zzb == this.zzh) {
            this.zzc = this.zzg.zzn();
            this.zzg.zzG(4);
            int i2 = -1;
            int i3 = this.zzi - 1;
            this.zzi = i3;
            if (i3 > 0) {
                i2 = (-1) + this.zzg.zzn();
            }
            this.zzh = i2;
        }
        return true;
    }
}
