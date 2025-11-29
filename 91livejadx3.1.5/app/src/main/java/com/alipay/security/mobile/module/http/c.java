package com.alipay.security.mobile.module.http;

import com.alipay.security.mobile.module.a.a;
import com.alipay.tscenter.biz.rpc.report.general.DataReportService;
import com.alipay.tscenter.biz.rpc.report.general.model.DataReportRequest;
import com.alipay.tscenter.biz.rpc.report.general.model.DataReportResult;

/* loaded from: classes2.dex */
class c implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ DataReportRequest f431a;

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ b f432b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(b bVar, DataReportRequest dataReportRequest) {
        this.f432b = bVar;
        this.f431a = dataReportRequest;
    }

    @Override // java.lang.Runnable
    public void run() {
        DataReportResult dataReportResult;
        DataReportResult dataReportResult2;
        DataReportService dataReportService;
        try {
            dataReportService = this.f432b.c;
            DataReportResult unused = b.e = dataReportService.reportData(this.f431a);
        } catch (Throwable th) {
            DataReportResult unused2 = b.e = new DataReportResult();
            dataReportResult = b.e;
            dataReportResult.success = false;
            dataReportResult2 = b.e;
            dataReportResult2.resultCode = "static data rpc upload error, " + a.a(th);
            new StringBuilder("rpc failed:").append(a.a(th));
        }
    }
}
