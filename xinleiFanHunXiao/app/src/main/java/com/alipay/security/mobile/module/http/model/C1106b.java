package com.alipay.security.mobile.module.http.model;

import com.alipay.security.mobile.module.p017a.C1081a;
import com.alipay.tscenter.biz.rpc.report.general.model.DataReportRequest;
import com.alipay.tscenter.biz.rpc.report.general.model.DataReportResult;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.alipay.security.mobile.module.http.model.b */
/* loaded from: classes.dex */
public class C1106b {
    /* renamed from: a */
    public static C1107c m1907a(DataReportResult dataReportResult) {
        C1107c cVar = new C1107c();
        if (dataReportResult == null) {
            return null;
        }
        cVar.f774a = dataReportResult.success;
        cVar.f775b = dataReportResult.resultCode;
        Map<String, String> map = dataReportResult.resultData;
        if (map != null) {
            cVar.f781h = map.get("apdid");
            cVar.f782i = map.get("apdidToken");
            cVar.f785l = map.get("dynamicKey");
            cVar.f786m = map.get("timeInterval");
            cVar.f787n = map.get("webrtcUrl");
            cVar.f788o = "";
            String str = map.get("drmSwitch");
            if (C1081a.m2014b(str)) {
                if (str.length() > 0) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(str.charAt(0));
                    cVar.f783j = sb.toString();
                }
                if (str.length() >= 3) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(str.charAt(2));
                    cVar.f784k = sb2.toString();
                }
            }
            if (map.containsKey("apse_degrade")) {
                cVar.f789p = map.get("apse_degrade");
            }
        }
        return cVar;
    }

    /* renamed from: a */
    public static DataReportRequest m1908a(C1108d dVar) {
        DataReportRequest dataReportRequest = new DataReportRequest();
        if (dVar == null) {
            return null;
        }
        dataReportRequest.f802os = dVar.f790a;
        dataReportRequest.rpcVersion = dVar.f799j;
        dataReportRequest.bizType = "1";
        dataReportRequest.bizData = new HashMap();
        dataReportRequest.bizData.put("apdid", dVar.f791b);
        dataReportRequest.bizData.put("apdidToken", dVar.f792c);
        dataReportRequest.bizData.put("umidToken", dVar.f793d);
        dataReportRequest.bizData.put("dynamicKey", dVar.f794e);
        dataReportRequest.deviceData = dVar.f795f;
        return dataReportRequest;
    }
}
