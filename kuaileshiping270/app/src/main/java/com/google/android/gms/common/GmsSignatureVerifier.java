package com.google.android.gms.common;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.internal.common.zzu;

@ShowFirstParty
@KeepForSdk
/* loaded from: classes6.dex */
public class GmsSignatureVerifier {
    public static final zzz zza;
    public static final zzz zzb;

    static {
        zzy zzyVar = new zzy();
        zzyVar.zza("com.google.android.gms");
        zzyVar.zzb(204200000L);
        zzyVar.zzc(zzu.zzk(zzm.zzd.zzc(), zzm.zzb.zzc()));
        zzyVar.zzd(zzu.zzk(zzm.zzc.zzc(), zzm.zza.zzc()));
        zza = zzyVar.zze();
        zzy zzyVar2 = new zzy();
        zzyVar2.zza("com.android.vending");
        zzyVar2.zzb(82240000L);
        zzyVar2.zzc(zzu.zzj(zzm.zzd.zzc()));
        zzyVar2.zzd(zzu.zzj(zzm.zzc.zzc()));
        zzb = zzyVar2.zze();
    }
}
