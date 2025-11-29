package com.google.android.gms.ads.internal.util;

import android.content.Context;
import androidx.annotation.Nullable;
import com.google.android.gms.internal.ads.zzbew;
import com.google.android.gms.internal.ads.zzbim;

/* loaded from: classes6.dex */
public final class zzax extends zzbim {
    public final /* synthetic */ Context zza;
    public final /* synthetic */ zzba zzb;

    public zzax(zzba zzbaVar, Context context) {
        this.zzb = zzbaVar;
        this.zza = context;
    }

    @Override // com.google.android.gms.internal.ads.zzbin
    public final void zze(@Nullable zzbew zzbewVar) {
        if (zzbewVar != null) {
            this.zzb.zzi(this.zza, zzbewVar.zzb, true, true);
        }
    }
}
