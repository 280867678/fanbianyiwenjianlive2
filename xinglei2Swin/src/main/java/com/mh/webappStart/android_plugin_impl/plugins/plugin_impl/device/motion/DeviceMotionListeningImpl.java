package com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.device.motion;

import com.gen.mh.webapps.Plugin.PluginCallback;
import com.gen.mh.webapps.listener.IWebFragmentController;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePairSharePluginImpl;

public class DeviceMotionListeningImpl extends BasePairSharePluginImpl {
    public DeviceMotionListeningImpl(Boolean bool) {
        super(bool.booleanValue());
    }

    public void action(IWebFragmentController iWebFragmentController, Object obj, PluginCallback pluginCallback) {
        DeviceMotionCallBackController.getInstance().setOn(this.isOn);
        responseSuccess(pluginCallback);
    }
}
