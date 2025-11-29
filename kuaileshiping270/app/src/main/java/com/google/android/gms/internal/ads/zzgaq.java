package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* loaded from: classes6.dex */
public final class zzgaq implements zzfxx {
    public final zzfyr<zzfxx> zza;

    public zzgaq(zzfyr<zzfxx> zzfyrVar) {
        this.zza = zzfyrVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfxx
    public final byte[] zza(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        return zzghc.zzb(this.zza.zzb().zzb(), this.zza.zzb().zza().zza(bArr, bArr2));
    }
}
