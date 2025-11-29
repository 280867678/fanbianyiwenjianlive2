package com.efs.sdk.base.core.util.p308b;

import com.efs.sdk.base.core.util.p307a.RunnableC4123e;
import com.efs.sdk.base.http.HttpResponse;

/* renamed from: com.efs.sdk.base.core.util.b.c */
/* loaded from: classes.dex */
public final class C4128c extends RunnableC4123e<HttpResponse> {

    /* renamed from: a */
    public C4127b f15308a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C4128c(C4127b c4127b) {
        super(c4127b);
        this.f15308a = c4127b;
    }

    /* renamed from: b */
    public final HttpResponse m12528b() {
        this.f15308a.f15305e = "post";
        return m12549a();
    }
}
