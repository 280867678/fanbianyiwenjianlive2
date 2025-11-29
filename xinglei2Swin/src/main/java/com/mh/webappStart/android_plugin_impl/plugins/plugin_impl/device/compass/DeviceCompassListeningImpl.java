package com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.device.compass;

import com.gen.mh.webapps.Plugin.PluginCallback;
import com.gen.mh.webapps.listener.IWebFragmentController;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePairSharePluginImpl;

public class DeviceCompassListeningImpl extends BasePairSharePluginImpl {
    public DeviceCompassListeningImpl(Boolean bool) {
        super(bool.booleanValue());
    }

    public void action(IWebFragmentController iWebFragmentController, Object obj, PluginCallback pluginCallback) {
        DeviceCompassCallBackController.getInstance().setOn(this.isOn);
        responseSuccess(pluginCallback);
    }
}
