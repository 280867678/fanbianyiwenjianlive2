package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.interfaces.ECPrivateKey;

/* loaded from: classes6.dex */
public final class zzghi implements zzfxy {
    public final ECPrivateKey zza;
    public final zzghk zzb;
    public final String zzc;
    public final byte[] zzd;
    public final zzghh zze;

    public zzghi(ECPrivateKey eCPrivateKey, byte[] bArr, String str, int i, zzghh zzghhVar) throws GeneralSecurityException {
        this.zza = eCPrivateKey;
        this.zzb = new zzghk(eCPrivateKey);
        this.zzd = bArr;
        this.zzc = str;
        this.zze = zzghhVar;
    }
}
