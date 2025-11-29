package com.tencent.smtt.sdk;

import com.tencent.smtt.utils.TbsLog;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: com.tencent.smtt.sdk.e */
/* loaded from: classes12.dex */
public class C8553e {

    /* renamed from: a */
    private static String f3721a = "SDKEcService";

    /* renamed from: b */
    private static C8553e f3722b;

    /* renamed from: e */
    private int f3725e = -1;

    /* renamed from: c */
    private Map<Integer, AbstractC8554a> f3723c = new LinkedHashMap();

    /* renamed from: d */
    private Map<Integer, String> f3724d = new LinkedHashMap();

    /* renamed from: com.tencent.smtt.sdk.e$a */
    /* loaded from: classes12.dex */
    public interface AbstractC8554a {
        /* renamed from: a */
        void mo954a(String str);
    }

    /* renamed from: a */
    public static C8553e m957a() {
        if (f3722b == null) {
            f3722b = new C8553e();
        }
        return f3722b;
    }

    /* renamed from: a */
    public void m956a(int i, AbstractC8554a aVar) {
        String str;
        String str2;
        StringBuilder sb;
        String sb2;
        if (this.f3724d.containsKey(Integer.valueOf(i))) {
            String str3 = this.f3724d.get(Integer.valueOf(i));
            this.f3724d.remove(Integer.valueOf(i));
            aVar.mo954a(str3);
            str = f3721a;
            sb2 = "Executed command: " + i + ", extra: " + str3 + ", emergency configuration has requested";
        } else {
            if (this.f3725e == -1) {
                this.f3723c.put(Integer.valueOf(i), aVar);
                str = f3721a;
                sb = new StringBuilder();
                sb.append("Emergency configuration has not yet dispatched. Command query: ");
                sb.append(i);
                str2 = " has been suspended";
            } else {
                str = f3721a;
                sb = new StringBuilder();
                sb.append("Emergency configuration has been dispatched, status: ");
                sb.append(this.f3725e);
                sb.append(". Command query: ");
                sb.append(i);
                str2 = " ignored";
            }
            sb.append(str2);
            sb2 = sb.toString();
        }
        TbsLog.m521i(str, sb2);
    }

    /* renamed from: a */
    public void m955a(int i, Map<Integer, String> map) {
        String str = f3721a;
        TbsLog.m521i(str, "Handle emergency commands in sdk, status: " + i);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (i == 0) {
            for (Integer num : map.keySet()) {
                if (this.f3723c.containsKey(num)) {
                    AbstractC8554a aVar = this.f3723c.get(num);
                    if (aVar != null) {
                        aVar.mo954a(map.get(num));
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
            this.f3723c.clear();
            String str3 = f3721a;
            TbsLog.m521i(str3, "Handle emergency commands failed, ignore all unhandled emergencies, status: " + i);
        }
        this.f3724d = linkedHashMap;
        this.f3725e = i;
    }
}
