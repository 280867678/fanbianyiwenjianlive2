package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes6.dex */
public final class zzgib implements zzgbq {
    public final SecretKey zza;
    public final byte[] zzb;
    public final byte[] zzc;

    public zzgib(byte[] bArr) throws GeneralSecurityException {
        zzgii.zza(bArr.length);
        this.zza = new SecretKeySpec(bArr, "AES");
        Cipher zzb = zzb();
        zzb.init(1, this.zza);
        byte[] zzb2 = zzghb.zzb(zzb.doFinal(new byte[16]));
        this.zzb = zzb2;
        this.zzc = zzghb.zzb(zzb2);
    }

    public static Cipher zzb() throws GeneralSecurityException {
        if (zzgak.zza(1)) {
            return zzghp.zza.zza("AES/ECB/NoPadding");
        }
        throw new GeneralSecurityException("Can not use AES-CMAC in FIPS-mode.");
    }

    @Override // com.google.android.gms.internal.ads.zzgbq
    public final byte[] zza(byte[] bArr, int i) throws GeneralSecurityException {
        byte[] bArr2;
        if (i <= 16) {
            Cipher zzb = zzb();
            zzb.init(1, this.zza);
            int length = bArr.length;
            int max = Math.max(1, (int) Math.ceil(length / 16.0d));
            if (max * 16 == length) {
                bArr2 = zzghc.zzd(bArr, (max - 1) * 16, this.zzb, 0, 16);
            } else {
                bArr2 = zzghc.zzc(zzghb.zza(Arrays.copyOfRange(bArr, (max - 1) * 16, length)), this.zzc);
            }
            byte[] bArr3 = new byte[16];
            for (int i2 = 0; i2 < max - 1; i2++) {
                bArr3 = zzb.doFinal(zzghc.zzd(bArr3, 0, bArr, i2 * 16, 16));
            }
            return Arrays.copyOf(zzb.doFinal(zzghc.zzc(bArr2, bArr3)), i);
        }
        throw new InvalidAlgorithmParameterException("outputLength too large, max is 16 bytes");
    }
}
