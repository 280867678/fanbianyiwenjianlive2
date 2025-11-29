package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes6.dex */
public final class zzcfh extends zzaoj implements IInterface {
    public zzcfh(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.rewarded.client.IRewardedAdSkuListener");
    }

    public final void zze(zzcew zzcewVar, String str, String str2) throws RemoteException {
        Parcel zza = zza();
        zzaol.zzf(zza, zzcewVar);
        zza.writeString(str);
        zza.writeString(str2);
        zzbt(2, zza);
    }
}
