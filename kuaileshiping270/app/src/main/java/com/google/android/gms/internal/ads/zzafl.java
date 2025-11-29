package com.google.android.gms.internal.ads;

import java.io.IOException;

/* loaded from: classes6.dex */
public final class zzafl implements zzwp {
    public static final zzww zza = zzafh.zza;
    public zzws zzb;
    public zzxt zzc;
    public zzafj zzd;
    public int zze = -1;
    public long zzf = -1;

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0056, code lost:
        if (r15 != 65534) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0077  */
    @Override // com.google.android.gms.internal.ads.zzwp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int zza(com.google.android.gms.internal.ads.zzwq r14, com.google.android.gms.internal.ads.zzxm r15) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 401
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzafl.zza(com.google.android.gms.internal.ads.zzwq, com.google.android.gms.internal.ads.zzxm):int");
    }

    @Override // com.google.android.gms.internal.ads.zzwp
    public final void zzb(zzws zzwsVar) {
        this.zzb = zzwsVar;
        this.zzc = zzwsVar.zzv(0, 1);
        zzwsVar.zzB();
    }

    @Override // com.google.android.gms.internal.ads.zzwp
    public final void zzc(long j, long j2) {
        zzafj zzafjVar = this.zzd;
        if (zzafjVar != null) {
            zzafjVar.zzb(j2);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzwp
    public final boolean zzd(zzwq zzwqVar) throws IOException {
        return zzafo.zza(zzwqVar) != null;
    }
}
