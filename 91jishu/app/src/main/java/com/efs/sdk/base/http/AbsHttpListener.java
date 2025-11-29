package com.efs.sdk.base.http;

import com.efs.sdk.base.core.util.p307a.AbstractC4120b;

/* loaded from: classes.dex */
public abstract class AbsHttpListener implements AbstractC4120b<HttpResponse> {
    public abstract void onError(HttpResponse httpResponse);

    public abstract void onSuccess(HttpResponse httpResponse);

    @Override // com.efs.sdk.base.core.util.p307a.AbstractC4120b
    public void result(HttpResponse httpResponse) {
        if (httpResponse == null || !httpResponse.succ) {
            onError(httpResponse);
        } else {
            onSuccess(httpResponse);
        }
    }
}
