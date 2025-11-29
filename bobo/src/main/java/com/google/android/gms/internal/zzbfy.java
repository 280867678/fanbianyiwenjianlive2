package com.google.android.gms.internal;

import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.zzn;

final class zzbfy extends zzbfs {
    private final zzn<Status> zzgbw;

    public zzbfy(zzn<Status> zzn) {
        this.zzgbw = zzn;
    }

    @Override // com.google.android.gms.internal.zzbfs, com.google.android.gms.internal.zzbgc
    public final void zzci(int i) throws RemoteException {
        this.zzgbw.setResult(new Status(i));
    }
}
