package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.MuteThisAdListener;

/* loaded from: classes6.dex */
public final class zzbig extends zzbie {
    public final MuteThisAdListener zza;

    public zzbig(MuteThisAdListener muteThisAdListener) {
        this.zza = muteThisAdListener;
    }

    @Override // com.google.android.gms.internal.ads.zzbif
    public final void zze() {
        this.zza.onAdMuted();
    }
}
