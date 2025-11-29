package com.efs.sdk.pa;

import com.efs.sdk.base.integrationtesting.IntegrationTestingUtil;

/* loaded from: classes7.dex */
public final class a implements PAANRListener {

    /* renamed from: a  reason: collision with root package name */
    private PAFactory f1300a;

    /* renamed from: b  reason: collision with root package name */
    private PATraceListener f1301b;

    public a(PAFactory pAFactory) {
        this.f1300a = pAFactory;
        this.f1301b = pAFactory.getTraceListener();
        boolean enableTracer = pAFactory.getConfigManager().enableTracer();
        if (enableTracer || IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
            c.a(this.f1300a, "patracepv", null);
        }
        PATraceListener pATraceListener = this.f1301b;
        if (pATraceListener != null) {
            pATraceListener.onCheck(enableTracer);
        }
    }

    @Override // com.efs.sdk.pa.PAANRListener
    public final void anrStack(String str) {
        if (str == null || str.length() <= 200) {
            return;
        }
        c.a(this.f1300a, "patrace", str);
        PATraceListener pATraceListener = this.f1301b;
        if (pATraceListener == null) {
            return;
        }
        pATraceListener.onAnrTrace();
    }

    @Override // com.efs.sdk.pa.PAANRListener
    public final void unexcept(Object obj) {
        PATraceListener pATraceListener = this.f1301b;
        if (pATraceListener != null) {
            pATraceListener.onUnexcept(obj);
        }
    }
}
