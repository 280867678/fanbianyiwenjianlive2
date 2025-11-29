package com.tomatolive.library.http;

import com.tomatolive.library.http.exception.ApiException;
import io.reactivex.AbstractC17742ag;
import io.reactivex.annotations.AbstractC17758e;
import io.reactivex.disposables.AbstractC17789b;

/* loaded from: classes5.dex */
public class StatisticsHttpRxObserver<T> implements AbstractC17742ag<T> {
    private ResultCallBack callBack;

    @Override // io.reactivex.AbstractC17742ag
    public void onComplete() {
    }

    @Override // io.reactivex.AbstractC17742ag
    public void onSubscribe(@AbstractC17758e AbstractC17789b bVar) {
    }

    public StatisticsHttpRxObserver(ResultCallBack<T> resultCallBack) {
        this.callBack = resultCallBack;
    }

    @Override // io.reactivex.AbstractC17742ag
    public void onError(Throwable th) {
        th.printStackTrace();
        try {
            ApiException apiException = (ApiException) th;
            if (this.callBack != null) {
                this.callBack.onError(apiException.getCode(), apiException.getMsg());
            }
        } catch (Exception unused) {
        }
    }

    @Override // io.reactivex.AbstractC17742ag
    public void onNext(@AbstractC17758e T t) {
        ResultCallBack resultCallBack = this.callBack;
        if (resultCallBack != null) {
            resultCallBack.onSuccess(t);
        }
    }
}
