package com.google.android.gms.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.internal.zzan;

public final class zzcxm extends zzeu implements zzcxl {
    zzcxm(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.signin.internal.ISignInService");
    }

    @Override // com.google.android.gms.internal.zzcxl
    public final void zza(zzan zzan, int i, boolean z) throws RemoteException {
        Parcel zzbe = zzbe();
        zzew.zza(zzbe, zzan);
        zzbe.writeInt(i);
        zzew.zza(zzbe, z);
        zzb(9, zzbe);
    }

    @Override // com.google.android.gms.internal.zzcxl
    public final void zza(zzcxo zzcxo, zzcxj zzcxj) throws RemoteException {
        Parcel zzbe = zzbe();
        zzew.zza(zzbe, zzcxo);
        zzew.zza(zzbe, zzcxj);
        zzb(12, zzbe);
    }

    @Override // com.google.android.gms.internal.zzcxl
    public final void zzeh(int i) throws RemoteException {
        Parcel zzbe = zzbe();
        zzbe.writeInt(i);
        zzb(7, zzbe);
    }
}
