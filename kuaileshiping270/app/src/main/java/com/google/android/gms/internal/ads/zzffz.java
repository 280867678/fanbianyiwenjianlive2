package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public final class zzffz implements zzffx {
    public final String zza;

    public zzffz(String str) {
        this.zza = str;
    }

    @Override // com.google.android.gms.internal.ads.zzffx
    public final boolean equals(Object obj) {
        if (!(obj instanceof zzffz)) {
            return false;
        }
        return this.zza.equals(((zzffz) obj).zza);
    }

    @Override // com.google.android.gms.internal.ads.zzffx
    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final String toString() {
        return this.zza;
    }
}
