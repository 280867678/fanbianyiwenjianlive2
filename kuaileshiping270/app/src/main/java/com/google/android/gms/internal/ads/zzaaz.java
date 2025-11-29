package com.google.android.gms.internal.ads;

import java.io.IOException;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* loaded from: classes6.dex */
public final class zzaaz {
    public final zzfd zza = new zzfd(8);
    public int zzb;

    private final long zzb(zzwq zzwqVar) throws IOException {
        zzwk zzwkVar = (zzwk) zzwqVar;
        int i = 0;
        zzwkVar.zzm(this.zza.zzH(), 0, 1, false);
        int i2 = this.zza.zzH()[0] & 255;
        if (i2 == 0) {
            return Long.MIN_VALUE;
        }
        int i3 = 128;
        int i4 = 0;
        while ((i2 & i3) == 0) {
            i3 >>= 1;
            i4++;
        }
        int i5 = i2 & (~i3);
        zzwkVar.zzm(this.zza.zzH(), 1, i4, false);
        while (i < i4) {
            i++;
            i5 = (this.zza.zzH()[i] & 255) + (i5 << 8);
        }
        this.zzb += i4 + 1;
        return i5;
    }

    public final boolean zza(zzwq zzwqVar) throws IOException {
        long zzb;
        int i;
        long zzc = zzwqVar.zzc();
        long j = IjkMediaMeta.AV_CH_SIDE_RIGHT;
        int i2 = (zzc > (-1L) ? 1 : (zzc == (-1L) ? 0 : -1));
        if (i2 != 0 && zzc <= IjkMediaMeta.AV_CH_SIDE_RIGHT) {
            j = zzc;
        }
        int i3 = (int) j;
        zzwk zzwkVar = (zzwk) zzwqVar;
        zzwkVar.zzm(this.zza.zzH(), 0, 4, false);
        long zzs = this.zza.zzs();
        this.zzb = 4;
        while (zzs != 440786851) {
            int i4 = this.zzb + 1;
            this.zzb = i4;
            if (i4 == i3) {
                return false;
            }
            zzwkVar.zzm(this.zza.zzH(), 0, 1, false);
            zzs = ((zzs << 8) & (-256)) | (this.zza.zzH()[0] & 255);
        }
        long zzb2 = zzb(zzwqVar);
        long j2 = this.zzb;
        if (zzb2 != Long.MIN_VALUE && (i2 == 0 || j2 + zzb2 < zzc)) {
            while (true) {
                int i5 = (this.zzb > (j2 + zzb2) ? 1 : (this.zzb == (j2 + zzb2) ? 0 : -1));
                if (i5 < 0) {
                    if (zzb(zzwqVar) == Long.MIN_VALUE || (zzb = zzb(zzwqVar)) < 0) {
                        return false;
                    }
                    if (i != 0) {
                        int i6 = (int) zzb;
                        zzwkVar.zzl(i6, false);
                        this.zzb += i6;
                    }
                } else if (i5 == 0) {
                    return true;
                }
            }
        }
        return false;
    }
}
