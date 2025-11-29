package com.p048mh.webappStart.android_plugin_impl.plugins.plugin_impl.device.compass;

import com.gen.p031mh.webapps.Plugin;
import com.gen.p031mh.webapps.listener.IWebFragmentController;
import com.gen.p031mh.webapps.utils.Logger;
import com.p048mh.webappStart.android_plugin_impl.callback.JsCallBackKeys;
import com.p048mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePairSharePluginImpl;
import com.p048mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePluginImpl;
import com.p048mh.webappStart.util.sensor.SensorUtil;
import com.p048mh.webappStart.util.sensor.compass.CompassManager;
import com.shuyu.gsyvideoplayer.model.PlayRecord;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.device.compass.DeviceCompassSwitchImpl */
/* loaded from: classes8.dex */
public class DeviceCompassSwitchImpl extends BasePairSharePluginImpl {
    private final Map map = new HashMap();

    public DeviceCompassSwitchImpl(Boolean bool) {
        super(bool.booleanValue());
    }

    @Override // com.p048mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePluginImpl
    public void action(IWebFragmentController iWebFragmentController, Object obj, Plugin.PluginCallback pluginCallback) {
        if (!this.isOn) {
            CompassManager.getInstance().stopListen();
            responseSuccess(pluginCallback);
        } else if (CompassManager.getInstance().startListen(new CompassManager.CompassEventValueListener() { // from class: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.device.compass.DeviceCompassSwitchImpl.1
            @Override // com.p048mh.webappStart.util.sensor.compass.CompassManager.CompassEventValueListener
            public void onSensorValueChanged(float f, int i) {
                if (DeviceCompassCallBackController.getInstance().isOn()) {
                    DeviceCompassSwitchImpl.this.map.clear();
                    DeviceCompassSwitchImpl.this.map.put("direction", Float.valueOf(f));
                    DeviceCompassSwitchImpl.this.map.put("accuracy", SensorUtil.getAccuracyEnumString(i));
                    DeviceCompassSwitchImpl.this.map.put("success", true);
                    DeviceCompassSwitchImpl.this.map.put(PlayRecord.FLOW_TAG_COMPLETE, true);
                    String str = ((BasePluginImpl) DeviceCompassSwitchImpl.this).TAG;
                    Logger.m1660i(str, "onSensorValueChanged: direction " + f + ",accuracy = " + SensorUtil.getAccuracyEnumString(i));
                    ((BasePluginImpl) DeviceCompassSwitchImpl.this).executor.executeEvent(JsCallBackKeys.ON_COMPASS, DeviceCompassSwitchImpl.this.map, null);
                }
            }
        }, null)) {
            responseSuccess(pluginCallback);
        } else {
            responseFailure(pluginCallback);
        }
    }
}
