package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.ConditionVariable;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.google.android.gms.common.GooglePlayServicesUtilLight;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.common.wrappers.Wrappers;
import javax.annotation.ParametersAreNonnullByDefault;
import org.json.JSONException;
import org.json.JSONObject;

@ParametersAreNonnullByDefault
/* loaded from: classes6.dex */
public final class zzblh implements SharedPreferences.OnSharedPreferenceChangeListener {
    public Context zzg;
    public final Object zzb = new Object();
    public final ConditionVariable zzc = new ConditionVariable();
    public volatile boolean zzd = false;
    @VisibleForTesting
    public volatile boolean zza = false;
    @Nullable
    public SharedPreferences zze = null;
    public Bundle zzf = new Bundle();
    public JSONObject zzh = new JSONObject();

    private final void zzf() {
        if (this.zze != null) {
            try {
                this.zzh = new JSONObject((String) zzbll.zza(new zzfqs() { // from class: com.google.android.gms.internal.ads.zzble
                    @Override // com.google.android.gms.internal.ads.zzfqs
                    public final Object zza() {
                        return zzblh.this.zzd();
                    }
                }));
            } catch (JSONException unused) {
            }
        }
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        if ("flag_configuration".equals(str)) {
            zzf();
        }
    }

    public final <T> T zzb(final zzblb<T> zzblbVar) {
        if (!this.zzc.block(DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS)) {
            synchronized (this.zzb) {
                if (!this.zza) {
                    throw new IllegalStateException("Flags.initialize() was not called!");
                }
            }
        }
        if (!this.zzd || this.zze == null) {
            synchronized (this.zzb) {
                if (this.zzd && this.zze != null) {
                }
                return zzblbVar.zzl();
            }
        }
        if (zzblbVar.zze() == 2) {
            Bundle bundle = this.zzf;
            return bundle == null ? zzblbVar.zzl() : zzblbVar.zzb(bundle);
        } else if (zzblbVar.zze() != 1 || !this.zzh.has(zzblbVar.zzm())) {
            return (T) zzbll.zza(new zzfqs() { // from class: com.google.android.gms.internal.ads.zzblf
                @Override // com.google.android.gms.internal.ads.zzfqs
                public final Object zza() {
                    return zzblh.this.zzc(zzblbVar);
                }
            });
        } else {
            return zzblbVar.zza(this.zzh);
        }
    }

    public final /* synthetic */ Object zzc(zzblb zzblbVar) {
        return zzblbVar.zzc(this.zze);
    }

    public final /* synthetic */ String zzd() {
        return this.zze.getString("flag_configuration", "{}");
    }

    public final void zze(Context context) {
        if (!this.zzd) {
            synchronized (this.zzb) {
                if (!this.zzd) {
                    if (!this.zza) {
                        this.zza = true;
                    }
                    Context applicationContext = context.getApplicationContext() == null ? context : context.getApplicationContext();
                    this.zzg = applicationContext;
                    try {
                        this.zzf = Wrappers.packageManager(applicationContext).getApplicationInfo(this.zzg.getPackageName(), 128).metaData;
                    } catch (PackageManager.NameNotFoundException | NullPointerException unused) {
                    }
                    Context remoteContext = GooglePlayServicesUtilLight.getRemoteContext(context);
                    if (!(remoteContext == null && context != null && (remoteContext = context.getApplicationContext()) == null)) {
                        context = remoteContext;
                    }
                    if (context == null) {
                        this.zza = false;
                        this.zzc.open();
                        return;
                    }
                    zzbgq.zzb();
                    SharedPreferences zza = zzbld.zza(context);
                    this.zze = zza;
                    if (zza != null) {
                        zza.registerOnSharedPreferenceChangeListener(this);
                    }
                    zzbnn.zzc(new zzblg(this));
                    zzf();
                    this.zzd = true;
                    this.zza = false;
                    this.zzc.open();
                }
            }
        }
    }
}
