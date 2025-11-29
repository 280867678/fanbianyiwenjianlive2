package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public final class zzgqd<T> implements zzgqe<T> {
    public static final Object zza = new Object();
    public volatile zzgqe<T> zzb;
    public volatile Object zzc = zza;

    public zzgqd(zzgqe<T> zzgqeVar) {
        this.zzb = zzgqeVar;
    }

    public static <P extends zzgqe<T>, T> zzgqe<T> zza(P p) {
        if ((p instanceof zzgqd) || (p instanceof zzgpq)) {
            return p;
        }
        if (p != null) {
            return new zzgqd(p);
        }
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzgqe
    public final T zzb() {
        T t = (T) this.zzc;
        if (t != zza) {
            return t;
        }
        zzgqe<T> zzgqeVar = this.zzb;
        if (zzgqeVar == null) {
            return (T) this.zzc;
        }
        T zzb = zzgqeVar.zzb();
        this.zzc = zzb;
        this.zzb = null;
        return zzb;
    }
}
