package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.audio.Ac3Util;
import com.google.android.exoplayer2.extractor.amr.AmrExtractor;
import com.google.android.exoplayer2.extractor.ogg.OpusReader;
import com.google.android.exoplayer2.extractor.p029ts.AdtsReader;
import com.google.android.exoplayer2.extractor.p029ts.PsExtractor;
import com.google.android.exoplayer2.source.SilenceMediaSource;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.video.spherical.ProjectionDecoder;
import java.util.Arrays;

/* loaded from: classes6.dex */
public final class zzwn {
    public static final /* synthetic */ int zza = 0;
    public static final int[] zzb = {1, 2, 2, 2, 2, 3, 3, 4, 4, 5, 6, 6, 6, 7, 8, 8};
    public static final int[] zzc = {-1, 8000, AmrExtractor.SAMPLE_RATE_WB, ProjectionDecoder.MAX_VERTEX_COUNT, -1, -1, 11025, 22050, SilenceMediaSource.SAMPLE_RATE_HZ, -1, -1, 12000, 24000, OpusReader.SAMPLE_RATE, -1, -1};
    public static final int[] zzd = {64, 112, 128, PsExtractor.AUDIO_STREAM, 224, 256, 384, 448, 512, 640, AdtsReader.MATCH_STATE_I, 896, 1024, 1152, 1280, Ac3Util.AC3_SYNCFRAME_AUDIO_SAMPLE_COUNT, 1920, 2048, 2304, 2560, 2688, 2816, 2823, 2944, 3072, 3840, 4096, 6144, 7680};

    public static zzab zza(byte[] bArr, @Nullable String str, @Nullable String str2, @Nullable zzs zzsVar) {
        zzfc zzfcVar;
        int i = 0;
        int i2 = -1;
        if (bArr[0] == Byte.MAX_VALUE) {
            zzfcVar = new zzfc(bArr, bArr.length);
        } else {
            byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
            byte b = copyOf[0];
            if (b == -2 || b == -1) {
                for (int i3 = 0; i3 < copyOf.length - 1; i3 += 2) {
                    byte b2 = copyOf[i3];
                    int i4 = i3 + 1;
                    copyOf[i3] = copyOf[i4];
                    copyOf[i4] = b2;
                }
            }
            int length = copyOf.length;
            zzfcVar = new zzfc(copyOf, length);
            if (copyOf[0] == 31) {
                zzfc zzfcVar2 = new zzfc(copyOf, length);
                while (zzfcVar2.zza() >= 16) {
                    zzfcVar2.zzj(2);
                    zzfcVar.zze(zzfcVar2.zzc(14), 14);
                }
            }
            zzfcVar.zzg(copyOf, copyOf.length);
        }
        zzfcVar.zzj(60);
        int i5 = zzb[zzfcVar.zzc(6)];
        int i6 = zzc[zzfcVar.zzc(4)];
        int zzc2 = zzfcVar.zzc(5);
        if (zzc2 < 29) {
            i2 = (zzd[zzc2] * 1000) / 2;
        }
        zzfcVar.zzj(10);
        if (zzfcVar.zzc(2) > 0) {
            i = 1;
        }
        zzz zzzVar = new zzz();
        zzzVar.zzH(str);
        zzzVar.zzS(MimeTypes.AUDIO_DTS);
        zzzVar.zzv(i2);
        zzzVar.zzw(i5 + i);
        zzzVar.zzT(i6);
        zzzVar.zzB(null);
        zzzVar.zzK(str2);
        return zzzVar.zzY();
    }
}
