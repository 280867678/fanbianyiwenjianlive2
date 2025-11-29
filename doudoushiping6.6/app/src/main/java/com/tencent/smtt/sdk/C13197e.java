package com.tencent.smtt.sdk;

import com.tencent.smtt.utils.TbsLog;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: com.tencent.smtt.sdk.e */
/* loaded from: classes3.dex */
public class C13197e {

    /* renamed from: a */
    private static String f46176a = "SDKEcService";

    /* renamed from: b */
    private static C13197e f46177b;

    /* renamed from: e */
    private int f46180e = -1;

    /* renamed from: c */
    private Map<Integer, AbstractC13198a> f46178c = new LinkedHashMap();

    /* renamed from: d */
    private Map<Integer, String> f46179d = new LinkedHashMap();

    /* renamed from: com.tencent.smtt.sdk.e$a */
    /* loaded from: classes3.dex */
    public interface AbstractC13198a {
        /* renamed from: a */
        void mo27028a(String str);
    }

    /* renamed from: a */
    public static C13197e m27031a() {
        if (f46177b == null) {
            f46177b = new C13197e();
        }
        return f46177b;
    }

    /* renamed from: a */
    public void m27030a(int i, AbstractC13198a aVar) {
        String str;
        String str2;
        StringBuilder sb;
        String sb2;
        if (this.f46179d.containsKey(Integer.valueOf(i))) {
            String str3 = this.f46179d.get(Integer.valueOf(i));
            this.f46179d.remove(Integer.valueOf(i));
            aVar.mo27028a(str3);
            str = f46176a;
            sb2 = "Executed command: " + i + ", extra: " + str3 + ", emergency configuration has requested";
        } else {
            if (this.f46180e == -1) {
                this.f46178c.put(Integer.valueOf(i), aVar);
                str = f46176a;
                sb = new StringBuilder();
                sb.append("Emergency configuration has not yet dispatched. Command query: ");
                sb.append(i);
                str2 = " has been suspended";
            } else {
                str = f46176a;
                sb = new StringBuilder();
                sb.append("Emergency configuration has been dispatched, status: ");
                sb.append(this.f46180e);
                sb.append(". Command query: ");
                sb.append(i);
                str2 = " ignored";
            }
            sb.append(str2);
            sb2 = sb.toString();
        }
        TbsLog.m26595i(str, sb2);
    }

    /* renamed from: a */
    public void m27029a(int i, Map<Integer, String> map) {
        String str = f46176a;
        TbsLog.m26595i(str, "Handle emergency commands in sdk, status: " + i);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (i == 0) {
            for (Integer num : map.keySet()) {
                if (this.f46178c.containsKey(num)) {
                    AbstractC13198a aVar = this.f46178c.get(num);
                    if (aVar != null) {
                        aVar.mo27028a(map.get(num));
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
            this.f46178c.clear();
            String str3 = f46176a;
            TbsLog.m26595i(str3, "Handle emergency commands failed, ignore all unhandled emergencies, status: " + i);
        }
        this.f46179d = linkedHashMap;
        this.f46180e = i;
    }
}
