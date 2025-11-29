package com.tencent.beacon.event.c;

import android.support.annotation.Nullable;
import android.text.TextUtils;
import com.tencent.beacon.a.c.c;
import com.tencent.beacon.base.net.c.d;
import com.tencent.beacon.event.EventBean;
import com.tencent.beacon.event.open.BeaconEvent;
import java.util.Map;

/* compiled from: EventBeanParser.java */
/* loaded from: classes2.dex */
public final class a {
    @Nullable
    public static EventBean a(BeaconEvent beaconEvent) {
        Map<String, String> a2 = d.a(beaconEvent.getCode(), beaconEvent.getParams());
        if (a2 == null) {
            return null;
        }
        EventBean eventBean = new EventBean();
        String code = beaconEvent.getCode();
        eventBean.setEventCode(code);
        eventBean.setAppKey(beaconEvent.getAppKey());
        if (!beaconEvent.isSimpleParams()) {
            eventBean.setApn(d.c());
            eventBean.setSrcIp(c.d().b());
        }
        eventBean.setEventCode(code);
        eventBean.setValueType(0);
        eventBean.setEventValue(a2);
        String str = beaconEvent.getParams().get("A34");
        if (!TextUtils.isEmpty(str)) {
            eventBean.setEventTime(Long.parseLong(str));
        }
        eventBean.setEventResult(beaconEvent.isSucceed());
        eventBean.setSimpleParams(beaconEvent.isSimpleParams());
        eventBean.setEventType(c.a(beaconEvent.getType()));
        eventBean.setReserved("");
        return eventBean;
    }
}
