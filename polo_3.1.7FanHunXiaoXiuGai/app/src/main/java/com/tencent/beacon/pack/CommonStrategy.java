package com.tencent.beacon.pack;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public final class CommonStrategy extends JceStruct {
    public static Map<String, String> cache_cloudParas;
    public static ArrayList<ModuleStrategy> cache_moduleList;
    public Map<String, String> cloudParas;
    public ArrayList<ModuleStrategy> moduleList;
    public int queryInterval;
    public String url;

    public CommonStrategy() {
        this.moduleList = null;
        this.queryInterval = 0;
        this.url = "";
        this.cloudParas = null;
    }

    @Override // com.tencent.beacon.pack.JceStruct
    public void readFrom(JceInputStream aVar) {
        if (cache_moduleList == null) {
            cache_moduleList = new ArrayList<>();
            cache_moduleList.add(new ModuleStrategy());
        }
        this.moduleList = (ArrayList) aVar.m12592a((JceInputStream) cache_moduleList, 0, true);
        this.queryInterval = aVar.m12598a(this.queryInterval, 1, true);
        this.url = aVar.m12597a(2, true);
        if (cache_cloudParas == null) {
            cache_cloudParas = new HashMap();
            cache_cloudParas.put("", "");
        }
        this.cloudParas = (Map) aVar.m12592a((JceInputStream) cache_cloudParas, 3, false);
    }

    @Override // com.tencent.beacon.pack.JceStruct
    public void writeTo(JceOutputStream bVar) {
        bVar.m12561a((Collection) this.moduleList, 0);
        bVar.m12567a(this.queryInterval, 1);
        bVar.m12562a(this.url, 2);
        Map<String, String> map = this.cloudParas;
        if (map != null) {
            bVar.m12560a((Map) map, 3);
        }
    }

    public CommonStrategy(ArrayList<ModuleStrategy> arrayList, int i, String str, Map<String, String> map) {
        this.moduleList = null;
        this.queryInterval = 0;
        this.url = "";
        this.cloudParas = null;
        this.moduleList = arrayList;
        this.queryInterval = i;
        this.url = str;
        this.cloudParas = map;
    }
}
