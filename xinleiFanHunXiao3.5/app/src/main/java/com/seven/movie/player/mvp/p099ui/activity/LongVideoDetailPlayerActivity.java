package com.seven.movie.player.mvp.p099ui.activity;

import androidx.annotation.NonNull;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.common.use.util.StringUtils;
import com.gyf.immersionbar.BarHide;
import com.gyf.immersionbar.ImmersionBar;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.player.C5255R;
import com.seven.movie.player.mvp.contract.LongVideoDetailPlayerContract;
import com.seven.movie.player.mvp.p099ui.widget.player.LongVideoView;
import com.seven.movie.player.mvp.presenter.LongVideoDetailPlayerPresenter;
import com.seven.movie.player.p098di.component.DaggerLongVideoDetailPlayerComponent;
import me.jessyan.autosize.internal.CancelAdapt;

@Route(path = RouterHub.APP_LONG_VIDEO_REVIEW_DETAIL)
/* renamed from: com.seven.movie.player.mvp.ui.activity.LongVideoDetailPlayerActivity */
/* loaded from: classes3.dex */
public class LongVideoDetailPlayerActivity extends HLWBaseActivity<LongVideoDetailPlayerPresenter> implements LongVideoDetailPlayerContract.View, CancelAdapt {
    LongVideoView lvVideoView;

    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NonNull AppComponent appComponent) {
        DaggerLongVideoDetailPlayerComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return C5255R.C5262layout.activity_long_video_detail_player;
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        this.mTitleBarView.hasNoTitle();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void initWidget() {
        super.initWidget();
        this.lvVideoView = (LongVideoView) findViewById(C5255R.C5260id.lv_video_view);
        this.lvVideoView.setVideoPlaySpeedType(2);
        ImmersionBar.with(this).hideBar(BarHide.FLAG_HIDE_BAR).init();
        this.lvVideoView.setLongVideoActionCallBack(new LongVideoView.LongVideoActionCallBack() { // from class: com.seven.movie.player.mvp.ui.activity.LongVideoDetailPlayerActivity.1
            @Override // com.seven.movie.player.mvp.p099ui.widget.player.LongVideoView.LongVideoActionCallBack
            public void showReviewCtl(boolean z) {
            }

            @Override // com.seven.movie.player.mvp.p099ui.widget.player.LongVideoView.LongVideoActionCallBack
            public void onBackClick() {
                LongVideoDetailPlayerActivity.this.finish();
            }
        });
    }

    @Override // com.seven.movie.player.mvp.contract.LongVideoDetailPlayerContract.View
    public void playVideo(String str, int i, String str2, int i2) {
        this.lvVideoView.setLoopPlay(true);
        this.lvVideoView.playUrl(i2, str, str2);
    }

    @Override // com.seven.movie.player.mvp.contract.LongVideoDetailPlayerContract.View
    public void playInfo(String str) {
        this.lvVideoView.setTitle(StringUtils.emptyString(str));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.lvVideoView.onVideoResume();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        this.lvVideoView.onVideoPause();
    }

    public void releasePlayer() {
        this.lvVideoView.onVideoReset();
        this.lvVideoView.release();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity, com.jess.arms.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        releasePlayer();
    }
}
