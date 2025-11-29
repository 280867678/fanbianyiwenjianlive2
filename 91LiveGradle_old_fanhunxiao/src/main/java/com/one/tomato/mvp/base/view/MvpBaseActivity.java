package com.one.tomato.mvp.base.view;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.one.tomato.dialog.CustomAlertDialog;
import com.one.tomato.dialog.LoadingDialog;
import com.one.tomato.entity.event.LoginInfoEvent;
import com.one.tomato.mvp.base.bus.RxBus;
import com.one.tomato.mvp.base.bus.RxSubscriptions;
import com.one.tomato.mvp.base.presenter.MvpBasePresenter;
import com.one.tomato.mvp.base.view.IBaseView;
import com.one.tomato.net.LoginOutResponseObserver;
import com.one.tomato.net.LoginResponseObserver;
import com.one.tomato.utils.EditTextUtils;
import com.one.tomato.utils.ImmersionBarUtil;
import com.one.tomato.utils.ToastUtil;
import com.totfq.liverr.R;
import com.trello.rxlifecycle2.LifecycleProvider;
import com.trello.rxlifecycle2.components.support.RxAppCompatActivity;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import p114io.reactivex.disposables.Disposable;

/* compiled from: MvpBaseActivity.kt */
public abstract class MvpBaseActivity<V extends IBaseView, P extends MvpBasePresenter<V>> extends RxAppCompatActivity implements IBaseView, LoginResponseObserver, LoginOutResponseObserver {
    private String TAG;
    private ImageView backImg;
    private LoadingDialog loadingDialog;
    private Context mContext;
    private P mPresenter;
    private Disposable observeLogInAndOut;
    private ImageView rightIV;
    private TextView rightTV;
    private LinearLayout rl_title_bg;
    private TextView titleTV;

    public abstract int createLayoutView();

    public abstract P createPresenter();

    @Override // com.one.tomato.mvp.base.view.IBaseView
    public LifecycleProvider<?> getLifecycleProvider() {
        return this;
    }

    public abstract void initData();

    public abstract void initView();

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
    public final String getTAG() {
        return this.TAG;
    }

    /* access modifiers changed from: protected */
    public final Context getMContext() {
        return this.mContext;
    }

    /* access modifiers changed from: protected */
    public final TextView getTitleTV() {
        return this.titleTV;
    }

    /* access modifiers changed from: protected */
    public final TextView getRightTV() {
        return this.rightTV;
    }

    /* access modifiers changed from: protected */
    public final ImageView getRightIV() {
        return this.rightIV;
    }

    /* access modifiers changed from: protected */
    public final P getMPresenter() {
        return this.mPresenter;
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent != null && motionEvent.getAction() == 0) {
            View currentFocus = getCurrentFocus();
            if (EditTextUtils.isShouldHideSoftKeyBoard(currentFocus, motionEvent)) {
                EditTextUtils.hideSoftKeyBoard(currentFocus.getWindowToken(), this);
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    /* access modifiers changed from: protected */
    @Override // android.support.p002v4.app.ComponentActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, android.support.p005v7.app.AppCompatActivity, android.support.p002v4.app.FragmentActivity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(createLayoutView());
        Window window = getWindow();
        Intrinsics.checkExpressionValueIsNotNull(window, "window");
        window.getDecorView();
        this.TAG = getClass().getSimpleName();
        this.mContext = this;
        registerLoginRxBus();
        this.mPresenter = createPresenter();
        P p = this.mPresenter;
        if (p != null) {
            p.attachView(this);
        }
        initView();
        initData();
        P p2 = this.mPresenter;
        if (p2 != null) {
            p2.onCreate();
        }
        ImmersionBarUtil.init(this);
    }

    /* access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, android.support.p002v4.app.FragmentActivity
    public void onResume() {
        super.onResume();
    }

    /* access modifiers changed from: protected */
    public void initTitleBar() {
        View findViewById = findViewById(R.id.rl_title_bg);
        if (findViewById != null) {
            this.rl_title_bg = (LinearLayout) findViewById;
            ImmersionBarUtil.init(this, this.rl_title_bg);
            View findViewById2 = findViewById(R.id.back);
            if (findViewById2 != null) {
                this.backImg = (ImageView) findViewById2;
                View findViewById3 = findViewById(R.id.title);
                if (findViewById3 != null) {
                    this.titleTV = (TextView) findViewById3;
                    View findViewById4 = findViewById(R.id.right_txt);
                    if (findViewById4 != null) {
                        this.rightTV = (TextView) findViewById4;
                        View findViewById5 = findViewById(R.id.right_iv);
                        if (findViewById5 != null) {
                            this.rightIV = (ImageView) findViewById5;
                            if (findViewById(R.id.view_line) != null) {
                                ImageView imageView = this.backImg;
                                if (imageView != null) {
                                    imageView.setVisibility(0);
                                }
                                ImageView imageView2 = this.backImg;
                                if (imageView2 != null) {
                                    imageView2.setOnClickListener(new MvpBaseActivity$initTitleBar$1(this));
                                    return;
                                }
                                return;
                            }
                            throw new TypeCastException("null cannot be cast to non-null type android.view.View");
                        }
                        throw new TypeCastException("null cannot be cast to non-null type android.widget.ImageView");
                    }
                    throw new TypeCastException("null cannot be cast to non-null type android.widget.TextView");
                }
                throw new TypeCastException("null cannot be cast to non-null type android.widget.TextView");
            }
            throw new TypeCastException("null cannot be cast to non-null type android.widget.ImageView");
        }
        throw new TypeCastException("null cannot be cast to non-null type android.widget.LinearLayout");
    }

    public void showWaitingDialog() {
        initLoadingDialogHelper();
        LoadingDialog loadingDialog2 = this.loadingDialog;
        if (loadingDialog2 != null && this.mContext != null) {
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
    }

    public void hideWaitingDialog() {
        initLoadingDialogHelper();
        LoadingDialog loadingDialog2 = this.loadingDialog;
        if (loadingDialog2 != null) {
            Boolean valueOf = loadingDialog2 != null ? Boolean.valueOf(loadingDialog2.isShowing()) : null;
            if (valueOf == null) {
                Intrinsics.throwNpe();
                throw null;
            } else if (valueOf.booleanValue()) {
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
    }

    private final void initLoadingDialogHelper() {
        if (this.loadingDialog == null) {
            this.loadingDialog = new LoadingDialog(this);
        }
    }

    public final void showMissingPermissionDialog(String str, boolean z) {
        if (str == null || !(!Intrinsics.areEqual(str, ""))) {
            str = getResources().getString(R.string.common_permission_notify);
        }
        CustomAlertDialog customAlertDialog = new CustomAlertDialog(this.mContext);
        customAlertDialog.bottomButtonVisiblity(0);
        customAlertDialog.setMessage(str);
        customAlertDialog.setConfirmButton(R.string.common_setting, new MvpBaseActivity$showMissingPermissionDialog$1(customAlertDialog));
        customAlertDialog.setCancelButton(R.string.common_cancel, new MvpBaseActivity$showMissingPermissionDialog$2(this, customAlertDialog, z));
        customAlertDialog.setOnKeyListener(new MvpBaseActivity$showMissingPermissionDialog$3(this, z));
    }

    public final void hideKeyBoard(Activity activity) {
        View peekDecorView;
        if (activity != null && (peekDecorView = activity.getWindow().peekDecorView()) != null && peekDecorView.getWindowToken() != null) {
            Object systemService = activity.getSystemService("input_method");
            if (systemService != null) {
                ((InputMethodManager) systemService).hideSoftInputFromWindow(peekDecorView.getWindowToken(), 0);
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        }
    }

    private final void registerLoginRxBus() {
        Disposable subscribe = RxBus.getDefault().toObservable(LoginInfoEvent.class).subscribe(new MvpBaseActivity$registerLoginRxBus$1(this));
        Intrinsics.checkExpressionValueIsNotNull(subscribe, "RxBus.getDefault().toObs…     }\n                })");
        this.observeLogInAndOut = subscribe;
        Disposable disposable = this.observeLogInAndOut;
        if (disposable != null) {
            RxSubscriptions.add(disposable);
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("observeLogInAndOut");
            throw null;
        }
    }

    private final void unRegisterLoginRxBus() {
        Disposable disposable = this.observeLogInAndOut;
        if (disposable != null) {
            RxSubscriptions.remove(disposable);
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("observeLogInAndOut");
            throw null;
        }
    }

    /* access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, android.support.p005v7.app.AppCompatActivity, android.support.p002v4.app.FragmentActivity
    public void onDestroy() {
        super.onDestroy();
        unRegisterLoginRxBus();
        P p = this.mPresenter;
        if (p != null) {
            p.detachView();
        }
        ToastUtil.destroy();
    }

    @Override // com.one.tomato.mvp.base.view.IBaseView
    public void showDialog() {
        showWaitingDialog();
    }

    @Override // com.one.tomato.mvp.base.view.IBaseView
    public void dismissDialog() {
        hideWaitingDialog();
    }
}
