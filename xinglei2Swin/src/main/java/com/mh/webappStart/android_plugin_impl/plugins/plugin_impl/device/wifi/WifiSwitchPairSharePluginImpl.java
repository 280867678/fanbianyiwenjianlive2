package com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.device.wifi;

import com.gen.mh.webapps.Plugin.PluginCallback;
import com.gen.mh.webapps.listener.IWebFragmentController;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.WxAPIConfig.WiFi;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePairSharePluginImpl;

public class WifiSwitchPairSharePluginImpl extends BasePairSharePluginImpl {
    public WifiSwitchPairSharePluginImpl(Boolean bool) {
        super(bool.booleanValue());
    }

    public void action(IWebFragmentController iWebFragmentController, Object obj, PluginCallback pluginCallback) throws Exception {
        WiFi.isWifiStartCalled = this.isOn;
        responseSuccess(pluginCallback);
    }
}
