package com.tomatolive.library.http.function;

import com.tomatolive.library.http.HttpResultModel;
import com.tomatolive.library.http.exception.ServerException;

/* loaded from: classes2.dex */
public class ServerResultFunction<T> implements ns<HttpResultModel<T>, T> {
    @Override // defpackage.ns
    public /* bridge */ /* synthetic */ Object apply(Object obj) throws Exception {
        return apply((HttpResultModel) ((HttpResultModel) obj));
    }

    public T apply(HttpResultModel<T> httpResultModel) {
        if (httpResultModel.isSuccess()) {
            return httpResultModel.getData();
        }
        throw new ServerException(httpResultModel.getCode(), httpResultModel.getMessage());
    }
}
