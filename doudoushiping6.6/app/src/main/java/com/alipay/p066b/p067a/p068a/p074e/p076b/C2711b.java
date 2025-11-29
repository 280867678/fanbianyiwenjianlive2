package com.alipay.p066b.p067a.p068a.p074e.p076b;

import com.alipay.p066b.p067a.p068a.p069a.C2688a;
import com.alipay.tscenter.biz.rpc.report.general.model.DataReportRequest;
import com.alipay.tscenter.biz.rpc.report.general.model.DataReportResult;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.alipay.b.a.a.e.b.b */
/* loaded from: classes2.dex */
public class C2711b {
    /* renamed from: a */
    public static C2712c m66896a(DataReportResult dataReportResult) {
        C2712c cVar = new C2712c();
        if (dataReportResult == null) {
            return null;
        }
        cVar.f5306a = dataReportResult.success;
        cVar.f5307b = dataReportResult.resultCode;
        Map<String, String> map = dataReportResult.resultData;
        if (map != null) {
            cVar.f5313h = map.get("apdid");
            cVar.f5314i = map.get("apdidToken");
            cVar.f5317l = map.get("dynamicKey");
            cVar.f5318m = map.get("timeInterval");
            cVar.f5319n = map.get("webrtcUrl");
            cVar.f5320o = "";
            String str = map.get("drmSwitch");
            if (C2688a.m67000b(str)) {
                if (str.length() > 0) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(str.charAt(0));
                    cVar.f5315j = sb.toString();
                }
                if (str.length() >= 3) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(str.charAt(2));
                    cVar.f5316k = sb2.toString();
                }
            }
            if (map.containsKey("apse_degrade")) {
                cVar.f5321p = map.get("apse_degrade");
            }
        }
        return cVar;
    }

    /* renamed from: a */
    public static DataReportRequest m66897a(C2713d dVar) {
        DataReportRequest dataReportRequest = new DataReportRequest();
        if (dVar == null) {
            return null;
        }
        dataReportRequest.f5862os = dVar.f5322a;
        dataReportRequest.rpcVersion = dVar.f5331j;
        dataReportRequest.bizType = "1";
        dataReportRequest.bizData = new HashMap();
        dataReportRequest.bizData.put("apdid", dVar.f5323b);
        dataReportRequest.bizData.put("apdidToken", dVar.f5324c);
        dataReportRequest.bizData.put("umidToken", dVar.f5325d);
        dataReportRequest.bizData.put("dynamicKey", dVar.f5326e);
        dataReportRequest.deviceData = dVar.f5327f;
        return dataReportRequest;
    }
}
