package com.p048mh.webappStart.android_plugin_impl.plugins.plugin_impl;

import android.os.BatteryManager;
import android.os.Build;
import android.util.Log;
import com.gen.p031mh.webapp_extensions.WebApplication;
import com.gen.p031mh.webapps.Plugin;
import com.gen.p031mh.webapps.listener.IWebFragmentController;
import com.p048mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePluginImpl;
import com.shuyu.gsyvideoplayer.model.PlayRecord;
import java.util.HashMap;

@Deprecated
/* renamed from: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.GetBatteryImpl */
/* loaded from: classes8.dex */
public class GetBatteryImpl extends BasePluginImpl<String> {
    public void action(IWebFragmentController iWebFragmentController, String str, Plugin.PluginCallback pluginCallback) {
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
        hashMap.put("success", true);
        hashMap.put(PlayRecord.FLOW_TAG_COMPLETE, true);
        hashMap.put("level", Integer.valueOf(intProperty));
        hashMap.put("isCharging", Boolean.valueOf(z));
        pluginCallback.response(hashMap);
    }
}
