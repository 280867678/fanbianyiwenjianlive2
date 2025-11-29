package com.seven.movie.mvp.ui.activity;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentManager;
import butterknife.BindView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.gyf.immersionbar.ImmersionBar;
import com.jess.arms.di.component.AppComponent;
import com.jess.arms.utils.ArmsUtils;
import com.seven.movie.R;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.commonsdk.core.EventBusHub.UP_PLAYER;
import com.seven.movie.commonsdk.core.RouterHub.MainComponent;
import com.seven.movie.commonservice.ad.bean.PBootADs;
import com.seven.movie.commonservice.app.bean.DispatchOnTouchListener;
import com.seven.movie.commonservice.player.bean.AddressInfoq;
import com.seven.movie.commonservice.search.bean.RankDataHelper;
import com.seven.movie.mvp.contract.MainContract$View;
import com.seven.movie.mvp.presenter.MainPresenter;
import com.seven.movie.player.mvp.ui.fragment.HPlayerFragmentNew;
import com.seven.movie.player.mvp.ui.playercontroller.PlayerSizeAnimationImpl;
import com.seven.movie.player.mvp.ui.playercontroller.page.PlayerPageManager;
import com.seven.movie.player.mvp.ui.widget.player.DispatchLinearLayout;
import com.seven.movie.player.mvp.ui.widget.player.UpPlayerVideoView;
import me.jessyan.autosize.internal.CancelAdapt;
import org.simple.eventbus.EventBus;
import org.simple.eventbus.Subscriber;

@Route(path = "/app/MainActivity")
public class Main2Activity extends HLWBaseActivity<MainPresenter> implements MainContract$View, CancelAdapt {
    @BindView(2131300474)
    View bottomNavContainer;
    @BindView(2131297811)
    LinearLayout fragmentContainer;
    private boolean isUpFullScreen = false;
    @BindView(2131297806)
    LinearLayout llFloatADContainer;
    private AdView mAdView;
    private NavViewCtl mNavViewCtl;
    private PlayerLayout mPlayerLayout;
    @BindView(2131298530)
    RelativeLayout rlHomeAdContainer;
    private DispatchOnTouchListener touchListener;
    private boolean useUpPlayer = false;

    protected int getLayoutId() {
        return R.layout.activity_main;
    }

    public void onClearPage(View view) {
    }

    public void showFloatAd(boolean z) {
    }

    public void showHomeAd(boolean z) {
    }

    public void setupActivityComponent(@NonNull AppComponent appComponent) {
        this.mPresenter = new MainPresenter(null, this);
    }

    protected void initTitleBarView() {
        this.mTitleBarView.hasNoTitle();
    }

    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setRequestedOrientation(4);
    }

    protected void initWidget() {
        super.initWidget();
        this.mNavViewCtl = new NavViewCtl(this.bottomNavContainer, this.fragmentContainer, this);
        this.mNavViewCtl.canvasView();
        this.mAdView = new AdView(this.llFloatADContainer, this.rlHomeAdContainer);
        this.mPlayerLayout = new PlayerLayout(this);
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        DispatchOnTouchListener dispatchOnTouchListener = this.touchListener;
        if (dispatchOnTouchListener != null) {
            dispatchOnTouchListener.onTouch(motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    protected void onResume() {
        super.onResume();
        ((MainPresenter) this.mPresenter).initComponent();
    }

    public void onBackPressed() {
        if (this.isUpFullScreen) {
            EventBus.getDefault().post("exit fullscreen", UP_PLAYER.BACK_PRESSED);
        } else {
            PlayerPageManager.getInstance().onBackPressed();
        }
    }

    public void registerOnTouchListener(DispatchOnTouchListener dispatchOnTouchListener) {
        this.touchListener = dispatchOnTouchListener;
    }

    public void initPlayer() {
        Object hPlayerFragmentNew = new HPlayerFragmentNew();
        PlayerPageManager.getInstance().init(new PlayerSizeAnimationImpl(this), hPlayerFragmentNew, (DispatchLinearLayout) findViewById(R.id.player_container), findViewById(R.id.rl_activity_container)).setFragmentProvider(new -$$Lambda$Main2Activity$xptbNRbzNRndEhEJwBU66ayl8g0(this)).setPlayerStatus(0);
        getSupportFragmentManager().beginTransaction().replace(R.id.player_container, hPlayerFragmentNew.provideFragment()).commit();
        findViewById(R.id.player_container).setOnClickListener(-$$Lambda$Main2Activity$Str-s4-6Z8Jz_gMK4r5pN5NH8yk.INSTANCE);
    }

    public /* synthetic */ FragmentManager lambda$initPlayer$0$Main2Activity() {
        return getSupportFragmentManager();
    }

    static /* synthetic */ void lambda$initPlayer$1(View view) {
        if (PlayerPageManager.getInstance().getPlayerStatus() == 3) {
            view = new AddressInfoq();
            view.setVodId(-1);
            PlayerPageManager.getInstance().fromMiniToNormal(view);
        }
    }

    @Subscriber(tag = "REQUEST_ORIENTATION_PORTRAIT")
    public void requestPori(String str) {
        setRequestedOrientation(1);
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

    public void setRequestedOrientation(int i) {
        if ((PlayerPageManager.getInstance().getPlayerStatus() == 1 || PlayerPageManager.getInstance().getPlayerStatus() == 2) && !PlayerPageManager.getInstance().isTouch() && PlayerPageManager.getInstance().isCanReSize()) {
            if (!(PlayerPageManager.getInstance().isActivity() || PlayerPageManager.getInstance().isLockLand() || PlayerPageManager.getInstance().isVertical())) {
                super.setRequestedOrientation(i);
            }
        } else if (this.useUpPlayer) {
            this.useUpPlayer = false;
            super.setRequestedOrientation(i);
        }
    }

    public void initViewBeforeOnResume() {
        PlayerLayout playerLayout = this.mPlayerLayout;
        if (playerLayout != null) {
            playerLayout.addPlayerView();
        }
    }

    public void showPageForMenuId(int i) {
        this.mNavViewCtl.canvasView();
        this.mNavViewCtl.showPageToMenuId(i);
    }

    public void showPageForIndexId(int i) {
        this.mNavViewCtl.showPageNavId(i);
    }

    public void showNewPage() {
        this.mNavViewCtl.clearPage();
    }

    public void showRedPoint(boolean z) {
        this.mNavViewCtl.showMegRed(z);
    }

    public void showGameCenterVipSign(boolean z) {
        this.mNavViewCtl.showGameCenterVipSign(z);
    }

    public void showHomeAdView(PBootADs pBootADs) {
        this.mAdView.showHomeAdView(pBootADs);
    }

    public void showFloatADView(PBootADs pBootADs) {
        this.mAdView.showFloatADView(pBootADs);
    }

    public void showBottomNavigation(boolean z) {
        this.mNavViewCtl.canvasView();
        this.mNavViewCtl.showDynamicNav(z);
    }

    public void setOrientationMode(boolean z) {
        if (z) {
            ArmsUtils.setFullScreen(this);
            ArmsUtils.hideNavKey(this);
            ImmersionBar.with(this).fullScreen(true).init();
            PlayerPageManager.getInstance().landscapeModel();
            this.mAdView.hiddenHomeAdView();
        } else if (PlayerPageManager.getInstance().getPlayerStatus() == 2 && PlayerPageManager.getInstance().isVertical()) {
            PlayerPageManager.getInstance().setPlayerStatus(1);
            PlayerPageManager.getInstance().landscapeModel();
            return;
        } else {
            ArmsUtils.removeFullScreen(this);
            ArmsUtils.showNavKey(this);
            ImmersionBar.with(this).fullScreen(false).init();
            PlayerPageManager.getInstance().portraitModel();
            this.mAdView.showAdView();
        }
        hiddenFragment(z);
    }

    private void hiddenFragment(boolean z) {
        LinearLayout linearLayout = this.fragmentContainer;
        if (linearLayout != null) {
            if (z) {
                linearLayout.setVisibility(true);
            } else {
                linearLayout.setVisibility(false);
            }
        }
    }

    public void showPopNotice() {
        this.mNavViewCtl.showPopNotice();
    }

    public void addVideo2FullScreen(UpPlayerVideoView upPlayerVideoView) {
        PlayerPageManager.getInstance().closeVideo();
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

    public void onActivityReenter(int i, Intent intent) {
        super.onActivityReenter(i, intent);
        RankDataHelper.INSTANCE.putBundle(new Bundle(intent.getExtras()));
    }

    protected void onActivityResult(int i, int i2, @Nullable Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 1000) {
            if (i2 == -1 && intent != null) {
                ((MainPresenter) this.mPresenter).reloadMainPage(intent.getIntExtra(MainComponent.ARGS_LAUNCHER_TYPE, 0));
            }
        }
    }
}
