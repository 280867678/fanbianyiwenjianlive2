package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.extractor.mp4.MetadataUtil;
import com.google.android.exoplayer2.text.cea.Cea708Decoder;
import com.google.android.exoplayer2.util.MimeTypes;
import com.tencent.smtt.sdk.TbsListener;

/* loaded from: classes6.dex */
public final class zzafi implements zzafj {
    public static final int[] zza = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};
    public static final int[] zzb = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, 107, 118, 130, 143, Cea708Decoder.COMMAND_DF5, TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_3, 190, 209, TbsListener.ErrorCode.RENAME_SUCCESS, MetadataUtil.TYPE_TOP_BYTE_REPLACEMENT, 279, 307, 337, 371, TbsListener.ErrorCode.INFO_CAN_NOT_DISABLED_BY_CRASH, 449, 494, 544, 598, 658, 724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};
    public final zzws zzc;
    public final zzxt zzd;
    public final zzafm zze;
    public final int zzf;
    public final byte[] zzg;
    public final zzfd zzh;
    public final int zzi;
    public final zzab zzj;
    public int zzk;
    public long zzl;
    public int zzm;
    public long zzn;

    public zzafi(zzws zzwsVar, zzxt zzxtVar, zzafm zzafmVar) throws zzbj {
        this.zzc = zzwsVar;
        this.zzd = zzxtVar;
        this.zze = zzafmVar;
        this.zzi = Math.max(1, zzafmVar.zzc / 10);
        zzfd zzfdVar = new zzfd(zzafmVar.zzf);
        zzfdVar.zzi();
        int zzi = zzfdVar.zzi();
        this.zzf = zzi;
        int i = zzafmVar.zzb;
        int i2 = (((zzafmVar.zzd - (i * 4)) * 8) / (zzafmVar.zze * i)) + 1;
        if (zzi == i2) {
            int zze = zzfn.zze(this.zzi, zzi);
            this.zzg = new byte[zzafmVar.zzd * zze];
            int i3 = this.zzf;
            this.zzh = new zzfd(zze * (i3 + i3) * i);
            int i4 = ((zzafmVar.zzc * zzafmVar.zzd) * 8) / this.zzf;
            zzz zzzVar = new zzz();
            zzzVar.zzS(MimeTypes.AUDIO_RAW);
            zzzVar.zzv(i4);
            zzzVar.zzO(i4);
            int i5 = this.zzi;
            zzzVar.zzL((i5 + i5) * i);
            zzzVar.zzw(zzafmVar.zzb);
            zzzVar.zzT(zzafmVar.zzc);
            zzzVar.zzN(2);
            this.zzj = zzzVar.zzY();
            return;
        }
        StringBuilder sb = new StringBuilder(56);
        sb.append("Expected frames per block: ");
        sb.append(i2);
        sb.append("; got: ");
        sb.append(zzi);
        throw zzbj.zza(sb.toString(), null);
    }

    private final int zzd(int i) {
        int i2 = this.zze.zzb;
        return i / (i2 + i2);
    }

    private final int zze(int i) {
        return (i + i) * this.zze.zzb;
    }

    private final void zzf(int i) {
        long j = this.zzl;
        long zzt = zzfn.zzt(this.zzn, 1000000L, this.zze.zzc);
        int zze = zze(i);
        this.zzd.zzs(j + zzt, 1, zze, this.zzm - zze, null);
        this.zzn += i;
        this.zzm -= zze;
    }

    @Override // com.google.android.gms.internal.ads.zzafj
    public final void zza(int i, long j) {
        this.zzc.zzL(new zzafp(this.zze, this.zzf, i, j));
        this.zzd.zzk(this.zzj);
    }

    @Override // com.google.android.gms.internal.ads.zzafj
    public final void zzb(long j) {
        this.zzk = 0;
        this.zzl = j;
        this.zzm = 0;
        this.zzn = 0L;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0024  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x003b -> B:4:0x001f). Please submit an issue!!! */
    @Override // com.google.android.gms.internal.ads.zzafj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean zzc(com.google.android.gms.internal.ads.zzwq r20, long r21) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 348
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzafi.zzc(com.google.android.gms.internal.ads.zzwq, long):boolean");
    }
}
