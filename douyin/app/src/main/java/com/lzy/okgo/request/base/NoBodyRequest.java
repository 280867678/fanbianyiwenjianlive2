package com.lzy.okgo.request.base;

import c.f.a.i.b;
import com.lzy.okgo.request.base.NoBodyRequest;
import okhttp3.b0;
import okhttp3.c0;

/* loaded from: classes2.dex */
public abstract class NoBodyRequest<T, R extends NoBodyRequest> extends Request<T, R> {
    private static final long serialVersionUID = 1200621102761691196L;

    public NoBodyRequest(String str) {
        super(str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public b0.a a(c0 c0Var) {
        this.url = b.a(this.baseUrl, this.params.urlParamsMap);
        return b.a(new b0.a(), this.headers);
    }

    @Override // com.lzy.okgo.request.base.Request
    public c0 generateRequestBody() {
        return null;
    }
}
