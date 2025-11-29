package com.tencent.beacon.event.p036b;

import com.tencent.beacon.event.open.BeaconEvent;
import com.tencent.beacon.event.open.EventType;
import com.tencent.beacon.p023a.p026c.DeviceInfo;
import java.util.Map;

/* renamed from: com.tencent.beacon.event.b.a */
/* loaded from: classes2.dex */
public class DTEventHandler extends EventHandler {
    @Override // com.tencent.beacon.event.p036b.EventHandler
    /* renamed from: a */
    public BeaconEvent mo12679a(BeaconEvent beaconEvent) {
        EventType type = beaconEvent.getType();
        if (type == EventType.DT_REALTIME || type == EventType.DT_NORMAL) {
            Map<String, String> params = beaconEvent.getParams();
            DeviceInfo k = DeviceInfo.m12984k();
            params.put("dt_imei2", "" + k.m12986i());
            params.put("dt_meid", "" + k.m12979p());
            params.put("dt_mf", "" + k.m12980o());
            beaconEvent.setParams(params);
        }
        return beaconEvent;
    }
}
