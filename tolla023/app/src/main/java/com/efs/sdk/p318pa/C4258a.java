package com.efs.sdk.p318pa;

import com.efs.sdk.base.integrationtesting.IntegrationTestingUtil;

/* renamed from: com.efs.sdk.pa.a */
/* loaded from: classes.dex */
public final class C4258a implements PAANRListener {

    /* renamed from: a */
    private PAFactory f15651a;

    /* renamed from: b */
    private PATraceListener f15652b;

    public C4258a(PAFactory pAFactory) {
        this.f15651a = pAFactory;
        this.f15652b = pAFactory.getTraceListener();
        boolean enableTracer = pAFactory.getConfigManager().enableTracer();
        if (enableTracer || IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
            C4272c.m13354a(this.f15651a, "patracepv", null);
        }
        PATraceListener pATraceListener = this.f15652b;
        if (pATraceListener != null) {
            pATraceListener.onCheck(enableTracer);
        }
    }

    @Override // com.efs.sdk.p318pa.PAANRListener
    public final void anrStack(String str) {
        if (str == null || str.length() <= 200) {
            return;
        }
        C4272c.m13354a(this.f15651a, "patrace", str);
        PATraceListener pATraceListener = this.f15652b;
        if (pATraceListener == null) {
            return;
        }
        pATraceListener.onAnrTrace();
    }

    @Override // com.efs.sdk.p318pa.PAANRListener
    public final void unexcept(Object obj) {
        PATraceListener pATraceListener = this.f15652b;
        if (pATraceListener != null) {
            pATraceListener.onUnexcept(obj);
        }
    }
}
