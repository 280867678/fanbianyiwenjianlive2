package com.google.android.gms.internal.ads;

import androidx.annotation.GuardedBy;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;

/* loaded from: classes6.dex */
public final class zzebo {
    public final zzebb zza;
    public final zzdwt zzb;
    public final Object zzc = new Object();
    @GuardedBy("lock")
    public final List<zzebn> zzd = new ArrayList();
    @GuardedBy("lock")
    public boolean zze;

    public zzebo(zzebb zzebbVar, zzdwt zzdwtVar) {
        this.zza = zzebbVar;
        this.zzb = zzdwtVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzd(List<zzbtn> list) {
        String zzcabVar;
        synchronized (this.zzc) {
            if (!this.zze) {
                for (zzbtn zzbtnVar : list) {
                    List<zzebn> list2 = this.zzd;
                    String str = zzbtnVar.zza;
                    zzdws zza = this.zzb.zza(str);
                    if (zza == null) {
                        zzcabVar = "";
                    } else {
                        zzcab zzcabVar2 = zza.zzb;
                        zzcabVar = zzcabVar2 == null ? "" : zzcabVar2.toString();
                    }
                    String str2 = zzcabVar;
                    list2.add(new zzebn(str, str2, zzbtnVar.zzb ? 1 : 0, zzbtnVar.zzd, zzbtnVar.zzc));
                }
                this.zze = true;
            }
        }
    }

    public final JSONArray zza() throws JSONException {
        JSONArray jSONArray = new JSONArray();
        synchronized (this.zzc) {
            if (!this.zze) {
                if (this.zza.zzs()) {
                    zzd(this.zza.zzf());
                } else {
                    zzc();
                    return jSONArray;
                }
            }
            for (zzebn zzebnVar : this.zzd) {
                jSONArray.put(zzebnVar.zza());
            }
            return jSONArray;
        }
    }

    public final void zzc() {
        this.zza.zzr(new zzebm(this));
    }
}
