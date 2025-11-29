package org.xutils.http;

import org.xutils.common.util.LogUtil;
import org.xutils.http.app.RequestTracker;
import org.xutils.http.request.UriRequest;

/* renamed from: org.xutils.http.b */
/* loaded from: classes.dex */
final class C21595b implements RequestTracker {

    /* renamed from: a */
    private final RequestTracker f66940a;

    public C21595b(RequestTracker requestTracker) {
        this.f66940a = requestTracker;
    }

    @Override // org.xutils.http.app.RequestTracker
    public void onWaiting(RequestParams requestParams) {
        try {
            this.f66940a.onWaiting(requestParams);
        } catch (Throwable th) {
            LogUtil.m973e(th.getMessage(), th);
        }
    }

    @Override // org.xutils.http.app.RequestTracker
    public void onStart(RequestParams requestParams) {
        try {
            this.f66940a.onStart(requestParams);
        } catch (Throwable th) {
            LogUtil.m973e(th.getMessage(), th);
        }
    }

    @Override // org.xutils.http.app.RequestTracker
    public void onRequestCreated(UriRequest uriRequest) {
        try {
            this.f66940a.onRequestCreated(uriRequest);
        } catch (Throwable th) {
            LogUtil.m973e(th.getMessage(), th);
        }
    }

    @Override // org.xutils.http.app.RequestTracker
    public void onCache(UriRequest uriRequest, Object obj) {
        try {
            this.f66940a.onCache(uriRequest, obj);
        } catch (Throwable th) {
            LogUtil.m973e(th.getMessage(), th);
        }
    }

    @Override // org.xutils.http.app.RequestTracker
    public void onSuccess(UriRequest uriRequest, Object obj) {
        try {
            this.f66940a.onSuccess(uriRequest, obj);
        } catch (Throwable th) {
            LogUtil.m973e(th.getMessage(), th);
        }
    }

    @Override // org.xutils.http.app.RequestTracker
    public void onCancelled(UriRequest uriRequest) {
        try {
            this.f66940a.onCancelled(uriRequest);
        } catch (Throwable th) {
            LogUtil.m973e(th.getMessage(), th);
        }
    }

    @Override // org.xutils.http.app.RequestTracker
    public void onError(UriRequest uriRequest, Throwable th, boolean z) {
        try {
            this.f66940a.onError(uriRequest, th, z);
        } catch (Throwable th2) {
            LogUtil.m973e(th2.getMessage(), th2);
        }
    }

    @Override // org.xutils.http.app.RequestTracker
    public void onFinished(UriRequest uriRequest) {
        try {
            this.f66940a.onFinished(uriRequest);
        } catch (Throwable th) {
            LogUtil.m973e(th.getMessage(), th);
        }
    }
}
