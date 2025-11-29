package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Arrays;

/* loaded from: classes6.dex */
public final class zzgho implements zzfxu {
    public final zzghz zza;
    public final zzfym zzb;

    public zzgho(zzghz zzghzVar, zzfym zzfymVar, int i) {
        this.zza = zzghzVar;
        this.zzb = zzfymVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfxu
    public final byte[] zza(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] zza = this.zza.zza(bArr);
        return zzghc.zzb(zza, this.zzb.zza(zzghc.zzb(bArr2, zza, Arrays.copyOf(ByteBuffer.allocate(8).putLong(0L).array(), 8))));
    }
}
