package com.alipay.p094b.p095a.p096a.p102e.p104b;

import com.alipay.p094b.p095a.p096a.p097a.C1391a;
import com.alipay.tscenter.biz.rpc.report.general.model.DataReportRequest;
import com.alipay.tscenter.biz.rpc.report.general.model.DataReportResult;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.alipay.b.a.a.e.b.b */
/* loaded from: classes.dex */
public class C1414b {
    /* renamed from: a */
    public static C1415c m29006a(DataReportResult dataReportResult) {
        C1415c cVar = new C1415c();
        if (dataReportResult == null) {
            return null;
        }
        cVar.f9534a = dataReportResult.success;
        cVar.f9535b = dataReportResult.resultCode;
        Map<String, String> map = dataReportResult.resultData;
        if (map != null) {
            cVar.f9541h = map.get("apdid");
            cVar.f9542i = map.get("apdidToken");
            cVar.f9545l = map.get("dynamicKey");
            cVar.f9546m = map.get("timeInterval");
            cVar.f9547n = map.get("webrtcUrl");
            cVar.f9548o = "";
            String str = map.get("drmSwitch");
            if (C1391a.m29110b(str)) {
                if (str.length() > 0) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(str.charAt(0));
                    cVar.f9543j = sb.toString();
                }
                if (str.length() >= 3) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(str.charAt(2));
                    cVar.f9544k = sb2.toString();
                }
            }
            if (map.containsKey("apse_degrade")) {
                cVar.f9549p = map.get("apse_degrade");
            }
        }
        return cVar;
    }

    /* renamed from: a */
    public static DataReportRequest m29007a(C1416d dVar) {
        DataReportRequest dataReportRequest = new DataReportRequest();
        if (dVar == null) {
            return null;
        }
        dataReportRequest.f10110os = dVar.f9550a;
        dataReportRequest.rpcVersion = dVar.f9559j;
        dataReportRequest.bizType = "1";
        dataReportRequest.bizData = new HashMap();
        dataReportRequest.bizData.put("apdid", dVar.f9551b);
        dataReportRequest.bizData.put("apdidToken", dVar.f9552c);
        dataReportRequest.bizData.put("umidToken", dVar.f9553d);
        dataReportRequest.bizData.put("dynamicKey", dVar.f9554e);
        dataReportRequest.deviceData = dVar.f9555f;
        return dataReportRequest;
    }
}
