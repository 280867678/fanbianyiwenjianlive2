package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;

/* loaded from: classes6.dex */
public abstract class zzbhn extends zzaok implements zzbho {
    public static zzbho zzb(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdMetadataListener");
        return queryLocalInterface instanceof zzbho ? (zzbho) queryLocalInterface : new zzbhm(iBinder);
    }
}
