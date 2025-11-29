package com.google.android.gms.internal.ads;

import android.os.IInterface;

/* loaded from: classes6.dex */
public final /* synthetic */ class zzbgf implements zzcjb {
    public static final /* synthetic */ zzbgf zza = new zzbgf();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zzcjb
    public final Object zza(Object obj) {
        if (obj == 0) {
            return null;
        }
        IInterface queryLocalInterface = obj.queryLocalInterface("com.google.android.gms.ads.internal.client.IMobileAdsSettingManagerCreator");
        return queryLocalInterface instanceof zzbic ? (zzbic) queryLocalInterface : new zzbic(obj);
    }
}
