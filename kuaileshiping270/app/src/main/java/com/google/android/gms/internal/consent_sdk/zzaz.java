package com.google.android.gms.internal.consent_sdk;

import com.google.android.ump.UserMessagingPlatform;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes6.dex */
public final class zzaz {
    public final zzct<zzau> zza;
    public final AtomicReference<zzbb> zzb = new AtomicReference<>();

    public zzaz(zzct<zzau> zzctVar) {
        this.zza = zzctVar;
    }

    public final void zza(zzbb zzbbVar) {
        this.zzb.set(zzbbVar);
    }

    public final void zza(UserMessagingPlatform.OnConsentFormLoadSuccessListener onConsentFormLoadSuccessListener, UserMessagingPlatform.OnConsentFormLoadFailureListener onConsentFormLoadFailureListener) {
        zzcd.zza();
        zzbb zzbbVar = this.zzb.get();
        if (zzbbVar == null) {
            onConsentFormLoadFailureListener.onConsentFormLoadFailure(new zzk(3, "No available form can be built.").zza());
        } else {
            this.zza.zza().zza(zzbbVar).zza().zza().zza(onConsentFormLoadSuccessListener, onConsentFormLoadFailureListener);
        }
    }

    public final boolean zza() {
        return this.zzb.get() != null;
    }
}
