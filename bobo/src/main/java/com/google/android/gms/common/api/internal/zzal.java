package com.google.android.gms.common.api.internal;

import android.os.Bundle;
import android.os.DeadObjectException;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.zzbq;
import com.google.android.gms.common.internal.zzbz;

public final class zzal implements zzbh {
    private final zzbi zzfqv;
    private boolean zzfqw = false;

    public zzal(zzbi zzbi) {
        this.zzfqv = zzbi;
    }

    @Override // com.google.android.gms.common.api.internal.zzbh
    public final void begin() {
    }

    @Override // com.google.android.gms.common.api.internal.zzbh
    public final void connect() {
        if (this.zzfqw) {
            this.zzfqw = false;
            this.zzfqv.zza(new zzan(this, this));
        }
    }

    @Override // com.google.android.gms.common.api.internal.zzbh
    public final boolean disconnect() {
        if (this.zzfqw) {
            return false;
        }
        if (this.zzfqv.zzfpi.zzail()) {
            this.zzfqw = true;
            for (zzdg zzdg : this.zzfqv.zzfpi.zzfsg) {
                zzdg.zzajs();
            }
            return false;
        }
        this.zzfqv.zzg(null);
        return true;
    }

    @Override // com.google.android.gms.common.api.internal.zzbh
    public final void onConnected(Bundle bundle) {
    }

    @Override // com.google.android.gms.common.api.internal.zzbh
    public final void onConnectionSuspended(int i) {
        this.zzfqv.zzg(null);
        this.zzfqv.zzfsu.zzf(i, this.zzfqw);
    }

    @Override // com.google.android.gms.common.api.internal.zzbh
    public final void zza(ConnectionResult connectionResult, Api<?> api, boolean z) {
    }

    public final void zzaia() {
        if (this.zzfqw) {
            this.zzfqw = false;
            this.zzfqv.zzfpi.zzfsh.release();
            disconnect();
        }
    }

    @Override // com.google.android.gms.common.api.internal.zzbh
    public final <A extends Api.zzb, R extends Result, T extends zzm<R, A>> T zzd(T t) {
        return (T) zze(t);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: T extends com.google.android.gms.common.api.internal.zzm<? extends com.google.android.gms.common.api.Result, A> */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.common.api.internal.zzbh
    public final <A extends Api.zzb, T extends zzm<? extends Result, A>> T zze(T t) {
        try {
            this.zzfqv.zzfpi.zzfsh.zzb(t);
            zzba zzba = this.zzfqv.zzfpi;
            Api.zze zze = zzba.zzfsb.get(t.zzagf());
            zzbq.checkNotNull(zze, "Appropriate Api was not requested.");
            if (zze.isConnected() || !this.zzfqv.zzfsq.containsKey(t.zzagf())) {
                boolean z = zze instanceof zzbz;
                Api.zzb zzb = zze;
                if (z) {
                    zzb = zzbz.zzals();
                }
                t.zzb(zzb == 1 ? 1 : 0);
                return t;
            }
            t.zzu(new Status(17));
            return t;
        } catch (DeadObjectException unused) {
            this.zzfqv.zza(new zzam(this, this));
        }
    }
}
