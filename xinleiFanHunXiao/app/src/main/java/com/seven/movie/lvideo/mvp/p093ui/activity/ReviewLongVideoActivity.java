package com.seven.movie.lvideo.mvp.p093ui.activity;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.common.use.delayclick.HOnClickListener;
import com.common.use.util.StringUtils;
import com.common.use.util.TimerHandler;
import com.common.use.util.ToastUtils;
import com.gyf.immersionbar.BarHide;
import com.gyf.immersionbar.ImmersionBar;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.commonres.loading.Gloading;
import com.seven.movie.commonres.loading.LVLoadingAdapter;
import com.seven.movie.commonres.loading.LoadEntity;
import com.seven.movie.commonres.widget.tag.TagView;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.lvideo.C4721R;
import com.seven.movie.lvideo.mvp.contract.ReviewLVideoContract;
import com.seven.movie.lvideo.mvp.presenter.ReviewLVideoPresenter;
import com.seven.movie.lvideo.mvp.view.LVideoView;
import com.seven.movie.lvideo.p092di.component.DaggerReviewLongVideoComponent;
import com.seven.movie.lvideo.p092di.module.ReviewLVideoModule;
import com.seven.movie.player.mvp.p099ui.widget.player.LongVideoView;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import me.jessyan.autosize.internal.CancelAdapt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(path = RouterHub.LVideo.LVIDEO_LONG_REVIEW_ACTIVITY)
@Metadata(m233bv = {1, 0, 3}, m232d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004B\u0005¢\u0006\u0002\u0010\u0005J\u0010\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fJ\b\u0010\u0010\u001a\u00020\tH\u0014J\n\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\n\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\b\u0010\u0015\u001a\u00020\rH\u0016J\b\u0010\u0016\u001a\u00020\rH\u0014J\b\u0010\u0017\u001a\u00020\rH\u0002J\b\u0010\u0018\u001a\u00020\rH\u0014J\b\u0010\u0019\u001a\u00020\rH\u0014J\b\u0010\u001a\u001a\u00020\rH\u0014J\b\u0010\u001b\u001a\u00020\rH\u0014J\b\u0010\u001c\u001a\u00020\rH\u0014J\b\u0010\u001d\u001a\u00020\rH\u0014J(\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\t2\u0006\u0010\"\u001a\u00020 2\u0006\u0010#\u001a\u00020\tH\u0016J\b\u0010$\u001a\u00020\rH\u0016J\u0010\u0010%\u001a\u00020\r2\u0006\u0010&\u001a\u00020'H\u0016J\b\u0010(\u001a\u00020\rH\u0016J\b\u0010)\u001a\u00020\rH\u0016J\b\u0010*\u001a\u00020\rH\u0002J\b\u0010+\u001a\u00020\rH\u0002J\b\u0010,\u001a\u00020\rH\u0016J\u0010\u0010-\u001a\u00020\r2\u0006\u0010.\u001a\u00020\u0007H\u0016JH\u0010/\u001a\u00020\r2\u0006\u00100\u001a\u00020 2\u0006\u00101\u001a\u00020 2\u0006\u00102\u001a\u00020 2\u0016\u00103\u001a\u0012\u0012\u0004\u0012\u00020 04j\b\u0012\u0004\u0012\u00020 `52\u0006\u00106\u001a\u00020 2\u0006\u00107\u001a\u00020\tH\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00068"}, m231d2 = {"Lcom/seven/movie/lvideo/mvp/ui/activity/ReviewLongVideoActivity;", "Lcom/seven/movie/common/base/HLWBaseActivity;", "Lcom/seven/movie/lvideo/mvp/presenter/ReviewLVideoPresenter;", "Lcom/seven/movie/lvideo/mvp/contract/ReviewLVideoContract$View;", "Lme/jessyan/autosize/internal/CancelAdapt;", "()V", "canReview", "", "canReviewTime", "", "timerHandler", "Lcom/common/use/util/TimerHandler;", "click", "", "v", "Landroid/view/View;", "getLayoutId", "getLongVideoView", "Lcom/seven/movie/player/mvp/ui/widget/player/LongVideoView;", "getVideView", "Lcom/seven/movie/lvideo/mvp/view/LVideoView;", "hiddenLoading", "initLoadingStatusViewIfNeed", "initPlayer", "initTitleBarView", "initWidget", "onDestroy", "onLoadRetry", "onPause", "onResume", "playVideo", "videoUrl", "", "rotate", "ipfsUrl", "videoId", "releasePlayer", "setupActivityComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "showEmptyView", "showErrorView", "showLVideoView", "showLoadView", "showLoadingView", "showReviewBtn", "show", "showVideoInfo", "reviewName", "author", "title", "tags", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "videoThumb", "watchTime", "module_little_video_hlwRelease"}, m230k = 1, m229mv = {1, 4, 0})
/* renamed from: com.seven.movie.lvideo.mvp.ui.activity.ReviewLongVideoActivity */
/* loaded from: classes14.dex */
public final class ReviewLongVideoActivity extends HLWBaseActivity<ReviewLVideoPresenter> implements ReviewLVideoContract.View, CancelAdapt {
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
    public LVideoView getVideView() {
        return null;
    }

    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerReviewLongVideoComponent.builder().appComponent(appComponent).reviewLVideoModule(new ReviewLVideoModule(this)).build().inject(this);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return C4721R.C4728layout.activity_review_long_video;
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        this.mTitleBarView.hasNoTitle();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void initLoadingStatusViewIfNeed() {
        if (this.mGloadingHolder == null) {
            this.mGloadingHolder = Gloading.from(new LVLoadingAdapter()).wrap(_$_findCachedViewById(C4721R.C4726id.v_lv_video_status_container)).withRetry(new Runnable() { // from class: com.seven.movie.lvideo.mvp.ui.activity.ReviewLongVideoActivity$initLoadingStatusViewIfNeed$1
                @Override // java.lang.Runnable
                public final void run() {
                    ReviewLongVideoActivity.this.onLoadRetry();
                }
            });
            this.mGloadingHolder.withData(new LoadEntity("无影片可审核"));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void initWidget() {
        super.initWidget();
        ImmersionBar.with(this).hideBar(BarHide.FLAG_HIDE_BAR).init();
        initPlayer();
        ReviewLVideoPresenter reviewLVideoPresenter = (ReviewLVideoPresenter) this.mPresenter;
        if (reviewLVideoPresenter != null) {
            reviewLVideoPresenter.loadReviewVideo(1);
        }
    }

    private final void initPlayer() {
        ((LongVideoView) _$_findCachedViewById(C4721R.C4726id.lv_video_view)).setLongVideoActionCallBack(new LongVideoView.LongVideoActionCallBack() { // from class: com.seven.movie.lvideo.mvp.ui.activity.ReviewLongVideoActivity$initPlayer$1
            @Override // com.seven.movie.player.mvp.p099ui.widget.player.LongVideoView.LongVideoActionCallBack
            public void onBackClick() {
                ReviewLongVideoActivity.this.finish();
            }

            @Override // com.seven.movie.player.mvp.p099ui.widget.player.LongVideoView.LongVideoActionCallBack
            public void showReviewCtl(boolean z) {
                if (z) {
                    LinearLayout ll_lv_review_ctl_container = (LinearLayout) ReviewLongVideoActivity.this._$_findCachedViewById(C4721R.C4726id.ll_lv_review_ctl_container);
                    Intrinsics.checkNotNullExpressionValue(ll_lv_review_ctl_container, "ll_lv_review_ctl_container");
                    ll_lv_review_ctl_container.setVisibility(0);
                    return;
                }
                LinearLayout ll_lv_review_ctl_container2 = (LinearLayout) ReviewLongVideoActivity.this._$_findCachedViewById(C4721R.C4726id.ll_lv_review_ctl_container);
                Intrinsics.checkNotNullExpressionValue(ll_lv_review_ctl_container2, "ll_lv_review_ctl_container");
                ll_lv_review_ctl_container2.setVisibility(8);
            }
        });
        ((ImageView) _$_findCachedViewById(C4721R.C4726id.iv_review_long_back)).setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.lvideo.mvp.ui.activity.ReviewLongVideoActivity$initPlayer$2
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(@Nullable View view) {
                ReviewLongVideoActivity.this.finish();
            }
        });
    }

    private final void showLVideoView() {
        RelativeLayout rl_lv_video_container = (RelativeLayout) _$_findCachedViewById(C4721R.C4726id.rl_lv_video_container);
        Intrinsics.checkNotNullExpressionValue(rl_lv_video_container, "rl_lv_video_container");
        rl_lv_video_container.setVisibility(0);
        LinearLayout ll_lv_review_ctl_container = (LinearLayout) _$_findCachedViewById(C4721R.C4726id.ll_lv_review_ctl_container);
        Intrinsics.checkNotNullExpressionValue(ll_lv_review_ctl_container, "ll_lv_review_ctl_container");
        ll_lv_review_ctl_container.setVisibility(0);
    }

    private final void showLoadView() {
        RelativeLayout rl_lv_video_container = (RelativeLayout) _$_findCachedViewById(C4721R.C4726id.rl_lv_video_container);
        Intrinsics.checkNotNullExpressionValue(rl_lv_video_container, "rl_lv_video_container");
        rl_lv_video_container.setVisibility(8);
        LinearLayout ll_lv_review_ctl_container = (LinearLayout) _$_findCachedViewById(C4721R.C4726id.ll_lv_review_ctl_container);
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
            TextView tv_lv_pass_status = (TextView) _$_findCachedViewById(C4721R.C4726id.tv_lv_pass_status);
            Intrinsics.checkNotNullExpressionValue(tv_lv_pass_status, "tv_lv_pass_status");
            tv_lv_pass_status.setVisibility(8);
        } else {
            TextView tv_lv_pass_status2 = (TextView) _$_findCachedViewById(C4721R.C4726id.tv_lv_pass_status);
            Intrinsics.checkNotNullExpressionValue(tv_lv_pass_status2, "tv_lv_pass_status");
            tv_lv_pass_status2.setText(reviewName + "初审建议通过");
        }
        TextView tv_lv_author = (TextView) _$_findCachedViewById(C4721R.C4726id.tv_lv_author);
        Intrinsics.checkNotNullExpressionValue(tv_lv_author, "tv_lv_author");
        tv_lv_author.setText('@' + author);
        ((LongVideoView) _$_findCachedViewById(C4721R.C4726id.lv_video_view)).setTitle(title);
        ((TagView) _$_findCachedViewById(C4721R.C4726id.tv_lv_tag)).setLabels(tags);
        TimerHandler timerHandler = this.timerHandler;
        if (!(timerHandler == null || timerHandler == null)) {
            timerHandler.execFinish();
        }
        this.canReview = false;
        this.canReviewTime = i;
        this.timerHandler = new TimerHandler(i + 1, 1000L);
        TimerHandler timerHandler2 = this.timerHandler;
        if (timerHandler2 != null) {
            timerHandler2.setExecTimerListener(new TimerHandler.ExecTimerListener() { // from class: com.seven.movie.lvideo.mvp.ui.activity.ReviewLongVideoActivity$showVideoInfo$1
                @Override // com.common.use.util.TimerHandler.ExecTimerListener
                public /* synthetic */ void autoFinish() {
                    TimerHandler.ExecTimerListener.CC.$default$autoFinish(this);
                }

                @Override // com.common.use.util.TimerHandler.ExecTimerListener
                public void execInterval(int i2) {
                    if (i2 == i) {
                        ReviewLongVideoActivity.this.canReview = true;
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
        boolean isBlank;
        boolean startsWith$default;
        Intrinsics.checkNotNullParameter(videoUrl, "videoUrl");
        Intrinsics.checkNotNullParameter(ipfsUrl, "ipfsUrl");
        ((LongVideoView) _$_findCachedViewById(C4721R.C4726id.lv_video_view)).setLoopPlay(true);
        isBlank = StringsKt__StringsJVMKt.isBlank(videoUrl);
        if (!isBlank) {
            String lowerCase = videoUrl.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase, "(this as java.lang.String).toLowerCase()");
            startsWith$default = StringsKt__StringsJVMKt.startsWith$default(lowerCase, "http", false, 2, null);
            if (!startsWith$default) {
                StringBuilder sb = new StringBuilder();
                SessionManager sessionManager = SessionManager.getDefault();
                Intrinsics.checkNotNullExpressionValue(sessionManager, "MMKVSessionManager.getDefault()");
                sb.append(sessionManager.getVideoHost());
                sb.append(videoUrl);
                videoUrl = sb.toString();
            }
        }
        ((LongVideoView) _$_findCachedViewById(C4721R.C4726id.lv_video_view)).playUrl(i2, videoUrl, ipfsUrl);
    }

    public final void click(@Nullable View view) {
        ReviewLVideoPresenter reviewLVideoPresenter;
        if (!this.canReview) {
            ToastUtils.showShort(this.canReviewTime + "秒后才能提交审核结果");
            return;
        }
        Integer valueOf = view != null ? Integer.valueOf(view.getId()) : null;
        int i = C4721R.C4726id.ll_lv_review_no_pass;
        if (valueOf != null && valueOf.intValue() == i) {
            ReviewLVideoPresenter reviewLVideoPresenter2 = (ReviewLVideoPresenter) this.mPresenter;
            if (reviewLVideoPresenter2 != null) {
                reviewLVideoPresenter2.reviewVideoDialog();
                return;
            }
            return;
        }
        int i2 = C4721R.C4726id.ll_lv_review_pass;
        if (valueOf != null && valueOf.intValue() == i2 && (reviewLVideoPresenter = (ReviewLVideoPresenter) this.mPresenter) != null) {
            reviewLVideoPresenter.reviewVideo(true);
        }
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity, com.jess.arms.mvp.IView
    public void showLoadingView() {
        super.showLoadingView();
        showLoadView();
        ImageView iv_review_long_back = (ImageView) _$_findCachedViewById(C4721R.C4726id.iv_review_long_back);
        Intrinsics.checkNotNullExpressionValue(iv_review_long_back, "iv_review_long_back");
        iv_review_long_back.setVisibility(0);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity, com.jess.arms.mvp.IView
    public void hiddenLoading() {
        super.hiddenLoading();
        showLVideoView();
        ImageView iv_review_long_back = (ImageView) _$_findCachedViewById(C4721R.C4726id.iv_review_long_back);
        Intrinsics.checkNotNullExpressionValue(iv_review_long_back, "iv_review_long_back");
        iv_review_long_back.setVisibility(8);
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
        ImageView iv_review_long_back = (ImageView) _$_findCachedViewById(C4721R.C4726id.iv_review_long_back);
        Intrinsics.checkNotNullExpressionValue(iv_review_long_back, "iv_review_long_back");
        iv_review_long_back.setVisibility(0);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity, com.jess.arms.mvp.IView
    public void showEmptyView() {
        super.showEmptyView();
        showLoadView();
        ImageView iv_review_long_back = (ImageView) _$_findCachedViewById(C4721R.C4726id.iv_review_long_back);
        Intrinsics.checkNotNullExpressionValue(iv_review_long_back, "iv_review_long_back");
        iv_review_long_back.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        ((LongVideoView) _$_findCachedViewById(C4721R.C4726id.lv_video_view)).onVideoPause();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        ((LongVideoView) _$_findCachedViewById(C4721R.C4726id.lv_video_view)).onVideoResume();
    }

    @Override // com.seven.movie.lvideo.mvp.contract.ReviewLVideoContract.View
    public void releasePlayer() {
        ((LongVideoView) _$_findCachedViewById(C4721R.C4726id.lv_video_view)).onVideoReset();
        ((LongVideoView) _$_findCachedViewById(C4721R.C4726id.lv_video_view)).release();
    }

    @Override // com.seven.movie.lvideo.mvp.contract.ReviewLVideoContract.View
    @Nullable
    public LongVideoView getLongVideoView() {
        return (LongVideoView) _$_findCachedViewById(C4721R.C4726id.lv_video_view);
    }

    @Override // com.seven.movie.lvideo.mvp.contract.ReviewLVideoContract.View
    public void showReviewBtn(boolean z) {
        LinearLayout ll_lv_review_ctl_container = (LinearLayout) _$_findCachedViewById(C4721R.C4726id.ll_lv_review_ctl_container);
        Intrinsics.checkNotNullExpressionValue(ll_lv_review_ctl_container, "ll_lv_review_ctl_container");
        int i = 0;
        ll_lv_review_ctl_container.setVisibility(z ? 0 : 8);
        TextView tv_lv_author = (TextView) _$_findCachedViewById(C4721R.C4726id.tv_lv_author);
        Intrinsics.checkNotNullExpressionValue(tv_lv_author, "tv_lv_author");
        tv_lv_author.setVisibility(z ? 0 : 8);
        TextView tv_lv_pass_status = (TextView) _$_findCachedViewById(C4721R.C4726id.tv_lv_pass_status);
        Intrinsics.checkNotNullExpressionValue(tv_lv_pass_status, "tv_lv_pass_status");
        if (!z) {
            i = 8;
        }
        tv_lv_pass_status.setVisibility(i);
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
