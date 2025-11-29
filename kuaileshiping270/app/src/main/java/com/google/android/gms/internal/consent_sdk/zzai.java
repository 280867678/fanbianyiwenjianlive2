package com.google.android.gms.internal.consent_sdk;

import android.app.Application;
import com.google.android.gms.internal.consent_sdk.zzc;

/* loaded from: classes6.dex */
public final class zzai implements zzc.zza {
    public Application zza;

    public zzai() {
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzc.zza
    public final zzc zza() {
        zzcu.zza(this.zza, Application.class);
        return new zzag(this.zza, null);
    }

    public /* synthetic */ zzai(zzaf zzafVar) {
        this();
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzc.zza
    public final /* synthetic */ zzc.zza zza(Application application) {
        this.zza = (Application) zzcu.zza(application);
        return this;
    }
}
