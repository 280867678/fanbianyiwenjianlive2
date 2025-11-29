package com.mh.webappStart.android_plugin_impl.plugins.plugin_impl;

import android.os.BatteryManager;
import android.os.Build.VERSION;
import android.util.Log;
import com.gen.mh.webapp_extensions.WebApplication;
import com.gen.mh.webapps.Plugin.PluginCallback;
import com.gen.mh.webapps.listener.IWebFragmentController;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePluginImpl;
import com.shuyu.gsyvideoplayer.model.PlayRecord;
import java.util.HashMap;

@Deprecated
public class GetBatteryImpl extends BasePluginImpl<String> {
    public void action(IWebFragmentController iWebFragmentController, String str, PluginCallback pluginCallback) {
        BatteryManager batteryManager = (BatteryManager) WebApplication.getInstance().getApplication().getSystemService("batterymanager");
        if (VERSION.SDK_INT >= 23) {
            str = this.TAG;
            StringBuilder stringBuilder = new StringBuilder();
            String str2 = "process: batteryManager";
            stringBuilder.append(str2);
            stringBuilder.append(batteryManager.isCharging());
            Log.e(str, stringBuilder.toString());
            str = this.TAG;
            stringBuilder = new StringBuilder();
            stringBuilder.append(str2);
            stringBuilder.append("status");
            Log.e(str, stringBuilder.toString());
            str = this.TAG;
            stringBuilder = new StringBuilder();
            stringBuilder.append(str2);
            stringBuilder.append(2);
            Log.e(str, stringBuilder.toString());
            str = this.TAG;
            stringBuilder = new StringBuilder();
            stringBuilder.append(str2);
            stringBuilder.append(5);
            Log.e(str, stringBuilder.toString());
        }
        str = batteryManager.getIntProperty(4);
        boolean z = false;
        if (VERSION.SDK_INT >= 23) {
            z = batteryManager.isCharging();
        }
        iWebFragmentController = new HashMap();
        iWebFragmentController.put("success", Boolean.valueOf(true));
        iWebFragmentController.put(PlayRecord.FLOW_TAG_COMPLETE, Boolean.valueOf(true));
        iWebFragmentController.put("level", Integer.valueOf(str));
        iWebFragmentController.put("isCharging", Boolean.valueOf(z));
        pluginCallback.response(iWebFragmentController);
    }
}
