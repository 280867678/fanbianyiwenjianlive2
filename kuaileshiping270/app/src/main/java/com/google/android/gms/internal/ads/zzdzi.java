package com.google.android.gms.internal.ads;

import androidx.annotation.GuardedBy;
import com.google.android.gms.ads.internal.util.zzg;
import com.google.android.gms.ads.internal.zzt;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes6.dex */
public final class zzdzi {
    public final String zze;
    public final zzdze zzf;
    @GuardedBy("this")
    public final List<Map<String, String>> zzb = new ArrayList();
    @GuardedBy("this")
    public boolean zzc = false;
    @GuardedBy("this")
    public boolean zzd = false;
    public final zzg zza = zzt.zzo().zzh();

    public zzdzi(String str, zzdze zzdzeVar) {
        this.zze = str;
        this.zzf = zzdzeVar;
    }

    private final Map<String, String> zzf() {
        Map<String, String> zza = this.zzf.zza();
        zza.put("tms", Long.toString(zzt.zzA().elapsedRealtime(), 10));
        zza.put("tid", this.zza.zzL() ? "" : this.zze);
        return zza;
    }

    public final synchronized void zza(String str, String str2) {
        if (((Boolean) zzbgq.zzc().zzb(zzblj.zzbx)).booleanValue()) {
            if (!((Boolean) zzbgq.zzc().zzb(zzblj.zzgq)).booleanValue()) {
                Map<String, String> zzf = zzf();
                zzf.put("action", "adapter_init_finished");
                zzf.put("ancn", str);
                zzf.put("rqe", str2);
                this.zzb.add(zzf);
            }
        }
    }

    public final synchronized void zzb(String str) {
        if (((Boolean) zzbgq.zzc().zzb(zzblj.zzbx)).booleanValue()) {
            if (!((Boolean) zzbgq.zzc().zzb(zzblj.zzgq)).booleanValue()) {
                Map<String, String> zzf = zzf();
                zzf.put("action", "adapter_init_started");
                zzf.put("ancn", str);
                this.zzb.add(zzf);
            }
        }
    }

    public final synchronized void zzc(String str) {
        if (((Boolean) zzbgq.zzc().zzb(zzblj.zzbx)).booleanValue()) {
            if (!((Boolean) zzbgq.zzc().zzb(zzblj.zzgq)).booleanValue()) {
                Map<String, String> zzf = zzf();
                zzf.put("action", "adapter_init_finished");
                zzf.put("ancn", str);
                this.zzb.add(zzf);
            }
        }
    }

    public final synchronized void zzd() {
        if (((Boolean) zzbgq.zzc().zzb(zzblj.zzbx)).booleanValue()) {
            if (!((Boolean) zzbgq.zzc().zzb(zzblj.zzgq)).booleanValue()) {
                if (!this.zzd) {
                    Map<String, String> zzf = zzf();
                    zzf.put("action", "init_finished");
                    this.zzb.add(zzf);
                    for (Map<String, String> map : this.zzb) {
                        this.zzf.zzc(map);
                    }
                    this.zzd = true;
                }
            }
        }
    }

    public final synchronized void zze() {
        if (((Boolean) zzbgq.zzc().zzb(zzblj.zzbx)).booleanValue()) {
            if (!((Boolean) zzbgq.zzc().zzb(zzblj.zzgq)).booleanValue()) {
                if (!this.zzc) {
                    Map<String, String> zzf = zzf();
                    zzf.put("action", "init_started");
                    this.zzb.add(zzf);
                    this.zzc = true;
                }
            }
        }
    }
}
