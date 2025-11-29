package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public final class zzgkg implements zzglt {
    public static final zzgkg zza = new zzgkg();

    public static zzgkg zza() {
        return zza;
    }

    @Override // com.google.android.gms.internal.ads.zzglt
    public final zzgls zzb(Class<?> cls) {
        if (!zzgkl.class.isAssignableFrom(cls)) {
            String valueOf = String.valueOf(cls.getName());
            throw new IllegalArgumentException(valueOf.length() != 0 ? "Unsupported message type: ".concat(valueOf) : new String("Unsupported message type: "));
        }
        try {
            return (zzgls) zzgkl.zzav(cls.asSubclass(zzgkl.class)).zzb(3, null, null);
        } catch (Exception e) {
            String valueOf2 = String.valueOf(cls.getName());
            throw new RuntimeException(valueOf2.length() != 0 ? "Unable to get message info for ".concat(valueOf2) : new String("Unable to get message info for "), e);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzglt
    public final boolean zzc(Class<?> cls) {
        return zzgkl.class.isAssignableFrom(cls);
    }
}
