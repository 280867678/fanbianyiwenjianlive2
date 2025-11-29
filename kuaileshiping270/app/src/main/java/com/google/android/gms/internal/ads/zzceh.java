package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes6.dex */
public final class zzceh extends zzaoj implements IInterface {
    public zzceh(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.reward.client.IRewardedAdSkuListener");
    }

    public final void zze(zzceg zzcegVar, String str, String str2) throws RemoteException {
        Parcel zza = zza();
        zzaol.zzf(zza, zzcegVar);
        zza.writeString(str);
        zza.writeString(str2);
        zzbt(2, zza);
    }
}
