package com.alipay.p188b.p189a.p190a.p196e;

import com.alipay.p188b.p189a.p190a.p191a.C1831a;
import com.alipay.tscenter.biz.rpc.report.general.AbstractC1942a;
import com.alipay.tscenter.biz.rpc.report.general.model.DataReportRequest;
import com.alipay.tscenter.biz.rpc.report.general.model.DataReportResult;

/* renamed from: com.alipay.b.a.a.e.c */
/* loaded from: classes.dex */
final class RunnableC1858c implements Runnable {

    /* renamed from: a */
    final /* synthetic */ DataReportRequest f8149a;

    /* renamed from: b */
    final /* synthetic */ C1855b f8150b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC1858c(C1855b bVar, DataReportRequest dataReportRequest) {
        this.f8150b = bVar;
        this.f8149a = dataReportRequest;
    }

    @Override // java.lang.Runnable
    public final void run() {
        DataReportResult dataReportResult;
        DataReportResult dataReportResult2;
        AbstractC1942a aVar;
        try {
            aVar = this.f8150b.f8146c;
            DataReportResult unused = C1855b.f8143e = aVar.m16325a();
        } catch (Throwable th) {
            DataReportResult unused2 = C1855b.f8143e = new DataReportResult();
            dataReportResult = C1855b.f8143e;
            dataReportResult.success = false;
            dataReportResult2 = C1855b.f8143e;
            dataReportResult2.resultCode = "static data rpc upload error, " + C1831a.m16619a(th);
            C1831a.m16619a(th);
        }
    }
}
