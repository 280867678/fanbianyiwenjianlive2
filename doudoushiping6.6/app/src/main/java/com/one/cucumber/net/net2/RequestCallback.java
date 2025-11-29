package com.one.cucumber.net.net2;

import org.xutils.common.Callback;

/* loaded from: classes3.dex */
public abstract class RequestCallback<T> {
    public void before() {
    }

    public void cancel() {
    }

    public void onFail(BaseModel2<T> baseModel2, Throwable th) {
    }

    @Deprecated
    public void onFail(Throwable th) {
    }

    public void onFinish() {
    }

    public abstract void onSuccess(BaseModel2<T> baseModel2, boolean z);

    public void attach(Callback.Cancelable cancelable) {
        before();
    }
}
