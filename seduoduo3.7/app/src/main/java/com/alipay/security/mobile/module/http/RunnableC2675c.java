package com.alipay.security.mobile.module.http;

import com.alipay.security.mobile.module.p325a.C2654a;
import com.alipay.tscenter.biz.rpc.report.general.DataReportService;
import com.alipay.tscenter.biz.rpc.report.general.model.DataReportRequest;
import com.alipay.tscenter.biz.rpc.report.general.model.DataReportResult;

/* renamed from: com.alipay.security.mobile.module.http.c */
/* loaded from: classes.dex */
public class RunnableC2675c implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ DataReportRequest f9057a;

    /* renamed from: b */
    public final /* synthetic */ C2674b f9058b;

    public RunnableC2675c(C2674b bVar, DataReportRequest dataReportRequest) {
        this.f9058b = bVar;
        this.f9057a = dataReportRequest;
    }

    @Override // java.lang.Runnable
    public void run() {
        DataReportResult dataReportResult;
        DataReportResult dataReportResult2;
        DataReportService dataReportService;
        try {
            dataReportService = this.f9058b.f9056e;
            DataReportResult unused = C2674b.f9053b = dataReportService.reportData(this.f9057a);
        } catch (Throwable th) {
            DataReportResult unused2 = C2674b.f9053b = new DataReportResult();
            dataReportResult = C2674b.f9053b;
            dataReportResult.success = false;
            dataReportResult2 = C2674b.f9053b;
            dataReportResult2.resultCode = "static data rpc upload error, " + C2654a.m35319a(th);
            new StringBuilder("rpc failed:").append(C2654a.m35319a(th));
        }
    }
}
