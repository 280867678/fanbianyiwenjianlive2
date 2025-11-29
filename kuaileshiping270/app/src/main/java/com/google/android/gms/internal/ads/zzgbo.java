package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* loaded from: classes6.dex */
public final class zzgbo implements zzfym {
    public final zzfyr<zzfym> zza;
    public final byte[] zzb = {0};

    @Override // com.google.android.gms.internal.ads.zzfym
    public final byte[] zza(byte[] bArr) throws GeneralSecurityException {
        if (this.zza.zzb().zzd() == 4) {
            return zzghc.zzb(this.zza.zzb().zzb(), this.zza.zzb().zza().zza(zzghc.zzb(bArr, this.zzb)));
        }
        return zzghc.zzb(this.zza.zzb().zzb(), this.zza.zzb().zza().zza(bArr));
    }
}
