package com.lzy.okgo.p280b;

import com.lzy.okgo.model.Progress;
import com.lzy.okgo.model.Response;
import com.lzy.okgo.p281c.Converter;
import com.lzy.okgo.request.base.Request;

/* renamed from: com.lzy.okgo.b.c */
/* loaded from: classes2.dex */
public interface Callback<T> extends Converter<T> {
    void downloadProgress(Progress progress);

    void onCacheSuccess(Response<T> bVar);

    void onError(Response<T> bVar);

    void onFinish();

    void onStart(Request<T, ? extends Request> request);

    void onSuccess(Response<T> bVar);

    void uploadProgress(Progress progress);
}
