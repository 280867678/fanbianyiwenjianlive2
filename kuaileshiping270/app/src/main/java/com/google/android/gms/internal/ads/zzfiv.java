package com.google.android.gms.internal.ads;

import java.util.Map;

/* loaded from: classes6.dex */
public final class zzfiv implements zzfio {
    public final zzfiz zza;
    public final zzfix zzb;
    public final zzfil zzc;

    public zzfiv(zzfil zzfilVar, zzfiz zzfizVar, zzfix zzfixVar, byte[] bArr) {
        this.zzc = zzfilVar;
        this.zza = zzfizVar;
        this.zzb = zzfixVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfio
    public final String zza(zzfin zzfinVar) {
        zzfiz zzfizVar = this.zza;
        Map<String, String> zzj = zzfinVar.zzj();
        this.zzb.zza(zzj);
        return zzfizVar.zza(zzj);
    }

    @Override // com.google.android.gms.internal.ads.zzfio
    public final void zzb(zzfin zzfinVar) {
        this.zzc.zzb(zza(zzfinVar));
    }
}
