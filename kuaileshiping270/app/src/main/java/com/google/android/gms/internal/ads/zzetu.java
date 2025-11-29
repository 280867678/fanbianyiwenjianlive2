package com.google.android.gms.internal.ads;

import android.os.Bundle;
import androidx.annotation.Nullable;

/* loaded from: classes6.dex */
public final class zzetu implements zzevm<Bundle> {
    @Nullable
    public final String zza;

    public zzetu(String str) {
        this.zza = str;
    }

    @Override // com.google.android.gms.internal.ads.zzevm
    public final /* bridge */ /* synthetic */ void zza(Bundle bundle) {
        zzfeq.zzc(bundle, "omid_v", this.zza);
    }
}
