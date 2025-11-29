package com.seven.movie.player.mvp.p099ui.activity;

import android.content.res.Configuration;
import android.os.Bundle;
import androidx.annotation.NonNull;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.gyf.immersionbar.ImmersionBar;
import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.utils.ArmsUtils;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.player.PlayerManager;
import com.seven.movie.player.C5255R;
import com.seven.movie.player.mvp.contract.DetailPlayerContract;
import com.seven.movie.player.mvp.p099ui.fragment.HPlayerFragmentNew;
import com.seven.movie.player.mvp.p099ui.playercontroller.page.PlayerPageManager;
import com.seven.movie.player.mvp.presenter.DetailPlayerPresenter;
import com.seven.movie.player.mvp.uitls.PlayerShareUtils;
import com.seven.movie.player.p098di.component.DaggerDetailPlayerComponent;
import me.jessyan.autosize.internal.CancelAdapt;
import org.simple.eventbus.EventBus;

@Route(path = RouterHub.PlayerComponent.PLAYER_DETAIL_ACTIVITY)
/* renamed from: com.seven.movie.player.mvp.ui.activity.DetailPlayerActivity */
/* loaded from: classes3.dex */
public class DetailPlayerActivity extends HLWBaseActivity<DetailPlayerPresenter> implements DetailPlayerContract.View, CancelAdapt {
    private HPlayerFragmentNew playerFragment;

    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NonNull AppComponent appComponent) {
        DaggerDetailPlayerComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return C5255R.C5262layout.activity_detail_player;
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        this.mTitleBarView.hasNoTitle();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void initWidget() {
        super.initWidget();
        Bundle extras = getIntent().getExtras();
        extras.putBoolean(RouterHub.PlayerComponent.ARGS_VIDEO_IS_ACTIVITY, true);
        this.playerFragment = new HPlayerFragmentNew();
        this.playerFragment.setArguments(extras);
        PlayerPageManager.getInstance().useActivity();
        PlayerPageManager.getInstance().setPlayerStatus(1);
        getSupportFragmentManager().beginTransaction().replace(C5255R.C5260id.container, this.playerFragment).commitNow();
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

    public void setOrientationMode(boolean z) {
        if (z) {
            ArmsUtils.setFullScreen(this);
            ArmsUtils.hideNavKey(this);
            ImmersionBar.with(this).fullScreen(true).init();
            landscapeModel();
            return;
        }
        ArmsUtils.removeFullScreen(this);
        ArmsUtils.showNavKey(this);
        ImmersionBar.with(this).fullScreen(false).init();
        portraitModel();
    }

    public void landscapeModel() {
        this.playerFragment.updateLayoutSize(DeviceUtils.getScreenWidth(this), DeviceUtils.getScreenHeight(this));
        this.playerFragment.onFullSize();
        this.playerFragment.onViewDidDisappear();
        this.playerFragment.showStatusView(0);
    }

    public void portraitModel() {
        this.playerFragment.updateLayoutSize(DeviceUtils.getScreenWidth(this), (DeviceUtils.getScreenWidth(this) * 9.0f) / 16.0f);
        HPlayerFragmentNew hPlayerFragmentNew = this.playerFragment;
        hPlayerFragmentNew.showStatusView(hPlayerFragmentNew.provideStatusHeight(this));
        this.playerFragment.onViewWillAppear();
        this.playerFragment.onNormalSize();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.playerFragment.isFullScreen()) {
            this.playerFragment.back2Pori();
            return;
        }
        super.onBackPressed();
        this.playerFragment.onCloseVideo();
        if (!PlayerShareUtils.INSTANCE.hasSharePlayer()) {
            PlayerManager.getInstance().onRelease();
        }
        PlayerPageManager.getInstance().notUseActivity();
        PlayerPageManager.getInstance().setPlayerStatus(0);
        EventBus.getDefault().post(EventBusHub.PLAY_SCREEN.CLOSE_VIDEO_BTN, EventBusHub.PLAY_SCREEN.CLOSE_VIDEO);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity, com.jess.arms.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }
}
