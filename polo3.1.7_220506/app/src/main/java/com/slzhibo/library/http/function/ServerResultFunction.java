package com.slzhibo.library.http.function;

import com.slzhibo.library.http.bean.HttpResultModel;
import com.slzhibo.library.http.exception.ServerException;
import io1.reactivex.functions.Function;

/* loaded from: classes2.dex */
public class ServerResultFunction<T> implements Function<HttpResultModel<T>, T> {
    @Override // p481f.p482a.p483a0.Function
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
