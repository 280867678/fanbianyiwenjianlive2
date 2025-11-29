package com.alipay.p101b.p102a.p103a.p109e.p111b;

import com.alipay.p101b.p102a.p103a.p104a.C1603a;
import com.alipay.tscenter.biz.rpc.report.general.model.DataReportRequest;
import com.alipay.tscenter.biz.rpc.report.general.model.DataReportResult;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.alipay.b.a.a.e.b.b */
/* loaded from: classes.dex */
public class C1626b {
    /* renamed from: a */
    public static C1627c m32850a(DataReportResult dataReportResult) {
        C1627c cVar = new C1627c();
        if (dataReportResult == null) {
            return null;
        }
        cVar.f11064a = dataReportResult.success;
        cVar.f11065b = dataReportResult.resultCode;
        Map<String, String> map = dataReportResult.resultData;
        if (map != null) {
            cVar.f11071h = map.get("apdid");
            cVar.f11072i = map.get("apdidToken");
            cVar.f11075l = map.get("dynamicKey");
            cVar.f11076m = map.get("timeInterval");
            cVar.f11077n = map.get("webrtcUrl");
            cVar.f11078o = "";
            String str = map.get("drmSwitch");
            if (C1603a.m32954b(str)) {
                if (str.length() > 0) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(str.charAt(0));
                    cVar.f11073j = sb.toString();
                }
                if (str.length() >= 3) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(str.charAt(2));
                    cVar.f11074k = sb2.toString();
                }
            }
            if (map.containsKey("apse_degrade")) {
                cVar.f11079p = map.get("apse_degrade");
            }
        }
        return cVar;
    }

    /* renamed from: a */
    public static DataReportRequest m32851a(C1628d dVar) {
        DataReportRequest dataReportRequest = new DataReportRequest();
        if (dVar == null) {
            return null;
        }
        dataReportRequest.f11640os = dVar.f11080a;
        dataReportRequest.rpcVersion = dVar.f11089j;
        dataReportRequest.bizType = "1";
        dataReportRequest.bizData = new HashMap();
        dataReportRequest.bizData.put("apdid", dVar.f11081b);
        dataReportRequest.bizData.put("apdidToken", dVar.f11082c);
        dataReportRequest.bizData.put("umidToken", dVar.f11083d);
        dataReportRequest.bizData.put("dynamicKey", dVar.f11084e);
        dataReportRequest.deviceData = dVar.f11085f;
        return dataReportRequest;
    }
}
