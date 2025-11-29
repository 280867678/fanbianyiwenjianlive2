package com.tencent.beacon.pack;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public final class RequestPackageV2 extends JceStruct implements Cloneable {
    public static final /* synthetic */ boolean $assertionsDisabled = !RequestPackageV2.class.desiredAssertionStatus();
    public static ArrayList<EventRecordV2> cache_events = new ArrayList<>();
    public static Map<String, String> cache_common = new HashMap();
    public int platformId = 0;
    public String mainAppKey = "";
    public String appVersion = "";
    public String sdkVersion = "";
    public ArrayList<EventRecordV2> events = null;
    public String packageName = "";
    public Map<String, String> common = null;
    public String model = "";
    public String osVersion = "";
    public String reserved = "";
    public String sdkId = "";

    static {
        cache_events.add(new EventRecordV2());
        cache_common.put("", "");
    }

    public Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException unused) {
            if ($assertionsDisabled) {
                return null;
            }
            throw new AssertionError();
        }
    }

    @Override // com.tencent.beacon.pack.JceStruct
    public void readFrom(JceInputStream aVar) {
        this.platformId = aVar.m12598a(this.platformId, 0, true);
        this.mainAppKey = aVar.m12597a(1, true);
        this.appVersion = aVar.m12597a(2, true);
        this.sdkVersion = aVar.m12597a(3, true);
        this.events = (ArrayList) aVar.m12592a((JceInputStream) cache_events, 4, true);
        this.packageName = aVar.m12597a(5, false);
        this.common = (Map) aVar.m12592a((JceInputStream) cache_common, 6, false);
        this.model = aVar.m12597a(7, false);
        this.osVersion = aVar.m12597a(8, false);
        this.reserved = aVar.m12597a(9, false);
        this.sdkId = aVar.m12597a(10, false);
    }

    public String toString() {
        return "RequestPackageV2{platformId=" + this.platformId + ", mainAppKey='" + this.mainAppKey + "', appVersion='" + this.appVersion + "', sdkVersion='" + this.sdkVersion + "', packageName='" + this.packageName + "', model='" + this.model + "', osVersion='" + this.osVersion + "', reserved='" + this.reserved + "', sdkId='" + this.sdkId + "'}";
    }

    @Override // com.tencent.beacon.pack.JceStruct
    public void writeTo(JceOutputStream bVar) {
        bVar.m12567a(this.platformId, 0);
        bVar.m12562a(this.mainAppKey, 1);
        bVar.m12562a(this.appVersion, 2);
        bVar.m12562a(this.sdkVersion, 3);
        bVar.m12561a((Collection) this.events, 4);
        String str = this.packageName;
        if (str != null) {
            bVar.m12562a(str, 5);
        }
        Map<String, String> map = this.common;
        if (map != null) {
            bVar.m12560a((Map) map, 6);
        }
        String str2 = this.model;
        if (str2 != null) {
            bVar.m12562a(str2, 7);
        }
        String str3 = this.osVersion;
        if (str3 != null) {
            bVar.m12562a(str3, 8);
        }
        String str4 = this.reserved;
        if (str4 != null) {
            bVar.m12562a(str4, 9);
        }
        String str5 = this.sdkId;
        if (str5 != null) {
            bVar.m12562a(str5, 10);
        }
    }
}
