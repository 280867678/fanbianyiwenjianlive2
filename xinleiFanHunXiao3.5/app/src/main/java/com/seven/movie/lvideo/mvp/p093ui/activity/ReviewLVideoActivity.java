package com.seven.movie.lvideo.mvp.p093ui.activity;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.common.use.util.StringUtils;
import com.common.use.util.TimerHandler;
import com.common.use.util.ToastUtils;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.commonres.loading.LoadEntity;
import com.seven.movie.commonres.widget.tag.TagView;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.player.PlayerManager;
import com.seven.movie.lvideo.C4717R;
import com.seven.movie.lvideo.mvp.contract.ReviewLVideoContract;
import com.seven.movie.lvideo.mvp.mgr.LVideoPlayerManager;
import com.seven.movie.lvideo.mvp.presenter.ReviewLVideoPresenter;
import com.seven.movie.lvideo.mvp.view.LVideoView;
import com.seven.movie.lvideo.p092di.component.DaggerReviewLVideoComponent;
import com.seven.movie.lvideo.p092di.module.ReviewLVideoModule;
import com.seven.movie.player.mvp.p099ui.widget.player.LongVideoView;
import com.shuyu.gsyvideoplayer.listener.VideoAllCallBack;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(path = RouterHub.LVideo.LVIDEO_REVIEW_ACTIVITY)
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\u0010\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eJ\b\u0010\u000f\u001a\u00020\bH\u0014J\n\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\n\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\b\u0010\u0014\u001a\u00020\fH\u0016J\b\u0010\u0015\u001a\u00020\fH\u0014J\b\u0010\u0016\u001a\u00020\fH\u0002J\b\u0010\u0017\u001a\u00020\fH\u0014J\b\u0010\u0018\u001a\u00020\fH\u0014J\b\u0010\u0019\u001a\u00020\fH\u0014J\b\u0010\u001a\u001a\u00020\fH\u0014J\b\u0010\u001b\u001a\u00020\fH\u0014J\b\u0010\u001c\u001a\u00020\fH\u0014J(\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\b2\u0006\u0010!\u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020\bH\u0016J\b\u0010#\u001a\u00020\fH\u0016J\u0010\u0010$\u001a\u00020\f2\u0006\u0010%\u001a\u00020&H\u0016J\b\u0010'\u001a\u00020\fH\u0016J\b\u0010(\u001a\u00020\fH\u0016J\b\u0010)\u001a\u00020\fH\u0002J\b\u0010*\u001a\u00020\fH\u0002J\b\u0010+\u001a\u00020\fH\u0016J\u0010\u0010,\u001a\u00020\f2\u0006\u0010-\u001a\u00020\u0006H\u0016JH\u0010.\u001a\u00020\f2\u0006\u0010/\u001a\u00020\u001f2\u0006\u00100\u001a\u00020\u001f2\u0006\u00101\u001a\u00020\u001f2\u0016\u00102\u001a\u0012\u0012\u0004\u0012\u00020\u001f03j\b\u0012\u0004\u0012\u00020\u001f`42\u0006\u00105\u001a\u00020\u001f2\u0006\u00106\u001a\u00020\bH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00067"}, m104d2 = {"Lcom/seven/movie/lvideo/mvp/ui/activity/ReviewLVideoActivity;", "Lcom/seven/movie/common/base/HLWBaseActivity;", "Lcom/seven/movie/lvideo/mvp/presenter/ReviewLVideoPresenter;", "Lcom/seven/movie/lvideo/mvp/contract/ReviewLVideoContract$View;", "()V", "canReview", "", "canReviewTime", "", "timerHandler", "Lcom/common/use/util/TimerHandler;", "click", "", "v", "Landroid/view/View;", "getLayoutId", "getLongVideoView", "Lcom/seven/movie/player/mvp/ui/widget/player/LongVideoView;", "getVideView", "Lcom/seven/movie/lvideo/mvp/view/LVideoView;", "hiddenLoading", "initLoadingStatusViewIfNeed", "initPlayer", "initTitleBarView", "initWidget", "onDestroy", "onLoadRetry", "onPause", "onResume", "playVideo", "videoUrl", "", "rotate", "ipfsUrl", "videoId", "releasePlayer", "setupActivityComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "showEmptyView", "showErrorView", "showLVideoView", "showLoadView", "showLoadingView", "showReviewBtn", "show", "showVideoInfo", "reviewName", "author", "title", "tags", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "videoThumb", "watchTime", "module_little_video_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.lvideo.mvp.ui.activity.ReviewLVideoActivity */
/* loaded from: classes14.dex */
public final class ReviewLVideoActivity extends HLWBaseActivity<ReviewLVideoPresenter> implements ReviewLVideoContract.View {
    private HashMap _$_findViewCache;
    private boolean canReview;
    private int canReviewTime;
    private TimerHandler timerHandler;

    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this._$_findViewCache;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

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

    @Override // com.seven.movie.lvideo.mvp.contract.ReviewLVideoContract.View
    @Nullable
    public LongVideoView getLongVideoView() {
        return null;
    }

    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerReviewLVideoComponent.builder().appComponent(appComponent).reviewLVideoModule(new ReviewLVideoModule(this)).build().inject(this);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return C4717R.C4724layout.activity_review_l_video;
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        this.mTitleBarView.chooseWhiteTheme();
        this.mTitleBarView.hasBackAndTitle("审核短视频");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void initLoadingStatusViewIfNeed() {
        super.initLoadingStatusViewIfNeed();
        if (this.mGloadingHolder != null) {
            this.mGloadingHolder.withData(new LoadEntity("无影片可审核"));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void initWidget() {
        super.initWidget();
        initPlayer();
        ReviewLVideoPresenter reviewLVideoPresenter = (ReviewLVideoPresenter) this.mPresenter;
        if (reviewLVideoPresenter != null) {
            reviewLVideoPresenter.loadReviewVideo(2);
        }
    }

    private final void initPlayer() {
        LVideoPlayerManager.getInstance().onRelease();
        ((LVideoView) _$_findCachedViewById(C4717R.C4722id.lv_video_view)).setHasLoadingAnimation(true);
        ((LVideoView) _$_findCachedViewById(C4717R.C4722id.lv_video_view)).seekToBottom();
        ((LVideoView) _$_findCachedViewById(C4717R.C4722id.lv_video_view)).setVideoAllCallBack(new VideoAllCallBack() { // from class: com.seven.movie.lvideo.mvp.ui.activity.ReviewLVideoActivity$initPlayer$1
            @Override // com.shuyu.gsyvideoplayer.listener.VideoAllCallBack
            public /* synthetic */ void onAutoComplete(String str, Object... objArr) {
                VideoAllCallBack.CC.$default$onAutoComplete(this, str, objArr);
            }

            @Override // com.shuyu.gsyvideoplayer.listener.VideoAllCallBack
            public /* synthetic */ void onClickBlank(String str, Object... objArr) {
                VideoAllCallBack.CC.$default$onClickBlank(this, str, objArr);
            }

            @Override // com.shuyu.gsyvideoplayer.listener.VideoAllCallBack
            public /* synthetic */ void onClickBlankFullscreen(String str, Object... objArr) {
                VideoAllCallBack.CC.$default$onClickBlankFullscreen(this, str, objArr);
            }

            @Override // com.shuyu.gsyvideoplayer.listener.VideoAllCallBack
            public /* synthetic */ void onClickResume(String str, Object... objArr) {
                VideoAllCallBack.CC.$default$onClickResume(this, str, objArr);
            }

            @Override // com.shuyu.gsyvideoplayer.listener.VideoAllCallBack
            public /* synthetic */ void onClickResumeFullscreen(String str, Object... objArr) {
                VideoAllCallBack.CC.$default$onClickResumeFullscreen(this, str, objArr);
            }

            @Override // com.shuyu.gsyvideoplayer.listener.VideoAllCallBack
            public /* synthetic */ void onClickSeekbar(String str, Object... objArr) {
                VideoAllCallBack.CC.$default$onClickSeekbar(this, str, objArr);
            }

            @Override // com.shuyu.gsyvideoplayer.listener.VideoAllCallBack
            public /* synthetic */ void onClickSeekbarFullscreen(String str, Object... objArr) {
                VideoAllCallBack.CC.$default$onClickSeekbarFullscreen(this, str, objArr);
            }

            @Override // com.shuyu.gsyvideoplayer.listener.VideoAllCallBack
            public /* synthetic */ void onClickStartError(String str, Object... objArr) {
                VideoAllCallBack.CC.$default$onClickStartError(this, str, objArr);
            }

            @Override // com.shuyu.gsyvideoplayer.listener.VideoAllCallBack
            public /* synthetic */ void onClickStartIcon(String str, Object... objArr) {
                VideoAllCallBack.CC.$default$onClickStartIcon(this, str, objArr);
            }

            @Override // com.shuyu.gsyvideoplayer.listener.VideoAllCallBack
            public /* synthetic */ void onClickStartThumb(String str, Object... objArr) {
                VideoAllCallBack.CC.$default$onClickStartThumb(this, str, objArr);
            }

            @Override // com.shuyu.gsyvideoplayer.listener.VideoAllCallBack
            public /* synthetic */ void onClickStop(String str, Object... objArr) {
                VideoAllCallBack.CC.$default$onClickStop(this, str, objArr);
            }

            @Override // com.shuyu.gsyvideoplayer.listener.VideoAllCallBack
            public /* synthetic */ void onClickStopFullscreen(String str, Object... objArr) {
                VideoAllCallBack.CC.$default$onClickStopFullscreen(this, str, objArr);
            }

            @Override // com.shuyu.gsyvideoplayer.listener.VideoAllCallBack
            public /* synthetic */ void onComplete(String str, Object... objArr) {
                VideoAllCallBack.CC.$default$onComplete(this, str, objArr);
            }

            @Override // com.shuyu.gsyvideoplayer.listener.VideoAllCallBack
            public /* synthetic */ void onEnterFullscreen(String str, Object... objArr) {
                VideoAllCallBack.CC.$default$onEnterFullscreen(this, str, objArr);
            }

            @Override // com.shuyu.gsyvideoplayer.listener.VideoAllCallBack
            public /* synthetic */ void onEnterSmallWidget(String str, Object... objArr) {
                VideoAllCallBack.CC.$default$onEnterSmallWidget(this, str, objArr);
            }

            @Override // com.shuyu.gsyvideoplayer.listener.VideoAllCallBack
            public /* synthetic */ void onPrepared(String str, Object... objArr) {
                VideoAllCallBack.CC.$default$onPrepared(this, str, objArr);
            }

            @Override // com.shuyu.gsyvideoplayer.listener.VideoAllCallBack
            public /* synthetic */ void onQuitFullscreen(String str, Object... objArr) {
                VideoAllCallBack.CC.$default$onQuitFullscreen(this, str, objArr);
            }

            @Override // com.shuyu.gsyvideoplayer.listener.VideoAllCallBack
            public /* synthetic */ void onQuitSmallWidget(String str, Object... objArr) {
                VideoAllCallBack.CC.$default$onQuitSmallWidget(this, str, objArr);
            }

            @Override // com.shuyu.gsyvideoplayer.listener.VideoAllCallBack
            public /* synthetic */ void onStartPrepared(String str, Object... objArr) {
                VideoAllCallBack.CC.$default$onStartPrepared(this, str, objArr);
            }

            @Override // com.shuyu.gsyvideoplayer.listener.VideoAllCallBack
            public /* synthetic */ void onTouchScreenSeekLight(String str, Object... objArr) {
                VideoAllCallBack.CC.$default$onTouchScreenSeekLight(this, str, objArr);
            }

            @Override // com.shuyu.gsyvideoplayer.listener.VideoAllCallBack
            public /* synthetic */ void onTouchScreenSeekPosition(String str, Object... objArr) {
                VideoAllCallBack.CC.$default$onTouchScreenSeekPosition(this, str, objArr);
            }

            @Override // com.shuyu.gsyvideoplayer.listener.VideoAllCallBack
            public /* synthetic */ void onTouchScreenSeekVolume(String str, Object... objArr) {
                VideoAllCallBack.CC.$default$onTouchScreenSeekVolume(this, str, objArr);
            }

            @Override // com.shuyu.gsyvideoplayer.listener.VideoAllCallBack
            public void onPlayError(@Nullable String str, @NotNull Object... objects) {
                Intrinsics.checkNotNullParameter(objects, "objects");
                VideoAllCallBack.CC.$default$onPlayError(this, str, Arrays.copyOf(objects, objects.length));
            }
        });
    }

    private final void showLVideoView() {
        RelativeLayout rl_lv_video_container = (RelativeLayout) _$_findCachedViewById(C4717R.C4722id.rl_lv_video_container);
        Intrinsics.checkNotNullExpressionValue(rl_lv_video_container, "rl_lv_video_container");
        rl_lv_video_container.setVisibility(0);
        LinearLayout ll_lv_review_ctl_container = (LinearLayout) _$_findCachedViewById(C4717R.C4722id.ll_lv_review_ctl_container);
        Intrinsics.checkNotNullExpressionValue(ll_lv_review_ctl_container, "ll_lv_review_ctl_container");
        ll_lv_review_ctl_container.setVisibility(0);
    }

    private final void showLoadView() {
        RelativeLayout rl_lv_video_container = (RelativeLayout) _$_findCachedViewById(C4717R.C4722id.rl_lv_video_container);
        Intrinsics.checkNotNullExpressionValue(rl_lv_video_container, "rl_lv_video_container");
        rl_lv_video_container.setVisibility(8);
        LinearLayout ll_lv_review_ctl_container = (LinearLayout) _$_findCachedViewById(C4717R.C4722id.ll_lv_review_ctl_container);
        Intrinsics.checkNotNullExpressionValue(ll_lv_review_ctl_container, "ll_lv_review_ctl_container");
        ll_lv_review_ctl_container.setVisibility(8);
    }

    @Override // com.seven.movie.lvideo.mvp.contract.ReviewLVideoContract.View
    public void showVideoInfo(@NotNull String reviewName, @NotNull String author, @NotNull String title, @NotNull ArrayList<String> tags, @NotNull String videoThumb, final int i) {
        Intrinsics.checkNotNullParameter(reviewName, "reviewName");
        Intrinsics.checkNotNullParameter(author, "author");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(tags, "tags");
        Intrinsics.checkNotNullParameter(videoThumb, "videoThumb");
        if (StringUtils.isEmpty(reviewName)) {
            TextView tv_lv_pass_status = (TextView) _$_findCachedViewById(C4717R.C4722id.tv_lv_pass_status);
            Intrinsics.checkNotNullExpressionValue(tv_lv_pass_status, "tv_lv_pass_status");
            tv_lv_pass_status.setVisibility(8);
        } else {
            TextView tv_lv_pass_status2 = (TextView) _$_findCachedViewById(C4717R.C4722id.tv_lv_pass_status);
            Intrinsics.checkNotNullExpressionValue(tv_lv_pass_status2, "tv_lv_pass_status");
            tv_lv_pass_status2.setText(reviewName + "初审建议通过");
        }
        TextView tv_lv_author = (TextView) _$_findCachedViewById(C4717R.C4722id.tv_lv_author);
        Intrinsics.checkNotNullExpressionValue(tv_lv_author, "tv_lv_author");
        tv_lv_author.setText('@' + author);
        TextView tv_lv_video_title = (TextView) _$_findCachedViewById(C4717R.C4722id.tv_lv_video_title);
        Intrinsics.checkNotNullExpressionValue(tv_lv_video_title, "tv_lv_video_title");
        tv_lv_video_title.setText(title);
        ((TagView) _$_findCachedViewById(C4717R.C4722id.tv_lv_tag)).setLabels(tags);
        ((LVideoView) _$_findCachedViewById(C4717R.C4722id.lv_video_view)).loadImage(videoThumb);
        TimerHandler timerHandler = this.timerHandler;
        if (!(timerHandler == null || timerHandler == null)) {
            timerHandler.execFinish();
        }
        this.canReview = false;
        this.canReviewTime = i;
        this.timerHandler = new TimerHandler(i + 1, 1000L);
        TimerHandler timerHandler2 = this.timerHandler;
        if (timerHandler2 != null) {
            timerHandler2.setExecTimerListener(new TimerHandler.ExecTimerListener() { // from class: com.seven.movie.lvideo.mvp.ui.activity.ReviewLVideoActivity$showVideoInfo$1
                @Override // com.common.use.util.TimerHandler.ExecTimerListener
                public /* synthetic */ void autoFinish() {
                    TimerHandler.ExecTimerListener.CC.$default$autoFinish(this);
                }

                @Override // com.common.use.util.TimerHandler.ExecTimerListener
                public void execInterval(int i2) {
                    if (i2 == i) {
                        ReviewLVideoActivity.this.canReview = true;
                    }
                }
            });
        }
        TimerHandler timerHandler3 = this.timerHandler;
        if (timerHandler3 != null) {
            timerHandler3.startTime(1000);
        }
    }

    @Override // com.seven.movie.lvideo.mvp.contract.ReviewLVideoContract.View
    public void playVideo(@NotNull String videoUrl, int i, @NotNull String ipfsUrl, int i2) {
        Intrinsics.checkNotNullParameter(videoUrl, "videoUrl");
        Intrinsics.checkNotNullParameter(ipfsUrl, "ipfsUrl");
        ((LVideoView) _$_findCachedViewById(C4717R.C4722id.lv_video_view)).setLoopPlay(true);
        ((LVideoView) _$_findCachedViewById(C4717R.C4722id.lv_video_view)).setRotate(i);
        ((LVideoView) _$_findCachedViewById(C4717R.C4722id.lv_video_view)).playUrl(i2, videoUrl, ipfsUrl);
    }

    public final void click(@Nullable View view) {
        ReviewLVideoPresenter reviewLVideoPresenter;
        if (!this.canReview) {
            ToastUtils.showShort(this.canReviewTime + "秒后才能提交审核结果");
            return;
        }
        Integer valueOf = view != null ? Integer.valueOf(view.getId()) : null;
        int i = C4717R.C4722id.ll_lv_review_no_pass;
        if (valueOf != null && valueOf.intValue() == i) {
            ReviewLVideoPresenter reviewLVideoPresenter2 = (ReviewLVideoPresenter) this.mPresenter;
            if (reviewLVideoPresenter2 != null) {
                reviewLVideoPresenter2.reviewVideoDialog();
                return;
            }
            return;
        }
        int i2 = C4717R.C4722id.ll_lv_review_pass;
        if (valueOf != null && valueOf.intValue() == i2 && (reviewLVideoPresenter = (ReviewLVideoPresenter) this.mPresenter) != null) {
            reviewLVideoPresenter.reviewVideo(true);
        }
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity, com.jess.arms.mvp.IView
    public void showLoadingView() {
        super.showLoadingView();
        showLoadView();
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity, com.jess.arms.mvp.IView
    public void hiddenLoading() {
        super.hiddenLoading();
        showLVideoView();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void onLoadRetry() {
        super.onLoadRetry();
        ReviewLVideoPresenter reviewLVideoPresenter = (ReviewLVideoPresenter) this.mPresenter;
        if (reviewLVideoPresenter != null) {
            reviewLVideoPresenter.queryReviewVideo();
        }
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity, com.jess.arms.mvp.IView
    public void showErrorView() {
        super.showErrorView();
        showLoadView();
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity, com.jess.arms.mvp.IView
    public void showEmptyView() {
        super.showEmptyView();
        showLoadView();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        ((LVideoView) _$_findCachedViewById(C4717R.C4722id.lv_video_view)).onVideoPause();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        ((LVideoView) _$_findCachedViewById(C4717R.C4722id.lv_video_view)).onVideoResume();
    }

    @Override // com.seven.movie.lvideo.mvp.contract.ReviewLVideoContract.View
    public void releasePlayer() {
        ((LVideoView) _$_findCachedViewById(C4717R.C4722id.lv_video_view)).setLoopPlay(false);
        ((LVideoView) _$_findCachedViewById(C4717R.C4722id.lv_video_view)).onVideoReset();
        ((LVideoView) _$_findCachedViewById(C4717R.C4722id.lv_video_view)).release();
        PlayerManager.getInstance().onRelease();
    }

    @Override // com.seven.movie.lvideo.mvp.contract.ReviewLVideoContract.View
    @Nullable
    public LVideoView getVideView() {
        return (LVideoView) _$_findCachedViewById(C4717R.C4722id.lv_video_view);
    }

    @Override // com.seven.movie.lvideo.mvp.contract.ReviewLVideoContract.View
    public void showReviewBtn(boolean z) {
        throw new NotImplementedError("An operation is not implemented: Not yet implemented");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity, com.jess.arms.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        releasePlayer();
        TimerHandler timerHandler = this.timerHandler;
        if (timerHandler != null) {
            timerHandler.execFinish();
        }
    }
}
