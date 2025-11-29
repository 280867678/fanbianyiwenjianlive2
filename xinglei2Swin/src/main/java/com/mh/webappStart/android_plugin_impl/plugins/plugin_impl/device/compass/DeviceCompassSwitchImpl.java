package com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.device.compass;

import com.gen.mh.webapps.Plugin.PluginCallback;
import com.gen.mh.webapps.listener.IWebFragmentController;
import com.gen.mh.webapps.utils.Logger;
import com.mh.webappStart.android_plugin_impl.callback.JsCallBackKeys;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePairSharePluginImpl;
import com.mh.webappStart.util.sensor.SensorUtil;
import com.mh.webappStart.util.sensor.compass.CompassManager;
import com.mh.webappStart.util.sensor.compass.CompassManager.CompassEventValueListener;
import com.shuyu.gsyvideoplayer.model.PlayRecord;
import java.util.HashMap;
import java.util.Map;

public class DeviceCompassSwitchImpl extends BasePairSharePluginImpl {
    private final Map map = new HashMap();

    public DeviceCompassSwitchImpl(Boolean bool) {
        super(bool.booleanValue());
    }

    public void action(IWebFragmentController iWebFragmentController, Object obj, PluginCallback pluginCallback) {
        if (this.isOn == null) {
            CompassManager.getInstance().stopListen();
            responseSuccess(pluginCallback);
        } else if (CompassManager.getInstance().startListen(new CompassEventValueListener() {
            public void onSensorValueChanged(float f, int i) {
                if (DeviceCompassCallBackController.getInstance().isOn()) {
                    DeviceCompassSwitchImpl.this.map.clear();
                    DeviceCompassSwitchImpl.this.map.put("direction", Float.valueOf(f));
                    DeviceCompassSwitchImpl.this.map.put("accuracy", SensorUtil.getAccuracyEnumString(i));
                    DeviceCompassSwitchImpl.this.map.put("success", Boolean.valueOf(true));
                    DeviceCompassSwitchImpl.this.map.put(PlayRecord.FLOW_TAG_COMPLETE, Boolean.valueOf(true));
                    String access$100 = DeviceCompassSwitchImpl.this.TAG;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("onSensorValueChanged: direction ");
                    stringBuilder.append(f);
                    stringBuilder.append(",accuracy = ");
                    stringBuilder.append(SensorUtil.getAccuracyEnumString(i));
                    Logger.i(access$100, stringBuilder.toString());
                    DeviceCompassSwitchImpl.this.executor.executeEvent(JsCallBackKeys.ON_COMPASS, DeviceCompassSwitchImpl.this.map, null);
                }
            }
        }, null) != null) {
            responseSuccess(pluginCallback);
        } else {
            responseFailure(pluginCallback);
        }
    }
}
