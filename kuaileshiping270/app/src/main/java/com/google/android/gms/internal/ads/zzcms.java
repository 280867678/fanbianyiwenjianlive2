package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public final class zzcms extends zzaib {
    public static final zzcms zzb = new zzcms();

    @Override // com.google.android.gms.internal.ads.zzaib
    public final zzaif zza(String str, byte[] bArr, String str2) {
        if ("moov".equals(str)) {
            return new zzaih();
        }
        if ("mvhd".equals(str)) {
            return new zzaii();
        }
        return new zzaij(str);
    }
}
