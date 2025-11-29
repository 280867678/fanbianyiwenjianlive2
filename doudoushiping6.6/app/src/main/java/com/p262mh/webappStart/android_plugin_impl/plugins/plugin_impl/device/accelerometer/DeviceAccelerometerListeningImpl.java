package com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.device.accelerometer;

import com.gen.p172mh.webapps.Plugin;
import com.gen.p172mh.webapps.listener.IWebFragmentController;
import com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePairSharePluginImpl;

/* renamed from: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.device.accelerometer.DeviceAccelerometerListeningImpl */
/* loaded from: classes4.dex */
public class DeviceAccelerometerListeningImpl extends BasePairSharePluginImpl {
    public DeviceAccelerometerListeningImpl(Boolean bool) {
        super(bool.booleanValue());
    }

    @Override // com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePluginImpl
    public void action(IWebFragmentController iWebFragmentController, Object obj, Plugin.AbstractC5681b bVar) {
        DeviceAccelerometerCallBackController.getInstance().setOn(this.isOn);
        responseSuccess(bVar);
    }
}
