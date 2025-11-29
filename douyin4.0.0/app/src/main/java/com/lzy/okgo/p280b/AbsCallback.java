package com.lzy.okgo.p280b;

import com.lzy.okgo.model.Progress;
import com.lzy.okgo.model.Response;
import com.lzy.okgo.p286f.OkLogger;
import com.lzy.okgo.request.base.Request;

/* renamed from: com.lzy.okgo.b.a */
/* loaded from: classes2.dex */
public abstract class AbsCallback<T> implements Callback<T> {
    @Override // com.lzy.okgo.p280b.Callback
    public void downloadProgress(Progress progress) {
    }

    @Override // com.lzy.okgo.p280b.Callback
    public void onCacheSuccess(Response<T> bVar) {
    }

    @Override // com.lzy.okgo.p280b.Callback
    public void onFinish() {
    }

    @Override // com.lzy.okgo.p280b.Callback
    public void onStart(Request<T, ? extends Request> request) {
    }

    @Override // com.lzy.okgo.p280b.Callback
    public void uploadProgress(Progress progress) {
    }

    @Override // com.lzy.okgo.p280b.Callback
    public void onError(Response<T> bVar) {
        OkLogger.m12547a(bVar.m12513f());
    }
}
