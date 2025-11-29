package com.seven.movie.mvp.p094ui.activity;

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
import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.utils.ArmsUtils;
import com.seven.movie.C3623R;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.app.bean.DispatchOnTouchListener;
import com.seven.movie.commonservice.p069ad.bean.PBootADs;
import com.seven.movie.commonservice.player.bean.AddressInfoq;
import com.seven.movie.commonservice.search.bean.RankDataHelper;
import com.seven.movie.mvp.contract.MainContract;
import com.seven.movie.mvp.presenter.MainPresenter;
import com.seven.movie.player.mvp.p099ui.fragment.HPlayerFragmentNew;
import com.seven.movie.player.mvp.p099ui.playercontroller.PlayerSizeAnimationImpl;
import com.seven.movie.player.mvp.p099ui.playercontroller.page.FragmentProvider;
import com.seven.movie.player.mvp.p099ui.playercontroller.page.PlayerPageManager;
import com.seven.movie.player.mvp.p099ui.widget.player.DispatchLinearLayout;
import com.seven.movie.player.mvp.p099ui.widget.player.UpPlayerVideoView;
import me.jessyan.autosize.internal.CancelAdapt;
import org.simple.eventbus.EventBus;
import org.simple.eventbus.Subscriber;

@Route(path = RouterHub.APP_MAIN_ACTIVITY)
/* renamed from: com.seven.movie.mvp.ui.activity.Main2Activity */
/* loaded from: classes2.dex */
public class Main2Activity extends HLWBaseActivity<MainPresenter> implements MainContract.View, CancelAdapt {
    @BindView(C3623R.C3628id.view_bottom_container)
    View bottomNavContainer;
    @BindView(C3623R.C3628id.ll_fragment_container)
    LinearLayout fragmentContainer;
    @BindView(C3623R.C3628id.ll_float_ad_container)
    LinearLayout llFloatADContainer;
    private AdView mAdView;
    private NavViewCtl mNavViewCtl;
    private PlayerLayout mPlayerLayout;
    @BindView(C3623R.C3628id.rl_main_ad_container)
    RelativeLayout rlHomeAdContainer;
    private DispatchOnTouchListener touchListener;
    private boolean useUpPlayer = false;
    private boolean isUpFullScreen = false;

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return C3623R.C3630layout.activity_main;
    }

    public void onClearPage(View view) {
    }

    @Override // com.seven.movie.mvp.contract.MainContract.View
    public void showFloatAd(boolean z) {
    }

    @Override // com.seven.movie.mvp.contract.MainContract.View
    public void showHomeAd(boolean z) {
    }

    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NonNull AppComponent appComponent) {
        this.mPresenter = new MainPresenter(null, this);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        this.mTitleBarView.hasNoTitle();
    }

    @Override // com.jess.arms.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setRequestedOrientation(4);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initWidget() {
        super.initWidget();
        this.mNavViewCtl = new NavViewCtl(this.bottomNavContainer, this.fragmentContainer, this);
        this.mNavViewCtl.canvasView();
        this.mAdView = new AdView(this.llFloatADContainer, this.rlHomeAdContainer);
        this.mPlayerLayout = new PlayerLayout(this);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        DispatchOnTouchListener dispatchOnTouchListener = this.touchListener;
        if (dispatchOnTouchListener != null) {
            dispatchOnTouchListener.onTouch(motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        ((MainPresenter) this.mPresenter).initComponent();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.isUpFullScreen) {
            EventBus.getDefault().post("exit fullscreen", EventBusHub.UP_PLAYER.BACK_PRESSED);
        } else {
            PlayerPageManager.getInstance().onBackPressed();
        }
    }

    public void registerOnTouchListener(DispatchOnTouchListener dispatchOnTouchListener) {
        this.touchListener = dispatchOnTouchListener;
    }

    public void initPlayer() {
        HPlayerFragmentNew hPlayerFragmentNew = new HPlayerFragmentNew();
        PlayerPageManager.getInstance().init(new PlayerSizeAnimationImpl(this), hPlayerFragmentNew, (DispatchLinearLayout) findViewById(C3623R.C3628id.player_container), findViewById(C3623R.C3628id.rl_activity_container)).setFragmentProvider(new FragmentProvider() { // from class: com.seven.movie.mvp.ui.activity.-$$Lambda$Main2Activity$xptbNRbzNRndEhEJwBU66ayl8g0
            @Override // com.seven.movie.player.mvp.p099ui.playercontroller.page.FragmentProvider
            public final FragmentManager provideFragment() {
                return Main2Activity.this.lambda$initPlayer$0$Main2Activity();
            }
        }).setPlayerStatus(0);
        getSupportFragmentManager().beginTransaction().replace(C3623R.C3628id.player_container, hPlayerFragmentNew.provideFragment()).commit();
        findViewById(C3623R.C3628id.player_container).setOnClickListener($$Lambda$Main2Activity$Strs46Z8Jz_gMK4r5pN5NH8yk.INSTANCE);
    }

    public /* synthetic */ FragmentManager lambda$initPlayer$0$Main2Activity() {
        return getSupportFragmentManager();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$initPlayer$1(View view) {
        if (PlayerPageManager.getInstance().getPlayerStatus() == 3) {
            AddressInfoq addressInfoq = new AddressInfoq();
            addressInfoq.setVodId(-1);
            PlayerPageManager.getInstance().fromMiniToNormal(addressInfoq);
        }
    }

    @Subscriber(tag = EventBusHub.REQUEST_ORIENTATION_PORTRAIT)
    public void requestPori(String str) {
        setRequestedOrientation(1);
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

    @Override // android.app.Activity
    public void setRequestedOrientation(int i) {
        if ((PlayerPageManager.getInstance().getPlayerStatus() == 1 || PlayerPageManager.getInstance().getPlayerStatus() == 2) && !PlayerPageManager.getInstance().isTouch() && PlayerPageManager.getInstance().isCanReSize()) {
            if (!PlayerPageManager.getInstance().isActivity() && !PlayerPageManager.getInstance().isLockLand() && !PlayerPageManager.getInstance().isVertical()) {
                super.setRequestedOrientation(i);
            }
        } else if (this.useUpPlayer) {
            this.useUpPlayer = false;
            super.setRequestedOrientation(i);
        }
    }

    @Override // com.seven.movie.mvp.contract.MainContract.View
    public void initViewBeforeOnResume() {
        PlayerLayout playerLayout = this.mPlayerLayout;
        if (playerLayout != null) {
            playerLayout.addPlayerView();
        }
    }

    @Override // com.seven.movie.mvp.contract.MainContract.View
    public void showPageForMenuId(int i) {
        this.mNavViewCtl.canvasView();
        this.mNavViewCtl.showPageToMenuId(i);
    }

    @Override // com.seven.movie.mvp.contract.MainContract.View
    public void showPageForIndexId(int i) {
        this.mNavViewCtl.showPageNavId(i);
    }

    @Override // com.seven.movie.mvp.contract.MainContract.View
    public void showNewPage() {
        this.mNavViewCtl.clearPage();
    }

    @Override // com.seven.movie.mvp.contract.MainContract.View
    public void showRedPoint(boolean z) {
        this.mNavViewCtl.showMegRed(z);
    }

    @Override // com.seven.movie.mvp.contract.MainContract.View
    public void showGameCenterVipSign(boolean z) {
        this.mNavViewCtl.showGameCenterVipSign(z);
    }

    @Override // com.seven.movie.mvp.contract.MainContract.View
    public void showHomeAdView(PBootADs pBootADs) {
        this.mAdView.showHomeAdView(pBootADs);
    }

    @Override // com.seven.movie.mvp.contract.MainContract.View
    public void showFloatADView(PBootADs pBootADs) {
        this.mAdView.showFloatADView(pBootADs);
    }

    @Override // com.seven.movie.mvp.contract.MainContract.View
    public void showBottomNavigation(boolean z) {
        this.mNavViewCtl.canvasView();
        this.mNavViewCtl.showDynamicNav(z);
    }

    @Override // com.seven.movie.mvp.contract.MainContract.View
    public void setOrientationMode(boolean z) {
        if (z) {
            ArmsUtils.setFullScreen(this);
            ArmsUtils.hideNavKey(this);
            ImmersionBar.with(this).fullScreen(true).init();
            PlayerPageManager.getInstance().landscapeModel();
            this.mAdView.hiddenHomeAdView();
        } else if (PlayerPageManager.getInstance().getPlayerStatus() != 2 || !PlayerPageManager.getInstance().isVertical()) {
            ArmsUtils.removeFullScreen(this);
            ArmsUtils.showNavKey(this);
            ImmersionBar.with(this).fullScreen(false).init();
            PlayerPageManager.getInstance().portraitModel();
            this.mAdView.showAdView();
        } else {
            PlayerPageManager.getInstance().setPlayerStatus(1);
            PlayerPageManager.getInstance().landscapeModel();
            return;
        }
        hiddenFragment(z);
    }

    private void hiddenFragment(boolean z) {
        LinearLayout linearLayout = this.fragmentContainer;
        if (linearLayout != null) {
            if (z) {
                linearLayout.setVisibility(8);
            } else {
                linearLayout.setVisibility(0);
            }
        }
    }

    @Override // com.seven.movie.mvp.contract.MainContract.View
    public void showPopNotice() {
        this.mNavViewCtl.showPopNotice();
    }

    @Override // com.seven.movie.mvp.contract.MainContract.View
    public void addVideo2FullScreen(UpPlayerVideoView upPlayerVideoView) {
        PlayerPageManager.getInstance().closeVideo();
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

    @Override // android.app.Activity
    public void onActivityReenter(int i, Intent intent) {
        super.onActivityReenter(i, intent);
        RankDataHelper.INSTANCE.putBundle(new Bundle(intent.getExtras()));
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onActivityResult(int i, int i2, @Nullable Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 1000 && i2 == -1 && intent != null) {
            ((MainPresenter) this.mPresenter).reloadMainPage(intent.getIntExtra(RouterHub.MainComponent.ARGS_LAUNCHER_TYPE, 0));
        }
    }
}
