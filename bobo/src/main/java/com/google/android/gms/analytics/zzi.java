package com.google.android.gms.analytics;

import com.google.android.gms.analytics.zzi;
import com.google.android.gms.common.internal.zzbq;
import com.google.android.gms.common.util.zzd;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class zzi<T extends zzi> {
    private final zzj zzdps;
    protected final zzg zzdpt;
    private final List<Object> zzdpu = new ArrayList();

    protected zzi(zzj zzj, zzd zzd) {
        zzbq.checkNotNull(zzj);
        this.zzdps = zzj;
        zzg zzg = new zzg(this, zzd);
        zzg.zzva();
        this.zzdpt = zzg;
    }

    /* access modifiers changed from: protected */
    public void zza(zzg zzg) {
    }

    /* access modifiers changed from: protected */
    public final void zzd(zzg zzg) {
        Iterator<Object> it2 = this.zzdpu.iterator();
        while (it2.hasNext()) {
            it2.next();
        }
    }

    public zzg zzun() {
        zzg zzus = this.zzdpt.zzus();
        zzd(zzus);
        return zzus;
    }

    /* access modifiers changed from: protected */
    public final zzj zzvb() {
        return this.zzdps;
    }
}
