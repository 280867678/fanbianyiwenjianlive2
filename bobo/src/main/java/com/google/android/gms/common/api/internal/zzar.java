package com.google.android.gms.common.api.internal;

import android.support.annotation.WorkerThread;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import java.util.Iterator;
import java.util.Map;

final class zzar extends zzay {
    final /* synthetic */ zzao zzfrl;
    private final Map<Api.zze, zzaq> zzfrn;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public zzar(zzao zzao, Map<Api.zze, zzaq> map) {
        super(zzao, null);
        this.zzfrl = zzao;
        this.zzfrn = map;
    }

    @Override // com.google.android.gms.common.api.internal.zzay
    @WorkerThread
    public final void zzaib() {
        boolean z;
        Iterator<Api.zze> it2 = this.zzfrn.keySet().iterator();
        boolean z2 = true;
        int i = 0;
        boolean z3 = false;
        boolean z4 = true;
        while (true) {
            if (!it2.hasNext()) {
                z2 = z3;
                z = false;
                break;
            }
            Api.zze next = it2.next();
            if (!next.zzagg()) {
                z4 = false;
            } else if (!this.zzfrn.get(next).zzfpg) {
                z = true;
                break;
            } else {
                z3 = true;
            }
        }
        if (z2) {
            i = this.zzfrl.zzfqc.isGooglePlayServicesAvailable(this.zzfrl.mContext);
        }
        if (i == 0 || (!z && !z4)) {
            if (this.zzfrl.zzfrf) {
                this.zzfrl.zzfrd.connect();
            }
            for (Api.zze zze : this.zzfrn.keySet()) {
                zzaq zzaq = this.zzfrn.get(zze);
                if (!zze.zzagg() || i == 0) {
                    zze.zza(zzaq);
                } else {
                    this.zzfrl.zzfqv.zza(new zzat(this, this.zzfrl, zzaq));
                }
            }
            return;
        }
        this.zzfrl.zzfqv.zza(new zzas(this, this.zzfrl, new ConnectionResult(i, null)));
    }
}
