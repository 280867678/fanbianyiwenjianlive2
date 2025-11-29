package com.seven.movie.player.mvp.ui.activity;

import android.content.res.Configuration;
import android.os.Bundle;
import androidx.annotation.NonNull;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.gyf.immersionbar.ImmersionBar;
import com.jess.arms.di.component.AppComponent;
import com.jess.arms.utils.ArmsUtils;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.commonsdk.core.EventBusHub.PLAY_SCREEN;
import com.seven.movie.commonsdk.core.RouterHub.PlayerComponent;
import com.seven.movie.commonservice.player.PlayerManager;
import com.seven.movie.player.R;
import com.seven.movie.player.di.component.DaggerDetailPlayerComponent;
import com.seven.movie.player.mvp.contract.DetailPlayerContract.View;
import com.seven.movie.player.mvp.presenter.DetailPlayerPresenter;
import com.seven.movie.player.mvp.ui.fragment.BasePlayerFragment;
import com.seven.movie.player.mvp.ui.fragment.HPlayerFragmentNew;
import com.seven.movie.player.mvp.ui.playercontroller.page.PlayerPageManager;
import com.seven.movie.player.mvp.uitls.PlayerShareUtils;
import me.jessyan.autosize.internal.CancelAdapt;
import org.simple.eventbus.EventBus;

@Route(path = "/player/DetailPlayerActivity")
public class DetailPlayerActivity extends HLWBaseActivity<DetailPlayerPresenter> implements View, CancelAdapt {
    private HPlayerFragmentNew playerFragment;

    public void setupActivityComponent(@NonNull AppComponent appComponent) {
        DaggerDetailPlayerComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    protected int getLayoutId() {
        return R.layout.activity_detail_player;
    }

    protected void initTitleBarView() {
        this.mTitleBarView.hasNoTitle();
    }

    protected void initWidget() {
        super.initWidget();
        Bundle extras = getIntent().getExtras();
        extras.putBoolean(PlayerComponent.ARGS_VIDEO_IS_ACTIVITY, true);
        this.playerFragment = new HPlayerFragmentNew();
        this.playerFragment.setArguments(extras);
        PlayerPageManager.getInstance().useActivity();
        PlayerPageManager.getInstance().setPlayerStatus(1);
        getSupportFragmentManager().beginTransaction().replace(R.id.container, this.playerFragment).commitNow();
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
        BasePlayerFragment basePlayerFragment = this.playerFragment;
        basePlayerFragment.showStatusView(basePlayerFragment.provideStatusHeight(this));
        this.playerFragment.onViewWillAppear();
        this.playerFragment.onNormalSize();
    }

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
        EventBus.getDefault().post(PLAY_SCREEN.CLOSE_VIDEO_BTN, PLAY_SCREEN.CLOSE_VIDEO);
    }

    protected void onDestroy() {
        super.onDestroy();
    }
}
