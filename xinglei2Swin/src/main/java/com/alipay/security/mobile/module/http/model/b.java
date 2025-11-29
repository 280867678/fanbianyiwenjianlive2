package com.alipay.security.mobile.module.http.model;

import com.alipay.security.mobile.module.a.a;
import com.alipay.tscenter.biz.rpc.report.general.model.DataReportRequest;
import com.alipay.tscenter.biz.rpc.report.general.model.DataReportResult;
import java.util.HashMap;
import java.util.Map;

public class b {
    public static c a(DataReportResult dataReportResult) {
        a cVar = new c();
        if (dataReportResult == null) {
            return null;
        }
        cVar.a = dataReportResult.success;
        cVar.b = dataReportResult.resultCode;
        Map map = dataReportResult.resultData;
        if (map != null) {
            cVar.h = (String) map.get("apdid");
            cVar.i = (String) map.get("apdidToken");
            cVar.l = (String) map.get("dynamicKey");
            cVar.m = (String) map.get("timeInterval");
            cVar.n = (String) map.get("webrtcUrl");
            cVar.o = "";
            String str = (String) map.get("drmSwitch");
            if (a.b(str)) {
                StringBuilder stringBuilder;
                if (str.length() > 0) {
                    stringBuilder = new StringBuilder();
                    stringBuilder.append(str.charAt(0));
                    cVar.j = stringBuilder.toString();
                }
                if (str.length() >= 3) {
                    stringBuilder = new StringBuilder();
                    stringBuilder.append(str.charAt(2));
                    cVar.k = stringBuilder.toString();
                }
            }
            str = "apse_degrade";
            if (map.containsKey(str)) {
                cVar.p = (String) map.get(str);
            }
        }
        return cVar;
    }

    public static DataReportRequest a(d dVar) {
        DataReportRequest dataReportRequest = new DataReportRequest();
        if (dVar == null) {
            return null;
        }
        dataReportRequest.os = dVar.a;
        dataReportRequest.rpcVersion = dVar.j;
        dataReportRequest.bizType = "1";
        dataReportRequest.bizData = new HashMap();
        dataReportRequest.bizData.put("apdid", dVar.b);
        dataReportRequest.bizData.put("apdidToken", dVar.c);
        dataReportRequest.bizData.put("umidToken", dVar.d);
        dataReportRequest.bizData.put("dynamicKey", dVar.e);
        dataReportRequest.deviceData = dVar.f;
        return dataReportRequest;
    }
}
