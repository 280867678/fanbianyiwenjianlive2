package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import androidx.annotation.GuardedBy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes6.dex */
public final class zzchm {
    @GuardedBy("this")
    public final Map<String, zzchl> zza = new HashMap();
    @GuardedBy("this")
    public final List<zzchk> zzb = new ArrayList();
    public final Context zzc;
    public final zzcgk zzd;

    public zzchm(Context context, zzcgk zzcgkVar) {
        this.zzc = context;
        this.zzd = zzcgkVar;
    }

    public final /* synthetic */ void zzb(Map map, SharedPreferences sharedPreferences, String str, String str2) {
        if (map.containsKey(str) && ((Set) map.get(str)).contains(str2)) {
            this.zzd.zze();
        }
    }

    public final synchronized void zzc(String str) {
        SharedPreferences sharedPreferences;
        if (!this.zza.containsKey(str)) {
            if ("__default__".equals(str)) {
                sharedPreferences = PreferenceManager.getDefaultSharedPreferences(this.zzc);
            } else {
                sharedPreferences = this.zzc.getSharedPreferences(str, 0);
            }
            zzchl zzchlVar = new zzchl(this, str);
            this.zza.put(str, zzchlVar);
            sharedPreferences.registerOnSharedPreferenceChangeListener(zzchlVar);
        }
    }

    public final synchronized void zzd(zzchk zzchkVar) {
        this.zzb.add(zzchkVar);
    }
}
