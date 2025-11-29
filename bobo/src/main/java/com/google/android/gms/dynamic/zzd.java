package com.google.android.gms.dynamic;

import android.os.Bundle;

final class zzd implements zzi {
    private /* synthetic */ Bundle zzail;
    private /* synthetic */ zza zzgwh;

    zzd(zza zza, Bundle bundle) {
        this.zzgwh = zza;
        this.zzail = bundle;
    }

    @Override // com.google.android.gms.dynamic.zzi
    public final int getState() {
        return 1;
    }

    @Override // com.google.android.gms.dynamic.zzi
    public final void zzb(LifecycleDelegate lifecycleDelegate) {
        zza.zzb(this.zzgwh).onCreate(this.zzail);
    }
}
