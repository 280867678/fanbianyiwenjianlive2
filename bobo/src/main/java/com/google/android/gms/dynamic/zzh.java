package com.google.android.gms.dynamic;

final class zzh implements zzi {
    private /* synthetic */ zza zzgwh;

    zzh(zza zza) {
        this.zzgwh = zza;
    }

    @Override // com.google.android.gms.dynamic.zzi
    public final int getState() {
        return 5;
    }

    @Override // com.google.android.gms.dynamic.zzi
    public final void zzb(LifecycleDelegate lifecycleDelegate) {
        zza.zzb(this.zzgwh).onResume();
    }
}
