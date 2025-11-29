package com.efs.sdk.base.core.controller.p302a;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.efs.sdk.base.core.config.C4089b;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.core.util.NetworkUtil;
import com.efs.sdk.base.core.util.p307a.C4122d;

/* renamed from: com.efs.sdk.base.core.controller.a.a */
/* loaded from: classes.dex */
public final class RunnableC4092a extends BroadcastReceiver implements Runnable {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        C4122d.m12550a(this);
    }

    @Override // java.lang.Runnable
    public final void run() {
        C4089b c4089b;
        c4089b = C4089b.C4090a.f15237a;
        String networkType = NetworkUtil.getNetworkType(ControllerCenter.getGlobalEnvStruct().mAppContext);
        Log.m12563w("efs.info.manager", "network change: ".concat(String.valueOf(networkType)));
        c4089b.f15235a.m12642a("net", networkType);
    }
}
