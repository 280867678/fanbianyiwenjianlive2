package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class zzbwk implements zzbsg {
    public final /* synthetic */ zzbwl zza;
    public final zzbvn zzb;
    public final zzcjr zzc;

    public zzbwk(zzbwl zzbwlVar, zzbvn zzbvnVar, zzcjr zzcjrVar) {
        this.zza = zzbwlVar;
        this.zzb = zzbvnVar;
        this.zzc = zzcjrVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbsg
    public final void zza(@Nullable String str) {
        zzbvn zzbvnVar;
        try {
            if (str == null) {
                this.zzc.zze(new zzbvw());
            } else {
                this.zzc.zze(new zzbvw(str));
            }
            zzbvnVar = this.zzb;
        } catch (IllegalStateException unused) {
            zzbvnVar = this.zzb;
        } catch (Throwable th) {
            this.zzb.zzb();
            throw th;
        }
        zzbvnVar.zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzbsg
    public final void zzb(JSONObject jSONObject) {
        zzbvn zzbvnVar;
        zzbvz zzbvzVar;
        try {
            try {
                zzcjr zzcjrVar = this.zzc;
                zzbvzVar = this.zza.zza;
                zzcjrVar.zzd(zzbvzVar.zza(jSONObject));
                zzbvnVar = this.zzb;
            } catch (IllegalStateException unused) {
                zzbvnVar = this.zzb;
            } catch (JSONException e) {
                this.zzc.zze(e);
                zzbvnVar = this.zzb;
            }
            zzbvnVar.zzb();
        } catch (Throwable th) {
            this.zzb.zzb();
            throw th;
        }
    }
}
