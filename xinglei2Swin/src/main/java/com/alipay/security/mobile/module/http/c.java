package com.alipay.security.mobile.module.http;

import com.alipay.security.mobile.module.a.a;
import com.alipay.tscenter.biz.rpc.report.general.model.DataReportRequest;
import com.alipay.tscenter.biz.rpc.report.general.model.DataReportResult;

class c implements Runnable {
    final /* synthetic */ DataReportRequest a;
    final /* synthetic */ b b;

    c(b bVar, DataReportRequest dataReportRequest) {
        this.b = bVar;
        this.a = dataReportRequest;
    }

    public void run() {
        try {
            b.e = this.b.c.reportData(this.a);
        } catch (Throwable th) {
            b.e = new DataReportResult();
            b.e.success = false;
            DataReportResult a = b.e;
            StringBuilder stringBuilder = new StringBuilder("static data rpc upload error, ");
            stringBuilder.append(a.a(th));
            a.resultCode = stringBuilder.toString();
            new StringBuilder("rpc failed:").append(a.a(th));
        }
    }
}
