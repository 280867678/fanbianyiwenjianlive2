package com.seven.movie.mvp.p094ui.activity;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentManager;
import butterknife.BindView;
import com.common.use.delayclick.HOnClickListener;
import com.gyf.immersionbar.ImmersionBar;
import com.jess.arms.integration.AppManager;
import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.utils.ArmsUtils;
import com.seven.movie.C3623R;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.common.component.service.LogService;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonres.widget.bottomnavigationviewex.BottomNavigationViewEx;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonservice.app.bean.DispatchOnTouchListener;
import com.seven.movie.commonservice.p069ad.bean.PBootADs;
import com.seven.movie.commonservice.player.bean.AddressInfoq;
import com.seven.movie.mvp.contract.MainContract;
import com.seven.movie.mvp.presenter.MainPresenter;
import com.seven.movie.p076di.component.DaggerMainComponent;
import com.seven.movie.p076di.module.MainModule;
import com.seven.movie.player.mvp.p099ui.fragment.HPlayerFragmentNew;
import com.seven.movie.player.mvp.p099ui.playercontroller.PlayerSizeAnimationImpl;
import com.seven.movie.player.mvp.p099ui.playercontroller.page.FragmentProvider;
import com.seven.movie.player.mvp.p099ui.playercontroller.page.IPlayerPageManager;
import com.seven.movie.player.mvp.p099ui.playercontroller.page.PlayerPageManager;
import com.seven.movie.player.mvp.p099ui.widget.player.DispatchLinearLayout;
import com.seven.movie.player.mvp.p099ui.widget.player.UpPlayerVideoView;
import me.jessyan.autosize.internal.CancelAdapt;
import org.simple.eventbus.EventBus;
import org.simple.eventbus.Subscriber;

/* renamed from: com.seven.movie.mvp.ui.activity.MainActivity */
/* loaded from: classes2.dex */
public class MainActivity extends HLWBaseActivity<MainPresenter> implements MainContract.View, CancelAdapt {
    @BindView(C3623R.C3628id.bnve_bottom)
    BottomNavigationViewEx bottomNavigationViewEx;
    private IPlayerPageManager iPlayerPageManager;
    @BindView(C3623R.C3628id.iv_float_ad)
    ImageView ivFloatAD;
    @BindView(C3623R.C3628id.iv_float_ad_close)
    ImageView ivFloatADClose;
    @BindView(C3623R.C3628id.iv_main_ad)
    ImageView ivHomeAd;
    @BindView(C3623R.C3628id.iv_main_ad_close)
    ImageView ivHomeAdClose;
    @BindView(C3623R.C3628id.ll_home_nav_fourth)
    RelativeLayout ivHomeNavFourth;
    @BindView(C3623R.C3628id.ll_home_nav_third)
    RelativeLayout ivHomeNavThird;
    @BindView(C3623R.C3628id.iv_home_nav_second_red)
    ImageView ivMyRed;
    @BindView(C3623R.C3628id.ll_float_ad_container)
    LinearLayout llFloatADContainer;
    @BindView(C3623R.C3628id.ll_home_nav_second)
    RelativeLayout llHomeNavSecond;
    @BindView(C3623R.C3628id.ll_fragment_container)
    LinearLayout mLlFragment;
    private MainPageCtl mMainPageCtl;
    private NavViewCtl mNavViewCtl;
    @BindView(C3623R.C3628id.rl_main_ad_container)
    RelativeLayout rlHomeAdContainer;
    private DispatchOnTouchListener touchListener;
    @BindView(C3623R.C3628id.view_bottom_container)
    View viewBottomContainer;
    @BindView(C3623R.C3628id.view_top_line)
    View viewTopLine;
    private boolean isShowAdFloat = false;
    private boolean isShowRoundADFloat = false;
    boolean isUpFullScreen = false;
    boolean useUpPlayer = false;

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return C3623R.C3630layout.activity_main;
    }

    @Override // com.seven.movie.mvp.contract.MainContract.View
    public void showGameCenterVipSign(boolean z) {
    }

    @Override // com.seven.movie.mvp.contract.MainContract.View
    public void showNewPage() {
    }

    @Override // com.seven.movie.mvp.contract.MainContract.View
    public void showPageForIndexId(int i) {
    }

    @Override // com.seven.movie.mvp.contract.MainContract.View
    public void showPopNotice() {
    }

    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NonNull AppComponent appComponent) {
        DaggerMainComponent.builder().appComponent(appComponent).mainModule(new MainModule(this)).build().inject(this);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        this.mTitleBarView.hasNoTitle();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.jess.arms.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setRequestedOrientation(4);
    }

    @Override // android.app.Activity, android.content.ContextWrapper, android.content.Context
    public void startActivity(Intent intent) {
        super.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void initWidget() {
        super.initWidget();
        initBottomView();
        this.mMainPageCtl = new MainPageCtl(this.bottomNavigationViewEx, this.mLlFragment, this.viewTopLine, getSupportFragmentManager());
        this.mMainPageCtl.setLlHomeNavSecond(this.llHomeNavSecond);
        this.mMainPageCtl.setIvHomeNavThird(this.ivHomeNavThird);
        this.mMainPageCtl.setIvHomeNavFourth(this.ivHomeNavFourth);
        this.mMainPageCtl.initBottomNavView(this);
        this.mMainPageCtl.initPageData();
    }

    private void startLogService() {
        startService(new Intent(this, LogService.class));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        ((MainPresenter) this.mPresenter).initComponent();
        this.mMainPageCtl.showPopNotice();
    }

    @Override // com.seven.movie.mvp.contract.MainContract.View
    public void initViewBeforeOnResume() {
        initPlayer();
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        DispatchOnTouchListener dispatchOnTouchListener = this.touchListener;
        if (dispatchOnTouchListener != null) {
            dispatchOnTouchListener.onTouch(motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void registerOnTouchListener(DispatchOnTouchListener dispatchOnTouchListener) {
        this.touchListener = dispatchOnTouchListener;
    }

    public void initPlayer() {
        HPlayerFragmentNew hPlayerFragmentNew = new HPlayerFragmentNew();
        this.iPlayerPageManager = PlayerPageManager.getInstance().init(new PlayerSizeAnimationImpl(this), hPlayerFragmentNew, (DispatchLinearLayout) findViewById(C3623R.C3628id.player_container), findViewById(C3623R.C3628id.rl_activity_container)).setFragmentProvider(new FragmentProvider() { // from class: com.seven.movie.mvp.ui.activity.-$$Lambda$MainActivity$-ogYhzMz54WTtbtstNbAkPyl6Lo
            @Override // com.seven.movie.player.mvp.p099ui.playercontroller.page.FragmentProvider
            public final FragmentManager provideFragment() {
                return MainActivity.this.lambda$initPlayer$0$MainActivity();
            }
        }).setPlayerStatus(0);
        getSupportFragmentManager().beginTransaction().replace(C3623R.C3628id.player_container, hPlayerFragmentNew.provideFragment()).commit();
        findViewById(C3623R.C3628id.player_container).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.mvp.ui.activity.-$$Lambda$MainActivity$l_ProHNMHQVAt7MhmhXi4otZPSo
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.this.lambda$initPlayer$1$MainActivity(view);
            }
        });
    }

    public /* synthetic */ FragmentManager lambda$initPlayer$0$MainActivity() {
        return getSupportFragmentManager();
    }

    public /* synthetic */ void lambda$initPlayer$1$MainActivity(View view) {
        if (this.iPlayerPageManager.getPlayerStatus() == 3) {
            AddressInfoq addressInfoq = new AddressInfoq();
            addressInfoq.setVodId(-1);
            this.iPlayerPageManager.fromMiniToNormal(addressInfoq);
        }
    }

    @Subscriber(tag = EventBusHub.REQUEST_ORIENTATION_PORTRAIT)
    public void requestPori(String str) {
        setRequestedOrientation(1);
    }

    @Subscriber(tag = EventBusHub.SVIDEO.REFRESH_END)
    public void refreshEnd(String str) {
        this.mMainPageCtl.refreshEnd();
    }

    @Override // android.app.Activity
    public void setRequestedOrientation(int i) {
        IPlayerPageManager iPlayerPageManager = this.iPlayerPageManager;
        if (iPlayerPageManager == null || (!(iPlayerPageManager.getPlayerStatus() == 1 || this.iPlayerPageManager.getPlayerStatus() == 2) || this.iPlayerPageManager.isTouch() || !this.iPlayerPageManager.isCanReSize())) {
            if (this.useUpPlayer) {
                this.useUpPlayer = false;
                super.setRequestedOrientation(i);
            }
        } else if (!PlayerPageManager.getInstance().isActivity() && !this.iPlayerPageManager.isLockLand() && !this.iPlayerPageManager.isVertical()) {
            super.setRequestedOrientation(i);
        }
    }

    @Override // com.seven.movie.mvp.contract.MainContract.View
    public void setOrientationMode(boolean z) {
        if (z) {
            ArmsUtils.setFullScreen(this);
            ArmsUtils.hideNavKey(this);
            this.iPlayerPageManager.landscapeModel();
            if (this.isShowAdFloat) {
                hiddenHomeAdView();
            }
        } else if (this.iPlayerPageManager.getPlayerStatus() != 2 || !this.iPlayerPageManager.isVertical()) {
            ArmsUtils.removeFullScreen(this);
            ArmsUtils.showNavKey(this);
            ImmersionBar.with(this).init();
            this.iPlayerPageManager.portraitModel();
            if (this.isShowAdFloat) {
                showHomeAdView();
            }
        } else {
            this.iPlayerPageManager.setPlayerStatus(1);
            this.iPlayerPageManager.landscapeModel();
            return;
        }
        hiddenFragment(z);
    }

    private void hiddenFragment(boolean z) {
        LinearLayout linearLayout = this.mLlFragment;
        if (linearLayout != null) {
            if (z) {
                linearLayout.setVisibility(8);
            } else {
                linearLayout.setVisibility(0);
            }
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        int i = configuration.orientation;
        if (i == 1) {
            setOrientationMode(false);
        } else if (i == 2) {
            setOrientationMode(true);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.isUpFullScreen) {
            EventBus.getDefault().post("exit fullscreen", EventBusHub.UP_PLAYER.BACK_PRESSED);
        } else {
            this.iPlayerPageManager.onBackPressed();
        }
    }

    private void initBottomView() {
        this.bottomNavigationViewEx.enableItemShiftingMode(false);
        this.bottomNavigationViewEx.enableAnimation(true);
        this.bottomNavigationViewEx.enableShiftingMode(false);
    }

    @Override // com.seven.movie.mvp.contract.MainContract.View
    public void showPageForMenuId(int i) {
        this.mMainPageCtl.pageToId(i);
    }

    @Override // com.seven.movie.mvp.contract.MainContract.View
    public void showRedPoint(boolean z) {
        this.ivMyRed.setVisibility(z ? 0 : 8);
    }

    @Override // com.seven.movie.mvp.contract.MainContract.View
    public void showHomeAd(boolean z) {
        this.rlHomeAdContainer.setVisibility(z ? 0 : 8);
    }

    @Override // com.seven.movie.mvp.contract.MainContract.View
    public void showFloatAd(boolean z) {
        this.llFloatADContainer.setVisibility(z ? 0 : 8);
    }

    @Override // com.seven.movie.mvp.contract.MainContract.View
    public void addVideo2FullScreen(UpPlayerVideoView upPlayerVideoView) {
        IPlayerPageManager iPlayerPageManager = this.iPlayerPageManager;
        if (iPlayerPageManager != null) {
            iPlayerPageManager.closeVideo();
        }
        ((ViewGroup) upPlayerVideoView.getParent()).removeView(upPlayerVideoView);
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(C3623R.C3628id.rl_up_player_container);
        relativeLayout.setVisibility(0);
        relativeLayout.addView(upPlayerVideoView);
        this.useUpPlayer = true;
        this.isUpFullScreen = true;
        setRequestedOrientation(0);
        upPlayerVideoView.onFullScreen();
        upPlayerVideoView.setIfCurrentIsFullscreen(true);
    }

    @Override // com.seven.movie.mvp.contract.MainContract.View
    public void backViewToListView(UpPlayerVideoView upPlayerVideoView) {
        ((ViewGroup) upPlayerVideoView.getParent()).removeView(upPlayerVideoView);
        ((RelativeLayout) findViewById(C3623R.C3628id.rl_up_player_container)).setVisibility(8);
        this.useUpPlayer = true;
        this.isUpFullScreen = false;
        setRequestedOrientation(1);
        upPlayerVideoView.quiteFullScreen();
        upPlayerVideoView.setIfCurrentIsFullscreen(false);
        upPlayerVideoView.finishScreen();
    }

    @Override // com.seven.movie.mvp.contract.MainContract.View
    public void showBottomNavigation(boolean z) {
        this.mMainPageCtl.showDynamicNav(z);
    }

    @Override // com.seven.movie.mvp.contract.MainContract.View
    public void showHomeAdView(final PBootADs pBootADs) {
        if (pBootADs != null) {
            String thumbnailUrl = pBootADs.getThumbnailUrl();
            this.isShowAdFloat = true;
            showHomeAdView();
            HImageConfig hImageConfig = new HImageConfig(this);
            hImageConfig.providerPlaceholderShort();
            hImageConfig.loadImg(this.ivHomeAd, thumbnailUrl);
            this.ivHomeAdClose.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.mvp.ui.activity.MainActivity.1
                @Override // com.common.use.delayclick.HOnClickListener
                public void onMultiClick(View view) {
                    MainActivity.this.showHomeAd(false);
                    MainActivity.this.isShowAdFloat = false;
                }
            });
            this.rlHomeAdContainer.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.mvp.ui.activity.MainActivity.2
                @Override // com.common.use.delayclick.HOnClickListener
                public void onMultiClick(View view) {
                    EventBus.getDefault().post(pBootADs, EventBusHub.AbstractC4272AD.CLICK_BOOT_ADS);
                }
            });
        }
    }

    @Override // com.seven.movie.mvp.contract.MainContract.View
    public void showFloatADView(final PBootADs pBootADs) {
        if (pBootADs != null) {
            String thumbnailUrl = pBootADs.getThumbnailUrl();
            this.isShowRoundADFloat = true;
            showHomeAdView();
            HImageConfig hImageConfig = new HImageConfig(this);
            hImageConfig.providerPlaceholderShort();
            hImageConfig.loadImg(this.ivFloatAD, thumbnailUrl);
            this.ivFloatADClose.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.mvp.ui.activity.MainActivity.3
                @Override // com.common.use.delayclick.HOnClickListener
                public void onMultiClick(View view) {
                    MainActivity.this.showFloatAd(false);
                    MainActivity.this.isShowRoundADFloat = false;
                }
            });
            this.llFloatADContainer.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.mvp.ui.activity.MainActivity.4
                @Override // com.common.use.delayclick.HOnClickListener
                public void onMultiClick(View view) {
                    EventBus.getDefault().post(pBootADs, EventBusHub.AbstractC4272AD.CLICK_BOOT_ADS);
                }
            });
        }
    }

    public void showHomeAdView() {
        if (this.isShowAdFloat) {
            this.rlHomeAdContainer.setVisibility(0);
        }
        if (this.isShowRoundADFloat) {
            this.llFloatADContainer.setVisibility(0);
        }
    }

    public void hiddenHomeAdView() {
        this.rlHomeAdContainer.setVisibility(8);
        this.llFloatADContainer.setVisibility(8);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity, com.jess.arms.mvp.IView
    public void killMyself() {
        AppManager.getAppManager().appExit();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity, com.jess.arms.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }
}
