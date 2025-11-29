package com.google.android.gms.common.api.internal;

import android.os.DeadObjectException;
import android.os.RemoteException;
import android.support.annotation.NonNull;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

public final class zze<TResult> extends zza {
    private final TaskCompletionSource<TResult> zzedx;
    private final zzdd<Api.zzb, TResult> zzfns;
    private final zzcz zzfnt;

    public zze(int i, zzdd<Api.zzb, TResult> zzdd, TaskCompletionSource<TResult> taskCompletionSource, zzcz zzcz) {
        super(i);
        this.zzedx = taskCompletionSource;
        this.zzfns = zzdd;
        this.zzfnt = zzcz;
    }

    @Override // com.google.android.gms.common.api.internal.zza
    public final void zza(@NonNull zzae zzae, boolean z) {
        zzae.zza(this.zzedx, z);
    }

    @Override // com.google.android.gms.common.api.internal.zza
    public final void zza(zzbo<?> zzbo) throws DeadObjectException {
        try {
            this.zzfns.zza(zzbo.zzahp(), this.zzedx);
        } catch (DeadObjectException e) {
            throw e;
        } catch (RemoteException e2) {
            zzs(zza.zza(e2));
        }
    }

    @Override // com.google.android.gms.common.api.internal.zza
    public final void zzs(@NonNull Status status) {
        this.zzedx.trySetException(this.zzfnt.zzt(status));
    }
}
