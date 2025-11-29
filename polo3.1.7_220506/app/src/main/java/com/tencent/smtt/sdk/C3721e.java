package com.tencent.smtt.sdk;

import com.tencent.smtt.utils.TbsLog;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: com.tencent.smtt.sdk.e */
/* loaded from: classes2.dex */
public class C3721e {

    /* renamed from: a */
    public static String f11124a = "SDKEcService";

    /* renamed from: b */
    public static C3721e f11125b;

    /* renamed from: e */
    public int f11128e = -1;

    /* renamed from: c */
    public Map<Integer, AbstractC3722a> f11126c = new LinkedHashMap();

    /* renamed from: d */
    public Map<Integer, String> f11127d = new LinkedHashMap();

    /* renamed from: com.tencent.smtt.sdk.e$a */
    /* loaded from: classes2.dex */
    public interface AbstractC3722a {
        /* renamed from: a */
        void mo11767a(String str);
    }

    /* renamed from: a */
    public static C3721e m11770a() {
        if (f11125b == null) {
            f11125b = new C3721e();
        }
        return f11125b;
    }

    /* renamed from: a */
    public void m11769a(int i, AbstractC3722a aVar) {
        String str;
        String str2;
        StringBuilder sb;
        String sb2;
        if (this.f11127d.containsKey(Integer.valueOf(i))) {
            String str3 = this.f11127d.get(Integer.valueOf(i));
            this.f11127d.remove(Integer.valueOf(i));
            aVar.mo11767a(str3);
            str = f11124a;
            sb2 = "Executed command: " + i + ", extra: " + str3 + ", emergency configuration has requested";
        } else {
            if (this.f11128e == -1) {
                this.f11126c.put(Integer.valueOf(i), aVar);
                str = f11124a;
                sb = new StringBuilder();
                sb.append("Emergency configuration has not yet dispatched. Command query: ");
                sb.append(i);
                str2 = " has been suspended";
            } else {
                str = f11124a;
                sb = new StringBuilder();
                sb.append("Emergency configuration has been dispatched, status: ");
                sb.append(this.f11128e);
                sb.append(". Command query: ");
                sb.append(i);
                str2 = " ignored";
            }
            sb.append(str2);
            sb2 = sb.toString();
        }
        TbsLog.m11334i(str, sb2);
    }

    /* renamed from: a */
    public void m11768a(int i, Map<Integer, String> map) {
        String str = f11124a;
        TbsLog.m11334i(str, "Handle emergency commands in sdk, status: " + i);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (i == 0) {
            for (Integer num : map.keySet()) {
                if (this.f11126c.containsKey(num)) {
                    AbstractC3722a aVar = this.f11126c.get(num);
                    if (aVar != null) {
                        aVar.mo11767a(map.get(num));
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
            this.f11126c.clear();
            String str3 = f11124a;
            TbsLog.m11334i(str3, "Handle emergency commands failed, ignore all unhandled emergencies, status: " + i);
        }
        this.f11127d = linkedHashMap;
        this.f11128e = i;
    }
}
