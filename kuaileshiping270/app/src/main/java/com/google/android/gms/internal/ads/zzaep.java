package com.google.android.gms.internal.ads;

import android.util.SparseArray;
import androidx.annotation.Nullable;
import java.io.IOException;

/* loaded from: classes6.dex */
public final class zzaep implements zzwp {
    public static final zzww zza = zzaen.zza;
    public boolean zzf;
    public boolean zzg;
    public boolean zzh;
    public long zzi;
    @Nullable
    public zzael zzj;
    public zzws zzk;
    public boolean zzl;
    public final zzfk zzb = new zzfk(0);
    public final zzfd zzd = new zzfd(4096);
    public final SparseArray<zzaeo> zzc = new SparseArray<>();
    public final zzaem zze = new zzaem();

    /* JADX WARN: Removed duplicated region for block: B:61:0x014f  */
    @Override // com.google.android.gms.internal.ads.zzwp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int zza(com.google.android.gms.internal.ads.zzwq r14, com.google.android.gms.internal.ads.zzxm r15) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 455
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzaep.zza(com.google.android.gms.internal.ads.zzwq, com.google.android.gms.internal.ads.zzxm):int");
    }

    @Override // com.google.android.gms.internal.ads.zzwp
    public final void zzb(zzws zzwsVar) {
        this.zzk = zzwsVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0021, code lost:
        if (r4 != r6) goto L10;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0038 A[LOOP:0: B:14:0x0030->B:16:0x0038, LOOP_END] */
    @Override // com.google.android.gms.internal.ads.zzwp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void zzc(long r4, long r6) {
        /*
            r3 = this;
            com.google.android.gms.internal.ads.zzfk r4 = r3.zzb
            long r4 = r4.zze()
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r2 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r2 == 0) goto L23
            com.google.android.gms.internal.ads.zzfk r4 = r3.zzb
            long r4 = r4.zzc()
            int r2 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r2 == 0) goto L28
            r0 = 0
            int r2 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r2 == 0) goto L28
            int r0 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r0 == 0) goto L28
        L23:
            com.google.android.gms.internal.ads.zzfk r4 = r3.zzb
            r4.zzf(r6)
        L28:
            com.google.android.gms.internal.ads.zzael r4 = r3.zzj
            r5 = 0
            if (r4 == 0) goto L30
            r4.zzd(r6)
        L30:
            android.util.SparseArray<com.google.android.gms.internal.ads.zzaeo> r4 = r3.zzc
            int r4 = r4.size()
            if (r5 >= r4) goto L46
            android.util.SparseArray<com.google.android.gms.internal.ads.zzaeo> r4 = r3.zzc
            java.lang.Object r4 = r4.valueAt(r5)
            com.google.android.gms.internal.ads.zzaeo r4 = (com.google.android.gms.internal.ads.zzaeo) r4
            r4.zzb()
            int r5 = r5 + 1
            goto L30
        L46:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzaep.zzc(long, long):void");
    }

    @Override // com.google.android.gms.internal.ads.zzwp
    public final boolean zzd(zzwq zzwqVar) throws IOException {
        byte[] bArr = new byte[14];
        zzwk zzwkVar = (zzwk) zzwqVar;
        zzwkVar.zzm(bArr, 0, 14, false);
        if ((((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) != 442 || (bArr[4] & 196) != 68 || (bArr[6] & 4) != 4 || (bArr[8] & 4) != 4 || (bArr[9] & 1) != 1 || (bArr[12] & 3) != 3) {
            return false;
        }
        zzwkVar.zzl(bArr[13] & 7, false);
        zzwkVar.zzm(bArr, 0, 3, false);
        return ((((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8)) | (bArr[2] & 255)) == 1;
    }
}
