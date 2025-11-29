package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.source.SilenceMediaSource;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.Collections;

/* loaded from: classes6.dex */
public final class zzyh extends zzym {
    public static final int[] zzb = {5512, 11025, 22050, SilenceMediaSource.SAMPLE_RATE_HZ};
    public boolean zzc;
    public boolean zzd;
    public int zze;

    public zzyh(zzxt zzxtVar) {
        super(zzxtVar);
    }

    @Override // com.google.android.gms.internal.ads.zzym
    public final boolean zza(zzfd zzfdVar) throws zzyl {
        if (!this.zzc) {
            int zzk = zzfdVar.zzk();
            int i = zzk >> 4;
            this.zze = i;
            if (i == 2) {
                int i2 = zzb[(zzk >> 2) & 3];
                zzz zzzVar = new zzz();
                zzzVar.zzS(MimeTypes.AUDIO_MPEG);
                zzzVar.zzw(1);
                zzzVar.zzT(i2);
                this.zza.zzk(zzzVar.zzY());
                this.zzd = true;
            } else if (i == 7 || i == 8) {
                String str = i == 7 ? MimeTypes.AUDIO_ALAW : MimeTypes.AUDIO_MLAW;
                zzz zzzVar2 = new zzz();
                zzzVar2.zzS(str);
                zzzVar2.zzw(1);
                zzzVar2.zzT(8000);
                this.zza.zzk(zzzVar2.zzY());
                this.zzd = true;
            } else if (i != 10) {
                StringBuilder sb = new StringBuilder(39);
                sb.append("Audio format not supported: ");
                sb.append(i);
                throw new zzyl(sb.toString());
            }
            this.zzc = true;
        } else {
            zzfdVar.zzG(1);
        }
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzym
    public final boolean zzb(zzfd zzfdVar, long j) throws zzbj {
        if (this.zze == 2) {
            int zza = zzfdVar.zza();
            this.zza.zzq(zzfdVar, zza);
            this.zza.zzs(j, 1, zza, 0, null);
            return true;
        }
        int zzk = zzfdVar.zzk();
        if (zzk == 0 && !this.zzd) {
            int zza2 = zzfdVar.zza();
            byte[] bArr = new byte[zza2];
            zzfdVar.zzB(bArr, 0, zza2);
            zzvr zza3 = zzvs.zza(bArr);
            zzz zzzVar = new zzz();
            zzzVar.zzS(MimeTypes.AUDIO_AAC);
            zzzVar.zzx(zza3.zzc);
            zzzVar.zzw(zza3.zzb);
            zzzVar.zzT(zza3.zza);
            zzzVar.zzI(Collections.singletonList(bArr));
            this.zza.zzk(zzzVar.zzY());
            this.zzd = true;
            return false;
        } else if (this.zze == 10 && zzk != 1) {
            return false;
        } else {
            int zza4 = zzfdVar.zza();
            this.zza.zzq(zzfdVar, zza4);
            this.zza.zzs(j, 1, zza4, 0, null);
            return true;
        }
    }
}
