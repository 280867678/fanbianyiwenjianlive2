package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public final class zzgpe extends zzgpj {
    public final String zza;

    public zzgpe(String str) {
        this.zza = str;
    }

    @Override // com.google.android.gms.internal.ads.zzgpj
    public final void zza(String str) {
        String str2 = this.zza;
        StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
        sb.append(str2);
        sb.append(":");
        sb.append(str);
        sb.toString();
    }
}
