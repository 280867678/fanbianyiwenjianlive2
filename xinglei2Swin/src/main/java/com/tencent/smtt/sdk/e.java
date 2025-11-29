package com.tencent.smtt.sdk;

import com.tencent.smtt.utils.TbsLog;
import java.util.LinkedHashMap;
import java.util.Map;

public class e {
    private static String a = "SDKEcService";
    private static e b;
    private Map<Integer, a> c = new LinkedHashMap();
    private Map<Integer, String> d = new LinkedHashMap();
    private int e = -1;

    public interface a {
        void a(String str);
    }

    public static e a() {
        if (b == null) {
            b = new e();
        }
        return b;
    }

    public void a(int i, a aVar) {
        String str;
        String stringBuilder;
        if (this.d.containsKey(Integer.valueOf(i))) {
            String str2 = (String) this.d.get(Integer.valueOf(i));
            this.d.remove(Integer.valueOf(i));
            aVar.a(str2);
            str = a;
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Executed command: ");
            stringBuilder2.append(i);
            stringBuilder2.append(", extra: ");
            stringBuilder2.append(str2);
            stringBuilder2.append(", emergency configuration has requested");
            stringBuilder = stringBuilder2.toString();
        } else {
            StringBuilder stringBuilder3;
            if (this.e == -1) {
                this.c.put(Integer.valueOf(i), aVar);
                str = a;
                stringBuilder3 = new StringBuilder();
                stringBuilder3.append("Emergency configuration has not yet dispatched. Command query: ");
                stringBuilder3.append(i);
                stringBuilder = " has been suspended";
            } else {
                str = a;
                stringBuilder3 = new StringBuilder();
                stringBuilder3.append("Emergency configuration has been dispatched, status: ");
                stringBuilder3.append(this.e);
                stringBuilder3.append(". Command query: ");
                stringBuilder3.append(i);
                stringBuilder = " ignored";
            }
            stringBuilder3.append(stringBuilder);
            stringBuilder = stringBuilder3.toString();
        }
        TbsLog.i(str, stringBuilder);
    }

    public void a(int i, Map<Integer, String> map) {
        String str = a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Handle emergency commands in sdk, status: ");
        stringBuilder.append(i);
        TbsLog.i(str, stringBuilder.toString());
        Map linkedHashMap = new LinkedHashMap();
        if (i == 0) {
            for (Integer num : map.keySet()) {
                if (this.c.containsKey(num)) {
                    a aVar = (a) this.c.get(num);
                    if (aVar != null) {
                        aVar.a((String) map.get(num));
                    }
                } else {
                    Object obj = (String) map.get(num);
                    if (obj == null) {
                        obj = "";
                    }
                    linkedHashMap.put(num, obj);
                }
            }
        } else {
            this.c.clear();
            String str2 = a;
            stringBuilder = new StringBuilder();
            stringBuilder.append("Handle emergency commands failed, ignore all unhandled emergencies, status: ");
            stringBuilder.append(i);
            TbsLog.i(str2, stringBuilder.toString());
        }
        this.d = linkedHashMap;
        this.e = i;
    }
}
