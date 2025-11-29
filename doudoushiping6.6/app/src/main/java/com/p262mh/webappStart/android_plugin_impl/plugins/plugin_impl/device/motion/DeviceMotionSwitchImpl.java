package com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.device.motion;

import android.util.Log;
import com.gen.p172mh.webapps.Plugin;
import com.gen.p172mh.webapps.listener.IWebFragmentController;
import com.p262mh.webappStart.android_plugin_impl.beans.StartDeviceMotionListeningParamsBean;
import com.p262mh.webappStart.android_plugin_impl.callback.JsCallBackKeys;
import com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePairSharePluginImpl;
import com.p262mh.webappStart.util.p268d.C8233a;
import com.umeng.socialize.net.dplus.C16398a;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.device.motion.DeviceMotionSwitchImpl */
/* loaded from: classes4.dex */
public class DeviceMotionSwitchImpl extends BasePairSharePluginImpl {
    private final Map map = new HashMap();

    public DeviceMotionSwitchImpl(Boolean bool) {
        super(bool.booleanValue());
    }

    @Override // com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePluginImpl
    public void action(IWebFragmentController iWebFragmentController, Object obj, Plugin.AbstractC5681b bVar) {
        if (!this.isOn || obj == null) {
            C8233a.m43381a().m43379b();
            responseSuccess(bVar);
        } else if (C8233a.m43381a().m43380a(new C8233a.AbstractC8234a() { // from class: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.device.motion.DeviceMotionSwitchImpl.1
            @Override // com.p262mh.webappStart.util.p268d.C8233a.AbstractC8234a
            public void onSensorValueChanged(float[] fArr, int i) {
                if (DeviceMotionCallBackController.getInstance().isOn()) {
                    DeviceMotionSwitchImpl.this.map.clear();
                    DeviceMotionSwitchImpl.this.map.put("alpha", Float.valueOf(fArr[0]));
                    DeviceMotionSwitchImpl.this.map.put("beta", Float.valueOf(fArr[1]));
                    DeviceMotionSwitchImpl.this.map.put("gamma", Float.valueOf(fArr[2]));
                    DeviceMotionSwitchImpl.this.map.put(C16398a.f51290X, true);
                    DeviceMotionSwitchImpl.this.map.put("complete", true);
                    String str = DeviceMotionSwitchImpl.this.TAG;
                    Log.e(str, "onSensorValueChanged: alpha " + fArr[0]);
                    String str2 = DeviceMotionSwitchImpl.this.TAG;
                    Log.e(str2, "onSensorValueChanged: beta " + fArr[1]);
                    String str3 = DeviceMotionSwitchImpl.this.TAG;
                    Log.e(str3, "onSensorValueChanged: gamma" + fArr[2]);
                    DeviceMotionSwitchImpl.this.executor.executeEvent(JsCallBackKeys.ON_DEVICE, DeviceMotionSwitchImpl.this.map, null);
                }
            }
        }, ((StartDeviceMotionListeningParamsBean) obj).getInterval())) {
            responseSuccess(bVar);
        } else {
            responseFailure(bVar);
        }
    }
}
