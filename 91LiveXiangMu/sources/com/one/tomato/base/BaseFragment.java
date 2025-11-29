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
import de.greenrobot.event.EventBus;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import org.xutils.x;

/* loaded from: classes3.dex */
public class BaseFragment extends RxFragment implements ResponseObserver, LoginResponseObserver, LoginOutResponseObserver {
    protected String TAG;
    protected boolean isLazyLoad;
    protected boolean isViewCreated;
    private LoadingDialog loadingDialog;
    private Disposable observeLogInAndOut;
    private boolean injected = false;
    protected Context mContext = null;

    public void onEventMainThread(LoginInfoEvent loginInfoEvent) {
    }

    protected void onInvisibleLoad() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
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

    protected void onVisibleLoad() {
    }

    protected void rePlaceLazyLoad() {
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, android.support.v4.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.TAG = getClass().getSimpleName();
        this.mContext = getActivity();
        EventBus.getDefault().register(this);
        registerLoginRxBus();
    }

    @Override // android.support.v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        super.onCreateView(layoutInflater, viewGroup, bundle);
        this.injected = true;
        this.isViewCreated = true;
        return x.view().inject(this, layoutInflater, viewGroup);
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, android.support.v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (!this.injected) {
            x.view().inject(this, getView());
        }
        this.isViewCreated = true;
    }

    @Override // android.support.v4.app.Fragment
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

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, android.support.v4.app.Fragment
    public void onResume() {
        super.onResume();
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, android.support.v4.app.Fragment
    public void onStop() {
        super.onStop();
    }

    public void hideWaitingDialog() {
        initLoadingDialogHelper();
        LoadingDialog loadingDialog = this.loadingDialog;
        if (loadingDialog != null && loadingDialog.isShowing()) {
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
        this.observeLogInAndOut = RxBus.getDefault().toObservable(LoginInfoEvent.class).subscribe(new Consumer<LoginInfoEvent>() { // from class: com.one.tomato.base.BaseFragment.2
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

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
        unRegisterLoginRxBus();
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, android.support.v4.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
    }
}
