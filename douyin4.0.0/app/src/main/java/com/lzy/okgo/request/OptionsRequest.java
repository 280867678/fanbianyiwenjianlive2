package com.lzy.okgo.request;

import com.lzy.okgo.model.HttpMethod;
import com.lzy.okgo.request.base.BodyRequest;
import okhttp3.C7478ab;
import okhttp3.RequestBody;

/* loaded from: classes2.dex */
public class OptionsRequest<T> extends BodyRequest<T, OptionsRequest<T>> {
    public OptionsRequest(String str) {
        super(str);
    }

    @Override // com.lzy.okgo.request.base.Request
    public HttpMethod getMethod() {
        return HttpMethod.OPTIONS;
    }

    @Override // com.lzy.okgo.request.base.Request
    public C7478ab generateRequest(RequestBody acVar) {
        return m12504a(acVar).m1876a("OPTIONS", acVar).m1878a(this.url).m1879a(this.f28386d).m1864d();
    }
}
