package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.util.MimeTypes;

/* loaded from: classes6.dex */
public final class zzyn extends zzym {
    public final zzfd zzb = new zzfd(zzeu.zza);
    public final zzfd zzc = new zzfd(4);
    public int zzd;
    public boolean zze;
    public boolean zzf;
    public int zzg;

    public zzyn(zzxt zzxtVar) {
        super(zzxtVar);
    }

    @Override // com.google.android.gms.internal.ads.zzym
    public final boolean zza(zzfd zzfdVar) throws zzyl {
        int zzk = zzfdVar.zzk();
        int i = zzk >> 4;
        int i2 = zzk & 15;
        if (i2 == 7) {
            this.zzg = i;
            return i != 5;
        }
        StringBuilder sb = new StringBuilder(39);
        sb.append("Video format not supported: ");
        sb.append(i2);
        throw new zzyl(sb.toString());
    }

    @Override // com.google.android.gms.internal.ads.zzym
    public final boolean zzb(zzfd zzfdVar, long j) throws zzbj {
        int zzk = zzfdVar.zzk();
        long zzf = j + (zzfdVar.zzf() * 1000);
        if (zzk == 0) {
            if (!this.zze) {
                zzfd zzfdVar2 = new zzfd(new byte[zzfdVar.zza()]);
                zzfdVar.zzB(zzfdVar2.zzH(), 0, zzfdVar.zza());
                zzvz zza = zzvz.zza(zzfdVar2);
                this.zzd = zza.zzb;
                zzz zzzVar = new zzz();
                zzzVar.zzS(MimeTypes.VIDEO_H264);
                zzzVar.zzx(zza.zzf);
                zzzVar.zzX(zza.zzc);
                zzzVar.zzF(zza.zzd);
                zzzVar.zzP(zza.zze);
                zzzVar.zzI(zza.zza);
                this.zza.zzk(zzzVar.zzY());
                this.zze = true;
                return false;
            }
        } else if (zzk == 1 && this.zze) {
            int i = this.zzg == 1 ? 1 : 0;
            if (!this.zzf && i == 0) {
                return false;
            }
            byte[] zzH = this.zzc.zzH();
            zzH[0] = 0;
            zzH[1] = 0;
            zzH[2] = 0;
            int i2 = 4 - this.zzd;
            int i3 = 0;
            while (zzfdVar.zza() > 0) {
                zzfdVar.zzB(this.zzc.zzH(), i2, this.zzd);
                this.zzc.zzF(0);
                int zzn = this.zzc.zzn();
                this.zzb.zzF(0);
                this.zza.zzq(this.zzb, 4);
                this.zza.zzq(zzfdVar, zzn);
                i3 = i3 + 4 + zzn;
            }
            this.zza.zzs(zzf, i, i3, 0, null);
            this.zzf = true;
            return true;
        }
        return false;
    }
}
