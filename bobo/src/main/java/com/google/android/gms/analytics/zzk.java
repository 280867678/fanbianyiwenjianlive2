package com.google.android.gms.analytics;

import java.util.Iterator;

/* access modifiers changed from: package-private */
public final class zzk implements Runnable {
    private /* synthetic */ zzg zzdqb;
    private /* synthetic */ zzj zzdqc;

    zzk(zzj zzj, zzg zzg) {
        this.zzdqc = zzj;
        this.zzdqb = zzg;
    }

    public final void run() {
        this.zzdqb.zzuy().zza(this.zzdqb);
        Iterator it2 = this.zzdqc.zzdpw.iterator();
        while (it2.hasNext()) {
            it2.next();
        }
        zzj zzj = this.zzdqc;
        zzj.zzb((zzj) this.zzdqb);
    }
}
