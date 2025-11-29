package com.efs.sdk.base.core.p300c;

import com.efs.sdk.base.core.p303d.C4094b;
import com.efs.sdk.base.http.HttpResponse;

/* renamed from: com.efs.sdk.base.core.c.e */
/* loaded from: classes.dex */
public final class RunnableC4076e implements Runnable {

    /* renamed from: a */
    private C4094b f15191a;

    /* renamed from: b */
    private AbstractC4073c f15192b;

    /* renamed from: c */
    private String f15193c;

    public RunnableC4076e(C4094b c4094b, AbstractC4073c abstractC4073c, String str) {
        this.f15191a = c4094b;
        this.f15192b = abstractC4073c;
        this.f15193c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractC4073c abstractC4073c;
        C4094b c4094b = this.f15191a;
        HttpResponse httpResponse = (c4094b == null || (abstractC4073c = this.f15192b) == null) ? new HttpResponse() : abstractC4073c.mo12589a(c4094b, true);
        HandlerC4074d.m12650a().m12649a(this.f15193c, httpResponse.succ ? 0 : httpResponse.getHttpCode());
        this.f15193c = null;
        this.f15192b = null;
    }
}
