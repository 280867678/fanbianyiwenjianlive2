package com.tencent.smtt.sdk;

import com.tencent.smtt.utils.TbsLog;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: com.tencent.smtt.sdk.e */
/* loaded from: classes9.dex */
public class C8559e {

    /* renamed from: a */
    private static String f3719a = "SDKEcService";

    /* renamed from: b */
    private static C8559e f3720b;

    /* renamed from: e */
    private int f3723e = -1;

    /* renamed from: c */
    private Map<Integer, AbstractC8560a> f3721c = new LinkedHashMap();

    /* renamed from: d */
    private Map<Integer, String> f3722d = new LinkedHashMap();

    /* renamed from: com.tencent.smtt.sdk.e$a */
    /* loaded from: classes9.dex */
    public interface AbstractC8560a {
        /* renamed from: a */
        void mo827a(String str);
    }

    /* renamed from: a */
    public static C8559e m830a() {
        if (f3720b == null) {
            f3720b = new C8559e();
        }
        return f3720b;
    }

    /* renamed from: a */
    public void m829a(int i, AbstractC8560a aVar) {
        String str;
        String str2;
        StringBuilder sb;
        String sb2;
        if (this.f3722d.containsKey(Integer.valueOf(i))) {
            String str3 = this.f3722d.get(Integer.valueOf(i));
            this.f3722d.remove(Integer.valueOf(i));
            aVar.mo827a(str3);
            str = f3719a;
            sb2 = "Executed command: " + i + ", extra: " + str3 + ", emergency configuration has requested";
        } else {
            if (this.f3723e == -1) {
                this.f3721c.put(Integer.valueOf(i), aVar);
                str = f3719a;
                sb = new StringBuilder();
                sb.append("Emergency configuration has not yet dispatched. Command query: ");
                sb.append(i);
                str2 = " has been suspended";
            } else {
                str = f3719a;
                sb = new StringBuilder();
                sb.append("Emergency configuration has been dispatched, status: ");
                sb.append(this.f3723e);
                sb.append(". Command query: ");
                sb.append(i);
                str2 = " ignored";
            }
            sb.append(str2);
            sb2 = sb.toString();
        }
        TbsLog.m394i(str, sb2);
    }

    /* renamed from: a */
    public void m828a(int i, Map<Integer, String> map) {
        String str = f3719a;
        TbsLog.m394i(str, "Handle emergency commands in sdk, status: " + i);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (i == 0) {
            for (Integer num : map.keySet()) {
                if (this.f3721c.containsKey(num)) {
                    AbstractC8560a aVar = this.f3721c.get(num);
                    if (aVar != null) {
                        aVar.mo827a(map.get(num));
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
            this.f3721c.clear();
            String str3 = f3719a;
            TbsLog.m394i(str3, "Handle emergency commands failed, ignore all unhandled emergencies, status: " + i);
        }
        this.f3722d = linkedHashMap;
        this.f3723e = i;
    }
}
