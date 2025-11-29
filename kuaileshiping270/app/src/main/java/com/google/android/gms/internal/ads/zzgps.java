package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public final class zzgps<T> implements zzgpr, zzgpl {
    public static final zzgps<Object> zza = new zzgps<>(null);
    public final T zzb;

    public zzgps(T t) {
        this.zzb = t;
    }

    public static <T> zzgpr<T> zza(T t) {
        zzgpz.zza(t, "instance cannot be null");
        return new zzgps(t);
    }

    public static <T> zzgpr<T> zzc(T t) {
        return t == null ? zza : new zzgps(t);
    }

    @Override // com.google.android.gms.internal.ads.zzgqe
    public final T zzb() {
        return this.zzb;
    }
}
