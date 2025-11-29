package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;

/* loaded from: classes6.dex */
public final class zzgab implements zzfxu {
    public static final byte[] zza = new byte[0];
    public final zzgfi zzb;
    public final zzfxu zzc;

    public zzgab(zzgfi zzgfiVar, zzfxu zzfxuVar) {
        this.zzb = zzgfiVar;
        this.zzc = zzfxuVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfxu
    public final byte[] zza(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] zzar = zzfza.zzd(this.zzb).zzar();
        byte[] zza2 = this.zzc.zza(zzar, zza);
        byte[] zza3 = ((zzfxu) zzfza.zzh(this.zzb.zzf(), zzar, zzfxu.class)).zza(bArr, bArr2);
        int length = zza2.length;
        return ByteBuffer.allocate(length + 4 + zza3.length).putInt(length).put(zza2).put(zza3).array();
    }
}
