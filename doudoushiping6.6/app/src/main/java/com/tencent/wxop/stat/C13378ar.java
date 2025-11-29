package com.tencent.wxop.stat;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.tencent.wxop.stat.ar */
/* loaded from: classes5.dex */
public class C13378ar implements AbstractC13426h {

    /* renamed from: a */
    final /* synthetic */ C13377aq f46797a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C13378ar(C13377aq aqVar) {
        this.f46797a = aqVar;
    }

    @Override // com.tencent.wxop.stat.AbstractC13426h
    /* renamed from: a */
    public void mo26157a() {
        StatServiceImpl.m26368c();
        if (C13381au.m26308b().m26327a() >= StatConfig.getMaxBatchReportCount()) {
            C13381au.m26308b().m26326a(StatConfig.getMaxBatchReportCount());
        }
    }

    @Override // com.tencent.wxop.stat.AbstractC13426h
    /* renamed from: b */
    public void mo26156b() {
        StatServiceImpl.m26365d();
    }
}
