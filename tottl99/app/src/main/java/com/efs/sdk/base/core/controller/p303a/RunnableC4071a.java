package com.efs.sdk.base.core.controller.p303a;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.efs.sdk.base.core.config.C4068b;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.core.util.NetworkUtil;
import com.efs.sdk.base.core.util.p308a.C4101d;

/* renamed from: com.efs.sdk.base.core.controller.a.a */
/* loaded from: classes.dex */
public final class RunnableC4071a extends BroadcastReceiver implements Runnable {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        C4101d.m17886a(this);
    }

    @Override // java.lang.Runnable
    public final void run() {
        C4068b c4068b;
        c4068b = C4068b.C4069a.f15226a;
        String networkType = NetworkUtil.getNetworkType(ControllerCenter.getGlobalEnvStruct().mAppContext);
        Log.m17872w("efs.info.manager", "network change: ".concat(String.valueOf(networkType)));
        c4068b.f15224a.mo14462a("net", networkType);
    }
}
