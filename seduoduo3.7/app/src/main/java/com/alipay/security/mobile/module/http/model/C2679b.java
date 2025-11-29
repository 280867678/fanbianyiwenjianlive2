package com.alipay.security.mobile.module.http.model;

import com.alipay.security.mobile.module.p325a.C2654a;
import com.alipay.tscenter.biz.rpc.report.general.model.DataReportRequest;
import com.alipay.tscenter.biz.rpc.report.general.model.DataReportResult;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.alipay.security.mobile.module.http.model.b */
/* loaded from: classes.dex */
public class C2679b {
    /* renamed from: a */
    public static C2680c m35210a(DataReportResult dataReportResult) {
        C2680c cVar = new C2680c();
        if (dataReportResult == null) {
            return null;
        }
        cVar.f9059a = dataReportResult.success;
        cVar.f9060b = dataReportResult.resultCode;
        Map<String, String> map = dataReportResult.resultData;
        if (map != null) {
            cVar.f9061c = map.get("apdid");
            cVar.f9062d = map.get("apdidToken");
            cVar.f9065g = map.get("dynamicKey");
            cVar.f9066h = map.get("timeInterval");
            cVar.f9067i = map.get("webrtcUrl");
            cVar.f9068j = "";
            String str = map.get("drmSwitch");
            if (C2654a.m35317b(str)) {
                if (str.length() > 0) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(str.charAt(0));
                    cVar.f9063e = sb.toString();
                }
                if (str.length() >= 3) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(str.charAt(2));
                    cVar.f9064f = sb2.toString();
                }
            }
            if (map.containsKey("apse_degrade")) {
                cVar.f9069k = map.get("apse_degrade");
            }
        }
        return cVar;
    }

    /* renamed from: a */
    public static DataReportRequest m35211a(C2681d dVar) {
        DataReportRequest dataReportRequest = new DataReportRequest();
        if (dVar == null) {
            return null;
        }
        dataReportRequest.f9082os = dVar.f9070a;
        dataReportRequest.rpcVersion = dVar.f9079j;
        dataReportRequest.bizType = "1";
        dataReportRequest.bizData = new HashMap();
        dataReportRequest.bizData.put("apdid", dVar.f9071b);
        dataReportRequest.bizData.put("apdidToken", dVar.f9072c);
        dataReportRequest.bizData.put("umidToken", dVar.f9073d);
        dataReportRequest.bizData.put("dynamicKey", dVar.f9074e);
        dataReportRequest.deviceData = dVar.f9075f;
        return dataReportRequest;
    }
}
