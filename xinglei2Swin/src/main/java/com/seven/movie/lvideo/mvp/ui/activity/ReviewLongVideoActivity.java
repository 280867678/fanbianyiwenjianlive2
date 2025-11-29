package com.seven.movie.lvideo.mvp.ui.activity;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.common.use.util.StringUtils;
import com.common.use.util.TimerHandler;
import com.common.use.util.ToastUtils;
import com.gyf.immersionbar.BarHide;
import com.gyf.immersionbar.ImmersionBar;
import com.jess.arms.di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.commonres.loading.Gloading;
import com.seven.movie.commonres.loading.LVLoadingAdapter;
import com.seven.movie.commonres.loading.LoadEntity;
import com.seven.movie.commonres.widget.tag.TagView;
import com.seven.movie.commonservice.cache.entity.ISessionSysConfig;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.lvideo.R;
import com.seven.movie.lvideo.di.component.DaggerReviewLongVideoComponent;
import com.seven.movie.lvideo.di.module.ReviewLVideoModule;
import com.seven.movie.lvideo.mvp.contract.ReviewLVideoContract$View;
import com.seven.movie.lvideo.mvp.presenter.ReviewLVideoPresenter;
import com.seven.movie.lvideo.mvp.view.LVideoView;
import com.seven.movie.player.mvp.ui.widget.player.LongVideoView;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import me.jessyan.autosize.internal.CancelAdapt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004B\u0005¢\u0006\u0002\u0010\u0005J\u0010\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fJ\b\u0010\u0010\u001a\u00020\tH\u0014J\n\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\n\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\b\u0010\u0015\u001a\u00020\rH\u0016J\b\u0010\u0016\u001a\u00020\rH\u0014J\b\u0010\u0017\u001a\u00020\rH\u0002J\b\u0010\u0018\u001a\u00020\rH\u0014J\b\u0010\u0019\u001a\u00020\rH\u0014J\b\u0010\u001a\u001a\u00020\rH\u0014J\b\u0010\u001b\u001a\u00020\rH\u0014J\b\u0010\u001c\u001a\u00020\rH\u0014J\b\u0010\u001d\u001a\u00020\rH\u0014J(\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\t2\u0006\u0010\"\u001a\u00020 2\u0006\u0010#\u001a\u00020\tH\u0016J\b\u0010$\u001a\u00020\rH\u0016J\u0010\u0010%\u001a\u00020\r2\u0006\u0010&\u001a\u00020'H\u0016J\b\u0010(\u001a\u00020\rH\u0016J\b\u0010)\u001a\u00020\rH\u0016J\b\u0010*\u001a\u00020\rH\u0002J\b\u0010+\u001a\u00020\rH\u0002J\b\u0010,\u001a\u00020\rH\u0016J\u0010\u0010-\u001a\u00020\r2\u0006\u0010.\u001a\u00020\u0007H\u0016JH\u0010/\u001a\u00020\r2\u0006\u00100\u001a\u00020 2\u0006\u00101\u001a\u00020 2\u0006\u00102\u001a\u00020 2\u0016\u00103\u001a\u0012\u0012\u0004\u0012\u00020 04j\b\u0012\u0004\u0012\u00020 `52\u0006\u00106\u001a\u00020 2\u0006\u00107\u001a\u00020\tH\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u000e¢\u0006\u0002\n\u0000¨\u00068"}, d2 = {"Lcom/seven/movie/lvideo/mvp/ui/activity/ReviewLongVideoActivity;", "Lcom/seven/movie/common/base/HLWBaseActivity;", "Lcom/seven/movie/lvideo/mvp/presenter/ReviewLVideoPresenter;", "Lcom/seven/movie/lvideo/mvp/contract/ReviewLVideoContract$View;", "Lme/jessyan/autosize/internal/CancelAdapt;", "()V", "canReview", "", "canReviewTime", "", "timerHandler", "Lcom/common/use/util/TimerHandler;", "click", "", "v", "Landroid/view/View;", "getLayoutId", "getLongVideoView", "Lcom/seven/movie/player/mvp/ui/widget/player/LongVideoView;", "getVideView", "Lcom/seven/movie/lvideo/mvp/view/LVideoView;", "hiddenLoading", "initLoadingStatusViewIfNeed", "initPlayer", "initTitleBarView", "initWidget", "onDestroy", "onLoadRetry", "onPause", "onResume", "playVideo", "videoUrl", "", "rotate", "ipfsUrl", "videoId", "releasePlayer", "setupActivityComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "showEmptyView", "showErrorView", "showLVideoView", "showLoadView", "showLoadingView", "showReviewBtn", "show", "showVideoInfo", "reviewName", "author", "title", "tags", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "videoThumb", "watchTime", "module_little_video_hlwRelease"}, k = 1, mv = {1, 4, 0})
@Route(path = "/little_video/ReviewLongVideoActivity")
public final class ReviewLongVideoActivity extends HLWBaseActivity<ReviewLVideoPresenter> implements ReviewLVideoContract$View, CancelAdapt {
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
        view = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), view);
        return view;
    }

    @Nullable
    public LVideoView getVideView() {
        return null;
    }

    public void setupActivityComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerReviewLongVideoComponent.builder().appComponent(appComponent).reviewLVideoModule(new ReviewLVideoModule(this)).build().inject(this);
    }

    protected int getLayoutId() {
        return R.layout.activity_review_long_video;
    }

    protected void initTitleBarView() {
        this.mTitleBarView.hasNoTitle();
    }

    protected void initLoadingStatusViewIfNeed() {
        if (this.mGloadingHolder == null) {
            this.mGloadingHolder = Gloading.from(new LVLoadingAdapter()).wrap(_$_findCachedViewById(R.id.v_lv_video_status_container)).withRetry(new ReviewLongVideoActivity$initLoadingStatusViewIfNeed$1(this));
            this.mGloadingHolder.withData(new LoadEntity("无影片可审核"));
        }
    }

    protected void initWidget() {
        super.initWidget();
        ImmersionBar.with(this).hideBar(BarHide.FLAG_HIDE_BAR).init();
        initPlayer();
        ReviewLVideoPresenter reviewLVideoPresenter = (ReviewLVideoPresenter) this.mPresenter;
        if (reviewLVideoPresenter != null) {
            reviewLVideoPresenter.loadReviewVideo(1);
        }
    }

    private final void initPlayer() {
        ((LongVideoView) _$_findCachedViewById(R.id.lv_video_view)).setLongVideoActionCallBack(new ReviewLongVideoActivity$initPlayer$1(this));
        ((ImageView) _$_findCachedViewById(R.id.iv_review_long_back)).setOnClickListener(new ReviewLongVideoActivity$initPlayer$2(this));
    }

    private final void showLVideoView() {
        RelativeLayout relativeLayout = (RelativeLayout) _$_findCachedViewById(R.id.rl_lv_video_container);
        Intrinsics.checkNotNullExpressionValue(relativeLayout, "rl_lv_video_container");
        relativeLayout.setVisibility(0);
        LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(R.id.ll_lv_review_ctl_container);
        Intrinsics.checkNotNullExpressionValue(linearLayout, "ll_lv_review_ctl_container");
        linearLayout.setVisibility(0);
    }

    private final void showLoadView() {
        RelativeLayout relativeLayout = (RelativeLayout) _$_findCachedViewById(R.id.rl_lv_video_container);
        Intrinsics.checkNotNullExpressionValue(relativeLayout, "rl_lv_video_container");
        relativeLayout.setVisibility(8);
        LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(R.id.ll_lv_review_ctl_container);
        Intrinsics.checkNotNullExpressionValue(linearLayout, "ll_lv_review_ctl_container");
        linearLayout.setVisibility(8);
    }

    public void showVideoInfo(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull ArrayList<String> arrayList, @NotNull String str4, int i) {
        TextView textView;
        Intrinsics.checkNotNullParameter(str, "reviewName");
        Intrinsics.checkNotNullParameter(str2, "author");
        Intrinsics.checkNotNullParameter(str3, "title");
        Intrinsics.checkNotNullParameter(arrayList, "tags");
        Intrinsics.checkNotNullParameter(str4, "videoThumb");
        String str5 = "tv_lv_pass_status";
        if (StringUtils.isEmpty(str) != null) {
            textView = (TextView) _$_findCachedViewById(R.id.tv_lv_pass_status);
            Intrinsics.checkNotNullExpressionValue(textView, str5);
            textView.setVisibility(8);
        } else {
            str4 = new StringBuilder();
            str4.append(str);
            str4.append("初审建议通过");
            str = str4.toString();
            TextView textView2 = (TextView) _$_findCachedViewById(R.id.tv_lv_pass_status);
            Intrinsics.checkNotNullExpressionValue(textView2, str5);
            textView2.setText(str);
        }
        textView = (TextView) _$_findCachedViewById(R.id.tv_lv_author);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_lv_author");
        str4 = new StringBuilder();
        str4.append('@');
        str4.append(str2);
        textView.setText(str4.toString());
        ((LongVideoView) _$_findCachedViewById(R.id.lv_video_view)).setTitle(str3);
        ((TagView) _$_findCachedViewById(R.id.tv_lv_tag)).setLabels(arrayList);
        str = this.timerHandler;
        if (!(str == null || str == null)) {
            str.execFinish();
        }
        this.canReview = null;
        this.canReviewTime = i;
        this.timerHandler = new TimerHandler(i + 1, 1000);
        str = this.timerHandler;
        if (str != null) {
            str.setExecTimerListener(new ReviewLongVideoActivity$showVideoInfo$1(this, i));
        }
        str = this.timerHandler;
        if (str != null) {
            str.startTime(1000);
        }
    }

    public void playVideo(@NotNull String str, int i, @NotNull String str2, int i2) {
        Intrinsics.checkNotNullParameter(str, "videoUrl");
        Intrinsics.checkNotNullParameter(str2, "ipfsUrl");
        ((LongVideoView) _$_findCachedViewById(R.id.lv_video_view)).setLoopPlay(true);
        if ((StringsKt.isBlank(str) ^ 1) != 0) {
            i = str.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(i, "(this as java.lang.String).toLowerCase()");
            if (StringsKt.startsWith$default(i, "http", false, 2, null) == 0) {
                i = new StringBuilder();
                ISessionSysConfig iSessionSysConfig = SessionManager.getDefault();
                Intrinsics.checkNotNullExpressionValue(iSessionSysConfig, "MMKVSessionManager.getDefault()");
                i.append(iSessionSysConfig.getVideoHost());
                i.append(str);
                str = i.toString();
            }
        }
        ((LongVideoView) _$_findCachedViewById(R.id.lv_video_view)).playUrl(i2, str, str2);
    }

    public final void click(@Nullable View view) {
        if (this.canReview) {
            ReviewLVideoPresenter reviewLVideoPresenter;
            view = view != null ? Integer.valueOf(view.getId()) : null;
            int i = R.id.ll_lv_review_no_pass;
            if (view != null) {
                if (view.intValue() == i) {
                    reviewLVideoPresenter = (ReviewLVideoPresenter) this.mPresenter;
                    if (reviewLVideoPresenter != null) {
                        reviewLVideoPresenter.reviewVideoDialog();
                    }
                    return;
                }
            }
            i = R.id.ll_lv_review_pass;
            if (view != null) {
                if (view.intValue() == i) {
                    reviewLVideoPresenter = (ReviewLVideoPresenter) this.mPresenter;
                    if (reviewLVideoPresenter != null) {
                        reviewLVideoPresenter.reviewVideo(true);
                    }
                }
            }
            return;
        }
        view = new StringBuilder();
        view.append(this.canReviewTime);
        view.append("秒后才能提交审核结果");
        ToastUtils.showShort(view.toString());
    }

    public void showLoadingView() {
        super.showLoadingView();
        showLoadView();
        ImageView imageView = (ImageView) _$_findCachedViewById(R.id.iv_review_long_back);
        Intrinsics.checkNotNullExpressionValue(imageView, "iv_review_long_back");
        imageView.setVisibility(0);
    }

    public void hiddenLoading() {
        super.hiddenLoading();
        showLVideoView();
        ImageView imageView = (ImageView) _$_findCachedViewById(R.id.iv_review_long_back);
        Intrinsics.checkNotNullExpressionValue(imageView, "iv_review_long_back");
        imageView.setVisibility(8);
    }

    protected void onLoadRetry() {
        super.onLoadRetry();
        ReviewLVideoPresenter reviewLVideoPresenter = (ReviewLVideoPresenter) this.mPresenter;
        if (reviewLVideoPresenter != null) {
            reviewLVideoPresenter.queryReviewVideo();
        }
    }

    public void showErrorView() {
        super.showErrorView();
        showLoadView();
        ImageView imageView = (ImageView) _$_findCachedViewById(R.id.iv_review_long_back);
        Intrinsics.checkNotNullExpressionValue(imageView, "iv_review_long_back");
        imageView.setVisibility(0);
    }

    public void showEmptyView() {
        super.showEmptyView();
        showLoadView();
        ImageView imageView = (ImageView) _$_findCachedViewById(R.id.iv_review_long_back);
        Intrinsics.checkNotNullExpressionValue(imageView, "iv_review_long_back");
        imageView.setVisibility(0);
    }

    protected void onPause() {
        super.onPause();
        ((LongVideoView) _$_findCachedViewById(R.id.lv_video_view)).onVideoPause();
    }

    protected void onResume() {
        super.onResume();
        ((LongVideoView) _$_findCachedViewById(R.id.lv_video_view)).onVideoResume();
    }

    public void releasePlayer() {
        ((LongVideoView) _$_findCachedViewById(R.id.lv_video_view)).onVideoReset();
        ((LongVideoView) _$_findCachedViewById(R.id.lv_video_view)).release();
    }

    @Nullable
    public LongVideoView getLongVideoView() {
        return (LongVideoView) _$_findCachedViewById(R.id.lv_video_view);
    }

    public void showReviewBtn(boolean z) {
        LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(R.id.ll_lv_review_ctl_container);
        Intrinsics.checkNotNullExpressionValue(linearLayout, "ll_lv_review_ctl_container");
        int i = 0;
        linearLayout.setVisibility(z ? 0 : 8);
        TextView textView = (TextView) _$_findCachedViewById(R.id.tv_lv_author);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_lv_author");
        textView.setVisibility(z ? 0 : 8);
        textView = (TextView) _$_findCachedViewById(R.id.tv_lv_pass_status);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_lv_pass_status");
        if (!z) {
            i = 8;
        }
        textView.setVisibility(i);
    }

    protected void onDestroy() {
        super.onDestroy();
        releasePlayer();
        TimerHandler timerHandler = this.timerHandler;
        if (timerHandler != null) {
            timerHandler.execFinish();
        }
    }
}
