package com.google.android.gms.internal.measurement;

/* loaded from: classes6.dex */
public final class zzhc {
    public final Object zza;
    public final int zzb;

    public zzhc(Object obj, int i) {
        this.zza = obj;
        this.zzb = i;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzhc)) {
            return false;
        }
        zzhc zzhcVar = (zzhc) obj;
        return this.zza == zzhcVar.zza && this.zzb == zzhcVar.zzb;
    }

    public final int hashCode() {
        return (System.identityHashCode(this.zza) * 65535) + this.zzb;
    }
}
