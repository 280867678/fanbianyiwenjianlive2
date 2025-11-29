package com.tomatolive.library.http;

import android.content.Context;
import com.tomatolive.library.http.exception.ApiException;
import io.reactivex.disposables.b;
import io.reactivex.u;

/* loaded from: classes2.dex */
public class StatisticsHttpRxObserver<T> implements u<T> {
    private ResultCallBack callBack;

    public StatisticsHttpRxObserver(Context context, ResultCallBack<T> resultCallBack) {
        this.callBack = resultCallBack;
    }

    @Override // io.reactivex.u
    public void onComplete() {
    }

    @Override // io.reactivex.u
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

    @Override // io.reactivex.u
    public void onNext(T t) {
        ResultCallBack resultCallBack = this.callBack;
        if (resultCallBack != null) {
            resultCallBack.onSuccess(t);
        }
    }

    @Override // io.reactivex.u
    public void onSubscribe(b bVar) {
    }
}
