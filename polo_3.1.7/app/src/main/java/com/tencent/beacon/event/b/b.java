package com.tencent.beacon.event.b;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.beacon.a.a.d;
import com.tencent.beacon.a.c.c;
import com.tencent.beacon.a.c.e;
import com.tencent.beacon.event.open.BeaconEvent;
import com.tencent.beacon.module.EventModule;
import com.tencent.beacon.module.ModuleName;
import com.tencent.beacon.qimei.Qimei;
import com.tencent.beacon.qimei.QimeiSDK;
import com.tencent.beacon.qimei.a;
import java.util.HashMap;
import java.util.Map;

/* compiled from: DefEventHandler.java */
/* loaded from: classes2.dex */
public class b extends c implements d {

    /* renamed from: b  reason: collision with root package name */
    public boolean f6143b = false;

    /* renamed from: c  reason: collision with root package name */
    public String f6144c;

    public b() {
        com.tencent.beacon.a.a.b.a().a(2, this);
    }

    @Override // com.tencent.beacon.event.b.c
    public BeaconEvent a(BeaconEvent beaconEvent) {
        if (this.f6143b && !com.tencent.beacon.a.e.b.a(beaconEvent.getCode())) {
            return beaconEvent;
        }
        c d2 = c.d();
        Context c2 = d2.c();
        Map<String, String> params = beaconEvent.getParams();
        Qimei b2 = a.a().b();
        if (b2 != null && !b2.isEmpty()) {
            params.putAll(b2.getQimeiMap());
        }
        params.put("A143", QimeiSDK.getInstance().getOmgID());
        params.put("A144", e.k().s());
        params.put("A19", e.k().r());
        params.put("QQ", com.tencent.beacon.a.c.b.c());
        params.put("A95", "" + com.tencent.beacon.a.c.b.a());
        params.put("A23", d2.a());
        params.put("A48", c.d().e());
        String appKey = beaconEvent.getAppKey();
        EventModule eventModule = (EventModule) d2.a(ModuleName.EVENT);
        params.put("A1", eventModule.b(appKey));
        params.put("A99", beaconEvent.isRealtime() ? "Y" : "N");
        params.put("A72", d2.i());
        params.put("A34", String.valueOf(com.tencent.beacon.a.e.b.b()));
        if (!beaconEvent.isSimpleParams()) {
            params.put("A141", QimeiSDK.getInstance().getBeaconIdInfo());
            if (!params.containsKey("A88")) {
                if (TextUtils.isEmpty(this.f6144c)) {
                    this.f6144c = com.tencent.beacon.a.c.b.a(c2);
                }
                params.put("A88", this.f6144c);
            }
        }
        params.put("A100", com.tencent.beacon.event.c.e.a(c2, appKey).a(beaconEvent.getCode(), beaconEvent.isRealtime()));
        Map<String, String> a2 = eventModule.a(appKey);
        if (a2 != null) {
            params.putAll(a2);
        }
        beaconEvent.setParams(params);
        return beaconEvent;
    }

    @Override // com.tencent.beacon.a.a.d
    public void onEvent(com.tencent.beacon.a.a.c cVar) {
        HashMap hashMap;
        if (cVar.f5902a == 2 && (hashMap = (HashMap) cVar.f5903b.get("d_m")) != null) {
            this.f6143b = com.tencent.beacon.a.e.b.a((String) hashMap.get("tidyEF"), this.f6143b);
        }
    }
}
