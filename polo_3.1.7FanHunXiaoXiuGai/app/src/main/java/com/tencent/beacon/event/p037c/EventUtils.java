package com.tencent.beacon.event.p037c;

import android.os.Build;
import android.text.TextUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.tencent.beacon.event.EventBean;
import com.tencent.beacon.event.open.EventType;
import com.tencent.beacon.module.BeaconModule;
import com.tencent.beacon.p023a.p025b.AttaReport;
import com.tencent.beacon.p023a.p026c.AppInfo;
import com.tencent.beacon.p023a.p026c.BeaconInfo;
import com.tencent.beacon.p023a.p026c.DeviceInfo;
import com.tencent.beacon.p023a.p028e.ELog;
import com.tencent.beacon.p023a.p028e.StrictMode;
import com.tencent.beacon.pack.EventRecordV2;
import com.tencent.beacon.pack.RequestPackageV2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.tencent.beacon.event.c.c */
/* loaded from: classes2.dex */
public final class EventUtils {
    /* renamed from: a */
    public static RequestPackageV2 m12665a(List<EventBean> list) {
        boolean z = true;
        if (list != null && list.size() > 0) {
            for (EventBean eventBean : list) {
                if (!eventBean.isSimpleParams()) {
                    z = false;
                }
            }
        }
        RequestPackageV2 requestPackageV2 = new RequestPackageV2();
        requestPackageV2.appVersion = AppInfo.m13033a();
        if (!z) {
            requestPackageV2.common = m12670a();
        }
        ArrayList<EventRecordV2> arrayList = new ArrayList<>();
        for (EventBean eventBean2 : list) {
            EventRecordV2 a = m12668a(eventBean2);
            if (a != null) {
                arrayList.add(a);
            }
        }
        requestPackageV2.events = arrayList;
        BeaconInfo d = BeaconInfo.m13006d();
        requestPackageV2.mainAppKey = d.m13004f();
        requestPackageV2.model = Build.MODEL;
        requestPackageV2.osVersion = DeviceInfo.m12984k().m12975t();
        requestPackageV2.packageName = AppInfo.m13029b();
        requestPackageV2.platformId = d.m13003g();
        requestPackageV2.sdkId = d.m13002h();
        requestPackageV2.sdkVersion = d.m13001i();
        requestPackageV2.reserved = "";
        return requestPackageV2;
    }

    /* renamed from: a */
    public static boolean m12669a(int i) {
        return i != 0;
    }

    /* renamed from: b */
    public static String m12664b(String str) {
        String trim = str.replace('|', '_').trim();
        if (m12662d(trim)) {
            if (trim.length() < 5) {
                ELog.m12897e("[core] userID length should < 5!", new Object[0]);
            }
            return trim.length() > 128 ? trim.substring(0, 128) : trim;
        }
        ELog.m12897e("[core] userID should be ASCII code in 32-126! userID:" + str, new Object[0]);
        return "10000";
    }

    /* renamed from: c */
    public static BeaconModule m12663c(String str) throws Exception {
        return (BeaconModule) Class.forName(str).newInstance();
    }

    /* renamed from: d */
    public static boolean m12662d(String str) {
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

    /* renamed from: a */
    public static Map<String, String> m12670a() {
        HashMap hashMap = new HashMap();
        DeviceInfo k = DeviceInfo.m12984k();
        BeaconInfo d = BeaconInfo.m13006d();
        hashMap.put("A31", "" + k.m12978q());
        hashMap.put("A67", AppInfo.m13025c(d.m13008c()));
        hashMap.put("A76", AppInfo.m13024d());
        hashMap.put("A89", k.m12995a(d.m13008c()));
        hashMap.put("A52", String.valueOf(k.m12972w()));
        hashMap.put("A58", k.m12983l() ? "Y" : "N");
        hashMap.put("A12", k.m12982m());
        hashMap.put("A17", k.m12974u());
        hashMap.put("A10", Build.MODEL);
        hashMap.put("A2", "" + k.m12987h());
        hashMap.put("A4", k.m12985j());
        hashMap.put("A6", k.m12981n());
        hashMap.put("A7", k.m12991d());
        hashMap.put("A20", k.m12970y());
        hashMap.put("A69", k.m12969z());
        hashMap.put("A60", k.m12971x());
        hashMap.put("A9", Build.BRAND);
        return hashMap;
    }

    /* renamed from: a */
    public static EventRecordV2 m12668a(EventBean eventBean) {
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

    /* renamed from: a */
    public static String m12666a(String str) {
        if (TextUtils.isEmpty(str)) {
            if (StrictMode.f9891a.get()) {
                AttaReport.m13056b().m13060a(ConstantUtils.QM_TASK_STATUS_101, "eventCode == null");
                StrictMode.m12890a("eventCode == null");
            }
            return "";
        }
        String trim = str.replace('|', '_').trim();
        if (!m12662d(trim)) {
            String str2 = str + " is not ASCII";
            AttaReport.m13056b().m13060a(ConstantUtils.QM_TASK_STATUS_101, str2);
            StrictMode.m12890a(str2);
            return "";
        } else if (trim.length() <= 128) {
            return trim;
        } else {
            String str3 = str + " length > 128.";
            AttaReport.m13056b().m13060a(ConstantUtils.QM_TASK_STATUS_101, str3);
            StrictMode.m12890a(str3);
            return trim.substring(0, 128);
        }
    }

    /* renamed from: a */
    public static int m12667a(EventType eventType) {
        if (eventType == EventType.NORMAL || eventType == EventType.DT_NORMAL) {
            return 0;
        }
        if (eventType == EventType.REALTIME || eventType == EventType.DT_REALTIME) {
        }
        return 1;
    }
}
