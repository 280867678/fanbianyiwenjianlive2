package com.google.android.gms.internal.measurement;

/* loaded from: classes6.dex */
public final class zzfx extends zzfu {
    public final zzfw zza = new zzfw();

    @Override // com.google.android.gms.internal.measurement.zzfu
    public final void zza(Throwable th, Throwable th2) {
        if (th2 != th) {
            this.zza.zza(th, true).add(th2);
            return;
        }
        throw new IllegalArgumentException("Self suppression is not allowed.", th2);
    }
}
