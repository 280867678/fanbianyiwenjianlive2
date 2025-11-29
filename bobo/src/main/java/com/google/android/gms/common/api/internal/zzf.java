package com.google.android.gms.common.api.internal;

import android.os.RemoteException;
import android.support.annotation.NonNull;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

public final class zzf extends zzb<Boolean> {
    private zzck<?> zzfnu;

    public zzf(zzck<?> zzck, TaskCompletionSource<Boolean> taskCompletionSource) {
        super(4, taskCompletionSource);
        this.zzfnu = zzck;
    }

    @Override // com.google.android.gms.common.api.internal.zza, com.google.android.gms.common.api.internal.zzb
    public final /* bridge */ /* synthetic */ void zza(@NonNull zzae zzae, boolean z) {
    }

    @Override // com.google.android.gms.common.api.internal.zzb
    public final void zzb(zzbo<?> zzbo) throws RemoteException {
        zzcr remove = zzbo.zzaiy().remove(this.zzfnu);
        if (remove != null) {
            remove.zzfnr.zzc(zzbo.zzahp(), this.zzedx);
            remove.zzfnq.zzajp();
            return;
        }
        this.zzedx.trySetResult(false);
    }

    @Override // com.google.android.gms.common.api.internal.zza, com.google.android.gms.common.api.internal.zzb
    public final /* bridge */ /* synthetic */ void zzs(@NonNull Status status) {
        super.zzs(status);
    }
}
