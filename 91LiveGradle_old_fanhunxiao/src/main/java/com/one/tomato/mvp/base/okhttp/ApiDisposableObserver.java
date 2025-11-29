package com.one.tomato.mvp.base.okhttp;

import com.one.tomato.entity.BaseResponse;
import com.one.tomato.thirdpart.domain.DomainRequest;
import com.one.tomato.utils.LogUtil;
import com.one.tomato.utils.NetWorkUtil;
import com.one.tomato.utils.ToastUtil;
import p114io.reactivex.observers.DisposableObserver;

public abstract class ApiDisposableObserver<T> extends DisposableObserver<BaseResponse<T>> {
    @Override // p114io.reactivex.Observer
    public void onComplete() {
    }

    /* access modifiers changed from: protected */
    public void onLoginResultCode(T t) {
    }

    public abstract void onResult(T t);

    public abstract void onResultError(ResponseThrowable responseThrowable);

    public void postMessage(String str) {
    }

    @Override // p114io.reactivex.Observer
    public /* bridge */ /* synthetic */ void onNext(Object obj) {
        onNext((BaseResponse) ((BaseResponse) obj));
    }

    @Override // p114io.reactivex.observers.DisposableObserver
    public void onStart() {
        super.onStart();
        if (!NetWorkUtil.isNetworkConnected()) {
            LogUtil.m2058e("无网络，读取缓存数据");
            onComplete();
        }
    }

    public void onNext(BaseResponse<T> baseResponse) {
        baseResponse.getCode();
        int code = baseResponse.getCode();
        if (code == -8) {
            onLoginResultCode(baseResponse.getData());
        } else if (code == -3) {
            LogUtil.m2058e("token已过期，请重新登录");
            CallbackUtil.loginOut(false);
        } else if (code != 0) {
            ResponseThrowable responseThrowable = new ResponseThrowable(baseResponse.getMessage(), baseResponse.getCode());
            responseThrowable.setData(baseResponse.getData());
            LogUtil.m2058e("code = " + baseResponse.getCode() + ",message = " + baseResponse.getMessage());
            ToastUtil.showCenterToast(baseResponse.getMessage());
            onResultError(responseThrowable);
        } else {
            onResult(baseResponse.getData());
            postMessage(baseResponse.getMessage());
        }
    }

    @Override // p114io.reactivex.Observer
    public void onError(Throwable th) {
        th.printStackTrace();
        ResponseThrowable handleException = ExceptionHandle.handleException(th);
        LogUtil.m2058e("code = " + handleException.getCode() + ",message = " + handleException.getMessage());
        DomainRequest.getInstance().switchDomainUrlByType("server");
        onResultError(handleException);
    }
}
