package com.lzy.okgo.request;

import com.lzy.okgo.model.HttpMethod;
import com.lzy.okgo.request.base.NoBodyRequest;
import okhttp3.C6410ab;
import okhttp3.RequestBody;

/* loaded from: classes2.dex */
public class HeadRequest<T> extends NoBodyRequest<T, HeadRequest<T>> {
    public HeadRequest(String str) {
        super(str);
    }

    @Override // com.lzy.okgo.request.base.Request
    public HttpMethod getMethod() {
        return HttpMethod.HEAD;
    }

    @Override // com.lzy.okgo.request.base.Request
    public C6410ab generateRequest(RequestBody acVar) {
        return m10091a(acVar).m1870b().m1878a(this.url).m1879a(this.f26202d).m1864d();
    }
}
