package com.google.android.gms.internal.consent_sdk;

import android.app.Activity;
import android.app.Application;
import com.google.android.ump.ConsentDebugSettings;
import com.google.android.ump.ConsentRequestParameters;

/* loaded from: classes6.dex */
public final class zzn {
    public final Application zza;
    public final zzb zzb;
    public final zzal zzc;

    public zzn(Application application, zzb zzbVar, zzal zzalVar) {
        this.zza = application;
        this.zzb = zzbVar;
        this.zzc = zzalVar;
    }

    public final zzbn zza(Activity activity, ConsentRequestParameters consentRequestParameters) throws zzk {
        ConsentDebugSettings consentDebugSettings = consentRequestParameters.getConsentDebugSettings();
        if (consentDebugSettings == null) {
            consentDebugSettings = new ConsentDebugSettings.Builder(this.zza).build();
        }
        return zzl.zza(new zzl(this, activity, consentDebugSettings, consentRequestParameters));
    }
}
