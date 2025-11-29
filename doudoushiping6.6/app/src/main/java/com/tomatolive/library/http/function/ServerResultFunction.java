package com.tomatolive.library.http.function;

import com.tomatolive.library.http.HttpResultModel;
import com.tomatolive.library.http.exception.ServerException;
import io.reactivex.annotations.AbstractC17758e;
import io.reactivex.p468c.AbstractC17774h;

/* loaded from: classes3.dex */
public class ServerResultFunction<T> implements AbstractC17774h<HttpResultModel<T>, T> {
    @Override // io.reactivex.p468c.AbstractC17774h
    public /* bridge */ /* synthetic */ Object apply(@AbstractC17758e Object obj) throws Exception {
        return apply((HttpResultModel) ((HttpResultModel) obj));
    }

    public T apply(@AbstractC17758e HttpResultModel<T> httpResultModel) {
        if (httpResultModel.isSuccess()) {
            return httpResultModel.getData();
        }
        throw new ServerException(httpResultModel.getCode(), httpResultModel.getMessage());
    }
}
