package com.p048mh.webappStart.android_plugin_impl.plugins.plugin_impl.device.motion;

import com.gen.p031mh.webapps.Plugin;
import com.gen.p031mh.webapps.listener.IWebFragmentController;
import com.p048mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePairSharePluginImpl;

/* renamed from: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.device.motion.DeviceMotionListeningImpl */
/* loaded from: classes8.dex */
public class DeviceMotionListeningImpl extends BasePairSharePluginImpl {
    public DeviceMotionListeningImpl(Boolean bool) {
        super(bool.booleanValue());
    }

    @Override // com.p048mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePluginImpl
    public void action(IWebFragmentController iWebFragmentController, Object obj, Plugin.PluginCallback pluginCallback) {
        DeviceMotionCallBackController.getInstance().setOn(this.isOn);
        responseSuccess(pluginCallback);
    }
}
