package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public final class zzgka {
    public static final zzgjy<?> zza = new zzgjz();
    public static final zzgjy<?> zzb;

    static {
        zzgjy<?> zzgjyVar;
        try {
            zzgjyVar = (zzgjy) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            zzgjyVar = null;
        }
        zzb = zzgjyVar;
    }

    public static zzgjy<?> zza() {
        zzgjy<?> zzgjyVar = zzb;
        if (zzgjyVar != null) {
            return zzgjyVar;
        }
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }

    public static zzgjy<?> zzb() {
        return zza;
    }
}
