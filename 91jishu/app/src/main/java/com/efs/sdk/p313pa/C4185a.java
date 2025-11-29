package com.efs.sdk.p313pa;

import com.efs.sdk.base.integrationtesting.IntegrationTestingUtil;

/* renamed from: com.efs.sdk.pa.a */
/* loaded from: classes.dex */
public final class C4185a implements PAANRListener {

    /* renamed from: a */
    private PAFactory f15478a;

    /* renamed from: b */
    private PATraceListener f15479b;

    public C4185a(PAFactory pAFactory) {
        this.f15478a = pAFactory;
        this.f15479b = pAFactory.getTraceListener();
        boolean enableTracer = pAFactory.getConfigManager().enableTracer();
        if (enableTracer || IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
            C4199c.m12443a(this.f15478a, "patracepv", null);
        }
        PATraceListener pATraceListener = this.f15479b;
        if (pATraceListener != null) {
            pATraceListener.onCheck(enableTracer);
        }
    }

    @Override // com.efs.sdk.p313pa.PAANRListener
    public final void anrStack(String str) {
        if (str == null || str.length() <= 200) {
            return;
        }
        C4199c.m12443a(this.f15478a, "patrace", str);
        PATraceListener pATraceListener = this.f15479b;
        if (pATraceListener == null) {
            return;
        }
        pATraceListener.onAnrTrace();
    }

    @Override // com.efs.sdk.p313pa.PAANRListener
    public final void unexcept(Object obj) {
        PATraceListener pATraceListener = this.f15479b;
        if (pATraceListener != null) {
            pATraceListener.onUnexcept(obj);
        }
    }
}
