package com.efs.sdk.base.core.util.p309b;

import com.efs.sdk.base.core.util.p308a.RunnableC4102e;
import com.efs.sdk.base.http.HttpResponse;

/* renamed from: com.efs.sdk.base.core.util.b.c */
/* loaded from: classes.dex */
public final class C4107c extends RunnableC4102e<HttpResponse> {

    /* renamed from: a */
    public C4106b f15297a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C4107c(C4106b c4106b) {
        super(c4106b);
        this.f15297a = c4106b;
    }

    /* renamed from: b */
    public final HttpResponse mo14523b() {
        this.f15297a.f15294e = "post";
        return mo14516a();
    }
}
