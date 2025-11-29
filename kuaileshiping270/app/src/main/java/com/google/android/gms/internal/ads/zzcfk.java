package com.google.android.gms.internal.ads;

import android.os.IInterface;

/* loaded from: classes6.dex */
public final /* synthetic */ class zzcfk implements zzcjb {
    public static final /* synthetic */ zzcfk zza = new zzcfk();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zzcjb
    public final Object zza(Object obj) {
        if (obj == 0) {
            return null;
        }
        IInterface queryLocalInterface = obj.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardedAdCreator");
        return queryLocalInterface instanceof zzcfd ? (zzcfd) queryLocalInterface : new zzcfd(obj);
    }
}
