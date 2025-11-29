package com.google.android.gms.internal.ads;

import android.os.Bundle;

/* loaded from: classes6.dex */
public final class zzest implements zzevm<Bundle> {
    public final boolean zza;

    public zzest(boolean z) {
        this.zza = z;
    }

    @Override // com.google.android.gms.internal.ads.zzevm
    public final /* bridge */ /* synthetic */ void zza(Bundle bundle) {
        bundle.putBoolean("is_gbid", this.zza);
    }
}
