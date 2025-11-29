package com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.device.wifi;

import android.content.IntentFilter;
import com.gen.mh.webapps.Plugin.PluginCallback;
import com.gen.mh.webapps.listener.IWebFragmentController;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.WxAPIConfig.WiFi;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePluginImpl;
import java.util.HashMap;
import java.util.Map;

public class OnWifiConnectedImpl extends BasePluginImpl<String> {
    private final Map map = new HashMap();

    public void action(IWebFragmentController iWebFragmentController, String str, PluginCallback pluginCallback) throws Exception {
        WiFi.isOnWifiConnectedCalled = true;
        str = new IntentFilter();
        str.addAction("android.net.wifi.STATE_CHANGE");
        str.addAction("android.net.wifi.WIFI_STATE_CHANGED");
        str.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        iWebFragmentController.getContext().registerReceiver(new OnWifiConnectedImpl$WifiReceiver(this), str);
        responseSuccess(pluginCallback);
    }
}
