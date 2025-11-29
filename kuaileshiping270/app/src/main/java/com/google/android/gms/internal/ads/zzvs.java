package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.extractor.amr.AmrExtractor;
import com.google.android.exoplayer2.extractor.ogg.OpusReader;
import com.google.android.exoplayer2.source.SilenceMediaSource;
import com.google.android.exoplayer2.video.spherical.ProjectionDecoder;

/* loaded from: classes6.dex */
public final class zzvs {
    public static final /* synthetic */ int zza = 0;
    public static final int[] zzb = {96000, 88200, 64000, OpusReader.SAMPLE_RATE, SilenceMediaSource.SAMPLE_RATE_HZ, ProjectionDecoder.MAX_VERTEX_COUNT, 24000, 22050, AmrExtractor.SAMPLE_RATE_WB, 12000, 11025, 8000, 7350};
    public static final int[] zzc = {0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};

    public static zzvr zza(byte[] bArr) throws zzbj {
        return zzb(new zzfc(bArr, bArr.length), false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x00b4, code lost:
        if (r12 != 3) goto L54;
     */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.google.android.gms.internal.ads.zzvr zzb(com.google.android.gms.internal.ads.zzfc r12, boolean r13) throws com.google.android.gms.internal.ads.zzbj {
        /*
            Method dump skipped, instructions count: 266
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzvs.zzb(com.google.android.gms.internal.ads.zzfc, boolean):com.google.android.gms.internal.ads.zzvr");
    }

    public static int zzc(zzfc zzfcVar) {
        int zzc2 = zzfcVar.zzc(5);
        return zzc2 == 31 ? zzfcVar.zzc(6) + 32 : zzc2;
    }

    public static int zzd(zzfc zzfcVar) throws zzbj {
        int zzc2 = zzfcVar.zzc(4);
        if (zzc2 == 15) {
            return zzfcVar.zzc(24);
        }
        if (zzc2 < 13) {
            return zzb[zzc2];
        }
        throw zzbj.zza(null, null);
    }
}
