package com.efs.sdk.base.core.p305c;

import com.efs.sdk.base.core.p308d.C4167b;
import com.efs.sdk.base.http.HttpResponse;

/* renamed from: com.efs.sdk.base.core.c.e */
/* loaded from: classes.dex */
public final class RunnableC4149e implements Runnable {

    /* renamed from: a */
    private C4167b f15364a;

    /* renamed from: b */
    private AbstractC4146c f15365b;

    /* renamed from: c */
    private String f15366c;

    public RunnableC4149e(C4167b c4167b, AbstractC4146c abstractC4146c, String str) {
        this.f15364a = c4167b;
        this.f15365b = abstractC4146c;
        this.f15366c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractC4146c abstractC4146c;
        C4167b c4167b = this.f15364a;
        HttpResponse httpResponse = (c4167b == null || (abstractC4146c = this.f15365b) == null) ? new HttpResponse() : abstractC4146c.mo13500a(c4167b, true);
        HandlerC4147d.m13561a().m13560a(this.f15366c, httpResponse.succ ? 0 : httpResponse.getHttpCode());
        this.f15366c = null;
        this.f15365b = null;
    }
}
