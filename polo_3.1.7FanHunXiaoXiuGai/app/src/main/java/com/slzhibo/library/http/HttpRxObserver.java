package com.slzhibo.library.http;

import android.app.Activity;
import android.content.Context;
import android.support.p001v4.app.FragmentActivity;
import com.slzhibo.library.http.exception.ApiException;
import com.slzhibo.library.ui.view.dialog.LoadingDialog;
import com.slzhibo.library.ui.view.widget.StateView;
import com.slzhibo.library.utils.AppUtils;
import java.lang.ref.WeakReference;
import p067e.blankj.utilcode.util.ToastUtils;
import p067e.slzhibo.library.http.ResultCallBackImpl;
import io1.reactivex.Observer;
import io1.reactivex.disposables.Disposable;

/* loaded from: classes2.dex */
public class HttpRxObserver<T> implements Observer<T> {
    public ResultCallBack callBack;
    public WeakReference<Context> context;
    public LoadingDialog dialog;
    public boolean isShowLoadingLayout;
    public boolean isToastErrorMsg;
    public int progressType;
    public StateView stateLayout;

    public HttpRxObserver(Context context, ResultCallBack<T> resultCallBack) {
        this(context, resultCallBack, false);
    }

    private void dismissProgressDialog() {
        try {
            if (this.dialog != null && this.dialog.isShowing()) {
                this.dialog.dismiss();
            }
        } catch (Exception unused) {
        }
    }

    private void initProgressDialog() {
        Context context = this.context.get();
        if (context != null && this.dialog == null) {
            this.dialog = new LoadingDialog(context);
        }
    }

    private void showContentView() {
        if (this.progressType == 0) {
            dismissProgressDialog();
        } else {
            showStateLayoutContent();
        }
    }

    private void showErrorView() {
        if (this.progressType == 0) {
            dismissProgressDialog();
        } else {
            showStateLayoutError();
        }
    }

    private void showLoadingView() {
        if (this.progressType == 0) {
            showProgressDialog();
        } else {
            showStateLayoutLoading();
        }
    }

    private void showProgressDialog() {
        LoadingDialog loadingDialog;
        Context context = this.context.get();
        if (context != null && (loadingDialog = this.dialog) != null) {
            try {
                if (context instanceof Activity) {
                    Activity activity = (Activity) context;
                    if (!activity.isDestroyed() && !activity.isFinishing() && this.dialog != null && !this.dialog.isShowing()) {
                        this.dialog.show();
                    }
                } else if (loadingDialog != null && !loadingDialog.isShowing()) {
                    this.dialog.show();
                }
            } catch (Exception unused) {
            }
        }
    }

    private void showStateLayoutContent() {
        Context context = this.context.get();
        StateView stateView = this.stateLayout;
        if (stateView != null && context != null) {
            stateView.m14292b();
        }
    }

    private void showStateLayoutError() {
        Context context = this.context.get();
        StateView stateView = this.stateLayout;
        if (stateView != null && context != null) {
            stateView.m14287d();
        }
    }

    private void showStateLayoutLoading() {
        Context context = this.context.get();
        StateView stateView = this.stateLayout;
        if (stateView != null && context != null && this.isShowLoadingLayout) {
            stateView.m14289c();
        }
    }

    @Override // p481f.p482a.Observer
    public void onComplete() {
        showContentView();
    }

    @Override // p481f.p482a.Observer
    public void onError(Throwable th) {
        th.printStackTrace();
        try {
            ApiException apiException = (ApiException) th;
            if (this.callBack != null) {
                this.callBack.onError(apiException.getCode(), apiException.getMsg());
            }
            if (AppUtils.isTokenInvalidErrorCode(apiException.getCode())) {
                showStateLayoutContent();
                dismissProgressDialog();
                Context context = this.context.get();
                if (context != null && (context instanceof FragmentActivity)) {
                    AppUtils.handlerTokenInvalid(context);
                    return;
                }
                return;
            }
            showErrorView();
            if (this.isToastErrorMsg && AppUtils.isToastAPIRequestErrorMsg(apiException.getCode(), apiException.getMsg())) {
                ToastUtils.m10208a(apiException.getMsg());
            }
        } catch (Exception unused) {
            onComplete();
        }
    }

    @Override // p481f.p482a.Observer
    public void onNext(T t) {
        ResultCallBack resultCallBack = this.callBack;
        if (resultCallBack != null) {
            resultCallBack.onSuccess(t);
        }
    }

    @Override // p481f.p482a.Observer
    public void onSubscribe(Disposable bVar) {
        showLoadingView();
        ResultCallBack resultCallBack = this.callBack;
        if (resultCallBack != null && (resultCallBack instanceof ResultCallBackImpl)) {
            ((ResultCallBackImpl) resultCallBack).mo3534a(bVar);
        }
    }

    public HttpRxObserver(Context context, ResultCallBack<T> resultCallBack, boolean z) {
        this(context, (ResultCallBack) resultCallBack, z, true);
    }

    public HttpRxObserver(Context context, ResultCallBack<T> resultCallBack, boolean z, boolean z2) {
        this.dialog = null;
        this.isShowLoadingLayout = true;
        this.isToastErrorMsg = true;
        this.progressType = 0;
        this.context = new WeakReference<>(context);
        this.callBack = resultCallBack;
        this.isToastErrorMsg = z2;
        if (z) {
            initProgressDialog();
        }
    }

    private void initProgressDialog(String str) {
        Context context = this.context.get();
        if (context != null && this.dialog == null) {
            this.dialog = new LoadingDialog(context, str);
        }
    }

    public HttpRxObserver(Context context, ResultCallBack<T> resultCallBack, StateView stateView, boolean z) {
        this(context, resultCallBack, stateView, z, true);
    }

    public HttpRxObserver(Context context, ResultCallBack<T> resultCallBack, StateView stateView, boolean z, boolean z2) {
        this.dialog = null;
        this.isShowLoadingLayout = true;
        this.isToastErrorMsg = true;
        this.progressType = 0;
        this.context = new WeakReference<>(context);
        this.callBack = resultCallBack;
        this.stateLayout = stateView;
        this.progressType = 1;
        this.isShowLoadingLayout = z;
        this.isToastErrorMsg = z2;
    }
}
