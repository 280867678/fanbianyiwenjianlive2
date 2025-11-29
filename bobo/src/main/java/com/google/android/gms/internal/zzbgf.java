package com.google.android.gms.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

public final class zzbgf extends zzeu implements zzbge {
    zzbgf(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.service.ICommonService");
    }

    @Override // com.google.android.gms.internal.zzbge
    public final void zza(zzbgc zzbgc) throws RemoteException {
        Parcel zzbe = zzbe();
        zzew.zza(zzbe, zzbgc);
        zzc(1, zzbe);
    }
}
