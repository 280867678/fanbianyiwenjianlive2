package com.google.android.gms.internal.ads;

import android.util.Pair;
import com.google.android.exoplayer2.extractor.amr.AmrExtractor;
import com.google.android.exoplayer2.extractor.ogg.OpusReader;
import com.google.android.exoplayer2.source.SilenceMediaSource;
import com.google.android.exoplayer2.video.spherical.ProjectionDecoder;

/* loaded from: classes6.dex */
public final class zzawn {
    public static final byte[] zza = {0, 0, 0, 1};
    public static final int[] zzb = {96000, 88200, 64000, OpusReader.SAMPLE_RATE, SilenceMediaSource.SAMPLE_RATE_HZ, ProjectionDecoder.MAX_VERTEX_COUNT, 24000, 22050, AmrExtractor.SAMPLE_RATE_WB, 12000, 11025, 8000, 7350};
    public static final int[] zzc = {0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};

    public static Pair<Integer, Integer> zza(byte[] bArr) {
        zzawt zzawtVar = new zzawt(bArr, bArr.length);
        int zzc2 = zzc(zzawtVar);
        int zzd = zzd(zzawtVar);
        int zza2 = zzawtVar.zza(4);
        if (zzc2 == 5 || zzc2 == 29) {
            zzd = zzd(zzawtVar);
            if (zzc(zzawtVar) == 22) {
                zza2 = zzawtVar.zza(4);
            }
        }
        int i = zzc[zza2];
        zzawm.zzc(i != -1);
        return Pair.create(Integer.valueOf(zzd), Integer.valueOf(i));
    }

    public static byte[] zzb(byte[] bArr, int i, int i2) {
        byte[] bArr2 = new byte[i2 + 4];
        System.arraycopy(zza, 0, bArr2, 0, 4);
        System.arraycopy(bArr, i, bArr2, 4, i2);
        return bArr2;
    }

    public static int zzc(zzawt zzawtVar) {
        int zza2 = zzawtVar.zza(5);
        return zza2 == 31 ? zzawtVar.zza(6) + 32 : zza2;
    }

    public static int zzd(zzawt zzawtVar) {
        int zza2 = zzawtVar.zza(4);
        if (zza2 == 15) {
            return zzawtVar.zza(24);
        }
        zzawm.zzc(zza2 < 13);
        return zzb[zza2];
    }
}
