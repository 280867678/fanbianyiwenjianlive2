package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public final class zzglr {
    public static final zzglq zza;
    public static final zzglq zzb;

    static {
        zzglq zzglqVar;
        try {
            zzglqVar = (zzglq) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            zzglqVar = null;
        }
        zza = zzglqVar;
        zzb = new zzglq();
    }

    public static zzglq zza() {
        return zza;
    }

    public static zzglq zzb() {
        return zzb;
    }
}
