package com.tencent.beacon.event.b;

import com.tencent.beacon.a.c.e;
import com.tencent.beacon.event.open.BeaconEvent;
import com.tencent.beacon.event.open.EventType;
import java.util.Map;

/* compiled from: DTEventHandler.java */
/* loaded from: classes2.dex */
public class a extends c {
    @Override // com.tencent.beacon.event.b.c
    public BeaconEvent a(BeaconEvent beaconEvent) {
        EventType type = beaconEvent.getType();
        if (type == EventType.DT_REALTIME || type == EventType.DT_NORMAL) {
            Map<String, String> params = beaconEvent.getParams();
            e k = e.k();
            params.put("dt_imei2", "" + k.i());
            params.put("dt_meid", "" + k.p());
            params.put("dt_mf", "" + k.o());
            beaconEvent.setParams(params);
        }
        return beaconEvent;
    }
}
