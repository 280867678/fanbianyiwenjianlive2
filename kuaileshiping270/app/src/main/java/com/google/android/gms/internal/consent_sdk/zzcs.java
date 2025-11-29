package com.google.android.gms.internal.consent_sdk;

/* loaded from: classes6.dex */
public final class zzcs<T> implements zzcp<T> {
    public static final zzcs<Object> zza = new zzcs<>(null);
    public final T zzb;

    public zzcs(T t) {
        this.zzb = t;
    }

    public static <T> zzcp<T> zza(T t) {
        return new zzcs(zzcu.zza(t, "instance cannot be null"));
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzct
    public final T zza() {
        return this.zzb;
    }
}
