package com.seven.movie.player.mvp.ui.activity;

import androidx.annotation.NonNull;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.common.use.util.StringUtils;
import com.gyf.immersionbar.BarHide;
import com.gyf.immersionbar.ImmersionBar;
import com.jess.arms.di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.player.R;
import com.seven.movie.player.di.component.DaggerLongVideoDetailPlayerComponent;
import com.seven.movie.player.mvp.contract.LongVideoDetailPlayerContract.View;
import com.seven.movie.player.mvp.presenter.LongVideoDetailPlayerPresenter;
import com.seven.movie.player.mvp.ui.widget.player.LongVideoView;
import me.jessyan.autosize.internal.CancelAdapt;

@Route(path = "/player/LongVideoDetailPlayerActivity")
public class LongVideoDetailPlayerActivity extends HLWBaseActivity<LongVideoDetailPlayerPresenter> implements View, CancelAdapt {
    LongVideoView lvVideoView;

    public void setupActivityComponent(@NonNull AppComponent appComponent) {
        DaggerLongVideoDetailPlayerComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    protected int getLayoutId() {
        return R.layout.activity_long_video_detail_player;
    }

    protected void initTitleBarView() {
        this.mTitleBarView.hasNoTitle();
    }

    protected void initWidget() {
        super.initWidget();
        this.lvVideoView = (LongVideoView) findViewById(R.id.lv_video_view);
        this.lvVideoView.setVideoPlaySpeedType(2);
        ImmersionBar.with(this).hideBar(BarHide.FLAG_HIDE_BAR).init();
        this.lvVideoView.setLongVideoActionCallBack(new LongVideoDetailPlayerActivity$1(this));
    }

    public void playVideo(String str, int i, String str2, int i2) {
        this.lvVideoView.setLoopPlay(true);
        this.lvVideoView.playUrl(i2, str, str2);
    }

    public void playInfo(String str) {
        this.lvVideoView.setTitle(StringUtils.emptyString(str));
    }

    protected void onResume() {
        super.onResume();
        this.lvVideoView.onVideoResume();
    }

    protected void onPause() {
        super.onPause();
        this.lvVideoView.onVideoPause();
    }

    public void releasePlayer() {
        this.lvVideoView.onVideoReset();
        this.lvVideoView.release();
    }

    protected void onDestroy() {
        super.onDestroy();
        releasePlayer();
    }
}
