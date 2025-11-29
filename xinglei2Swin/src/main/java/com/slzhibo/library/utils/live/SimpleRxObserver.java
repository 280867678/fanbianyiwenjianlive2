package com.slzhibo.library.utils.live;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.blankj.utilcode.util.ToastUtils;
import com.slzhibo.library.http.exception.ApiException;
import com.slzhibo.library.utils.AppUtils;
import io.reactivex.Observer;
import io.reactivex.annotations.NonNull;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;

public abstract class SimpleRxObserver<T> implements Observer<T> {
    private WeakReference<Context> context;
    private boolean isToastErrorMsg;

    public abstract void accept(T t);

    public void onComplete() {
    }

    public void onError(int i, String str) {
    }

    public void onSubscribe(@NonNull Disposable disposable) {
    }

    public SimpleRxObserver() {
        this.isToastErrorMsg = true;
    }

    public SimpleRxObserver(Context context) {
        this(context, true);
    }

    public SimpleRxObserver(Context context, boolean z) {
        this.isToastErrorMsg = true;
        this.context = new WeakReference(context);
        this.isToastErrorMsg = z;
    }

    public SimpleRxObserver(boolean z) {
        this.isToastErrorMsg = true;
        this.isToastErrorMsg = z;
    }

    public void onError(Throwable th) {
        th.printStackTrace();
        if (th instanceof ApiException) {
            ApiException apiException = (ApiException) th;
            int code = apiException.getCode();
            onError(code, apiException.getMsg());
            if (AppUtils.isTokenInvalidErrorCode(code)) {
                th = this.context;
                if (!(th == null || th.get() == null)) {
                    Context context = (Context) this.context.get();
                    if (context != null && (context instanceof FragmentActivity)) {
                        AppUtils.handlerTokenInvalid(context);
                    }
                }
            } else if (this.isToastErrorMsg && AppUtils.isToastAPIRequestErrorMsg(code, apiException.getMsg())) {
                ToastUtils.showShort(apiException.getMsg());
            }
        }
    }

    public void onNext(@NonNull T t) {
        accept(t);
    }
}
