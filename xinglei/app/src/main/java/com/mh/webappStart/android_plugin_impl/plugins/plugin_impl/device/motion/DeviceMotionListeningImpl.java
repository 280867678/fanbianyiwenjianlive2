package com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.device.motion;

import com.gen.mh.webapps.Plugin;
import com.gen.mh.webapps.listener.IWebFragmentController;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePairSharePluginImpl;

/* loaded from: classes8.dex */
public class DeviceMotionListeningImpl extends BasePairSharePluginImpl {
    public DeviceMotionListeningImpl(Boolean bool) {
        super(bool.booleanValue());
    }

    @Override // com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePluginImpl
    public void action(IWebFragmentController iWebFragmentController, Object obj, Plugin.PluginCallback pluginCallback) {
        DeviceMotionCallBackController.getInstance().setOn(this.isOn);
        responseSuccess(pluginCallback);
    }
}
