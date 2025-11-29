package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.Arrays;

/* loaded from: classes6.dex */
public final class zzgbe implements zzghh {
    public final String zza;
    public final int zzb;
    public zzgda zzc;
    public zzgcc zzd;
    public int zze;
    public zzgdm zzf;

    public zzgbe(zzgfi zzgfiVar) throws GeneralSecurityException {
        String zzf = zzgfiVar.zzf();
        this.zza = zzf;
        if (zzf.equals(zzfzc.zzb)) {
            try {
                zzgdd zze = zzgdd.zze(zzgfiVar.zze(), zzgjx.zza());
                this.zzc = (zzgda) zzfza.zzd(zzgfiVar);
                this.zzb = zze.zza();
            } catch (zzgkx e) {
                throw new GeneralSecurityException("invalid KeyFormat protobuf, expected AesGcmKeyFormat", e);
            }
        } else if (this.zza.equals(zzfzc.zza)) {
            try {
                zzgcf zzd = zzgcf.zzd(zzgfiVar.zze(), zzgjx.zza());
                this.zzd = (zzgcc) zzfza.zzd(zzgfiVar);
                this.zze = zzd.zze().zza();
                this.zzb = this.zze + zzd.zzf().zza();
            } catch (zzgkx e2) {
                throw new GeneralSecurityException("invalid KeyFormat protobuf, expected AesCtrHmacAeadKeyFormat", e2);
            }
        } else if (this.zza.equals(zzgap.zza)) {
            try {
                zzgdp zze2 = zzgdp.zze(zzgfiVar.zze(), zzgjx.zza());
                this.zzf = (zzgdm) zzfza.zzd(zzgfiVar);
                this.zzb = zze2.zza();
            } catch (zzgkx e3) {
                throw new GeneralSecurityException("invalid KeyFormat protobuf, expected AesCtrHmacAeadKeyFormat", e3);
            }
        } else {
            String valueOf = String.valueOf(this.zza);
            throw new GeneralSecurityException(valueOf.length() != 0 ? "unsupported AEAD DEM key type: ".concat(valueOf) : new String("unsupported AEAD DEM key type: "));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzghh
    public final int zza() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzghh
    public final zzgbf zzb(byte[] bArr) throws GeneralSecurityException {
        if (bArr.length != this.zzb) {
            throw new GeneralSecurityException("Symmetric key has incorrect length");
        } else if (this.zza.equals(zzfzc.zzb)) {
            zzgcz zzc = zzgda.zzc();
            zzc.zzaf(this.zzc);
            zzc.zza(zzgjf.zzw(bArr, 0, this.zzb));
            return new zzgbf((zzfxu) zzfza.zzg(this.zza, zzc.zzah(), zzfxu.class));
        } else if (this.zza.equals(zzfzc.zza)) {
            byte[] copyOfRange = Arrays.copyOfRange(bArr, 0, this.zze);
            byte[] copyOfRange2 = Arrays.copyOfRange(bArr, this.zze, this.zzb);
            zzgch zzc2 = zzgci.zzc();
            zzc2.zzaf(this.zzd.zzf());
            zzc2.zza(zzgjf.zzv(copyOfRange));
            zzgev zzc3 = zzgew.zzc();
            zzc3.zzaf(this.zzd.zzg());
            zzc3.zza(zzgjf.zzv(copyOfRange2));
            zzgcb zzc4 = zzgcc.zzc();
            zzc4.zzc(this.zzd.zza());
            zzc4.zza(zzc2.zzah());
            zzc4.zzb(zzc3.zzah());
            return new zzgbf((zzfxu) zzfza.zzg(this.zza, zzc4.zzah(), zzfxu.class));
        } else if (this.zza.equals(zzgap.zza)) {
            zzgdl zzc5 = zzgdm.zzc();
            zzc5.zzaf(this.zzf);
            zzc5.zza(zzgjf.zzw(bArr, 0, this.zzb));
            return new zzgbf((zzfxx) zzfza.zzg(this.zza, zzc5.zzah(), zzfxx.class));
        } else {
            throw new GeneralSecurityException("unknown DEM key type");
        }
    }
}
