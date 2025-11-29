package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.C1080C;
import java.io.IOException;

/* loaded from: classes6.dex */
public final class zzadm implements zzwp {
    public static final zzww zza = zzadl.zza;
    public final zzadn zzb;
    public final zzfd zzc;
    public final zzfd zzd;
    public final zzfc zze;
    public zzws zzf;
    public long zzg;
    public long zzh;
    public boolean zzi;
    public boolean zzj;

    public zzadm() {
        this(0);
    }

    @Override // com.google.android.gms.internal.ads.zzwp
    public final int zza(zzwq zzwqVar, zzxm zzxmVar) throws IOException {
        zzdy.zzb(this.zzf);
        int zzg = zzwqVar.zzg(this.zzc.zzH(), 0, 2048);
        if (!this.zzj) {
            this.zzf.zzL(new zzxo(C1080C.TIME_UNSET, 0L));
            this.zzj = true;
        }
        if (zzg == -1) {
            return -1;
        }
        this.zzc.zzF(0);
        this.zzc.zzE(zzg);
        if (!this.zzi) {
            this.zzb.zzd(this.zzg, 4);
            this.zzi = true;
        }
        this.zzb.zza(this.zzc);
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzwp
    public final void zzb(zzws zzwsVar) {
        this.zzf = zzwsVar;
        this.zzb.zzb(zzwsVar, new zzafd(Integer.MIN_VALUE, 0, 1));
        zzwsVar.zzB();
    }

    @Override // com.google.android.gms.internal.ads.zzwp
    public final void zzc(long j, long j2) {
        this.zzi = false;
        this.zzb.zze();
        this.zzg = j2;
    }

    @Override // com.google.android.gms.internal.ads.zzwp
    public final boolean zzd(zzwq zzwqVar) throws IOException {
        zzwk zzwkVar;
        int i = 0;
        while (true) {
            zzwkVar = (zzwk) zzwqVar;
            zzwkVar.zzm(this.zzd.zzH(), 0, 10, false);
            this.zzd.zzF(0);
            if (this.zzd.zzm() != 4801587) {
                break;
            }
            this.zzd.zzG(3);
            int zzj = this.zzd.zzj();
            i += zzj + 10;
            zzwkVar.zzl(zzj, false);
        }
        zzwqVar.zzj();
        zzwkVar.zzl(i, false);
        if (this.zzh == -1) {
            this.zzh = i;
        }
        int i2 = i;
        int i3 = 0;
        int i4 = 0;
        do {
            zzwkVar.zzm(this.zzd.zzH(), 0, 2, false);
            this.zzd.zzF(0);
            if (!zzadn.zzf(this.zzd.zzo())) {
                i2++;
                zzwqVar.zzj();
                zzwkVar.zzl(i2, false);
            } else {
                i3++;
                if (i3 >= 4 && i4 > 188) {
                    return true;
                }
                zzwkVar.zzm(this.zzd.zzH(), 0, 4, false);
                this.zze.zzh(14);
                int zzc = this.zze.zzc(13);
                if (zzc <= 6) {
                    i2++;
                    zzwqVar.zzj();
                    zzwkVar.zzl(i2, false);
                } else {
                    zzwkVar.zzl(zzc - 6, false);
                    i4 += zzc;
                }
            }
            i3 = 0;
            i4 = 0;
        } while (i2 - i < 8192);
        return false;
    }

    public zzadm(int i) {
        this.zzb = new zzadn(true, null);
        this.zzc = new zzfd(2048);
        this.zzh = -1L;
        zzfd zzfdVar = new zzfd(10);
        this.zzd = zzfdVar;
        byte[] zzH = zzfdVar.zzH();
        this.zze = new zzfc(zzH, zzH.length);
    }
}
