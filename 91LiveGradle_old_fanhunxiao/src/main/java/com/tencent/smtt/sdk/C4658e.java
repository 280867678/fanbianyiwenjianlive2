package com.tencent.smtt.sdk;

import com.tencent.smtt.utils.TbsLog;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: com.tencent.smtt.sdk.e */
public class C4658e {

    /* renamed from: a */
    private static String f2469a = "SDKEcService";

    /* renamed from: b */
    private static C4658e f2470b;

    /* renamed from: c */
    private Map<Integer, AbstractC4659a> f2471c = new LinkedHashMap();

    /* renamed from: d */
    private Map<Integer, String> f2472d = new LinkedHashMap();

    /* renamed from: e */
    private int f2473e = -1;

    /* renamed from: com.tencent.smtt.sdk.e$a */
    public interface AbstractC4659a {
        /* renamed from: a */
        void mo51784a(String str);
    }

    /* renamed from: a */
    public static C4658e m2535a() {
        if (f2470b == null) {
            f2470b = new C4658e();
        }
        return f2470b;
    }

    /* renamed from: a */
    public void mo52300a(int i, AbstractC4659a aVar) {
        String str;
        String str2;
        StringBuilder sb;
        String sb2;
        if (this.f2472d.containsKey(Integer.valueOf(i))) {
            String str3 = this.f2472d.get(Integer.valueOf(i));
            this.f2472d.remove(Integer.valueOf(i));
            aVar.mo51784a(str3);
            str = f2469a;
            sb2 = "Executed command: " + i + ", extra: " + str3 + ", emergency configuration has requested";
        } else {
            if (this.f2473e == -1) {
                this.f2471c.put(Integer.valueOf(i), aVar);
                str = f2469a;
                sb = new StringBuilder();
                sb.append("Emergency configuration has not yet dispatched. Command query: ");
                sb.append(i);
                str2 = " has been suspended";
            } else {
                str = f2469a;
                sb = new StringBuilder();
                sb.append("Emergency configuration has been dispatched, status: ");
                sb.append(this.f2473e);
                sb.append(". Command query: ");
                sb.append(i);
                str2 = " ignored";
            }
            sb.append(str2);
            sb2 = sb.toString();
        }
        TbsLog.m2975i(str, sb2);
    }

    /* renamed from: a */
    public void mo52301a(int i, Map<Integer, String> map) {
        String str = f2469a;
        TbsLog.m2975i(str, "Handle emergency commands in sdk, status: " + i);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (i == 0) {
            for (Integer num : map.keySet()) {
                if (this.f2471c.containsKey(num)) {
                    AbstractC4659a aVar = this.f2471c.get(num);
                    if (aVar != null) {
                        aVar.mo51784a(map.get(num));
                    }
                } else {
                    String str2 = map.get(num);
                    if (str2 == null) {
                        str2 = "";
                    }
                    linkedHashMap.put(num, str2);
                }
            }
        } else {
            this.f2471c.clear();
            String str3 = f2469a;
            TbsLog.m2975i(str3, "Handle emergency commands failed, ignore all unhandled emergencies, status: " + i);
        }
        this.f2472d = linkedHashMap;
        this.f2473e = i;
    }
}
