package com.alipay.security.mobile.module.http;

import com.alipay.security.mobile.module.p046a.C1027a;
import com.alipay.tscenter.biz.rpc.report.general.model.DataReportRequest;
import com.alipay.tscenter.biz.rpc.report.general.model.DataReportResult;

/* renamed from: com.alipay.security.mobile.module.http.c */
class RunnableC1048c implements Runnable {

    /* renamed from: a */
    final /* synthetic */ DataReportRequest f1155a;

    /* renamed from: b */
    final /* synthetic */ C1047b f1156b;

    RunnableC1048c(C1047b bVar, DataReportRequest dataReportRequest) {
        this.f1156b = bVar;
        this.f1155a = dataReportRequest;
    }

    public void run() {
        try {
            C1047b.m1570a(C1047b.m1568a(this.f1156b).reportData(this.f1155a));
        } catch (Throwable th) {
            C1047b.m1570a(new DataReportResult());
            C1047b.m1569a().success = false;
            DataReportResult a = C1047b.m1569a();
            a.resultCode = "static data rpc upload error, " + C1027a.m1464a(th);
            new StringBuilder("rpc failed:").append(C1027a.m1464a(th));
        }
    }
}
