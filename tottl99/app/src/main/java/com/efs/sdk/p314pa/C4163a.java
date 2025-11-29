package com.efs.sdk.p314pa;

import com.efs.sdk.base.integrationtesting.IntegrationTestingUtil;

/* renamed from: com.efs.sdk.pa.a */
/* loaded from: classes.dex */
public final class C4163a implements PAANRListener {

    /* renamed from: a */
    private PAFactory f15466a;

    /* renamed from: b */
    private PATraceListener f15467b;

    public C4163a(PAFactory pAFactory) {
        this.f15466a = pAFactory;
        this.f15467b = pAFactory.getTraceListener();
        boolean enableTracer = pAFactory.getConfigManager().enableTracer();
        if (enableTracer || IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
            C4177c.m18004a(this.f15466a, "patracepv", null);
        }
        PATraceListener pATraceListener = this.f15467b;
        if (pATraceListener != null) {
            pATraceListener.onCheck(enableTracer);
        }
    }

    @Override // com.efs.sdk.p314pa.PAANRListener
    public final void anrStack(String str) {
        if (str == null || str.length() <= 200) {
            return;
        }
        C4177c.m18004a(this.f15466a, "patrace", str);
        PATraceListener pATraceListener = this.f15467b;
        if (pATraceListener == null) {
            return;
        }
        pATraceListener.onAnrTrace();
    }

    @Override // com.efs.sdk.p314pa.PAANRListener
    public final void unexcept(Object obj) {
        PATraceListener pATraceListener = this.f15467b;
        if (pATraceListener != null) {
            pATraceListener.onUnexcept(obj);
        }
    }
}
