package com.tencent.beacon.pack;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public final class ModuleStrategy extends JceStruct {
    public static Map<String, String> cache_detail;
    public static ArrayList<String> cache_preventEventCode;
    public static ArrayList<String> cache_sampleEvent;
    public static Object cache_sms;
    public Map<String, String> detail;
    public byte mId;
    public byte onOff;
    public ArrayList<String> preventEventCode;
    public ArrayList<String> sampleEvent;
    public Object sms;
    public String url;

    public ModuleStrategy() {
        this.mId = (byte) 0;
        this.onOff = (byte) 0;
        this.url = "";
        this.detail = null;
        this.preventEventCode = null;
        this.sms = null;
        this.sampleEvent = null;
    }

    @Override // com.tencent.beacon.pack.JceStruct
    public void readFrom(JceInputStream aVar) {
        this.mId = aVar.m12602a(this.mId, 0, true);
        this.onOff = aVar.m12602a(this.onOff, 1, true);
        this.url = aVar.m12597a(2, true);
        if (cache_detail == null) {
            cache_detail = new HashMap();
            cache_detail.put("", "");
        }
        this.detail = (Map) aVar.m12592a((JceInputStream) cache_detail, 3, true);
        if (cache_preventEventCode == null) {
            cache_preventEventCode = new ArrayList<>();
            cache_preventEventCode.add("");
        }
        this.preventEventCode = (ArrayList) aVar.m12592a((JceInputStream) cache_preventEventCode, 4, false);
        Object obj = cache_sms;
        if (obj != null) {
            this.sms = aVar.m12592a((JceInputStream) obj, 5, false);
        }
        if (cache_sampleEvent == null) {
            cache_sampleEvent = new ArrayList<>();
            cache_sampleEvent.add("");
        }
        this.sampleEvent = (ArrayList) aVar.m12592a((JceInputStream) cache_sampleEvent, 6, false);
    }

    @Override // com.tencent.beacon.pack.JceStruct
    public void writeTo(JceOutputStream bVar) {
        bVar.m12571a(this.mId, 0);
        bVar.m12571a(this.onOff, 1);
        bVar.m12562a(this.url, 2);
        bVar.m12560a((Map) this.detail, 3);
        ArrayList<String> arrayList = this.preventEventCode;
        if (arrayList != null) {
            bVar.m12561a((Collection) arrayList, 4);
        }
        Object obj = this.sms;
        if (obj != null) {
            bVar.m12564a(obj, 5);
        }
        ArrayList<String> arrayList2 = this.sampleEvent;
        if (arrayList2 != null) {
            bVar.m12561a((Collection) arrayList2, 6);
        }
    }

    public ModuleStrategy(byte b, byte b2, String str, Map<String, String> map, ArrayList<String> arrayList, Object obj, ArrayList<String> arrayList2) {
        this.mId = (byte) 0;
        this.onOff = (byte) 0;
        this.url = "";
        this.detail = null;
        this.preventEventCode = null;
        this.sms = null;
        this.sampleEvent = null;
        this.mId = b;
        this.onOff = b2;
        this.url = str;
        this.detail = map;
        this.preventEventCode = arrayList;
        this.sms = obj;
        this.sampleEvent = arrayList2;
    }
}
