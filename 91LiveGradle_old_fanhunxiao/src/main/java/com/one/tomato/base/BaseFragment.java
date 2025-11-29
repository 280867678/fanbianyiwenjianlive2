package com.one.tomato.base;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.support.annotation.Nullable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.one.tomato.dialog.LoadingDialog;
import com.one.tomato.entity.BaseModel;
import com.one.tomato.entity.event.LoginInfoEvent;
import com.one.tomato.mvp.base.bus.RxBus;
import com.one.tomato.mvp.base.bus.RxSubscriptions;
import com.one.tomato.net.LoginOutResponseObserver;
import com.one.tomato.net.LoginResponseObserver;
import com.one.tomato.net.ResponseObserver;
import com.trello.rxlifecycle2.components.support.RxFragment;
import org.xutils.C5236x;
import p112de.greenrobot.event.EventBus;
import p114io.reactivex.disposables.Disposable;
import p114io.reactivex.functions.Consumer;

public class BaseFragment extends RxFragment implements ResponseObserver, LoginResponseObserver, LoginOutResponseObserver {
    protected String TAG;
    private boolean injected = false;
    protected boolean isLazyLoad;
    protected boolean isViewCreated;
    private LoadingDialog loadingDialog;
    protected Context mContext = null;
    private Disposable observeLogInAndOut;

    public void onEventMainThread(LoginInfoEvent loginInfoEvent) {
    }

    /* access modifiers changed from: protected */
    public void onInvisibleLoad() {
    }

    /* access modifiers changed from: protected */
    public void onLazyLoad() {
    }

    @Override // com.one.tomato.net.LoginResponseObserver
    public void onLoginCancel() {
    }

    @Override // com.one.tomato.net.LoginResponseObserver
    public void onLoginFail() {
    }

    @Override // com.one.tomato.net.LoginOutResponseObserver
    public void onLoginOutFail() {
    }

    @Override // com.one.tomato.net.LoginOutResponseObserver
    public void onLoginOutSuccess() {
    }

    @Override // com.one.tomato.net.LoginResponseObserver
    public void onLoginSuccess() {
    }

    /* access modifiers changed from: protected */
    public void onVisibleLoad() {
    }

    /* access modifiers changed from: protected */
    public void rePlaceLazyLoad() {
    }

    @Override // android.support.p002v4.app.Fragment, com.trello.rxlifecycle2.components.support.RxFragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.TAG = getClass().getSimpleName();
        this.mContext = getActivity();
        EventBus.getDefault().register(this);
        registerLoginRxBus();
    }

    @Override // android.support.p002v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        super.onCreateView(layoutInflater, viewGroup, bundle);
        this.injected = true;
        this.isViewCreated = true;
        return C5236x.view().inject(this, layoutInflater, viewGroup);
    }

    @Override // android.support.p002v4.app.Fragment, com.trello.rxlifecycle2.components.support.RxFragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (!this.injected) {
            C5236x.view().inject(this, getView());
        }
        this.isViewCreated = true;
    }

    @Override // android.support.p002v4.app.Fragment
    public void setUserVisibleHint(boolean z) {
        if (z && this.isViewCreated && !this.isLazyLoad) {
            onLazyLoad();
            this.isLazyLoad = true;
            rePlaceLazyLoad();
        } else if (z && this.isViewCreated) {
            onVisibleLoad();
        } else if (this.isViewCreated && !z) {
            onInvisibleLoad();
        }
    }

    public String getTAG() {
        return this.TAG;
    }

    @Override // android.support.p002v4.app.Fragment, com.trello.rxlifecycle2.components.support.RxFragment
    public void onResume() {
        super.onResume();
    }

    @Override // android.support.p002v4.app.Fragment, com.trello.rxlifecycle2.components.support.RxFragment
    public void onStop() {
        super.onStop();
    }

    public void hideWaitingDialog() {
        initLoadingDialogHelper();
        LoadingDialog loadingDialog2 = this.loadingDialog;
        if (loadingDialog2 != null && loadingDialog2.isShowing()) {
            try {
                this.loadingDialog.dismiss();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private void initLoadingDialogHelper() {
        if (this.loadingDialog == null) {
            this.loadingDialog = new LoadingDialog(this.mContext);
        }
    }

    @Override // com.one.tomato.net.ResponseObserver
    public void handleResponse(Message message) {
        hideWaitingDialog();
        BaseModel baseModel = (BaseModel) message.obj;
        int i = message.what;
    }

    @Override // com.one.tomato.net.ResponseObserver
    public boolean handleResponseError(Message message) {
        hideWaitingDialog();
        BaseModel baseModel = (BaseModel) message.obj;
        return false;
    }

    @Override // com.one.tomato.net.ResponseObserver
    public boolean handleHttpRequestError(Message message) {
        hideWaitingDialog();
        BaseModel baseModel = (BaseModel) message.obj;
        handleResponseError(message);
        return false;
    }

    @Override // com.one.tomato.net.ResponseObserver
    public boolean handleRequestCancel(Message message) {
        hideWaitingDialog();
        return false;
    }

    private void registerLoginRxBus() {
        this.observeLogInAndOut = RxBus.getDefault().toObservable(LoginInfoEvent.class).subscribe(new Consumer<LoginInfoEvent>() {
            /* class com.one.tomato.base.BaseFragment.C23542 */

            public void accept(LoginInfoEvent loginInfoEvent) throws Exception {
                int i = loginInfoEvent.loginType;
                if (i == 1) {
                    BaseFragment.this.onLoginSuccess();
                } else if (i == 2) {
                    BaseFragment.this.onLoginFail();
                } else if (i == 3) {
                    BaseFragment.this.onLoginOutSuccess();
                } else if (i == 4) {
                    BaseFragment.this.onLoginOutFail();
                } else if (i == 5) {
                    BaseFragment.this.onLoginCancel();
                }
            }
        });
        RxSubscriptions.add(this.observeLogInAndOut);
    }

    private void unRegisterLoginRxBus() {
        RxSubscriptions.remove(this.observeLogInAndOut);
    }

    @Override // android.support.p002v4.app.Fragment, com.trello.rxlifecycle2.components.support.RxFragment
    public void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
        unRegisterLoginRxBus();
    }

    @Override // android.support.p002v4.app.Fragment, com.trello.rxlifecycle2.components.support.RxFragment
    public void onDestroyView() {
        super.onDestroyView();
    }
}
