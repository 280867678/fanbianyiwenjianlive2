package com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.device.accelerometer;

import com.gen.p172mh.webapps.Plugin;
import com.gen.p172mh.webapps.listener.IWebFragmentController;
import com.gen.p172mh.webapps.utils.Logger;
import com.p262mh.webappStart.android_plugin_impl.beans.StartDeviceAccelerometerParamsBean;
import com.p262mh.webappStart.android_plugin_impl.callback.JsCallBackKeys;
import com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePairSharePluginImpl;
import com.p262mh.webappStart.util.p268d.p269a.C8235a;
import com.umeng.socialize.net.dplus.C16398a;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.device.accelerometer.DeviceAccelerometerSwitchImpl */
/* loaded from: classes4.dex */
public class DeviceAccelerometerSwitchImpl extends BasePairSharePluginImpl {
    private final Map map = new HashMap();

    public DeviceAccelerometerSwitchImpl(Boolean bool) {
        super(bool.booleanValue());
    }

    @Override // com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePluginImpl
    public void action(IWebFragmentController iWebFragmentController, Object obj, Plugin.AbstractC5681b bVar) {
        if (!this.isOn || obj == null) {
            C8235a.m43378a().m43376b();
            responseSuccess(bVar);
        } else if (C8235a.m43378a().m43377a(new C8235a.AbstractC8236a() { // from class: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.device.accelerometer.DeviceAccelerometerSwitchImpl.1
            @Override // com.p262mh.webappStart.util.p268d.p269a.C8235a.AbstractC8236a
            public void onSensorValueChanged(float[] fArr) {
                if (DeviceAccelerometerCallBackController.getInstance().isOn()) {
                    DeviceAccelerometerSwitchImpl.this.map.clear();
                    DeviceAccelerometerSwitchImpl.this.map.put("x", Float.valueOf(fArr[0] / (-10.0f)));
                    DeviceAccelerometerSwitchImpl.this.map.put("y", Float.valueOf(fArr[1] / (-10.0f)));
                    DeviceAccelerometerSwitchImpl.this.map.put("z", Float.valueOf(fArr[2] / (-10.0f)));
                    DeviceAccelerometerSwitchImpl.this.map.put(C16398a.f51290X, true);
                    DeviceAccelerometerSwitchImpl.this.map.put("complete", true);
                    String str = DeviceAccelerometerSwitchImpl.this.TAG;
                    Logger.m51440i(str, "onSensorValueChanged: x " + fArr[0]);
                    String str2 = DeviceAccelerometerSwitchImpl.this.TAG;
                    Logger.m51440i(str2, "onSensorValueChanged: y " + fArr[1]);
                    String str3 = DeviceAccelerometerSwitchImpl.this.TAG;
                    Logger.m51440i(str3, "onSensorValueChanged: z " + fArr[2]);
                    DeviceAccelerometerSwitchImpl.this.executor.executeEvent(JsCallBackKeys.ON_ACCE_LEROMETER, DeviceAccelerometerSwitchImpl.this.map, null);
                }
            }
        }, ((StartDeviceAccelerometerParamsBean) obj).getInterval())) {
            responseSuccess(bVar);
        } else {
            responseFailure(bVar);
        }
    }
}
