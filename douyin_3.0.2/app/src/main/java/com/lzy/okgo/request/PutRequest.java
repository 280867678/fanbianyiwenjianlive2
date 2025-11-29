package com.lzy.okgo.request;

import com.lzy.okgo.model.HttpMethod;
import com.lzy.okgo.request.base.BodyRequest;
import okhttp3.C6410ab;
import okhttp3.RequestBody;

/* loaded from: classes2.dex */
public class PutRequest<T> extends BodyRequest<T, PutRequest<T>> {
    public PutRequest(String str) {
        super(str);
    }

    @Override // com.lzy.okgo.request.base.Request
    public HttpMethod getMethod() {
        return HttpMethod.PUT;
    }

    @Override // com.lzy.okgo.request.base.Request
    public C6410ab generateRequest(RequestBody acVar) {
        return m10092a(acVar).m1865c(acVar).m1878a(this.url).m1879a(this.f26202d).m1864d();
    }
}
