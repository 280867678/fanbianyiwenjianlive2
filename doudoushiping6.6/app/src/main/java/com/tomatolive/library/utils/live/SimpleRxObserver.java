package com.tomatolive.library.utils.live;

import android.content.Context;
import android.support.p019v4.app.FragmentActivity;
import com.blankj.utilcode.util.C3654ba;
import com.tomatolive.library.http.exception.ApiException;
import com.tomatolive.library.utils.AppUtils;
import io.reactivex.AbstractC17742ag;
import io.reactivex.annotations.AbstractC17758e;
import io.reactivex.disposables.AbstractC17789b;
import java.lang.ref.WeakReference;

/* loaded from: classes3.dex */
public abstract class SimpleRxObserver<T> implements AbstractC17742ag<T> {
    private WeakReference<Context> context;
    private boolean isToastErrorMsg;

    public abstract void accept(T t);

    @Override // io.reactivex.AbstractC17742ag
    public void onComplete() {
    }

    public void onError(int i, String str) {
    }

    @Override // io.reactivex.AbstractC17742ag
    public void onSubscribe(@AbstractC17758e AbstractC17789b bVar) {
    }

    public SimpleRxObserver() {
        this.isToastErrorMsg = true;
    }

    public SimpleRxObserver(Context context) {
        this(context, true);
    }

    public SimpleRxObserver(Context context, boolean z) {
        this.isToastErrorMsg = true;
        this.context = new WeakReference<>(context);
        this.isToastErrorMsg = z;
    }

    public SimpleRxObserver(boolean z) {
        this.isToastErrorMsg = true;
        this.isToastErrorMsg = z;
    }

    @Override // io.reactivex.AbstractC17742ag
    public void onError(Throwable th) {
        th.printStackTrace();
        if (th instanceof ApiException) {
            ApiException apiException = (ApiException) th;
            int code = apiException.getCode();
            onError(code, apiException.getMsg());
            if (AppUtils.isTokenInvalidErrorCode(code)) {
                WeakReference<Context> weakReference = this.context;
                if (weakReference != null && weakReference.get() != null) {
                    Context context = this.context.get();
                    if (context instanceof FragmentActivity) {
                        AppUtils.handlerTokenInvalid(context);
                    }
                }
            } else if (this.isToastErrorMsg && AppUtils.isToastAPIRequestErrorMsg(code, apiException.getMsg())) {
                C3654ba.m58857a(apiException.getMsg());
            }
        }
    }

    @Override // io.reactivex.AbstractC17742ag
    public void onNext(@AbstractC17758e T t) {
        accept(t);
    }
}
