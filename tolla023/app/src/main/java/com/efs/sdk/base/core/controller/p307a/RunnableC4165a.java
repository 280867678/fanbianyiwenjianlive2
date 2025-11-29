package com.efs.sdk.base.core.controller.p307a;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.efs.sdk.base.core.config.C4162b;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.core.util.NetworkUtil;
import com.efs.sdk.base.core.util.p312a.C4195d;

/* renamed from: com.efs.sdk.base.core.controller.a.a */
/* loaded from: classes.dex */
public final class RunnableC4165a extends BroadcastReceiver implements Runnable {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        C4195d.m13461a(this);
    }

    @Override // java.lang.Runnable
    public final void run() {
        C4162b c4162b;
        c4162b = C4162b.C4163a.f15410a;
        String networkType = NetworkUtil.getNetworkType(ControllerCenter.getGlobalEnvStruct().mAppContext);
        Log.m13474w("efs.info.manager", "network change: ".concat(String.valueOf(networkType)));
        c4162b.f15408a.m13553a("net", networkType);
    }
}
