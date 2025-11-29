package com.google.android.gms.internal;

final class zzfgt implements zzfhd {
    private zzfhd[] zzpii;

    zzfgt(zzfhd... zzfhdArr) {
        this.zzpii = zzfhdArr;
    }

    @Override // com.google.android.gms.internal.zzfhd
    public final boolean zzi(Class<?> cls) {
        for (zzfhd zzfhd : this.zzpii) {
            if (zzfhd.zzi(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.zzfhd
    public final zzfhc zzj(Class<?> cls) {
        zzfhd[] zzfhdArr = this.zzpii;
        for (zzfhd zzfhd : zzfhdArr) {
            if (zzfhd.zzi(cls)) {
                return zzfhd.zzj(cls);
            }
        }
        String valueOf = String.valueOf(cls.getName());
        throw new UnsupportedOperationException(valueOf.length() != 0 ? "No factory is available for message type: ".concat(valueOf) : new String("No factory is available for message type: "));
    }
}
