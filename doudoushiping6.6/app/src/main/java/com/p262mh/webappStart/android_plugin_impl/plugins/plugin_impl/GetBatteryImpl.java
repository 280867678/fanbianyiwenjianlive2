package com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl;

import android.os.BatteryManager;
import android.os.Build;
import android.util.Log;
import com.gen.p172mh.webapp_extensions.WebApplication;
import com.gen.p172mh.webapps.Plugin;
import com.gen.p172mh.webapps.listener.IWebFragmentController;
import com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePluginImpl;
import com.umeng.socialize.net.dplus.C16398a;
import java.util.HashMap;

@Deprecated
/* renamed from: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.GetBatteryImpl */
/* loaded from: classes4.dex */
public class GetBatteryImpl extends BasePluginImpl<String> {
    public void action(IWebFragmentController iWebFragmentController, String str, Plugin.AbstractC5681b bVar) {
        BatteryManager batteryManager = (BatteryManager) WebApplication.getInstance().getApplication().getSystemService("batterymanager");
        if (Build.VERSION.SDK_INT >= 23) {
            String str2 = this.TAG;
            Log.e(str2, "process: batteryManager" + batteryManager.isCharging());
            String str3 = this.TAG;
            Log.e(str3, "process: batteryManagerstatus");
            String str4 = this.TAG;
            Log.e(str4, "process: batteryManager2");
            String str5 = this.TAG;
            Log.e(str5, "process: batteryManager5");
        }
        int intProperty = batteryManager.getIntProperty(4);
        boolean z = false;
        if (Build.VERSION.SDK_INT >= 23) {
            z = batteryManager.isCharging();
        }
        HashMap hashMap = new HashMap();
        hashMap.put(C16398a.f51290X, true);
        hashMap.put("complete", true);
        hashMap.put("level", Integer.valueOf(intProperty));
        hashMap.put("isCharging", Boolean.valueOf(z));
        bVar.response(hashMap);
    }
}
