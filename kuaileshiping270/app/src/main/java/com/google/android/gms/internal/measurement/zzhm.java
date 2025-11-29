package com.google.android.gms.internal.measurement;

/* loaded from: classes6.dex */
public final class zzhm implements zziu {
    public static final zzhm zza = new zzhm();

    public static zzhm zza() {
        return zza;
    }

    @Override // com.google.android.gms.internal.measurement.zziu
    public final boolean zzb(Class<?> cls) {
        return zzhr.class.isAssignableFrom(cls);
    }

    @Override // com.google.android.gms.internal.measurement.zziu
    public final zzit zzc(Class<?> cls) {
        if (!zzhr.class.isAssignableFrom(cls)) {
            String valueOf = String.valueOf(cls.getName());
            throw new IllegalArgumentException(valueOf.length() != 0 ? "Unsupported message type: ".concat(valueOf) : new String("Unsupported message type: "));
        }
        try {
            return (zzit) zzhr.zzbx(cls.asSubclass(zzhr.class)).zzl(3, null, null);
        } catch (Exception e) {
            String valueOf2 = String.valueOf(cls.getName());
            throw new RuntimeException(valueOf2.length() != 0 ? "Unable to get message info for ".concat(valueOf2) : new String("Unable to get message info for "), e);
        }
    }
}
