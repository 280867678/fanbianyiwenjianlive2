package com.efs.sdk.base.core.p301c;

import com.efs.sdk.base.core.p304d.C4073b;
import com.efs.sdk.base.http.HttpResponse;

/* renamed from: com.efs.sdk.base.core.c.e */
/* loaded from: classes.dex */
public final class RunnableC4055e implements Runnable {

    /* renamed from: a */
    private C4073b f15180a;

    /* renamed from: b */
    private AbstractC4052c f15181b;

    /* renamed from: c */
    private String f15182c;

    public RunnableC4055e(C4073b c4073b, AbstractC4052c abstractC4052c, String str) {
        this.f15180a = c4073b;
        this.f15181b = abstractC4052c;
        this.f15182c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractC4052c abstractC4052c;
        C4073b c4073b = this.f15180a;
        HttpResponse httpResponse = (c4073b == null || (abstractC4052c = this.f15181b) == null) ? new HttpResponse() : abstractC4052c.mo14426a(c4073b, true);
        HandlerC4053d.m17777a().mo14429a(this.f15182c, httpResponse.succ ? 0 : httpResponse.getHttpCode());
        this.f15182c = null;
        this.f15181b = null;
    }
}
