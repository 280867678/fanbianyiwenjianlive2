package com.lzy.okgo.request.base;

import com.lzy.okgo.p286f.HttpUtils;
import com.lzy.okgo.request.base.NoBodyRequest;
import okhttp3.C7478ab;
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
    public C7478ab.C7479a m12503a(RequestBody acVar) {
        this.url = HttpUtils.m12618a(this.baseUrl, this.params.urlParamsMap);
        return HttpUtils.m12617a(new C7478ab.C7479a(), this.headers);
    }
}
