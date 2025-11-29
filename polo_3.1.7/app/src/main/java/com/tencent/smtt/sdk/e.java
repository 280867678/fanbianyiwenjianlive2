package com.tencent.smtt.sdk;

import com.tencent.smtt.utils.TbsLog;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    public static String f7044a = "SDKEcService";

    /* renamed from: b  reason: collision with root package name */
    public static e f7045b;

    /* renamed from: e  reason: collision with root package name */
    public int f7048e = -1;

    /* renamed from: c  reason: collision with root package name */
    public Map<Integer, a> f7046c = new LinkedHashMap();

    /* renamed from: d  reason: collision with root package name */
    public Map<Integer, String> f7047d = new LinkedHashMap();

    /* loaded from: classes2.dex */
    public interface a {
        void a(String str);
    }

    public static e a() {
        if (f7045b == null) {
            f7045b = new e();
        }
        return f7045b;
    }

    public void a(int i2, a aVar) {
        String str;
        String str2;
        StringBuilder sb;
        String sb2;
        if (this.f7047d.containsKey(Integer.valueOf(i2))) {
            String str3 = this.f7047d.get(Integer.valueOf(i2));
            this.f7047d.remove(Integer.valueOf(i2));
            aVar.a(str3);
            str = f7044a;
            sb2 = "Executed command: " + i2 + ", extra: " + str3 + ", emergency configuration has requested";
        } else {
            if (this.f7048e == -1) {
                this.f7046c.put(Integer.valueOf(i2), aVar);
                str = f7044a;
                sb = new StringBuilder();
                sb.append("Emergency configuration has not yet dispatched. Command query: ");
                sb.append(i2);
                str2 = " has been suspended";
            } else {
                str = f7044a;
                sb = new StringBuilder();
                sb.append("Emergency configuration has been dispatched, status: ");
                sb.append(this.f7048e);
                sb.append(". Command query: ");
                sb.append(i2);
                str2 = " ignored";
            }
            sb.append(str2);
            sb2 = sb.toString();
        }
        TbsLog.i(str, sb2);
    }

    public void a(int i2, Map<Integer, String> map) {
        String str = f7044a;
        TbsLog.i(str, "Handle emergency commands in sdk, status: " + i2);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (i2 == 0) {
            for (Integer num : map.keySet()) {
                if (this.f7046c.containsKey(num)) {
                    a aVar = this.f7046c.get(num);
                    if (aVar != null) {
                        aVar.a(map.get(num));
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
            this.f7046c.clear();
            String str3 = f7044a;
            TbsLog.i(str3, "Handle emergency commands failed, ignore all unhandled emergencies, status: " + i2);
        }
        this.f7047d = linkedHashMap;
        this.f7048e = i2;
    }
}
