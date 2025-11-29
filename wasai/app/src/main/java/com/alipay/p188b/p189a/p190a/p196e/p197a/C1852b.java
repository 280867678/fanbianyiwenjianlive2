package com.alipay.p188b.p189a.p190a.p196e.p197a;

import com.alipay.p188b.p189a.p190a.p191a.C1831a;
import com.alipay.tscenter.biz.rpc.report.general.model.DataReportResult;
import java.util.Map;

/* renamed from: com.alipay.b.a.a.e.a.b */
/* loaded from: classes.dex */
public final class C1852b {
    /* renamed from: a */
    public static C1853c m16516a(DataReportResult dataReportResult) {
        C1853c cVar = new C1853c();
        if (dataReportResult == null) {
            return null;
        }
        cVar.f8121a = dataReportResult.success;
        cVar.f8122b = dataReportResult.resultCode;
        Map<String, String> map = dataReportResult.resultData;
        if (map != null) {
            cVar.f8123c = map.get("apdid");
            cVar.f8124d = map.get("apdidToken");
            cVar.f8127g = map.get("dynamicKey");
            cVar.f8128h = map.get("timeInterval");
            cVar.f8129i = map.get("webrtcUrl");
            cVar.f8130j = "";
            String str = map.get("drmSwitch");
            if (C1831a.m16617b(str)) {
                if (str.length() > 0) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(str.charAt(0));
                    cVar.f8125e = sb.toString();
                }
                if (str.length() >= 3) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(str.charAt(2));
                    cVar.f8126f = sb2.toString();
                }
            }
            if (map.containsKey("apse_degrade")) {
                cVar.f8131k = map.get("apse_degrade");
            }
        }
        return cVar;
    }
}
