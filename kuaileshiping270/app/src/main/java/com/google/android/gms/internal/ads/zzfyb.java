package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzglv;
import java.security.GeneralSecurityException;

/* loaded from: classes6.dex */
public final class zzfyb<KeyFormatProtoT extends zzglv, KeyProtoT extends zzglv> {
    public final zzfyg<KeyFormatProtoT, KeyProtoT> zza;

    public zzfyb(zzfyg<KeyFormatProtoT, KeyProtoT> zzfygVar) {
        this.zza = zzfygVar;
    }

    public final KeyProtoT zza(zzgjf zzgjfVar) throws GeneralSecurityException, zzgkx {
        KeyFormatProtoT zza = this.zza.zza(zzgjfVar);
        this.zza.zze(zza);
        return this.zza.zzc(zza);
    }
}
