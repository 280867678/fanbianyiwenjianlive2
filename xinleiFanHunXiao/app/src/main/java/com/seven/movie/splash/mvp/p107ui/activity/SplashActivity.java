package com.seven.movie.splash.mvp.p107ui.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.android.alpha.Task;
import com.alibaba.android.arouter.facade.Postcard;
import com.alibaba.android.arouter.facade.callback.NavCallback;
import com.alibaba.android.arouter.launcher.ARouter;
import com.common.use.delayclick.HOnClickListener;
import com.common.use.util.NetworkUtils;
import com.common.use.util.StringUtils;
import com.common.use.util.TimerHandler;
import com.gyf.immersionbar.ImmersionBar;
import com.jess.arms.base.BaseActivity;
import com.jess.arms.integration.AppManager;
import com.jess.arms.p047di.component.AppComponent;
import com.p054pm.liquidlink.LiquidLink;
import com.p054pm.liquidlink.listener.AppWakeUpAdapter;
import com.p054pm.liquidlink.model.AppData;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonres.utils.WebViewUtils;
import com.seven.movie.commonres.widget.dialog.JumpDialog;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.p069ad.bean.PBootADs;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.splash.C5560R;
import com.seven.movie.splash.mvp.contract.SplashContract;
import com.seven.movie.splash.mvp.presenter.SplashPresenter;
import com.seven.movie.splash.mvp.presenter.startuptask.CheckUninstall;
import timber.log.Timber;

/* renamed from: com.seven.movie.splash.mvp.ui.activity.SplashActivity */
/* loaded from: classes5.dex */
public class SplashActivity<P extends SplashPresenter> extends HLWBaseActivity<P> implements SplashContract.View {
    private HImageConfig hImageConfig;
    private ImageView ivSplash;
    private LinearLayout llADTime;
    private JumpDialog mJumpDialog;
    private PopupWindowService mPopupWindowService;
    private TimerHandler timerHandler;
    private TextView tvADTime;
    private boolean isDisplayAD = false;
    private boolean curDisplayADNow = false;
    private boolean isActivityFront = false;
    AppWakeUpAdapter wakeUpAdapter = new AppWakeUpAdapter() { // from class: com.seven.movie.splash.mvp.ui.activity.SplashActivity.1
        @Override // com.p054pm.liquidlink.listener.AppWakeUpAdapter
        public void onWakeUp(AppData appData) {
            appData.getChannel();
            appData.getData();
            Log.d("OpenInstall", "getWakeUp : wakeupData = " + appData.toString());
        }
    };

    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NonNull AppComponent appComponent) {
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return C5560R.C5567layout.activity_splash;
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        ImmersionBar.with(this).transparentBar().fullScreen(true).init();
        this.mTitleBarView.hasNoTitle();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.jess.arms.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if ((getIntent().getFlags() & 4194304) != 0) {
            finish();
        } else {
            LiquidLink.getWakeUp(getIntent(), this.wakeUpAdapter);
        }
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity, com.jess.arms.base.delegate.IActivity
    public int initView(@Nullable Bundle bundle) {
        this.mPopupWindowService = (PopupWindowService) ARouterUtils.convertServiceForUri(RouterHub.DialogComponent.POPUP_WINDOW_SERVICE);
        return super.initView(bundle);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.isActivityFront = true;
        if (this.curDisplayADNow) {
            showHomePage();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        this.isActivityFront = true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void initWidget() {
        super.initWidget();
        this.ivSplash = (ImageView) findViewById(C5560R.C5565id.iv_splash);
        this.llADTime = (LinearLayout) findViewById(C5560R.C5565id.ll_splash_ad_time);
        this.tvADTime = (TextView) findViewById(C5560R.C5565id.tv_splash_ad_time);
        this.hImageConfig = new HImageConfig(this);
        this.timerHandler = new TimerHandler(6, 1000L);
        this.llADTime.setBackgroundResource(0);
    }

    @Override // com.seven.movie.splash.mvp.contract.SplashContract.View
    /* renamed from: showNetworkErrorDialog */
    public void lambda$null$0$SplashActivity() {
        ((SplashPresenter) this.mPresenter).showFirstNotNetWorkView(new View.OnClickListener() { // from class: com.seven.movie.splash.mvp.ui.activity.-$$Lambda$SplashActivity$5y8m0kvZukS_mM0G0C8IwjrUL58
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SplashActivity.this.lambda$showNetworkErrorDialog$1$SplashActivity(view);
            }
        });
    }

    public /* synthetic */ void lambda$showNetworkErrorDialog$1$SplashActivity(View view) {
        if (NetworkUtils.isConnected()) {
            ((SplashPresenter) this.mPresenter).getCurrentTask().finishTask();
        } else {
            new Handler().postDelayed(new Runnable() { // from class: com.seven.movie.splash.mvp.ui.activity.-$$Lambda$SplashActivity$Al27f0a1Ns1ychUW3SYei5TXqxc
                @Override // java.lang.Runnable
                public final void run() {
                    SplashActivity.this.lambda$null$0$SplashActivity();
                }
            }, 1000L);
        }
    }

    @Override // com.seven.movie.splash.mvp.contract.SplashContract.View
    public void onFail(String str) {
        this.mJumpDialog = new JumpDialog((Context) this, false);
        this.mJumpDialog.show();
        this.mJumpDialog.setStatus(1);
        this.mJumpDialog.setOneBtnText("重新下载");
        this.mJumpDialog.setTtitle("系统异常");
        this.mJumpDialog.setContent("请到官网重新下载APP");
        this.mJumpDialog.onOneCliclistener(new View.OnClickListener() { // from class: com.seven.movie.splash.mvp.ui.activity.-$$Lambda$SplashActivity$Or7l6U9GQ5rx5BOD0aCxe1XB_J4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SplashActivity.this.lambda$onFail$3$SplashActivity(view);
            }
        });
    }

    public /* synthetic */ void lambda$onFail$3$SplashActivity(View view) {
        WebViewUtils.startWebViewActivity(this, StringUtils.emptyString(SessionManager.getDefault().getSessionBrand().getH5Url()), "官网地址错误");
        new Handler().postDelayed(new Runnable() { // from class: com.seven.movie.splash.mvp.ui.activity.-$$Lambda$SplashActivity$K5y6lVfZtr6dXqFjBsgM5SRin6c
            @Override // java.lang.Runnable
            public final void run() {
                SplashActivity.this.lambda$null$2$SplashActivity();
            }
        }, 1000L);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        LiquidLink.getWakeUp(intent, this.wakeUpAdapter);
    }

    public void initTimer() {
        this.llADTime.setBackgroundResource(C5560R.mipmap.splash_ic_time);
        this.timerHandler.setExecTimerListener(new TimerHandler.ExecTimerListener() { // from class: com.seven.movie.splash.mvp.ui.activity.SplashActivity.2
            @Override // com.common.use.util.TimerHandler.ExecTimerListener
            public void execInterval(int i) {
                Timber.Tree tag = Timber.tag("TTT");
                StringBuilder sb = new StringBuilder();
                sb.append("execInterval:");
                int i2 = 6 - i;
                sb.append(i2);
                sb.append("s");
                tag.mo18i(sb.toString(), new Object[0]);
                TextView textView = SplashActivity.this.tvADTime;
                textView.setText(i2 + "s");
            }

            @Override // com.common.use.util.TimerHandler.ExecTimerListener
            public void autoFinish() {
                Timber.tag("TTT").mo18i("autoFinish", new Object[0]);
                SplashActivity.this.tvADTime.setText("");
                if (!SplashActivity.this.curDisplayADNow || SplashActivity.this.isActivityFront) {
                    SplashActivity.this.showHomePage();
                }
            }
        });
        this.timerHandler.startTime();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showHomePage() {
        ARouter.getInstance().build(RouterHub.APP_MAIN_ACTIVITY).addFlags(32768).addFlags(268435456).withTransition(C5560R.C5561anim.public_translate_right_to_center, C5560R.C5561anim.public_translate_center_to_left).navigation(AppManager.getAppManager().getApp(), new NavCallback() { // from class: com.seven.movie.splash.mvp.ui.activity.SplashActivity.3
            @Override // com.alibaba.android.arouter.facade.callback.NavCallback, com.alibaba.android.arouter.facade.callback.NavigationCallback
            public void onArrival(Postcard postcard) {
                SplashActivity.this.finish();
            }
        });
    }

    @Override // com.seven.movie.splash.mvp.contract.SplashContract.View
    public void startCountdown() {
        initTimer();
    }

    @Override // com.seven.movie.splash.mvp.contract.SplashContract.View
    public void showSplashAD(final PBootADs pBootADs) {
        if (pBootADs != null && !this.isDisplayAD) {
            this.isDisplayAD = true;
            this.hImageConfig.loadImg(this.ivSplash, pBootADs.getThumbnailUrl(), C5560R.C5564drawable.splash);
            this.ivSplash.setClickable(true);
            this.ivSplash.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.splash.mvp.ui.activity.SplashActivity.4
                @Override // com.common.use.delayclick.HOnClickListener
                public void onMultiClick(View view) {
                    ((SplashPresenter) ((BaseActivity) SplashActivity.this).mPresenter).goAdPage(pBootADs);
                    SplashActivity.this.curDisplayADNow = true;
                }
            });
        }
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity, com.jess.arms.mvp.IView
    public void showLoadingView() {
        this.mPopupWindowService.showLoading(getHActivity(), "正在匹配最近加速通道...");
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity, com.jess.arms.mvp.IView
    public void hiddenLoading() {
        this.mPopupWindowService.hiddenLoading();
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity, com.jess.arms.mvp.IView
    /* renamed from: killMyself */
    public void lambda$null$2$SplashActivity() {
        onBackPressed();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        TimerHandler timerHandler = this.timerHandler;
        if (timerHandler != null) {
            timerHandler.cancelTime();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, @Nullable Intent intent) {
        super.onActivityResult(i, i2, intent);
        Task currentTask = ((SplashPresenter) this.mPresenter).getCurrentTask();
        if (currentTask instanceof CheckUninstall) {
            CheckUninstall checkUninstall = (CheckUninstall) currentTask;
            if (i == checkUninstall.currentRequestCode) {
                checkUninstall.finishTask();
            }
        }
    }
}
