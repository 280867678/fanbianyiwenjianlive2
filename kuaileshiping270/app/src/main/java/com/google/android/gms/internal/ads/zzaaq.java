package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.ArrayDeque;

/* loaded from: classes6.dex */
public final class zzaaq {
    public final byte[] zza = new byte[8];
    public final ArrayDeque<zzaap> zzb = new ArrayDeque<>();
    public final zzaba zzc = new zzaba();
    public zzaar zzd;
    public int zze;
    public int zzf;
    public long zzg;

    private final long zzd(zzwq zzwqVar, int i) throws IOException {
        ((zzwk) zzwqVar).zzn(this.zza, 0, i, false);
        long j = 0;
        for (int i2 = 0; i2 < i; i2++) {
            j = (j << 8) | (this.zza[i2] & 255);
        }
        return j;
    }

    public final void zza(zzaar zzaarVar) {
        this.zzd = zzaarVar;
    }

    public final void zzb() {
        this.zze = 0;
        this.zzb.clear();
        this.zzc.zze();
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0087, code lost:
        if (r0 == 1) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean zzc(com.google.android.gms.internal.ads.zzwq r13) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 433
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzaaq.zzc(com.google.android.gms.internal.ads.zzwq):boolean");
    }
}
