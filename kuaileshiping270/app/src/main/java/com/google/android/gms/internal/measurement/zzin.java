package com.google.android.gms.internal.measurement;

/* loaded from: classes6.dex */
public final class zzin implements zziu {
    public final zziu[] zza;

    public zzin(zziu... zziuVarArr) {
        this.zza = zziuVarArr;
    }

    @Override // com.google.android.gms.internal.measurement.zziu
    public final boolean zzb(Class<?> cls) {
        zziu[] zziuVarArr = this.zza;
        for (int i = 0; i < 2; i++) {
            if (zziuVarArr[i].zzb(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.zziu
    public final zzit zzc(Class<?> cls) {
        zziu[] zziuVarArr = this.zza;
        for (int i = 0; i < 2; i++) {
            zziu zziuVar = zziuVarArr[i];
            if (zziuVar.zzb(cls)) {
                return zziuVar.zzc(cls);
            }
        }
        String valueOf = String.valueOf(cls.getName());
        throw new UnsupportedOperationException(valueOf.length() != 0 ? "No factory is available for message type: ".concat(valueOf) : new String("No factory is available for message type: "));
    }
}
