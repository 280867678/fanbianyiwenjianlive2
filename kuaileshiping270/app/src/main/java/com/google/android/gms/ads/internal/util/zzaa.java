package com.google.android.gms.ads.internal.util;

import android.annotation.TargetApi;
import android.content.Context;
import android.telephony.TelephonyManager;
import com.bumptech.glide.manager.DefaultConnectivityMonitorFactory;
import com.google.android.gms.ads.internal.zzt;

@TargetApi(26)
/* loaded from: classes6.dex */
public class zzaa extends zzz {
    @Override // com.google.android.gms.ads.internal.util.zzae
    public final int zzq(Context context, TelephonyManager telephonyManager) {
        zzt.zzp();
        return (!zzt.zzF(context, DefaultConnectivityMonitorFactory.NETWORK_PERMISSION) || !telephonyManager.isDataEnabled()) ? 1 : 2;
    }
}
