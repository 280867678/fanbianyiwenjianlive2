package com.google.android.gms.internal.consent_sdk;

/* loaded from: classes6.dex */
public final class zzcn<T> implements zzcp<T> {
    public zzct<T> zza;

    @Override // com.google.android.gms.internal.consent_sdk.zzct
    public final T zza() {
        zzct<T> zzctVar = this.zza;
        if (zzctVar != null) {
            return zzctVar.zza();
        }
        throw new IllegalStateException();
    }

    public static <T> void zza(zzct<T> zzctVar, zzct<T> zzctVar2) {
        zzcu.zza(zzctVar2);
        zzcn zzcnVar = (zzcn) zzctVar;
        if (zzcnVar.zza == null) {
            zzcnVar.zza = zzctVar2;
            return;
        }
        throw new IllegalStateException();
    }
}
