package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.extractor.MpegAudioHeader;
import com.google.android.exoplayer2.extractor.amr.AmrExtractor;
import com.google.android.exoplayer2.extractor.ogg.OpusReader;
import com.google.android.exoplayer2.source.SilenceMediaSource;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.video.spherical.ProjectionDecoder;

/* loaded from: classes6.dex */
public final class zzxk {
    public static final String[] zza = {MimeTypes.AUDIO_MPEG_L1, MimeTypes.AUDIO_MPEG_L2, MimeTypes.AUDIO_MPEG};
    public static final int[] zzb = {SilenceMediaSource.SAMPLE_RATE_HZ, OpusReader.SAMPLE_RATE, ProjectionDecoder.MAX_VERTEX_COUNT};
    public static final int[] zzc = {ProjectionDecoder.MAX_VERTEX_COUNT, 64000, 96000, ProjectionDecoder.MAX_TRIANGLE_INDICES, 160000, 192000, 224000, 256000, 288000, 320000, 352000, 384000, 416000, 448000};
    public static final int[] zzd = {ProjectionDecoder.MAX_VERTEX_COUNT, OpusReader.SAMPLE_RATE, 56000, 64000, 80000, 96000, 112000, ProjectionDecoder.MAX_TRIANGLE_INDICES, 144000, 160000, 176000, 192000, 224000, 256000};
    public static final int[] zze = {ProjectionDecoder.MAX_VERTEX_COUNT, OpusReader.SAMPLE_RATE, 56000, 64000, 80000, 96000, 112000, ProjectionDecoder.MAX_TRIANGLE_INDICES, 160000, 192000, 224000, 256000, 320000, 384000};
    public static final int[] zzf = {ProjectionDecoder.MAX_VERTEX_COUNT, 40000, OpusReader.SAMPLE_RATE, 56000, 64000, 80000, 96000, 112000, ProjectionDecoder.MAX_TRIANGLE_INDICES, 160000, 192000, 224000, 256000, 320000};
    public static final int[] zzg = {8000, AmrExtractor.SAMPLE_RATE_WB, 24000, ProjectionDecoder.MAX_VERTEX_COUNT, 40000, OpusReader.SAMPLE_RATE, 56000, 64000, 80000, 96000, 112000, ProjectionDecoder.MAX_TRIANGLE_INDICES, 144000, 160000};

    public static int zzb(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        if (!zzm(i) || (i2 = (i >>> 19) & 3) == 1 || (i3 = (i >>> 17) & 3) == 0 || (i4 = (i >>> 12) & 15) == 0 || i4 == 15 || (i5 = (i >>> 10) & 3) == 3) {
            return -1;
        }
        int i7 = zzb[i5];
        if (i2 == 2) {
            i7 /= 2;
        } else if (i2 == 0) {
            i7 /= 4;
        }
        int i8 = (i >>> 9) & 1;
        if (i3 == 3) {
            return ((((i2 == 3 ? zzc[i4 - 1] : zzd[i4 - 1]) * 12) / i7) + i8) * 4;
        }
        if (i2 == 3) {
            i6 = i3 == 2 ? zze[i4 - 1] : zzf[i4 - 1];
        } else {
            i6 = zzg[i4 - 1];
        }
        int i9 = 144;
        if (i2 == 3) {
            return ((i6 * 144) / i7) + i8;
        }
        if (i3 == 1) {
            i9 = 72;
        }
        return ((i9 * i6) / i7) + i8;
    }

    public static int zzc(int i) {
        int i2;
        int i3;
        if (!zzm(i) || (i2 = (i >>> 19) & 3) == 1 || (i3 = (i >>> 17) & 3) == 0) {
            return -1;
        }
        int i4 = (i >>> 12) & 15;
        int i5 = (i >>> 10) & 3;
        if (i4 == 0 || i4 == 15 || i5 == 3) {
            return -1;
        }
        return zzl(i2, i3);
    }

    public static int zzl(int i, int i2) {
        if (i2 != 1) {
            return i2 != 2 ? 384 : 1152;
        }
        if (i == 3) {
            return 1152;
        }
        return MpegAudioHeader.SAMPLES_PER_FRAME_L3_V2;
    }

    public static boolean zzm(int i) {
        return (i & (-2097152)) == -2097152;
    }
}
