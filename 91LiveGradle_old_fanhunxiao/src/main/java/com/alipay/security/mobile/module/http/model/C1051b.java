package com.alipay.security.mobile.module.http.model;

import com.alipay.security.mobile.module.p046a.C1027a;
import com.alipay.tscenter.biz.rpc.report.general.model.DataReportRequest;
import com.alipay.tscenter.biz.rpc.report.general.model.DataReportResult;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.alipay.security.mobile.module.http.model.b */
public class C1051b {
    /* renamed from: a */
    public static C1052c m1576a(DataReportResult dataReportResult) {
        C1052c cVar = new C1052c();
        if (dataReportResult == null) {
            return null;
        }
        cVar.f1157a = dataReportResult.success;
        cVar.f1158b = dataReportResult.resultCode;
        Map<String, String> map = dataReportResult.resultData;
        if (map != null) {
            cVar.f1159h = map.get("apdid");
            cVar.f1160i = map.get("apdidToken");
            cVar.f1163l = map.get("dynamicKey");
            cVar.f1164m = map.get("timeInterval");
            cVar.f1165n = map.get("webrtcUrl");
            cVar.f1166o = "";
            String str = map.get("drmSwitch");
            if (C1027a.m1469b(str)) {
                if (str.length() > 0) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(str.charAt(0));
                    cVar.f1161j = sb.toString();
                }
                if (str.length() >= 3) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(str.charAt(2));
                    cVar.f1162k = sb2.toString();
                }
            }
            if (map.containsKey("apse_degrade")) {
                cVar.f1167p = map.get("apse_degrade");
            }
        }
        return cVar;
    }

    /* renamed from: a */
    public static DataReportRequest m1577a(C1053d dVar) {
        DataReportRequest dataReportRequest = new DataReportRequest();
        if (dVar == null) {
            return null;
        }
        dataReportRequest.f1177os = dVar.f1168a;
        dataReportRequest.rpcVersion = dVar.f1174j;
        dataReportRequest.bizType = "1";
        dataReportRequest.bizData = new HashMap();
        dataReportRequest.bizData.put("apdid", dVar.f1169b);
        dataReportRequest.bizData.put("apdidToken", dVar.f1170c);
        dataReportRequest.bizData.put("umidToken", dVar.f1171d);
        dataReportRequest.bizData.put("dynamicKey", dVar.f1172e);
        dataReportRequest.deviceData = dVar.f1173f;
        return dataReportRequest;
    }
}
