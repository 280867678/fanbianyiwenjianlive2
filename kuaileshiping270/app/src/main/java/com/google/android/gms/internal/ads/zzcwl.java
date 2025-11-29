package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.Nullable;

/* loaded from: classes6.dex */
public final class zzcwl implements zzdfm {
    public final zzfev zza;

    public zzcwl(zzfev zzfevVar) {
        this.zza = zzfevVar;
    }

    @Override // com.google.android.gms.internal.ads.zzdfm
    public final void zzbA(@Nullable Context context) {
        try {
            this.zza.zzs();
        } catch (zzfek e) {
            zzciz.zzk("Cannot invoke onPause for the mediation adapter.", e);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdfm
    public final void zzbB(@Nullable Context context) {
        try {
            this.zza.zzt();
            if (context != null) {
                this.zza.zzr(context);
            }
        } catch (zzfek e) {
            zzciz.zzk("Cannot invoke onResume for the mediation adapter.", e);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdfm
    public final void zzby(@Nullable Context context) {
        try {
            this.zza.zzg();
        } catch (zzfek e) {
            zzciz.zzk("Cannot invoke onDestroy for the mediation adapter.", e);
        }
    }
}
