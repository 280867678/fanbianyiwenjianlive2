package com.efs.sdk.base.core.util.a;

import com.efs.sdk.base.http.HttpResponse;

/* loaded from: classes7.dex */
public final class c extends com.efs.sdk.base.core.util.concurrent.d<HttpResponse> {

    /* renamed from: a  reason: collision with root package name */
    public b f1239a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(b bVar) {
        super(bVar);
        this.f1239a = bVar;
    }

    public final HttpResponse b() {
        this.f1239a.e = "post";
        return a();
    }
}
