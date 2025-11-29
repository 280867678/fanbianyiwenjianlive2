package com.google.android.gms.internal.ads;

import android.os.Bundle;
import androidx.annotation.Nullable;

/* loaded from: classes6.dex */
public final class zzert implements zzevn<zzevm<Bundle>> {
    @Nullable
    public final zzfaj zza;

    public zzert(@Nullable zzfaj zzfajVar) {
        this.zza = zzfajVar;
    }

    public final /* synthetic */ void zza(Bundle bundle) {
        bundle.putString("key_schema", this.zza.zza());
    }

    @Override // com.google.android.gms.internal.ads.zzevn
    public final zzfxa<zzevm<Bundle>> zzb() {
        zzfaj zzfajVar = this.zza;
        zzevm zzevmVar = null;
        if (!(zzfajVar == null || zzfajVar.zza() == null || this.zza.zza().isEmpty())) {
            zzevmVar = new zzevm() { // from class: com.google.android.gms.internal.ads.zzers
                @Override // com.google.android.gms.internal.ads.zzevm
                public final void zza(Object obj) {
                    zzert.this.zza((Bundle) obj);
                }
            };
        }
        return zzfwq.zzi(zzevmVar);
    }
}
