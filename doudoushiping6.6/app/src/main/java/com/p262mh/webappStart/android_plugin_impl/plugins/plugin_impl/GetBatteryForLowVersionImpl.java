package com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl;

import android.content.Intent;
import android.content.IntentFilter;
import android.util.Log;
import com.gen.p172mh.webapps.Plugin;
import com.gen.p172mh.webapps.listener.IWebFragmentController;
import com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePluginImpl;
import com.umeng.socialize.net.dplus.C16398a;
import java.util.HashMap;

/* renamed from: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.GetBatteryForLowVersionImpl */
/* loaded from: classes4.dex */
public class GetBatteryForLowVersionImpl extends BasePluginImpl<String> {
    public void action(IWebFragmentController iWebFragmentController, String str, Plugin.AbstractC5681b bVar) {
        Intent registerReceiver = iWebFragmentController.getContext().registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        boolean z = true;
        if (registerReceiver.getIntExtra("plugged", -1) == 0) {
            z = false;
        }
        int intExtra = registerReceiver.getIntExtra("level", -1);
        String str2 = this.TAG;
        Log.e(str2, "isCharging = " + z);
        HashMap hashMap = new HashMap();
        hashMap.put(C16398a.f51290X, true);
        hashMap.put("complete", true);
        hashMap.put("level", Integer.valueOf(intExtra));
        hashMap.put("isCharging", Boolean.valueOf(z));
        bVar.response(hashMap);
    }
}
