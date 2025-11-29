package com.tencent.beacon.event.c;

import android.os.Build;
import android.text.TextUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.tencent.beacon.a.b.d;
import com.tencent.beacon.a.c.b;
import com.tencent.beacon.a.c.e;
import com.tencent.beacon.event.EventBean;
import com.tencent.beacon.event.open.EventType;
import com.tencent.beacon.module.BeaconModule;
import com.tencent.beacon.pack.EventRecordV2;
import com.tencent.beacon.pack.RequestPackageV2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: EventUtils.java */
/* loaded from: classes2.dex */
public final class c {
    public static RequestPackageV2 a(List<EventBean> list) {
        boolean z = true;
        if (list != null && list.size() > 0) {
            for (EventBean eventBean : list) {
                if (!eventBean.isSimpleParams()) {
                    z = false;
                }
            }
        }
        RequestPackageV2 requestPackageV2 = new RequestPackageV2();
        requestPackageV2.appVersion = b.a();
        if (!z) {
            requestPackageV2.common = a();
        }
        ArrayList<EventRecordV2> arrayList = new ArrayList<>();
        for (EventBean eventBean2 : list) {
            EventRecordV2 a2 = a(eventBean2);
            if (a2 != null) {
                arrayList.add(a2);
            }
        }
        requestPackageV2.events = arrayList;
        com.tencent.beacon.a.c.c d2 = com.tencent.beacon.a.c.c.d();
        requestPackageV2.mainAppKey = d2.f();
        requestPackageV2.model = Build.MODEL;
        requestPackageV2.osVersion = e.k().t();
        requestPackageV2.packageName = b.b();
        requestPackageV2.platformId = d2.g();
        requestPackageV2.sdkId = d2.h();
        requestPackageV2.sdkVersion = d2.i();
        requestPackageV2.reserved = "";
        return requestPackageV2;
    }

    public static boolean a(int i2) {
        return i2 != 0;
    }

    public static String b(String str) {
        String trim = str.replace('|', '_').trim();
        if (d(trim)) {
            if (trim.length() < 5) {
                com.tencent.beacon.a.e.c.e("[core] userID length should < 5!", new Object[0]);
            }
            return trim.length() > 128 ? trim.substring(0, 128) : trim;
        }
        com.tencent.beacon.a.e.c.e("[core] userID should be ASCII code in 32-126! userID:" + str, new Object[0]);
        return "10000";
    }

    public static BeaconModule c(String str) throws Exception {
        return (BeaconModule) Class.forName(str).newInstance();
    }

    public static boolean d(String str) {
        int length = str.length();
        boolean z = true;
        while (true) {
            length--;
            if (length < 0) {
                return z;
            }
            char charAt = str.charAt(length);
            if (charAt < ' ' || charAt >= 127) {
                z = false;
            }
        }
    }

    public static Map<String, String> a() {
        HashMap hashMap = new HashMap();
        e k = e.k();
        com.tencent.beacon.a.c.c d2 = com.tencent.beacon.a.c.c.d();
        hashMap.put("A31", "" + k.q());
        hashMap.put("A67", b.c(d2.c()));
        hashMap.put("A76", b.d());
        hashMap.put("A89", k.a(d2.c()));
        hashMap.put("A52", String.valueOf(k.w()));
        hashMap.put("A58", k.l() ? "Y" : "N");
        hashMap.put("A12", k.m());
        hashMap.put("A17", k.u());
        hashMap.put("A10", Build.MODEL);
        hashMap.put("A2", "" + k.h());
        hashMap.put("A4", k.j());
        hashMap.put("A6", k.n());
        hashMap.put("A7", k.d());
        hashMap.put("A20", k.y());
        hashMap.put("A69", k.z());
        hashMap.put("A60", k.x());
        hashMap.put("A9", Build.BRAND);
        return hashMap;
    }

    public static EventRecordV2 a(EventBean eventBean) {
        if (eventBean == null) {
            return null;
        }
        EventRecordV2 eventRecordV2 = new EventRecordV2();
        eventRecordV2.appKey = eventBean.getAppKey();
        if (!eventBean.isSimpleParams()) {
            String str = "";
            eventRecordV2.apn = eventBean.getApn() != null ? eventBean.getApn() : str;
            if (eventBean.getSrcIp() != null) {
                str = eventBean.getSrcIp();
            }
            eventRecordV2.srcIp = str;
        }
        eventRecordV2.eventCode = eventBean.getEventCode();
        eventRecordV2.valueType = eventBean.getValueType();
        eventRecordV2.mapValue = eventBean.getEventValue();
        eventRecordV2.byteValue = eventBean.getByteValue();
        eventRecordV2.eventTime = eventBean.getEventTime();
        eventRecordV2.eventResult = eventBean.getEventResult();
        eventRecordV2.eventType = eventBean.getEventType();
        eventRecordV2.reserved = eventBean.getReserved();
        return eventRecordV2;
    }

    public static String a(String str) {
        if (TextUtils.isEmpty(str)) {
            if (com.tencent.beacon.a.e.e.f5983a.get()) {
                d.b().a(ConstantUtils.QM_TASK_STATUS_101, "eventCode == null");
                com.tencent.beacon.a.e.e.a("eventCode == null");
            }
            return "";
        }
        String trim = str.replace('|', '_').trim();
        if (!d(trim)) {
            String str2 = str + " is not ASCII";
            d.b().a(ConstantUtils.QM_TASK_STATUS_101, str2);
            com.tencent.beacon.a.e.e.a(str2);
            return "";
        } else if (trim.length() <= 128) {
            return trim;
        } else {
            String str3 = str + " length > 128.";
            d.b().a(ConstantUtils.QM_TASK_STATUS_101, str3);
            com.tencent.beacon.a.e.e.a(str3);
            return trim.substring(0, 128);
        }
    }

    public static int a(EventType eventType) {
        if (eventType == EventType.NORMAL || eventType == EventType.DT_NORMAL) {
            return 0;
        }
        if (eventType == EventType.REALTIME || eventType == EventType.DT_REALTIME) {
        }
        return 1;
    }
}
