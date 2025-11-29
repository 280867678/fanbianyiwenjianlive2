package com.google.android.gms.internal.measurement;

/* loaded from: classes6.dex */
public final class zzis {
    public static final zzir zza;
    public static final zzir zzb;

    static {
        zzir zzirVar;
        try {
            zzirVar = (zzir) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            zzirVar = null;
        }
        zza = zzirVar;
        zzb = new zzir();
    }

    public static zzir zza() {
        return zza;
    }

    public static zzir zzb() {
        return zzb;
    }
}
