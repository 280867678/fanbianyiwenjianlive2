package com.lzy.okgo.p256b;

import com.lzy.okgo.model.Progress;
import com.lzy.okgo.model.Response;
import com.lzy.okgo.p262f.OkLogger;
import com.lzy.okgo.request.base.Request;

/* renamed from: com.lzy.okgo.b.a */
/* loaded from: classes2.dex */
public abstract class AbsCallback<T> implements Callback<T> {
    @Override // com.lzy.okgo.p256b.Callback
    public void downloadProgress(Progress progress) {
    }

    @Override // com.lzy.okgo.p256b.Callback
    public void onCacheSuccess(Response<T> bVar) {
    }

    @Override // com.lzy.okgo.p256b.Callback
    public void onFinish() {
    }

    @Override // com.lzy.okgo.p256b.Callback
    public void onStart(Request<T, ? extends Request> request) {
    }

    @Override // com.lzy.okgo.p256b.Callback
    public void uploadProgress(Progress progress) {
    }

    @Override // com.lzy.okgo.p256b.Callback
    public void onError(Response<T> bVar) {
        OkLogger.m10135a(bVar.m10101f());
    }
}
