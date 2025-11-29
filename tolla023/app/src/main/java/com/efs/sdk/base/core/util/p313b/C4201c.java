package com.efs.sdk.base.core.util.p313b;

import com.efs.sdk.base.core.util.p312a.RunnableC4196e;
import com.efs.sdk.base.http.HttpResponse;

/* renamed from: com.efs.sdk.base.core.util.b.c */
/* loaded from: classes.dex */
public final class C4201c extends RunnableC4196e<HttpResponse> {

    /* renamed from: a */
    public C4200b f15481a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C4201c(C4200b c4200b) {
        super(c4200b);
        this.f15481a = c4200b;
    }

    /* renamed from: b */
    public final HttpResponse m13439b() {
        this.f15481a.f15478e = "post";
        return m13460a();
    }
}
