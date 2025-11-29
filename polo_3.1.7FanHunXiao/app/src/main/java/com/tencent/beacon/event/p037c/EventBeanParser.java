package com.tencent.beacon.event.p037c;

import android.support.annotation.Nullable;
import android.text.TextUtils;
import com.tencent.beacon.base.net.p033c.NetUtils;
import com.tencent.beacon.event.EventBean;
import com.tencent.beacon.event.open.BeaconEvent;
import com.tencent.beacon.p023a.p026c.BeaconInfo;
import java.util.Map;

/* renamed from: com.tencent.beacon.event.c.a */
/* loaded from: classes2.dex */
public final class EventBeanParser {
    @Nullable
    /* renamed from: a */
    public static EventBean m12677a(BeaconEvent beaconEvent) {
        Map<String, String> a = NetUtils.m12778a(beaconEvent.getCode(), beaconEvent.getParams());
        if (a == null) {
            return null;
        }
        EventBean eventBean = new EventBean();
        String code = beaconEvent.getCode();
        eventBean.setEventCode(code);
        eventBean.setAppKey(beaconEvent.getAppKey());
        if (!beaconEvent.isSimpleParams()) {
            eventBean.setApn(NetUtils.m12774c());
            eventBean.setSrcIp(BeaconInfo.m13006d().m13010b());
        }
        eventBean.setEventCode(code);
        eventBean.setValueType(0);
        eventBean.setEventValue(a);
        String str = beaconEvent.getParams().get("A34");
        if (!TextUtils.isEmpty(str)) {
            eventBean.setEventTime(Long.parseLong(str));
        }
        eventBean.setEventResult(beaconEvent.isSucceed());
        eventBean.setSimpleParams(beaconEvent.isSimpleParams());
        eventBean.setEventType(EventUtils.m12667a(beaconEvent.getType()));
        eventBean.setReserved("");
        return eventBean;
    }
}
