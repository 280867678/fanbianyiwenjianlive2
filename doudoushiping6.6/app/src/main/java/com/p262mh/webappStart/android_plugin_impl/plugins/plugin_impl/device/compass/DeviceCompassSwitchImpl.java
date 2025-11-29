package com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.device.compass;

import com.gen.p172mh.webapps.Plugin;
import com.gen.p172mh.webapps.listener.IWebFragmentController;
import com.gen.p172mh.webapps.utils.Logger;
import com.p262mh.webappStart.android_plugin_impl.callback.JsCallBackKeys;
import com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePairSharePluginImpl;
import com.p262mh.webappStart.util.p268d.C8237b;
import com.p262mh.webappStart.util.p268d.p270b.C8238a;
import com.umeng.socialize.net.dplus.C16398a;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.device.compass.DeviceCompassSwitchImpl */
/* loaded from: classes4.dex */
public class DeviceCompassSwitchImpl extends BasePairSharePluginImpl {
    private final Map map = new HashMap();

    public DeviceCompassSwitchImpl(Boolean bool) {
        super(bool.booleanValue());
    }

    @Override // com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePluginImpl
    public void action(IWebFragmentController iWebFragmentController, Object obj, Plugin.AbstractC5681b bVar) {
        if (!this.isOn) {
            C8238a.m43373a().m43367b();
            responseSuccess(bVar);
        } else if (C8238a.m43373a().m43371a(new C8238a.AbstractC8240a() { // from class: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.device.compass.DeviceCompassSwitchImpl.1
            @Override // com.p262mh.webappStart.util.p268d.p270b.C8238a.AbstractC8240a
            public void onSensorValueChanged(float f, int i) {
                if (DeviceCompassCallBackController.getInstance().isOn()) {
                    DeviceCompassSwitchImpl.this.map.clear();
                    DeviceCompassSwitchImpl.this.map.put("direction", Float.valueOf(f));
                    DeviceCompassSwitchImpl.this.map.put("accuracy", C8237b.m43375a(i));
                    DeviceCompassSwitchImpl.this.map.put(C16398a.f51290X, true);
                    DeviceCompassSwitchImpl.this.map.put("complete", true);
                    String str = DeviceCompassSwitchImpl.this.TAG;
                    Logger.m51440i(str, "onSensorValueChanged: direction " + f + ",accuracy = " + C8237b.m43375a(i));
                    DeviceCompassSwitchImpl.this.executor.executeEvent(JsCallBackKeys.ON_COMPASS, DeviceCompassSwitchImpl.this.map, null);
                }
            }
        }, (String) null)) {
            responseSuccess(bVar);
        } else {
            responseFailure(bVar);
        }
    }
}
