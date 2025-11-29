package com.google.android.gms.dynamic;

final class zzg implements zzi {
    private /* synthetic */ zza zzgwh;

    zzg(zza zza) {
        this.zzgwh = zza;
    }

    @Override // com.google.android.gms.dynamic.zzi
    public final int getState() {
        return 4;
    }

    @Override // com.google.android.gms.dynamic.zzi
    public final void zzb(LifecycleDelegate lifecycleDelegate) {
        zza.zzb(this.zzgwh).onStart();
    }
}
