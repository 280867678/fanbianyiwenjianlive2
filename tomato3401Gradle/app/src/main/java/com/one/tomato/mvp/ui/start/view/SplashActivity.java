package com.one.tomato.mvp.ui.start.view;

import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.broccoli.bh.R;
import com.gyf.immersionbar.ImmersionBar;
import com.one.tomato.R$id;
import com.one.tomato.dialog.CustomAlertDialog;
import com.one.tomato.entity.db.LockScreenInfo;
import com.one.tomato.entity.db.LoginInfo;
import com.one.tomato.entity.event.LoginLiveEvent;
import com.one.tomato.mvp.base.AppManager;
import com.one.tomato.mvp.base.BaseApplication;
import com.one.tomato.mvp.base.bus.RxBus;
import com.one.tomato.mvp.base.bus.RxSubscriptions;
import com.one.tomato.mvp.base.view.MvpBaseActivity;
import com.one.tomato.mvp.ui.start.impl.ISplashContact$ISplashView;
import com.one.tomato.mvp.ui.start.impl.ISplashInit;
import com.one.tomato.mvp.ui.start.presenter.SplashPresenterMvp;
import com.one.tomato.thirdpart.domain.DomainRequest;
import com.one.tomato.thirdpart.domain.IDomainRequest;
import com.one.tomato.thirdpart.tomatolive.TomatoLiveSDKUtils;
import com.one.tomato.ui.lockscreen.LockScreenPwdEnterActivity;
import com.one.tomato.utils.AppInitUtil;
import com.one.tomato.utils.DBUtil;
import com.one.tomato.utils.LogUtil;
import com.one.tomato.utils.PreferencesUtil;
import com.one.tomato.utils.TimerTaskUtil;
import com.one.tomato.utils.UserInfoManager;
import com.one.tomato.utils.VirtualDeviceUtil;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SplashActivity.kt */
/* loaded from: classes3.dex */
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
        SplashPresenterMvp mPresenter = getMPresenter();
        if (mPresenter != null) {
            mPresenter.requestPermission();
        }
    }

    @Override // com.one.tomato.mvp.ui.start.impl.ISplashContact$ISplashView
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
                            customAlertDialog5.setCancelButton(R.string.splash_init_fail_never, new View.OnClickListener() { // from class: com.one.tomato.mvp.ui.start.view.SplashActivity$initFailDialog$1
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    SplashActivity.access$getInitFailDialog$p(SplashActivity.this).dismiss();
                                    SplashActivity.this.startActivity();
                                }
                            });
                            CustomAlertDialog customAlertDialog6 = this.initFailDialog;
                            if (customAlertDialog6 != null) {
                                customAlertDialog6.setConfirmButton(R.string.splash_init_fail_retry, new View.OnClickListener() { // from class: com.one.tomato.mvp.ui.start.view.SplashActivity$initFailDialog$2
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view) {
                                        boolean z;
                                        boolean z2;
                                        boolean z3;
                                        boolean z4;
                                        SplashActivity.access$getInitFailDialog$p(SplashActivity.this).dismiss();
                                        SplashActivity.this.showLoading();
                                        z = SplashActivity.this.domainSuccess;
                                        if (!z) {
                                            SplashActivity.this.requestDomainList();
                                            return;
                                        }
                                        z2 = SplashActivity.this.getUserInfoSuccess;
                                        if (!z2) {
                                            SplashActivity.this.getUserInfo();
                                            return;
                                        }
                                        z3 = SplashActivity.this.memberInfoSuccess;
                                        boolean z5 = false;
                                        if (!z3) {
                                            LoginInfo loginInfo = DBUtil.getLoginInfo();
                                            Intrinsics.checkExpressionValueIsNotNull(loginInfo, "DBUtil.getLoginInfo()");
                                            if (loginInfo.getUserType() == 1) {
                                                z5 = true;
                                            }
                                            UserInfoManager.requestUserInfo(z5);
                                            return;
                                        }
                                        z4 = SplashActivity.this.liveSDKSuccess;
                                        if (!z4) {
                                            TomatoLiveSDKUtils singleton = TomatoLiveSDKUtils.getSingleton();
                                            Activity currentActivity = AppManager.getAppManager().currentActivity();
                                            LoginInfo loginInfo2 = DBUtil.getLoginInfo();
                                            Intrinsics.checkExpressionValueIsNotNull(loginInfo2, "DBUtil.getLoginInfo()");
                                            if (loginInfo2.getUserType() == 1) {
                                                z5 = true;
                                            }
                                            singleton.loginLiveSDK(currentActivity, z5);
                                        }
                                    }
                                });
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

    /* JADX INFO: Access modifiers changed from: private */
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

    /* JADX INFO: Access modifiers changed from: private */
    public final void requestDomainList() {
        DomainRequest.getInstance().setRequestListener(this);
        DomainRequest.getInstance().requestDomainList("server", false);
    }

    @Override // com.one.tomato.thirdpart.domain.IDomainRequest
    public void domainRequest(final int i) {
        runOnUiThread(new Runnable() { // from class: com.one.tomato.mvp.ui.start.view.SplashActivity$domainRequest$1
            @Override // java.lang.Runnable
            public final void run() {
                int i2 = i;
                if (2 == i2) {
                    LogUtil.i("Splash启动页：第一步获取域名成功");
                    SplashActivity.this.domainSuccess = true;
                    SplashActivity.this.getUserInfo();
                } else if (3 == i2) {
                    LogUtil.i("Splash启动页：第一步获取域名失败");
                    SplashActivity.this.domainSuccess = false;
                    SplashActivity.this.showInitFailDialog();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void getUserInfo() {
        BaseApplication application = BaseApplication.getApplication();
        Intrinsics.checkExpressionValueIsNotNull(application, "BaseApplication.getApplication()");
        if (application.isLiquidLink()) {
            AppInitUtil.initChannelID(new ISplashInit() { // from class: com.one.tomato.mvp.ui.start.view.SplashActivity$getUserInfo$1
                @Override // com.one.tomato.mvp.ui.start.impl.ISplashInit
                public void isInitSuccess() {
                    LogUtil.i("Splash启动页：第二步获取getUserInfo接口成功");
                    SplashActivity.this.getUserInfoSuccess = true;
                }

                @Override // com.one.tomato.mvp.ui.start.impl.ISplashInit
                public void isInitFail() {
                    LogUtil.i("Splash启动页：第二步获取getUserInfo接口失败");
                    SplashActivity.this.getUserInfoSuccess = false;
                    SplashActivity.this.showInitFailDialog();
                }
            });
        } else {
            AppInitUtil.initAppInfoFromServer(new ISplashInit() { // from class: com.one.tomato.mvp.ui.start.view.SplashActivity$getUserInfo$2
                @Override // com.one.tomato.mvp.ui.start.impl.ISplashInit
                public void isInitSuccess() {
                    LogUtil.i("Splash启动页：第二步获取getUserInfo接口成功");
                    SplashActivity.this.getUserInfoSuccess = true;
                }

                @Override // com.one.tomato.mvp.ui.start.impl.ISplashInit
                public void isInitFail() {
                    LogUtil.i("Splash启动页：第二步获取getUserInfo接口失败");
                    SplashActivity.this.getUserInfoSuccess = false;
                    SplashActivity.this.showInitFailDialog();
                }
            });
        }
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity, com.one.tomato.net.LoginResponseObserver
    public void onLoginSuccess() {
        super.onLoginSuccess();
        LogUtil.i("Splash启动页：第三步获取memberInfo接口成功");
        this.memberInfoSuccess = true;
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity, com.one.tomato.net.LoginResponseObserver
    public void onLoginFail() {
        super.onLoginFail();
        LogUtil.i("Splash启动页：第三步获取memberInfo接口失败");
        this.memberInfoSuccess = false;
        showInitFailDialog();
    }

    private final void registerLoginLiveRxBus() {
        Disposable subscribe = RxBus.getDefault().toObservable(LoginLiveEvent.class).subscribe(new Consumer<LoginLiveEvent>() { // from class: com.one.tomato.mvp.ui.start.view.SplashActivity$registerLoginLiveRxBus$1
            public void accept(LoginLiveEvent loginLiveEvent) {
                Integer valueOf = loginLiveEvent != null ? Integer.valueOf(loginLiveEvent.loginType) : null;
                if (valueOf != null && valueOf.intValue() == 1) {
                    LogUtil.i("Splash启动页：第四步登录直播成功");
                    SplashActivity.this.liveSDKSuccess = true;
                    SplashActivity.this.startActivity();
                } else if (valueOf != null && valueOf.intValue() == 2) {
                    LogUtil.i("Splash启动页：第四步登录直播失败");
                    SplashActivity.this.liveSDKSuccess = false;
                }
            }
        });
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

    /* JADX INFO: Access modifiers changed from: private */
    public final void showLoading() {
        LinearLayout ll_loading = (LinearLayout) _$_findCachedViewById(R$id.ll_loading);
        Intrinsics.checkExpressionValueIsNotNull(ll_loading, "ll_loading");
        ll_loading.setVisibility(0);
        if (((LottieAnimationView) _$_findCachedViewById(R$id.iv_loading)).getAnimation() != null && ((LottieAnimationView) _$_findCachedViewById(R$id.iv_loading)).isAnimating()) {
            ((LottieAnimationView) _$_findCachedViewById(R$id.iv_loading)).cancelAnimation();
        }
        ((LottieAnimationView) _$_findCachedViewById(R$id.iv_loading)).setAnimation("loading_refresh.json");
        TimerTaskUtil.getInstance().onStart(20, new TimerTaskUtil.TimeTask() { // from class: com.one.tomato.mvp.ui.start.view.SplashActivity$showLoading$timerTask$1
            @Override // com.one.tomato.utils.TimerTaskUtil.TimeTask
            public void position(int i) {
                LogUtil.i("Splash启动页：" + i);
            }

            @Override // com.one.tomato.utils.TimerTaskUtil.TimeTask
            public void stop() {
                LogUtil.i("Splash启动页：20S时间初始化超时");
                if (!SplashActivity.this.isDestroyed()) {
                    SplashActivity.this.showInitFailDialog();
                }
            }
        });
    }

    private final void cancelLoading() {
        if (((LottieAnimationView) _$_findCachedViewById(R$id.iv_loading)).getAnimation() != null && ((LottieAnimationView) _$_findCachedViewById(R$id.iv_loading)).isAnimating()) {
            ((LottieAnimationView) _$_findCachedViewById(R$id.iv_loading)).cancelAnimation();
        }
        LinearLayout ll_loading = (LinearLayout) _$_findCachedViewById(R$id.ll_loading);
        Intrinsics.checkExpressionValueIsNotNull(ll_loading, "ll_loading");
        ll_loading.setVisibility(8);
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
            AppInitUtil.initRequest();
            if (PreferencesUtil.getInstance().getBoolean("Launcher_333", true)) {
                BaseApplication baseApplication = BaseApplication.instance;
                Intrinsics.checkExpressionValueIsNotNull(baseApplication, "BaseApplication.instance");
                if (!baseApplication.isChess()) {
                    startLauncherActivity();
                    return;
                }
            }
            if (!startLockActivity()) {
                startWarnActivity();
                return;
            }
            return;
        }
        Intrinsics.throwUninitializedPropertyAccessException("initFailDialog");
        throw null;
    }

    public final void startLauncherActivity() {
        LauncherActivity.Companion.startActivity(this);
        finish();
    }

    public final boolean startLockActivity() {
        LockScreenInfo lockScreenInfo = DBUtil.getLockScreenInfo();
        Intrinsics.checkExpressionValueIsNotNull(lockScreenInfo, "DBUtil.getLockScreenInfo()");
        boolean z = !TextUtils.isEmpty(lockScreenInfo.getLockScreenPwd());
        if (z) {
            LockScreenPwdEnterActivity.startActivity(this);
        }
        return z;
    }

    public final void startWarnActivity() {
        WarnActivity.Companion.startActivity(this);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        unRegisterLoginLiveRxBus();
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        AppManager.getAppManager().exitApp();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (800 == i2) {
            startWarnActivity();
        }
    }
}
