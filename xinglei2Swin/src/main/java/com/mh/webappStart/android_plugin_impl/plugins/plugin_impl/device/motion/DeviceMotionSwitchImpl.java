package com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.device.motion;

import android.util.Log;
import com.gen.mh.webapps.Plugin.PluginCallback;
import com.gen.mh.webapps.listener.IWebFragmentController;
import com.mh.webappStart.android_plugin_impl.beans.StartDeviceMotionListeningParamsBean;
import com.mh.webappStart.android_plugin_impl.callback.JsCallBackKeys;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePairSharePluginImpl;
import com.mh.webappStart.util.sensor.OrientationSensorManager;
import com.mh.webappStart.util.sensor.OrientationSensorManager.OrientationSensorEventValueListener;
import com.shuyu.gsyvideoplayer.model.PlayRecord;
import java.util.HashMap;
import java.util.Map;

public class DeviceMotionSwitchImpl extends BasePairSharePluginImpl {
    private final Map map = new HashMap();

    public DeviceMotionSwitchImpl(Boolean bool) {
        super(bool.booleanValue());
    }

    public void action(IWebFragmentController iWebFragmentController, Object obj, PluginCallback pluginCallback) {
        if (this.isOn == null || obj == null) {
            OrientationSensorManager.getInstance().stopListen();
            responseSuccess(pluginCallback);
        } else if (OrientationSensorManager.getInstance().startListen(new OrientationSensorEventValueListener() {
            public void onSensorValueChanged(float[] fArr, int i) {
                if (DeviceMotionCallBackController.getInstance().isOn() != 0) {
                    DeviceMotionSwitchImpl.this.map.clear();
                    DeviceMotionSwitchImpl.this.map.put("alpha", Float.valueOf(fArr[0]));
                    DeviceMotionSwitchImpl.this.map.put("beta", Float.valueOf(fArr[1]));
                    DeviceMotionSwitchImpl.this.map.put("gamma", Float.valueOf(fArr[2]));
                    DeviceMotionSwitchImpl.this.map.put("success", Boolean.valueOf(true));
                    DeviceMotionSwitchImpl.this.map.put(PlayRecord.FLOW_TAG_COMPLETE, Boolean.valueOf(true));
                    i = DeviceMotionSwitchImpl.this.TAG;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("onSensorValueChanged: alpha ");
                    stringBuilder.append(fArr[0]);
                    Log.e(i, stringBuilder.toString());
                    i = DeviceMotionSwitchImpl.this.TAG;
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("onSensorValueChanged: beta ");
                    stringBuilder2.append(fArr[1]);
                    Log.e(i, stringBuilder2.toString());
                    i = DeviceMotionSwitchImpl.this.TAG;
                    stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("onSensorValueChanged: gamma");
                    stringBuilder2.append(fArr[2]);
                    Log.e(i, stringBuilder2.toString());
                    DeviceMotionSwitchImpl.this.executor.executeEvent(JsCallBackKeys.ON_DEVICE, DeviceMotionSwitchImpl.this.map, null);
                }
            }
        }, ((StartDeviceMotionListeningParamsBean) obj).getInterval()) != null) {
            responseSuccess(pluginCallback);
        } else {
            responseFailure(pluginCallback);
        }
    }
}
