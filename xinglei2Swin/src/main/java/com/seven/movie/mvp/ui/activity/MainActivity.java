package com.seven.movie.mvp.ui.activity;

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
import com.gyf.immersionbar.ImmersionBar;
import com.jess.arms.di.component.AppComponent;
import com.jess.arms.integration.AppManager;
import com.jess.arms.utils.ArmsUtils;
import com.seven.movie.R;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.common.component.service.LogService;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonres.widget.bottomnavigationviewex.BottomNavigationViewEx;
import com.seven.movie.commonsdk.core.EventBusHub.UP_PLAYER;
import com.seven.movie.commonservice.ad.bean.PBootADs;
import com.seven.movie.commonservice.app.bean.DispatchOnTouchListener;
import com.seven.movie.commonservice.player.bean.AddressInfoq;
import com.seven.movie.di.component.DaggerMainComponent;
import com.seven.movie.di.module.MainModule;
import com.seven.movie.mvp.contract.MainContract$View;
import com.seven.movie.mvp.presenter.MainPresenter;
import com.seven.movie.player.mvp.ui.fragment.HPlayerFragmentNew;
import com.seven.movie.player.mvp.ui.playercontroller.PlayerSizeAnimationImpl;
import com.seven.movie.player.mvp.ui.playercontroller.page.IPlayerPageManager;
import com.seven.movie.player.mvp.ui.playercontroller.page.PlayerPageManager;
import com.seven.movie.player.mvp.ui.widget.player.DispatchLinearLayout;
import com.seven.movie.player.mvp.ui.widget.player.UpPlayerVideoView;
import me.jessyan.autosize.internal.CancelAdapt;
import org.simple.eventbus.EventBus;
import org.simple.eventbus.Subscriber;

public class MainActivity extends HLWBaseActivity<MainPresenter> implements MainContract$View, CancelAdapt {
    @BindView(2131296464)
    BottomNavigationViewEx bottomNavigationViewEx;
    private IPlayerPageManager iPlayerPageManager;
    private boolean isShowAdFloat = false;
    private boolean isShowRoundADFloat = false;
    boolean isUpFullScreen = false;
    @BindView(2131297273)
    ImageView ivFloatAD;
    @BindView(2131297274)
    ImageView ivFloatADClose;
    @BindView(2131297388)
    ImageView ivHomeAd;
    @BindView(2131297389)
    ImageView ivHomeAdClose;
    @BindView(2131297834)
    RelativeLayout ivHomeNavFourth;
    @BindView(2131297837)
    RelativeLayout ivHomeNavThird;
    @BindView(2131297322)
    ImageView ivMyRed;
    @BindView(2131297806)
    LinearLayout llFloatADContainer;
    @BindView(2131297835)
    RelativeLayout llHomeNavSecond;
    @BindView(2131297811)
    LinearLayout mLlFragment;
    private MainPageCtl mMainPageCtl;
    private NavViewCtl mNavViewCtl;
    @BindView(2131298530)
    RelativeLayout rlHomeAdContainer;
    private DispatchOnTouchListener touchListener;
    boolean useUpPlayer = false;
    @BindView(2131300474)
    View viewBottomContainer;
    @BindView(2131300502)
    View viewTopLine;

    protected int getLayoutId() {
        return R.layout.activity_main;
    }

    public void showGameCenterVipSign(boolean z) {
    }

    public void showNewPage() {
    }

    public void showPageForIndexId(int i) {
    }

    public void showPopNotice() {
    }

    public void setupActivityComponent(@NonNull AppComponent appComponent) {
        DaggerMainComponent.builder().appComponent(appComponent).mainModule(new MainModule(this)).build().inject(this);
    }

    protected void initTitleBarView() {
        this.mTitleBarView.hasNoTitle();
    }

    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setRequestedOrientation(4);
    }

    public void startActivity(Intent intent) {
        super.startActivity(intent);
    }

    protected void initWidget() {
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

    protected void onResume() {
        super.onResume();
        ((MainPresenter) this.mPresenter).initComponent();
        this.mMainPageCtl.showPopNotice();
    }

    public void initViewBeforeOnResume() {
        initPlayer();
    }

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
        Object hPlayerFragmentNew = new HPlayerFragmentNew();
        this.iPlayerPageManager = PlayerPageManager.getInstance().init(new PlayerSizeAnimationImpl(this), hPlayerFragmentNew, (DispatchLinearLayout) findViewById(R.id.player_container), findViewById(R.id.rl_activity_container)).setFragmentProvider(new -$$Lambda$MainActivity$-ogYhzMz54WTtbtstNbAkPyl6Lo(this)).setPlayerStatus(0);
        getSupportFragmentManager().beginTransaction().replace(R.id.player_container, hPlayerFragmentNew.provideFragment()).commit();
        findViewById(R.id.player_container).setOnClickListener(new -$$Lambda$MainActivity$l_ProHNMHQVAt7MhmhXi4otZPSo(this));
    }

    public /* synthetic */ FragmentManager lambda$initPlayer$0$MainActivity() {
        return getSupportFragmentManager();
    }

    public /* synthetic */ void lambda$initPlayer$1$MainActivity(View view) {
        if (this.iPlayerPageManager.getPlayerStatus() == 3) {
            view = new AddressInfoq();
            view.setVodId(-1);
            this.iPlayerPageManager.fromMiniToNormal(view);
        }
    }

    @Subscriber(tag = "REQUEST_ORIENTATION_PORTRAIT")
    public void requestPori(String str) {
        setRequestedOrientation(1);
    }

    @Subscriber(tag = "refresh_end")
    public void refreshEnd(String str) {
        this.mMainPageCtl.refreshEnd();
    }

    public void setRequestedOrientation(int i) {
        IPlayerPageManager iPlayerPageManager = this.iPlayerPageManager;
        if (iPlayerPageManager == null || !((iPlayerPageManager.getPlayerStatus() == 1 || this.iPlayerPageManager.getPlayerStatus() == 2) && !this.iPlayerPageManager.isTouch() && this.iPlayerPageManager.isCanReSize())) {
            if (this.useUpPlayer) {
                this.useUpPlayer = false;
                super.setRequestedOrientation(i);
            }
        } else if (!(PlayerPageManager.getInstance().isActivity() || this.iPlayerPageManager.isLockLand() || this.iPlayerPageManager.isVertical())) {
            super.setRequestedOrientation(i);
        }
    }

    public void setOrientationMode(boolean z) {
        if (z) {
            ArmsUtils.setFullScreen(this);
            ArmsUtils.hideNavKey(this);
            this.iPlayerPageManager.landscapeModel();
            if (this.isShowAdFloat) {
                hiddenHomeAdView();
            }
        } else if (this.iPlayerPageManager.getPlayerStatus() == 2 && this.iPlayerPageManager.isVertical()) {
            this.iPlayerPageManager.setPlayerStatus(1);
            this.iPlayerPageManager.landscapeModel();
            return;
        } else {
            ArmsUtils.removeFullScreen(this);
            ArmsUtils.showNavKey(this);
            ImmersionBar.with(this).init();
            this.iPlayerPageManager.portraitModel();
            if (this.isShowAdFloat) {
                showHomeAdView();
            }
        }
        hiddenFragment(z);
    }

    private void hiddenFragment(boolean z) {
        LinearLayout linearLayout = this.mLlFragment;
        if (linearLayout != null) {
            if (z) {
                linearLayout.setVisibility(true);
            } else {
                linearLayout.setVisibility(false);
            }
        }
    }

    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        configuration = configuration.orientation;
        if (configuration == 1) {
            setOrientationMode(null);
        } else if (configuration == 2) {
            setOrientationMode(true);
        }
    }

    public void onBackPressed() {
        if (this.isUpFullScreen) {
            EventBus.getDefault().post("exit fullscreen", UP_PLAYER.BACK_PRESSED);
        } else {
            this.iPlayerPageManager.onBackPressed();
        }
    }

    private void initBottomView() {
        this.bottomNavigationViewEx.enableItemShiftingMode(false);
        this.bottomNavigationViewEx.enableAnimation(true);
        this.bottomNavigationViewEx.enableShiftingMode(false);
    }

    public void showPageForMenuId(int i) {
        this.mMainPageCtl.pageToId(i);
    }

    public void showRedPoint(boolean z) {
        this.ivMyRed.setVisibility(z ? false : true);
    }

    public void showHomeAd(boolean z) {
        this.rlHomeAdContainer.setVisibility(z ? false : true);
    }

    public void showFloatAd(boolean z) {
        this.llFloatADContainer.setVisibility(z ? false : true);
    }

    public void addVideo2FullScreen(UpPlayerVideoView upPlayerVideoView) {
        IPlayerPageManager iPlayerPageManager = this.iPlayerPageManager;
        if (iPlayerPageManager != null) {
            iPlayerPageManager.closeVideo();
        }
        ((ViewGroup) upPlayerVideoView.getParent()).removeView(upPlayerVideoView);
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(R.id.rl_up_player_container);
        relativeLayout.setVisibility(0);
        relativeLayout.addView(upPlayerVideoView);
        this.useUpPlayer = true;
        this.isUpFullScreen = true;
        setRequestedOrientation(0);
        upPlayerVideoView.onFullScreen();
        upPlayerVideoView.setIfCurrentIsFullscreen(true);
    }

    public void backViewToListView(UpPlayerVideoView upPlayerVideoView) {
        ((ViewGroup) upPlayerVideoView.getParent()).removeView(upPlayerVideoView);
        ((RelativeLayout) findViewById(R.id.rl_up_player_container)).setVisibility(8);
        this.useUpPlayer = true;
        this.isUpFullScreen = false;
        setRequestedOrientation(1);
        upPlayerVideoView.quiteFullScreen();
        upPlayerVideoView.setIfCurrentIsFullscreen(false);
        upPlayerVideoView.finishScreen();
    }

    public void showBottomNavigation(boolean z) {
        this.mMainPageCtl.showDynamicNav(z);
    }

    public void showHomeAdView(PBootADs pBootADs) {
        if (pBootADs != null) {
            String thumbnailUrl = pBootADs.getThumbnailUrl();
            this.isShowAdFloat = true;
            showHomeAdView();
            HImageConfig hImageConfig = new HImageConfig(this);
            hImageConfig.providerPlaceholderShort();
            hImageConfig.loadImg(this.ivHomeAd, thumbnailUrl);
            this.ivHomeAdClose.setOnClickListener(new MainActivity$1(this));
            this.rlHomeAdContainer.setOnClickListener(new MainActivity$2(this, pBootADs));
        }
    }

    public void showFloatADView(PBootADs pBootADs) {
        if (pBootADs != null) {
            String thumbnailUrl = pBootADs.getThumbnailUrl();
            this.isShowRoundADFloat = true;
            showHomeAdView();
            HImageConfig hImageConfig = new HImageConfig(this);
            hImageConfig.providerPlaceholderShort();
            hImageConfig.loadImg(this.ivFloatAD, thumbnailUrl);
            this.ivFloatADClose.setOnClickListener(new MainActivity$3(this));
            this.llFloatADContainer.setOnClickListener(new MainActivity$4(this, pBootADs));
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

    public void killMyself() {
        AppManager.getAppManager().appExit();
    }

    protected void onDestroy() {
        super.onDestroy();
    }
}
