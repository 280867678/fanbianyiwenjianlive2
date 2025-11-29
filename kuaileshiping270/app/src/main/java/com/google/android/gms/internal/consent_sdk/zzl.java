package com.google.android.gms.internal.consent_sdk;

import android.app.Activity;
import android.app.Application;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.DisplayCutout;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import androidx.core.content.p002pm.PackageInfoCompat;
import com.google.android.ump.ConsentDebugSettings;
import com.google.android.ump.ConsentRequestParameters;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* loaded from: classes6.dex */
public final class zzl {
    public final zzn zza;
    public final Activity zzb;
    public final ConsentDebugSettings zzc;
    public final ConsentRequestParameters zzd;

    public zzl(zzn zznVar, Activity activity, ConsentDebugSettings consentDebugSettings, ConsentRequestParameters consentRequestParameters) {
        this.zza = zznVar;
        this.zzb = activity;
        this.zzc = consentDebugSettings;
        this.zzd = consentRequestParameters;
    }

    public final zzbn zza() throws zzk {
        zzb zzbVar;
        List<zzbs> list;
        Application application;
        zzal zzalVar;
        String str;
        Application application2;
        Application application3;
        Application application4;
        List<zzbw> list2;
        String str2;
        zzbn zzbnVar = new zzbn();
        zzbnVar.zza = zzc();
        zzbVar = this.zza.zzb;
        zza zza = zzbVar.zza();
        if (zza != null) {
            zzbnVar.zzb = zza.zza;
            zzbnVar.zzi = Boolean.valueOf(zza.zzb);
        }
        if (!this.zzc.isTestDevice()) {
            list = Collections.emptyList();
        } else {
            list = new ArrayList<>();
            int debugGeography = this.zzc.getDebugGeography();
            if (debugGeography == 1) {
                list.add(zzbs.GEO_OVERRIDE_EEA);
            } else if (debugGeography == 2) {
                list.add(zzbs.GEO_OVERRIDE_NON_EEA);
            }
        }
        zzbnVar.zzn = list;
        application = this.zza.zza;
        zzalVar = this.zza.zzc;
        Set<String> zzc = zzalVar.zzc();
        HashMap hashMap = new HashMap();
        for (String str3 : zzc) {
            zzcb zza2 = zzcc.zza(application, str3);
            if (zza2 == null) {
                String valueOf = String.valueOf(str3);
                if (valueOf.length() != 0) {
                    "Fetching request info: failed for key: ".concat(valueOf);
                } else {
                    new String("Fetching request info: failed for key: ");
                }
            } else {
                Object obj = application.getSharedPreferences(zza2.zza, 0).getAll().get(zza2.zzb);
                if (obj == null) {
                    String valueOf2 = String.valueOf(str3);
                    if (valueOf2.length() != 0) {
                        "Stored info not exists: ".concat(valueOf2);
                    } else {
                        new String("Stored info not exists: ");
                    }
                } else {
                    if (obj instanceof Boolean) {
                        str2 = ((Boolean) obj).booleanValue() ? "1" : "0";
                    } else if (obj instanceof Number) {
                        str2 = obj.toString();
                    } else if (obj instanceof String) {
                        str2 = (String) obj;
                    } else {
                        String valueOf3 = String.valueOf(str3);
                        if (valueOf3.length() != 0) {
                            "Failed to fetch stored info: ".concat(valueOf3);
                        } else {
                            new String("Failed to fetch stored info: ");
                        }
                    }
                    hashMap.put(str3, str2);
                }
            }
        }
        zzbnVar.zzj = hashMap;
        ConsentRequestParameters consentRequestParameters = this.zzd;
        DisplayCutout displayCutout = null;
        zzbnVar.zzd = null;
        zzbnVar.zzg = null;
        zzbnVar.zzh = Boolean.valueOf(consentRequestParameters.isTagForUnderAgeOfConsent());
        zzbnVar.zzf = null;
        if (Build.VERSION.SDK_INT >= 21) {
            str = Locale.getDefault().toLanguageTag();
        } else {
            str = Locale.getDefault().toString();
        }
        zzbnVar.zze = str;
        zzbr zzbrVar = new zzbr();
        zzbrVar.zzc = Integer.valueOf(Build.VERSION.SDK_INT);
        zzbrVar.zzb = Build.MODEL;
        zzbrVar.zza = zzbu.zzb;
        zzbnVar.zzc = zzbrVar;
        application2 = this.zza.zza;
        Configuration configuration = application2.getResources().getConfiguration();
        application3 = this.zza.zza;
        application3.getResources().getConfiguration();
        zzbt zzbtVar = new zzbt();
        zzbtVar.zza = Integer.valueOf(configuration.screenWidthDp);
        zzbtVar.zzb = Integer.valueOf(configuration.screenHeightDp);
        application4 = this.zza.zza;
        zzbtVar.zzc = Double.valueOf(application4.getResources().getDisplayMetrics().density);
        if (Build.VERSION.SDK_INT < 28) {
            list2 = Collections.emptyList();
        } else {
            Activity activity = this.zzb;
            Window window = activity == null ? null : activity.getWindow();
            View decorView = window == null ? null : window.getDecorView();
            WindowInsets rootWindowInsets = decorView == null ? null : decorView.getRootWindowInsets();
            if (rootWindowInsets != null) {
                displayCutout = rootWindowInsets.getDisplayCutout();
            }
            if (displayCutout == null) {
                list2 = Collections.emptyList();
            } else {
                displayCutout.getSafeInsetBottom();
                list2 = new ArrayList<>();
                for (Rect rect : displayCutout.getBoundingRects()) {
                    if (rect != null) {
                        zzbw zzbwVar = new zzbw();
                        zzbwVar.zzb = Integer.valueOf(rect.left);
                        zzbwVar.zzc = Integer.valueOf(rect.right);
                        zzbwVar.zza = Integer.valueOf(rect.top);
                        zzbwVar.zzd = Integer.valueOf(rect.bottom);
                        list2.add(zzbwVar);
                    }
                }
            }
        }
        zzbtVar.zzd = list2;
        zzbnVar.zzk = zzbtVar;
        zzbnVar.zzl = zzb();
        zzbv zzbvVar = new zzbv();
        zzbvVar.zza = "1.0.0";
        zzbnVar.zzm = zzbvVar;
        return zzbnVar;
    }

    private final zzbp zzb() {
        Application application;
        PackageInfo packageInfo;
        Application application2;
        Application application3;
        Application application4;
        application = this.zza.zza;
        String str = null;
        try {
            application4 = this.zza.zza;
            packageInfo = application4.getPackageManager().getPackageInfo(application.getPackageName(), 0);
        } catch (PackageManager.NameNotFoundException unused) {
            packageInfo = null;
        }
        zzbp zzbpVar = new zzbp();
        zzbpVar.zza = application.getPackageName();
        application2 = this.zza.zza;
        PackageManager packageManager = application2.getPackageManager();
        application3 = this.zza.zza;
        CharSequence applicationLabel = packageManager.getApplicationLabel(application3.getApplicationInfo());
        if (applicationLabel != null) {
            str = applicationLabel.toString();
        }
        zzbpVar.zzb = str;
        if (packageInfo != null) {
            zzbpVar.zzc = Long.toString(PackageInfoCompat.getLongVersionCode(packageInfo));
        }
        return zzbpVar;
    }

    private final String zzc() throws zzk {
        Application application;
        Application application2;
        String zza = this.zzd.zza();
        if (!TextUtils.isEmpty(zza)) {
            return zza;
        }
        Bundle bundle = null;
        try {
            application = this.zza.zza;
            PackageManager packageManager = application.getPackageManager();
            application2 = this.zza.zza;
            bundle = packageManager.getApplicationInfo(application2.getPackageName(), 128).metaData;
        } catch (PackageManager.NameNotFoundException unused) {
        }
        if (bundle != null) {
            zza = bundle.getString("com.google.android.gms.ads.APPLICATION_ID");
        }
        if (!TextUtils.isEmpty(zza)) {
            return zza;
        }
        throw new zzk(3, "The UMP SDK requires a valid application ID in your AndroidManifest.xml through a com.google.android.gms.ads.APPLICATION_ID meta-data tag.\nExample AndroidManifest:\n    <meta-data\n        android:name=\"com.google.android.gms.ads.APPLICATION_ID\"\n        android:value=\"ca-app-pub-0000000000000000~0000000000\">");
    }
}
