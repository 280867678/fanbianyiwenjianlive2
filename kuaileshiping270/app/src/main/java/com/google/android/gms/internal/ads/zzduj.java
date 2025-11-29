package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.upstream.DefaultDataSource;
import java.util.Map;

/* loaded from: classes6.dex */
public final class zzduj implements zzbrt<Object> {
    @Nullable
    public final zzbpm zza;
    public final zzduy zzb;
    public final zzgpl<zzduf> zzc;

    public zzduj(zzdqn zzdqnVar, zzdqc zzdqcVar, zzduy zzduyVar, zzgpl<zzduf> zzgplVar) {
        this.zza = zzdqnVar.zzc(zzdqcVar.zzy());
        this.zzb = zzduyVar;
        this.zzc = zzgplVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbrt
    public final void zza(Object obj, Map<String, String> map) {
        String str = map.get(DefaultDataSource.SCHEME_ASSET);
        try {
            this.zza.zze(this.zzc.zzb(), str);
        } catch (RemoteException e) {
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 40);
            sb.append("Failed to call onCustomClick for asset ");
            sb.append(str);
            sb.append(".");
            zzciz.zzk(sb.toString(), e);
        }
    }

    public final void zzb() {
        if (this.zza != null) {
            this.zzb.zzi("/nativeAdCustomClick", this);
        }
    }
}
