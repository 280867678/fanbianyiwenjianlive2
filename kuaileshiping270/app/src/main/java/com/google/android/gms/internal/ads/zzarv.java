package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.Stack;

/* loaded from: classes6.dex */
public final class zzarv {
    public final byte[] zza = new byte[8];
    public final Stack<zzaru> zzb = new Stack<>();
    public final zzasd zzc = new zzasd();
    public int zzd;
    public int zze;
    public long zzf;
    public zzary zzg;

    private final long zzd(zzari zzariVar, int i) throws IOException, InterruptedException {
        zzariVar.zzh(this.zza, 0, i, false);
        long j = 0;
        for (int i2 = 0; i2 < i; i2++) {
            j = (j << 8) | (this.zza[i2] & 255);
        }
        return j;
    }

    public final void zza() {
        this.zzd = 0;
        this.zzb.clear();
        this.zzc.zzd();
    }

    public final void zzb(zzary zzaryVar) {
        this.zzg = zzaryVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x008b, code lost:
        if (r0 == 1) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean zzc(com.google.android.gms.internal.ads.zzari r12) throws java.io.IOException, java.lang.InterruptedException {
        /*
            Method dump skipped, instructions count: 413
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzarv.zzc(com.google.android.gms.internal.ads.zzari):boolean");
    }
}
