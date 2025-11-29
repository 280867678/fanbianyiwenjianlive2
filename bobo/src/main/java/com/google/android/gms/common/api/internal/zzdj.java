package com.google.android.gms.common.api.internal;

import android.os.IBinder;
import android.os.RemoteException;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.zze;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;

public final class zzdj {
    public static final Status zzfvg = new Status(8, "The connection to Google Play services was lost");
    private static final BasePendingResult<?>[] zzfvh = new BasePendingResult[0];
    private final Map<Api.zzc<?>, Api.zze> zzfsb;
    final Set<BasePendingResult<?>> zzfvi = Collections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap()));
    private final zzdm zzfvj = new zzdk(this);

    public zzdj(Map<Api.zzc<?>, Api.zze> map) {
        this.zzfsb = map;
    }

    public final void release() {
        BasePendingResult[] basePendingResultArr = (BasePendingResult[]) this.zzfvi.toArray(zzfvh);
        for (BasePendingResult basePendingResult : basePendingResultArr) {
            zze zze = null;
            basePendingResult.zza((zzdm) null);
            if (basePendingResult.zzagv() != null) {
                basePendingResult.setResultCallback(null);
                IBinder zzagh = this.zzfsb.get(((zzm) basePendingResult).zzagf()).zzagh();
                if (basePendingResult.isReady()) {
                    basePendingResult.zza(new zzdl(basePendingResult, null, zzagh, null));
                } else {
                    if (zzagh == null || !zzagh.isBinderAlive()) {
                        basePendingResult.zza((zzdm) null);
                    } else {
                        zzdl zzdl = new zzdl(basePendingResult, null, zzagh, null);
                        basePendingResult.zza(zzdl);
                        try {
                            zzagh.linkToDeath(zzdl, 0);
                        } catch (RemoteException unused) {
                        }
                    }
                    basePendingResult.cancel();
                    zze.remove(basePendingResult.zzagv().intValue());
                }
            } else if (!basePendingResult.zzahh()) {
            }
            this.zzfvi.remove(basePendingResult);
        }
    }

    public final void zzaju() {
        for (BasePendingResult basePendingResult : (BasePendingResult[]) this.zzfvi.toArray(zzfvh)) {
            basePendingResult.zzv(zzfvg);
        }
    }

    /* access modifiers changed from: package-private */
    public final void zzb(BasePendingResult<? extends Result> basePendingResult) {
        this.zzfvi.add(basePendingResult);
        basePendingResult.zza(this.zzfvj);
    }
}
