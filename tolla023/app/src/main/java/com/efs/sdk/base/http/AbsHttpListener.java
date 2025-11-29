package com.efs.sdk.base.http;

import com.efs.sdk.base.core.util.p312a.AbstractC4193b;

/* loaded from: classes.dex */
public abstract class AbsHttpListener implements AbstractC4193b<HttpResponse> {
    public abstract void onError(HttpResponse httpResponse);

    public abstract void onSuccess(HttpResponse httpResponse);

    @Override // com.efs.sdk.base.core.util.p312a.AbstractC4193b
    public void result(HttpResponse httpResponse) {
        if (httpResponse == null || !httpResponse.succ) {
            onError(httpResponse);
        } else {
            onSuccess(httpResponse);
        }
    }
}
