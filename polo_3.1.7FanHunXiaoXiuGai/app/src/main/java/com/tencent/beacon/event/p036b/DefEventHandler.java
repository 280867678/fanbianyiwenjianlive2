package com.tencent.beacon.event.p036b;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.beacon.event.open.BeaconEvent;
import com.tencent.beacon.event.p037c.LogIDGenerator;
import com.tencent.beacon.module.EventModule;
import com.tencent.beacon.module.ModuleName;
import com.tencent.beacon.p023a.p024a.BeaconBus;
import com.tencent.beacon.p023a.p024a.BusEvent;
import com.tencent.beacon.p023a.p024a.EventObserver;
import com.tencent.beacon.p023a.p026c.AppInfo;
import com.tencent.beacon.p023a.p026c.BeaconInfo;
import com.tencent.beacon.p023a.p026c.DeviceInfo;
import com.tencent.beacon.p023a.p028e.CoreUtils;
import com.tencent.beacon.qimei.Qimei;
import com.tencent.beacon.qimei.QimeiInfo;
import com.tencent.beacon.qimei.QimeiSDK;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.tencent.beacon.event.b.b */
/* loaded from: classes2.dex */
public class DefEventHandler extends EventHandler implements EventObserver {

    /* renamed from: b */
    public boolean f10074b = false;

    /* renamed from: c */
    public String f10075c;

    public DefEventHandler() {
        BeaconBus.m13071a().m13069a(2, this);
    }

    @Override // com.tencent.beacon.event.p036b.EventHandler
    /* renamed from: a */
    public BeaconEvent mo12679a(BeaconEvent beaconEvent) {
        if (this.f10074b && !CoreUtils.m12933a(beaconEvent.getCode())) {
            return beaconEvent;
        }
        BeaconInfo d = BeaconInfo.m13006d();
        Context c = d.m13008c();
        Map<String, String> params = beaconEvent.getParams();
        Qimei b = QimeiInfo.m12534a().m12532b();
        if (b != null && !b.isEmpty()) {
            params.putAll(b.getQimeiMap());
        }
        params.put("A143", QimeiSDK.getInstance().getOmgID());
        params.put("A144", DeviceInfo.m12984k().m12976s());
        params.put("A19", DeviceInfo.m12984k().m12977r());
        params.put("QQ", AppInfo.m13026c());
        params.put("A95", "" + AppInfo.m13033a());
        params.put("A23", d.m13016a());
        params.put("A48", BeaconInfo.m13006d().m13005e());
        String appKey = beaconEvent.getAppKey();
        EventModule eventModule = (EventModule) d.m13013a(ModuleName.EVENT);
        params.put("A1", eventModule.m12619b(appKey));
        params.put("A99", beaconEvent.isRealtime() ? "Y" : "N");
        params.put("A72", d.m13001i());
        params.put("A34", String.valueOf(CoreUtils.m12921b()));
        if (!beaconEvent.isSimpleParams()) {
            params.put("A141", QimeiSDK.getInstance().getBeaconIdInfo());
            if (!params.containsKey("A88")) {
                if (TextUtils.isEmpty(this.f10075c)) {
                    this.f10075c = AppInfo.m13032a(c);
                }
                params.put("A88", this.f10075c);
            }
        }
        params.put("A100", LogIDGenerator.m12659a(c, appKey).m12656a(beaconEvent.getCode(), beaconEvent.isRealtime()));
        Map<String, String> a = eventModule.m12622a(appKey);
        if (a != null) {
            params.putAll(a);
        }
        beaconEvent.setParams(params);
        return beaconEvent;
    }

    @Override // com.tencent.beacon.p023a.p024a.EventObserver
    public void onEvent(BusEvent cVar) {
        HashMap hashMap;
        if (cVar.f9803a == 2 && (hashMap = (HashMap) cVar.f9804b.get("d_m")) != null) {
            this.f10074b = CoreUtils.m12930a((String) hashMap.get("tidyEF"), this.f10074b);
        }
    }
}
