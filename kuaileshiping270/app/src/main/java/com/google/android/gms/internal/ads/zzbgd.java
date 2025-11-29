package com.google.android.gms.internal.ads;

import android.os.IInterface;

/* loaded from: classes6.dex */
public final /* synthetic */ class zzbgd implements zzcjb {
    public static final /* synthetic */ zzbgd zza = new zzbgd();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zzcjb
    public final Object zza(Object obj) {
        if (obj == 0) {
            return null;
        }
        IInterface queryLocalInterface = obj.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdLoaderBuilderCreator");
        return queryLocalInterface instanceof zzbhh ? (zzbhh) queryLocalInterface : new zzbhh(obj);
    }
}
