package com.google.android.gms.dynamic;

import android.os.Bundle;
import java.util.Iterator;

final class zzb implements zzo<T> {
    private /* synthetic */ zza zzgwh;

    zzb(zza zza) {
        this.zzgwh = zza;
    }

    @Override // com.google.android.gms.dynamic.zzo
    public final void zza(T t) {
        zza.zza(this.zzgwh, (LifecycleDelegate) t);
        Iterator it2 = zza.zza(this.zzgwh).iterator();
        while (it2.hasNext()) {
            ((zzi) it2.next()).zzb(zza.zzb(this.zzgwh));
        }
        zza.zza(this.zzgwh).clear();
        zza.zza(this.zzgwh, (Bundle) null);
    }
}
