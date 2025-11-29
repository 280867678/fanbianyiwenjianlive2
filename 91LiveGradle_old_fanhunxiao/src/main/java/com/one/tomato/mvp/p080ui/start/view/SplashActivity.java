package com.one.tomato.mvp.p080ui.start.view;

import android.content.Intent;
import android.view.View;
import android.widget.LinearLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.gyf.immersionbar.ImmersionBar;
import com.one.tomato.R$id;
import com.one.tomato.dialog.CustomAlertDialog;
import com.one.tomato.entity.event.LoginLiveEvent;
import com.one.tomato.mvp.base.AppManager;
import com.one.tomato.mvp.base.BaseApplication;
import com.one.tomato.mvp.base.bus.RxBus;
import com.one.tomato.mvp.base.bus.RxSubscriptions;
import com.one.tomato.mvp.base.view.MvpBaseActivity;
import com.one.tomato.mvp.p080ui.main.MainTabActivity;
import com.one.tomato.mvp.p080ui.start.impl.ISplashContact$ISplashView;
import com.one.tomato.mvp.p080ui.start.presenter.SplashPresenterMvp;
import com.one.tomato.thirdpart.domain.DomainRequest;
import com.one.tomato.thirdpart.domain.IDomainRequest;
import com.one.tomato.utils.AppInitUtil;
import com.one.tomato.utils.LogUtil;
import com.one.tomato.utils.PreferencesUtil;
import com.one.tomato.utils.TimerTaskUtil;
import com.one.tomato.utils.VirtualDeviceUtil;
import com.totfq.liverr.R;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import p114io.reactivex.disposables.Disposable;

/* renamed from: com.one.tomato.mvp.ui.start.view.SplashActivity */
/* compiled from: SplashActivity.kt */
public final class SplashActivity extends MvpBaseActivity<ISplashContact$ISplashView, SplashPresenterMvp> implements ISplashContact$ISplashView, IDomainRequest {
    private HashMap _$_findViewCache;
    private boolean domainSuccess;
    private boolean getUserInfoSuccess;
    private CustomAlertDialog initFailDialog;
    private boolean liveSDKSuccess;
    private boolean memberInfoSuccess;
    private Disposable observeLoginLive;

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view = (View) this._$_findViewCache.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public int createLayoutView() {
        return R.layout.activity_splash;
    }

    public static final /* synthetic */ CustomAlertDialog access$getInitFailDialog$p(SplashActivity splashActivity) {
        CustomAlertDialog customAlertDialog = splashActivity.initFailDialog;
        if (customAlertDialog != null) {
            return customAlertDialog;
        }
        Intrinsics.throwUninitializedPropertyAccessException("initFailDialog");
        throw null;
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public SplashPresenterMvp createPresenter() {
        return new SplashPresenterMvp();
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public void initView() {
        ImmersionBar with = ImmersionBar.with(this);
        with.transparentBar();
        with.init();
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public void initData() {
        if (VirtualDeviceUtil.checkDevice()) {
            AppManager.getAppManager().exitApp();
            return;
        }
        SplashPresenterMvp splashPresenterMvp = (SplashPresenterMvp) getMPresenter();
        if (splashPresenterMvp != null) {
            splashPresenterMvp.requestPermission();
        }
    }

    @Override // com.one.tomato.mvp.p080ui.start.impl.ISplashContact$ISplashView
    public void handlerPermission() {
        registerLoginLiveRxBus();
        initFailDialog();
        showLoading();
        requestDomainList();
    }

    private final void initFailDialog() {
        this.initFailDialog = new CustomAlertDialog(this, false);
        CustomAlertDialog customAlertDialog = this.initFailDialog;
        if (customAlertDialog != null) {
            customAlertDialog.setOnKeyListener(null);
            CustomAlertDialog customAlertDialog2 = this.initFailDialog;
            if (customAlertDialog2 != null) {
                customAlertDialog2.setTitle(R.string.common_notify);
                CustomAlertDialog customAlertDialog3 = this.initFailDialog;
                if (customAlertDialog3 != null) {
                    customAlertDialog3.setMessage(R.string.splash_init_fail);
                    CustomAlertDialog customAlertDialog4 = this.initFailDialog;
                    if (customAlertDialog4 != null) {
                        customAlertDialog4.setCancelButtonBackgroundRes(R.drawable.common_shape_solid_corner5_disable);
                        CustomAlertDialog customAlertDialog5 = this.initFailDialog;
                        if (customAlertDialog5 != null) {
                            customAlertDialog5.setCancelButton(R.string.splash_init_fail_never, new SplashActivity$initFailDialog$1(this));
                            CustomAlertDialog customAlertDialog6 = this.initFailDialog;
                            if (customAlertDialog6 != null) {
                                customAlertDialog6.setConfirmButton(R.string.splash_init_fail_retry, new SplashActivity$initFailDialog$2(this));
                            } else {
                                Intrinsics.throwUninitializedPropertyAccessException("initFailDialog");
                                throw null;
                            }
                        } else {
                            Intrinsics.throwUninitializedPropertyAccessException("initFailDialog");
                            throw null;
                        }
                    } else {
                        Intrinsics.throwUninitializedPropertyAccessException("initFailDialog");
                        throw null;
                    }
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("initFailDialog");
                    throw null;
                }
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("initFailDialog");
                throw null;
            }
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("initFailDialog");
            throw null;
        }
    }

    /* access modifiers changed from: private */
    public final void showInitFailDialog() {
        CustomAlertDialog customAlertDialog = this.initFailDialog;
        if (customAlertDialog == null) {
            Intrinsics.throwUninitializedPropertyAccessException("initFailDialog");
            throw null;
        } else if (!customAlertDialog.isShow()) {
            CustomAlertDialog customAlertDialog2 = this.initFailDialog;
            if (customAlertDialog2 != null) {
                customAlertDialog2.show();
                cancelLoading();
                return;
            }
            Intrinsics.throwUninitializedPropertyAccessException("initFailDialog");
            throw null;
        }
    }

    /* access modifiers changed from: private */
    public final void requestDomainList() {
        DomainRequest.getInstance().setRequestListener(this);
        DomainRequest.getInstance().requestDomainList("server", false);
    }

    @Override // com.one.tomato.thirdpart.domain.IDomainRequest
    public void domainRequest(int i) {
        runOnUiThread(new SplashActivity$domainRequest$1(this, i));
    }

    /* access modifiers changed from: private */
    public final void getUserInfo() {
        BaseApplication application = BaseApplication.getApplication();
        Intrinsics.checkExpressionValueIsNotNull(application, "BaseApplication.getApplication()");
        if (application.isLiquidLink()) {
            AppInitUtil.initChannelID(new SplashActivity$getUserInfo$1(this));
        } else {
            AppInitUtil.initAppInfoFromServer(new SplashActivity$getUserInfo$2(this));
        }
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity, com.one.tomato.net.LoginResponseObserver
    public void onLoginSuccess() {
        super.onLoginSuccess();
        LogUtil.m2060i("Splash启动页：第三步获取memberInfo接口成功");
        this.memberInfoSuccess = true;
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity, com.one.tomato.net.LoginResponseObserver
    public void onLoginFail() {
        super.onLoginFail();
        LogUtil.m2060i("Splash启动页：第三步获取memberInfo接口失败");
        this.memberInfoSuccess = false;
        showInitFailDialog();
    }

    private final void registerLoginLiveRxBus() {
        Disposable subscribe = RxBus.getDefault().toObservable(LoginLiveEvent.class).subscribe(new SplashActivity$registerLoginLiveRxBus$1(this));
        Intrinsics.checkExpressionValueIsNotNull(subscribe, "RxBus.getDefault().toObs…     }\n                })");
        this.observeLoginLive = subscribe;
        Disposable disposable = this.observeLoginLive;
        if (disposable != null) {
            RxSubscriptions.add(disposable);
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("observeLoginLive");
            throw null;
        }
    }

    private final void unRegisterLoginLiveRxBus() {
        Disposable disposable = this.observeLoginLive;
        if (disposable != null) {
            RxSubscriptions.remove(disposable);
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("observeLoginLive");
            throw null;
        }
    }

    /* access modifiers changed from: private */
    public final void showLoading() {
        LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(R$id.ll_loading);
        Intrinsics.checkExpressionValueIsNotNull(linearLayout, "ll_loading");
        linearLayout.setVisibility(0);
        if (((LottieAnimationView) _$_findCachedViewById(R$id.iv_loading)).getAnimation() != null && ((LottieAnimationView) _$_findCachedViewById(R$id.iv_loading)).isAnimating()) {
            ((LottieAnimationView) _$_findCachedViewById(R$id.iv_loading)).cancelAnimation();
        }
        ((LottieAnimationView) _$_findCachedViewById(R$id.iv_loading)).setAnimation("loading_refresh.json");
        TimerTaskUtil.getInstance().onStart(20, new SplashActivity$showLoading$timerTask$1(this));
    }

    private final void cancelLoading() {
        if (((LottieAnimationView) _$_findCachedViewById(R$id.iv_loading)).getAnimation() != null && ((LottieAnimationView) _$_findCachedViewById(R$id.iv_loading)).isAnimating()) {
            ((LottieAnimationView) _$_findCachedViewById(R$id.iv_loading)).cancelAnimation();
        }
        LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(R$id.ll_loading);
        Intrinsics.checkExpressionValueIsNotNull(linearLayout, "ll_loading");
        linearLayout.setVisibility(8);
        TimerTaskUtil.getInstance().onStop();
    }

    public final void startActivity() {
        cancelLoading();
        CustomAlertDialog customAlertDialog = this.initFailDialog;
        if (customAlertDialog != null) {
            if (customAlertDialog.isShow()) {
                CustomAlertDialog customAlertDialog2 = this.initFailDialog;
                if (customAlertDialog2 != null) {
                    customAlertDialog2.dismiss();
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("initFailDialog");
                    throw null;
                }
            }
            if (!PreferencesUtil.getInstance().getBoolean("Launcher")) {
                startLauncherActivity();
            } else {
                startMainTabActivity();
            }
            AppInitUtil.initRequest();
            return;
        }
        Intrinsics.throwUninitializedPropertyAccessException("initFailDialog");
        throw null;
    }

    public final void startLauncherActivity() {
        LauncherActivity.Companion.startActivity(this);
        finish();
    }

    public final void startMainTabActivity() {
        MainTabActivity.Companion companion = MainTabActivity.Companion;
        companion.startActivity(this, companion.getTAB_ITEM_LIVE());
        finish();
    }

    /* access modifiers changed from: protected */
    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, android.support.p005v7.app.AppCompatActivity, android.support.p002v4.app.FragmentActivity
    public void onDestroy() {
        super.onDestroy();
        unRegisterLoginLiveRxBus();
    }

    @Override // android.support.p002v4.app.FragmentActivity
    public void onBackPressed() {
        super.onBackPressed();
        AppManager.getAppManager().exitApp();
    }

    /* access modifiers changed from: protected */
    @Override // android.support.p002v4.app.FragmentActivity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
    }
}
