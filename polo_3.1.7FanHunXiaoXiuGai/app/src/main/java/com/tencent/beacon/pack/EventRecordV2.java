package com.tencent.beacon.pack;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public final class EventRecordV2 extends JceStruct implements Cloneable {
    public static final /* synthetic */ boolean $assertionsDisabled = !EventRecordV2.class.desiredAssertionStatus();
    public static int cache_valueType = 0;
    public static Map<String, String> cache_mapValue = new HashMap();
    public static byte[] cache_byteValue = new byte[1];
    public String appKey = "";
    public String apn = "";
    public String srcIp = "";
    public String eventCode = "";
    public int valueType = 0;
    public Map<String, String> mapValue = null;
    public byte[] byteValue = null;
    public long eventTime = 0;
    public boolean eventResult = true;
    public int eventType = 0;
    public String reserved = "";

    static {
        cache_mapValue.put("", "");
        cache_byteValue[0] = 0;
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
        this.appKey = aVar.m12597a(0, false);
        this.apn = aVar.m12597a(1, false);
        this.srcIp = aVar.m12597a(2, false);
        this.eventCode = aVar.m12597a(3, true);
        this.valueType = aVar.m12598a(this.valueType, 4, false);
        this.mapValue = (Map) aVar.m12592a((JceInputStream) cache_mapValue, 5, false);
        this.byteValue = aVar.m12584a(cache_byteValue, 6, false);
        this.eventTime = aVar.m12596a(this.eventTime, 7, true);
        this.eventResult = aVar.m12586a(this.eventResult, 8, false);
        this.eventType = aVar.m12598a(this.eventType, 9, false);
        this.reserved = aVar.m12597a(10, false);
    }

    @Override // com.tencent.beacon.pack.JceStruct
    public void writeTo(JceOutputStream bVar) {
        String str = this.appKey;
        if (str != null) {
            bVar.m12562a(str, 0);
        }
        String str2 = this.apn;
        if (str2 != null) {
            bVar.m12562a(str2, 1);
        }
        String str3 = this.srcIp;
        if (str3 != null) {
            bVar.m12562a(str3, 2);
        }
        bVar.m12562a(this.eventCode, 3);
        bVar.m12567a(this.valueType, 4);
        Map<String, String> map = this.mapValue;
        if (map != null) {
            bVar.m12560a((Map) map, 5);
        }
        byte[] bArr = this.byteValue;
        if (bArr != null) {
            bVar.m12557a(bArr, 6);
        }
        bVar.m12566a(this.eventTime, 7);
        bVar.m12558a(this.eventResult, 8);
        bVar.m12567a(this.eventType, 9);
        String str4 = this.reserved;
        if (str4 != null) {
            bVar.m12562a(str4, 10);
        }
    }
}
