package com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.device.accelerometer;

import com.gen.mh.webapps.Plugin.PluginCallback;
import com.gen.mh.webapps.listener.IWebFragmentController;
import com.gen.mh.webapps.utils.Logger;
import com.mh.webappStart.android_plugin_impl.beans.StartDeviceAccelerometerParamsBean;
import com.mh.webappStart.android_plugin_impl.callback.JsCallBackKeys;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePairSharePluginImpl;
import com.mh.webappStart.util.sensor.accelerometer.AccelerometerSensorManager;
import com.mh.webappStart.util.sensor.accelerometer.AccelerometerSensorManager.AccelerometerSensorEventValueListener;
import com.shuyu.gsyvideoplayer.model.PlayRecord;
import java.util.HashMap;
import java.util.Map;
import org.apache.commons.compress.compressors.CompressorStreamFactory;

public class DeviceAccelerometerSwitchImpl extends BasePairSharePluginImpl {
    private final Map map = new HashMap();

    public DeviceAccelerometerSwitchImpl(Boolean bool) {
        super(bool.booleanValue());
    }

    public void action(IWebFragmentController iWebFragmentController, Object obj, PluginCallback pluginCallback) {
        if (this.isOn == null || obj == null) {
            AccelerometerSensorManager.getInstance().stopListen();
            responseSuccess(pluginCallback);
        } else if (AccelerometerSensorManager.getInstance().startListen(new AccelerometerSensorEventValueListener() {
            public void onSensorValueChanged(float[] fArr) {
                if (DeviceAccelerometerCallBackController.getInstance().isOn()) {
                    DeviceAccelerometerSwitchImpl.this.map.clear();
                    DeviceAccelerometerSwitchImpl.this.map.put("x", Float.valueOf(fArr[0] / -10.0f));
                    DeviceAccelerometerSwitchImpl.this.map.put("y", Float.valueOf(fArr[1] / -10.0f));
                    DeviceAccelerometerSwitchImpl.this.map.put(CompressorStreamFactory.Z, Float.valueOf(fArr[2] / -10.0f));
                    DeviceAccelerometerSwitchImpl.this.map.put("success", Boolean.valueOf(true));
                    DeviceAccelerometerSwitchImpl.this.map.put(PlayRecord.FLOW_TAG_COMPLETE, Boolean.valueOf(true));
                    String access$100 = DeviceAccelerometerSwitchImpl.this.TAG;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("onSensorValueChanged: x ");
                    stringBuilder.append(fArr[0]);
                    Logger.i(access$100, stringBuilder.toString());
                    access$100 = DeviceAccelerometerSwitchImpl.this.TAG;
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("onSensorValueChanged: y ");
                    stringBuilder2.append(fArr[1]);
                    Logger.i(access$100, stringBuilder2.toString());
                    access$100 = DeviceAccelerometerSwitchImpl.this.TAG;
                    stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("onSensorValueChanged: z ");
                    stringBuilder2.append(fArr[2]);
                    Logger.i(access$100, stringBuilder2.toString());
                    DeviceAccelerometerSwitchImpl.this.executor.executeEvent(JsCallBackKeys.ON_ACCE_LEROMETER, DeviceAccelerometerSwitchImpl.this.map, null);
                }
            }
        }, ((StartDeviceAccelerometerParamsBean) obj).getInterval()) != null) {
            responseSuccess(pluginCallback);
        } else {
            responseFailure(pluginCallback);
        }
    }
}
