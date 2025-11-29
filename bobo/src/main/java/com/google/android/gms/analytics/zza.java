package com.google.android.gms.analytics;

import android.net.Uri;
import android.text.TextUtils;
import com.google.android.gms.common.internal.zzbq;
import com.google.android.gms.internal.zzapm;
import com.google.android.gms.internal.zzapq;
import com.google.android.gms.internal.zzaqc;
import java.util.ListIterator;

public class zza extends zzi<zza> {
    private final zzaqc zzdoh;
    private boolean zzdoi;

    public zza(zzaqc zzaqc) {
        super(zzaqc.zzwv(), zzaqc.zzws());
        this.zzdoh = zzaqc;
    }

    public final void enableAdvertisingIdCollection(boolean z) {
        this.zzdoi = z;
    }

    /* access modifiers changed from: protected */
    @Override // com.google.android.gms.analytics.zzi
    public final void zza(zzg zzg) {
        zzapm zzapm = (zzapm) zzg.zzb(zzapm.class);
        if (TextUtils.isEmpty(zzapm.zzvz())) {
            zzapm.setClientId(this.zzdoh.zzxl().zzyk());
        }
        if (this.zzdoi && TextUtils.isEmpty(zzapm.zzwa())) {
            zzapq zzxk = this.zzdoh.zzxk();
            zzapm.zzdq(zzxk.zzwi());
            zzapm.zzai(zzxk.zzwb());
        }
    }

    public final void zzde(String str) {
        zzbq.zzgm(str);
        Uri zzdf = zzb.zzdf(str);
        ListIterator<zzm> listIterator = this.zzdpt.getTransports().listIterator();
        while (listIterator.hasNext()) {
            if (zzdf.equals(listIterator.next().zzup())) {
                listIterator.remove();
            }
        }
        this.zzdpt.getTransports().add(new zzb(this.zzdoh, str));
    }

    /* access modifiers changed from: package-private */
    public final zzaqc zzum() {
        return this.zzdoh;
    }

    @Override // com.google.android.gms.analytics.zzi
    public final zzg zzun() {
        zzg zzus = this.zzdpt.zzus();
        zzus.zza(this.zzdoh.zzxd().zzxy());
        zzus.zza(this.zzdoh.zzxe().zzzc());
        zzd(zzus);
        return zzus;
    }
}
