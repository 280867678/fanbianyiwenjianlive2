package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import com.google.android.gms.ads.internal.zzt;
import java.util.concurrent.Callable;

/* loaded from: classes6.dex */
public final class zzesh implements zzevn<zzesg> {
    public final Context zza;
    public final zzfxb zzb;

    public zzesh(Context context, zzfxb zzfxbVar) {
        this.zza = context;
        this.zzb = zzfxbVar;
    }

    public final /* synthetic */ zzesg zza() throws Exception {
        Bundle bundle;
        zzt.zzp();
        String str = "";
        String string = !((Boolean) zzbgq.zzc().zzb(zzblj.zzex)).booleanValue() ? str : this.zza.getSharedPreferences("mobileads_consent", 0).getString("consent_string", str);
        if (((Boolean) zzbgq.zzc().zzb(zzblj.zzez)).booleanValue()) {
            str = this.zza.getSharedPreferences("mobileads_consent", 0).getString("fc_consent", str);
        }
        zzt.zzp();
        Context context = this.zza;
        if (!((Boolean) zzbgq.zzc().zzb(zzblj.zzey)).booleanValue()) {
            bundle = null;
        } else {
            SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
            bundle = new Bundle();
            if (defaultSharedPreferences.contains("IABConsent_CMPPresent")) {
                bundle.putBoolean("IABConsent_CMPPresent", defaultSharedPreferences.getBoolean("IABConsent_CMPPresent", false));
            }
            String[] strArr = {"IABConsent_SubjectToGDPR", "IABConsent_ConsentString", "IABConsent_ParsedPurposeConsents", "IABConsent_ParsedVendorConsents"};
            for (int i = 0; i < 4; i++) {
                String str2 = strArr[i];
                if (defaultSharedPreferences.contains(str2)) {
                    bundle.putString(str2, defaultSharedPreferences.getString(str2, null));
                }
            }
        }
        return new zzesg(string, str, bundle, null);
    }

    @Override // com.google.android.gms.internal.ads.zzevn
    public final zzfxa<zzesg> zzb() {
        return this.zzb.zzb(new Callable() { // from class: com.google.android.gms.internal.ads.zzese
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return zzesh.this.zza();
            }
        });
    }
}
