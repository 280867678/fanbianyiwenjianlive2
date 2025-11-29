package com.one.tomato.mvp.base.view;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.one.tomato.dialog.LoadingDialog;
import com.one.tomato.entity.event.LoginInfoEvent;
import com.one.tomato.entity.p079db.LoginInfo;
import com.one.tomato.mvp.base.bus.RxBus;
import com.one.tomato.mvp.base.bus.RxSubscriptions;
import com.one.tomato.mvp.base.presenter.MvpBasePresenter;
import com.one.tomato.mvp.base.view.IBaseView;
import com.one.tomato.mvp.p080ui.login.view.LoginActivity;
import com.one.tomato.net.LoginOutResponseObserver;
import com.one.tomato.net.LoginResponseObserver;
import com.one.tomato.utils.DBUtil;
import com.trello.rxlifecycle2.LifecycleProvider;
import com.trello.rxlifecycle2.components.support.RxFragment;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import p114io.reactivex.disposables.Disposable;

/* compiled from: MvpBaseFragment.kt */
public abstract class MvpBaseFragment<V extends IBaseView, P extends MvpBasePresenter<V>> extends RxFragment implements IBaseView, LoginResponseObserver, LoginOutResponseObserver {
    protected String TAG;
    private HashMap _$_findViewCache;
    private boolean isLazyLoad;
    private boolean isViewCreated;
    private View layoutView;
    private LoadingDialog loadingDialog;
    private Context mContext;
    private P mPresenter;
    private Disposable observeLogInAndOut;

    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this._$_findViewCache;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public abstract int createLayoutID();

    public abstract P createPresenter();

    @Override // com.one.tomato.mvp.base.view.IBaseView
    public LifecycleProvider<?> getLifecycleProvider() {
        return this;
    }

    public abstract void inintData();

    public void initListener() {
    }

    public abstract void initView();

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

    /* access modifiers changed from: protected */
    public final String getTAG() {
        String str = this.TAG;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("TAG");
        throw null;
    }

    /* access modifiers changed from: protected */
    public final Context getMContext() {
        return this.mContext;
    }

    /* access modifiers changed from: protected */
    public final P getMPresenter() {
        return this.mPresenter;
    }

    /* access modifiers changed from: protected */
    public final View getLayoutView() {
        return this.layoutView;
    }

    @Override // android.support.p002v4.app.Fragment, com.trello.rxlifecycle2.components.support.RxFragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        String simpleName = getClass().getSimpleName();
        Intrinsics.checkExpressionValueIsNotNull(simpleName, "this.javaClass.simpleName");
        this.TAG = simpleName;
        this.mContext = getActivity();
    }

    @Override // android.support.p002v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkParameterIsNotNull(layoutInflater, "inflater");
        this.isViewCreated = true;
        this.layoutView = layoutInflater.inflate(createLayoutID(), viewGroup, false);
        return this.layoutView;
    }

    @Override // android.support.p002v4.app.Fragment, com.trello.rxlifecycle2.components.support.RxFragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        super.onViewCreated(view, bundle);
        registerLoginRxBus();
        this.isViewCreated = true;
        this.mPresenter = createPresenter();
        P p = this.mPresenter;
        if (p != null) {
            p.attachView(this);
        }
        initView();
        inintData();
        initListener();
        P p2 = this.mPresenter;
        if (p2 != null) {
            p2.onCreate();
        }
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

    @Override // android.support.p002v4.app.Fragment, com.trello.rxlifecycle2.components.support.RxFragment
    public void onResume() {
        super.onResume();
    }

    @Override // android.support.p002v4.app.Fragment, com.trello.rxlifecycle2.components.support.RxFragment
    public void onStop() {
        super.onStop();
    }

    private final void registerLoginRxBus() {
        this.observeLogInAndOut = RxBus.getDefault().toObservable(LoginInfoEvent.class).subscribe(new MvpBaseFragment$registerLoginRxBus$1(this));
        RxSubscriptions.add(this.observeLogInAndOut);
    }

    private final void unRegisterLoginRxBus() {
        RxSubscriptions.remove(this.observeLogInAndOut);
    }

    public void showWaitingDialog() {
        initLoadingDialogHelper();
        LoadingDialog loadingDialog2 = this.loadingDialog;
        Boolean valueOf = loadingDialog2 != null ? Boolean.valueOf(loadingDialog2.isShowing()) : null;
        if (valueOf == null) {
            Intrinsics.throwNpe();
            throw null;
        } else if (!valueOf.booleanValue()) {
            try {
                LoadingDialog loadingDialog3 = this.loadingDialog;
                if (loadingDialog3 != null) {
                    loadingDialog3.show();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void hideWaitingDialog() {
        initLoadingDialogHelper();
        LoadingDialog loadingDialog2 = this.loadingDialog;
        if (loadingDialog2 == null) {
            return;
        }
        if (loadingDialog2 == null) {
            Intrinsics.throwNpe();
            throw null;
        } else if (loadingDialog2.isShowing()) {
            try {
                LoadingDialog loadingDialog3 = this.loadingDialog;
                if (loadingDialog3 != null) {
                    loadingDialog3.dismiss();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private final void initLoadingDialogHelper() {
        if (this.loadingDialog == null) {
            this.loadingDialog = new LoadingDialog(this.mContext);
        }
    }

    /* access modifiers changed from: protected */
    public boolean isLogin() {
        LoginInfo loginInfo = DBUtil.getLoginInfo();
        Intrinsics.checkExpressionValueIsNotNull(loginInfo, "DBUtil.getLoginInfo()");
        return loginInfo.isLogin();
    }

    public boolean startLoginActivity() {
        if (isLogin()) {
            return false;
        }
        LoginActivity.Companion companion = LoginActivity.Companion;
        Context context = this.mContext;
        if (context != null) {
            companion.startActivity(context);
            return true;
        }
        Intrinsics.throwNpe();
        throw null;
    }

    @Override // com.one.tomato.mvp.base.view.IBaseView
    public void showDialog() {
        showWaitingDialog();
    }

    @Override // com.one.tomato.mvp.base.view.IBaseView
    public void dismissDialog() {
        hideWaitingDialog();
    }

    @Override // android.support.p002v4.app.Fragment, com.trello.rxlifecycle2.components.support.RxFragment
    public void onDestroyView() {
        super.onDestroyView();
        this.isLazyLoad = false;
        unRegisterLoginRxBus();
        P p = this.mPresenter;
        if (p != null) {
            p.detachView();
        }
        _$_clearFindViewByIdCache();
    }

    @Override // android.support.p002v4.app.Fragment, com.trello.rxlifecycle2.components.support.RxFragment
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // android.support.p002v4.app.Fragment
    public Context getContext() {
        return this.mContext;
    }
}
