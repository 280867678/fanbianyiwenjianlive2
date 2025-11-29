package com.google.android.gms.internal.ads;

import android.os.Bundle;
import androidx.annotation.Nullable;

/* loaded from: classes6.dex */
public final class zzevg implements zzevn<zzevm<Bundle>> {
    public final boolean zza;

    public zzevg(@Nullable zzfbi zzfbiVar) {
        this.zza = zzfbiVar != null;
    }

    @Override // com.google.android.gms.internal.ads.zzevn
    public final zzfxa<zzevm<Bundle>> zzb() {
        return zzfwq.zzi(this.zza ? zzevf.zza : null);
    }
}
