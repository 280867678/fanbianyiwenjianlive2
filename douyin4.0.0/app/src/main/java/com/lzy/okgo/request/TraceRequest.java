package com.lzy.okgo.request;

import com.lzy.okgo.model.HttpMethod;
import com.lzy.okgo.request.base.NoBodyRequest;
import okhttp3.C7478ab;
import okhttp3.RequestBody;

/* loaded from: classes2.dex */
public class TraceRequest<T> extends NoBodyRequest<T, TraceRequest<T>> {
    public TraceRequest(String str) {
        super(str);
    }

    @Override // com.lzy.okgo.request.base.Request
    public HttpMethod getMethod() {
        return HttpMethod.TRACE;
    }

    @Override // com.lzy.okgo.request.base.Request
    public C7478ab generateRequest(RequestBody acVar) {
        return m12503a(acVar).m1876a("TRACE", acVar).m1878a(this.url).m1879a(this.f28386d).m1864d();
    }
}
