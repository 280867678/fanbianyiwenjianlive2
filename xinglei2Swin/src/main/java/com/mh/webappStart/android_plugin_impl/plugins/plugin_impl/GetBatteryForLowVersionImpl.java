package com.mh.webappStart.android_plugin_impl.plugins.plugin_impl;

import android.content.IntentFilter;
import android.util.Log;
import com.gen.mh.webapps.Plugin.PluginCallback;
import com.gen.mh.webapps.listener.IWebFragmentController;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePluginImpl;
import com.shuyu.gsyvideoplayer.model.PlayRecord;
import java.util.HashMap;

public class GetBatteryForLowVersionImpl extends BasePluginImpl<String> {
    public void action(IWebFragmentController iWebFragmentController, String str, PluginCallback pluginCallback) {
        iWebFragmentController = iWebFragmentController.getContext().registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        int intExtra = iWebFragmentController.getIntExtra("plugged", -1);
        boolean z = true;
        Boolean valueOf = Boolean.valueOf(true);
        if (intExtra == 0) {
            z = false;
        }
        String str2 = "level";
        iWebFragmentController = iWebFragmentController.getIntExtra(str2, -1);
        str = this.TAG;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("isCharging = ");
        stringBuilder.append(z);
        Log.e(str, stringBuilder.toString());
        str = new HashMap();
        str.put("success", valueOf);
        str.put(PlayRecord.FLOW_TAG_COMPLETE, valueOf);
        str.put(str2, Integer.valueOf(iWebFragmentController));
        str.put("isCharging", Boolean.valueOf(z));
        pluginCallback.response(str);
    }
}
