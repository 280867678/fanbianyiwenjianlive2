package com.lzy.okgo.request.base;

import com.lzy.okgo.p262f.HttpUtils;
import com.lzy.okgo.request.base.NoBodyRequest;
import okhttp3.C6410ab;
import okhttp3.RequestBody;

/* loaded from: classes2.dex */
public abstract class NoBodyRequest<T, R extends NoBodyRequest> extends Request<T, R> {
    private static final long serialVersionUID = 1200621102761691196L;

    @Override // com.lzy.okgo.request.base.Request
    public RequestBody generateRequestBody() {
        return null;
    }

    public NoBodyRequest(String str) {
        super(str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public C6410ab.C6411a m10091a(RequestBody acVar) {
        this.url = HttpUtils.m10205a(this.baseUrl, this.params.urlParamsMap);
        return HttpUtils.m10204a(new C6410ab.C6411a(), this.headers);
    }
}
