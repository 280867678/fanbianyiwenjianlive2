package com.google.android.gms.tagmanager;

import com.google.android.gms.tagmanager.DataLayer;
import java.util.List;

final class zzap implements zzaq {
    private /* synthetic */ DataLayer zzkes;

    zzap(DataLayer dataLayer) {
        this.zzkes = dataLayer;
    }

    @Override // com.google.android.gms.tagmanager.zzaq
    public final void zzak(List<DataLayer.zza> list) {
        for (DataLayer.zza zza : list) {
            DataLayer.zza(this.zzkes, DataLayer.zzn(zza.zzbhb, zza.mValue));
        }
        DataLayer.zza(this.zzkes).countDown();
    }
}
