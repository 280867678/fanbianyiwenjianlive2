package com.google.android.gms.internal.ads;

import androidx.exifinterface.media.ExifInterface;
import com.google.android.exoplayer2.extractor.ogg.OpusReader;
import com.google.android.exoplayer2.extractor.p029ts.PsExtractor;
import com.google.android.exoplayer2.source.SilenceMediaSource;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.video.spherical.ProjectionDecoder;
import java.nio.ByteBuffer;

/* loaded from: classes6.dex */
public final class zzaps {
    public static final /* synthetic */ int zza = 0;
    public static final int[] zzb = {1, 2, 3, 6};
    public static final int[] zzc = {OpusReader.SAMPLE_RATE, SilenceMediaSource.SAMPLE_RATE_HZ, ProjectionDecoder.MAX_VERTEX_COUNT};
    public static final int[] zzd = {2, 1, 2, 3, 3, 4, 4, 5};

    public static int zza(ByteBuffer byteBuffer) {
        int i = 6;
        if (((byteBuffer.get(byteBuffer.position() + 4) & ExifInterface.MARKER_SOF0) >> 6) != 3) {
            i = zzb[(byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4];
        }
        return i * 256;
    }

    public static zzapg zzb(zzawu zzawuVar, String str, String str2, zzarf zzarfVar) {
        int i = zzc[(zzawuVar.zzg() & PsExtractor.AUDIO_STREAM) >> 6];
        int zzg = zzawuVar.zzg();
        int i2 = zzd[(zzg & 56) >> 3];
        if ((zzg & 4) != 0) {
            i2++;
        }
        return zzapg.zzg(str, MimeTypes.AUDIO_AC3, null, -1, -1, i2, i, null, zzarfVar, 0, str2);
    }

    public static zzapg zzc(zzawu zzawuVar, String str, String str2, zzarf zzarfVar) {
        zzawuVar.zzw(2);
        int i = zzc[(zzawuVar.zzg() & PsExtractor.AUDIO_STREAM) >> 6];
        int zzg = zzawuVar.zzg();
        int i2 = zzd[(zzg & 14) >> 1];
        if ((zzg & 1) != 0) {
            i2++;
        }
        return zzapg.zzg(str, MimeTypes.AUDIO_E_AC3, null, -1, -1, i2, i, null, zzarfVar, 0, str2);
    }
}
