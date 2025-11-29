package com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.device.accelerometer;

import com.gen.mh.webapps.Plugin.PluginCallback;
import com.gen.mh.webapps.listener.IWebFragmentController;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePairSharePluginImpl;

public class DeviceAccelerometerListeningImpl extends BasePairSharePluginImpl {
    public DeviceAccelerometerListeningImpl(Boolean bool) {
        super(bool.booleanValue());
    }

    public void action(IWebFragmentController iWebFragmentController, Object obj, PluginCallback pluginCallback) {
        DeviceAccelerometerCallBackController.getInstance().setOn(this.isOn);
        responseSuccess(pluginCallback);
    }
}
