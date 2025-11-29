package com.google.android.gms.internal.consent_sdk;

/* loaded from: classes6.dex */
public final class zzcm extends zzci {
    public final zzcl zza = new zzcl();

    @Override // com.google.android.gms.internal.consent_sdk.zzci
    public final void zza(Throwable th, Throwable th2) {
        if (th2 == th) {
            throw new IllegalArgumentException("Self suppression is not allowed.", th2);
        } else if (th2 != null) {
            this.zza.zza(th, true).add(th2);
        } else {
            throw new NullPointerException("The suppressed exception cannot be null.");
        }
    }
}
