package com.lzy.okgo.request;

import com.lzy.okgo.model.HttpMethod;
import com.lzy.okgo.request.base.BodyRequest;
import okhttp3.C7478ab;
import okhttp3.RequestBody;

/* loaded from: classes2.dex */
public class DeleteRequest<T> extends BodyRequest<T, DeleteRequest<T>> {
    public DeleteRequest(String str) {
        super(str);
    }

    @Override // com.lzy.okgo.request.base.Request
    public HttpMethod getMethod() {
        return HttpMethod.DELETE;
    }

    @Override // com.lzy.okgo.request.base.Request
    public C7478ab generateRequest(RequestBody acVar) {
        return m12504a(acVar).m1867b(acVar).m1878a(this.url).m1879a(this.f28386d).m1864d();
    }
}
