package com.google.android.gms.internal.ads;

import android.view.View;
import androidx.annotation.Nullable;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Executor;

/* loaded from: classes6.dex */
public class zzdna {
    public final zzdob zza;
    @Nullable
    public final zzcop zzb;

    public zzdna(zzdob zzdobVar, @Nullable zzcop zzcopVar) {
        this.zza = zzdobVar;
        this.zzb = zzcopVar;
    }

    public static final zzdlw<zzdlo> zzh(zzdog zzdogVar) {
        return new zzdlw<>(zzdogVar, zzcjm.zzf);
    }

    @Nullable
    public final View zza() {
        zzcop zzcopVar = this.zzb;
        if (zzcopVar == null) {
            return null;
        }
        return zzcopVar.zzI();
    }

    @Nullable
    public final View zzb() {
        zzcop zzcopVar = this.zzb;
        if (zzcopVar != null) {
            return zzcopVar.zzI();
        }
        return null;
    }

    @Nullable
    public final zzcop zzc() {
        return this.zzb;
    }

    public final zzdlw<zzdjh> zzd(Executor executor) {
        final zzcop zzcopVar = this.zzb;
        return new zzdlw<>(new zzdjh() { // from class: com.google.android.gms.internal.ads.zzdmz
            @Override // com.google.android.gms.internal.ads.zzdjh
            public final void zza() {
                zzcop zzcopVar2 = zzcop.this;
                if (zzcopVar2.zzN() != null) {
                    zzcopVar2.zzN().zzb();
                }
            }
        }, executor);
    }

    public final zzdob zze() {
        return this.zza;
    }

    public Set<zzdlw<zzder>> zzf(zzddr zzddrVar) {
        return Collections.singleton(new zzdlw(zzddrVar, zzcjm.zzf));
    }

    public Set<zzdlw<zzdlo>> zzg(zzddr zzddrVar) {
        return Collections.singleton(new zzdlw(zzddrVar, zzcjm.zzf));
    }
}
