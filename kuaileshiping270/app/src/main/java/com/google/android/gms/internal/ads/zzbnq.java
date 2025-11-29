package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes6.dex */
public final class zzbnq extends zzaoj implements IInterface {
    public zzbnq(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.flags.IFlagRetrieverSupplierProxy");
    }

    public final void zze(zzcda zzcdaVar) throws RemoteException {
        Parcel zza = zza();
        zzaol.zzf(zza, zzcdaVar);
        zzbt(1, zza);
    }
}
