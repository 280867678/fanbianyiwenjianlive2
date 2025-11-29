package com.seven.movie.player.mvp.ui.widget;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import com.common.use.util.NetworkUtils.NetworkType;
import com.common.use.util.StringUtils;
import com.common.use.util.ToastUtils;
import com.jess.arms.integration.EventBusManager;
import com.jess.arms.utils.ArmsUtils;
import com.seven.movie.commonservice.ad.bean.ResourceEntity;
import com.seven.movie.player.R;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.Subscriber;
import timber.log.Timber;
import timber.log.Timber.Tree;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\r\u0018\u00002\u00020\u0001:\u0002FGB\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\b\u0010+\u001a\u00020,H\u0002J\u0006\u0010-\u001a\u00020,J\u0006\u0010.\u001a\u00020,J\u0006\u0010/\u001a\u00020,J\u0006\u00100\u001a\u00020,J\b\u00101\u001a\u00020,H\u0002J\u0012\u00102\u001a\u00020,2\b\u00103\u001a\u0004\u0018\u000104H\u0007J\b\u00105\u001a\u00020,H\u0002J\u0006\u00106\u001a\u00020,J\u0006\u00107\u001a\u00020,J\u0006\u00108\u001a\u00020,J\u000e\u00109\u001a\u00020,2\u0006\u0010:\u001a\u00020;J\u000e\u0010<\u001a\u00020,2\u0006\u0010=\u001a\u00020;J\u000e\u0010>\u001a\u00020,2\u0006\u0010?\u001a\u00020;J\u001e\u0010@\u001a\u00020,2\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\tJ\u0006\u0010A\u001a\u00020,J\u0006\u0010B\u001a\u00020,J\u0006\u0010C\u001a\u00020,J\b\u0010D\u001a\u00020,H\u0002J\b\u0010E\u001a\u00020,H\u0002R\u000e\u0010\b\u001a\u00020\tX\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\n\u001a\u00060\u000bR\u00020\u0000X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0011X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0015\u001a\u00020\u0011X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\tX\u000e¢\u0006\u0002\n\u0000R\"\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u000e\u0010\u001e\u001a\u00020\tX\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u001f\u001a\u0004\u0018\u00010 X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001a\u0010%\u001a\u00020&X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*¨\u0006H"}, d2 = {"Lcom/seven/movie/player/mvp/ui/widget/TVCastView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "currentTime", "", "dismissControlViewRunnable", "Lcom/seven/movie/player/mvp/ui/widget/TVCastView$DismissControlViewRunnable;", "getDismissControlViewRunnable", "()Lcom/seven/movie/player/mvp/ui/widget/TVCastView$DismissControlViewRunnable;", "setDismissControlViewRunnable", "(Lcom/seven/movie/player/mvp/ui/widget/TVCastView$DismissControlViewRunnable;)V", "isPlay", "", "()Z", "setPlay", "(Z)V", "mHadSeekTouch", "progress", "resourceList", "", "Lcom/seven/movie/commonservice/ad/bean/ResourceEntity;", "getResourceList", "()Ljava/util/List;", "setResourceList", "(Ljava/util/List;)V", "totalTime", "tvCastListener", "Lcom/seven/movie/player/mvp/ui/widget/TVCastView$ITVCastListener;", "getTvCastListener", "()Lcom/seven/movie/player/mvp/ui/widget/TVCastView$ITVCastListener;", "setTvCastListener", "(Lcom/seven/movie/player/mvp/ui/widget/TVCastView$ITVCastListener;)V", "uiHandler", "Landroid/os/Handler;", "getUiHandler", "()Landroid/os/Handler;", "setUiHandler", "(Landroid/os/Handler;)V", "addVolume", "", "cancelDismissControlViewTimer", "changeDevice", "exitClingCastDevice", "initView", "minVolume", "noNetWorkDis", "networkType", "Lcom/common/use/util/NetworkUtils$NetworkType;", "onClickUiToggle", "pauseVideo", "playVideo", "release", "setDeviceName", "deviceName", "", "setResolutionSelectName", "resolutionName", "setVideoName", "videoName", "setVideoProgress", "showHorizontalView", "showResolution", "showVerticalView", "startDismissControlViewTimer", "uiToggleClear", "DismissControlViewRunnable", "ITVCastListener", "module_player_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class TVCastView extends FrameLayout {
    private HashMap _$_findViewCache;
    private int currentTime;
    @NotNull
    private TVCastView$DismissControlViewRunnable dismissControlViewRunnable = new TVCastView$DismissControlViewRunnable(this);
    private boolean isPlay;
    private boolean mHadSeekTouch;
    private int progress;
    @Nullable
    private List<ResourceEntity> resourceList;
    private int totalTime;
    @Nullable
    private TVCastView$ITVCastListener tvCastListener;
    @NotNull
    private Handler uiHandler = new Handler(Looper.getMainLooper());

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
    public final TVCastView$ITVCastListener getTvCastListener() {
        return this.tvCastListener;
    }

    public final void setTvCastListener(@Nullable TVCastView$ITVCastListener tVCastView$ITVCastListener) {
        this.tvCastListener = tVCastView$ITVCastListener;
    }

    public final boolean isPlay() {
        return this.isPlay;
    }

    public final void setPlay(boolean z) {
        this.isPlay = z;
    }

    @Nullable
    public final List<ResourceEntity> getResourceList() {
        return this.resourceList;
    }

    public final void setResourceList(@Nullable List<ResourceEntity> list) {
        this.resourceList = list;
    }

    @NotNull
    public final Handler getUiHandler() {
        return this.uiHandler;
    }

    public final void setUiHandler(@NotNull Handler handler) {
        Intrinsics.checkNotNullParameter(handler, "<set-?>");
        this.uiHandler = handler;
    }

    @NotNull
    public final TVCastView$DismissControlViewRunnable getDismissControlViewRunnable() {
        return this.dismissControlViewRunnable;
    }

    public final void setDismissControlViewRunnable(@NotNull TVCastView$DismissControlViewRunnable tVCastView$DismissControlViewRunnable) {
        Intrinsics.checkNotNullParameter(tVCastView$DismissControlViewRunnable, "<set-?>");
        this.dismissControlViewRunnable = tVCastView$DismissControlViewRunnable;
    }

    public TVCastView(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super(context);
        initView();
    }

    public TVCastView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet);
        initView();
    }

    public final void initView() {
        LayoutInflater.from(getContext()).inflate(R.layout.view_cling_tv, this, true);
        EventBusManager.getInstance().register(this);
        exitClingCastDevice();
        changeDevice();
        addVolume();
        minVolume();
        startDismissControlViewTimer();
        ((RelativeLayout) _$_findCachedViewById(R.id.rl_cling_container)).setOnTouchListener(new TVCastView$initView$1(this));
        ((ImageView) _$_findCachedViewById(R.id.start)).setOnClickListener(new TVCastView$initView$2(this));
        ((ImageView) _$_findCachedViewById(R.id.iv_player_seek_back)).setOnClickListener(new TVCastView$initView$3(this));
        ((ImageView) _$_findCachedViewById(R.id.iv_player_seek_to)).setOnClickListener(new TVCastView$initView$4(this));
        ((TextView) _$_findCachedViewById(R.id.tv_player_resolution)).setOnClickListener(new TVCastView$initView$5(this));
        ((ImageView) _$_findCachedViewById(R.id.fullscreen)).setOnClickListener(new TVCastView$initView$6(this));
        ((SeekBar) _$_findCachedViewById(R.id.sbProgress)).setOnSeekBarChangeListener(new TVCastView$initView$7(this));
        ((LinearLayout) _$_findCachedViewById(R.id.ll_cling_title_container)).setOnClickListener(new TVCastView$initView$8(this));
    }

    public final void setResolutionSelectName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "resolutionName");
        if (!StringUtils.isEmpty(str)) {
            TextView textView = (TextView) _$_findCachedViewById(R.id.tv_player_resolution);
            Intrinsics.checkNotNullExpressionValue(textView, "tv_player_resolution");
            textView.setText(str);
        }
    }

    public final void setDeviceName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "deviceName");
        if (!StringsKt.isBlank(str)) {
            TextView textView = (TextView) _$_findCachedViewById(R.id.tvClingTVDeviceName);
            Intrinsics.checkNotNullExpressionValue(textView, "tvClingTVDeviceName");
            textView.setText(str);
        }
    }

    public final void setVideoName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "videoName");
        if (!StringsKt.isBlank(str)) {
            TextView textView = (TextView) _$_findCachedViewById(R.id.iv_cling_title);
            Intrinsics.checkNotNullExpressionValue(textView, "iv_cling_title");
            textView.setText(str);
        }
    }

    public final void setVideoProgress(int i, int i2, int i3) {
        this.progress = i;
        this.currentTime = i2;
        this.totalTime = i3;
        if (!this.mHadSeekTouch) {
            post(new TVCastView$setVideoProgress$1(this, i, i2, i3));
        }
    }

    private final void addVolume() {
        ((ImageView) _$_findCachedViewById(R.id.ivClingTVAddVolume)).setOnClickListener(new TVCastView$addVolume$1(this));
    }

    private final void minVolume() {
        ((ImageView) _$_findCachedViewById(R.id.ivClingTVMinVolume)).setOnClickListener(new TVCastView$minVolume$1(this));
    }

    public final void exitClingCastDevice() {
        ((LinearLayout) _$_findCachedViewById(R.id.llClingTVExit)).setOnClickListener(new TVCastView$exitClingCastDevice$1(this));
    }

    public final void changeDevice() {
        ((TextView) _$_findCachedViewById(R.id.tvClingTVChangeDevice)).setOnClickListener(new TVCastView$changeDevice$1(this));
    }

    public final void pauseVideo() {
        this.isPlay = false;
        post(new TVCastView$pauseVideo$1(this));
    }

    public final void playVideo() {
        this.isPlay = true;
        post(new TVCastView$playVideo$1(this));
    }

    public final void showResolution() {
        TVCastView$ITVCastListener tVCastView$ITVCastListener = this.tvCastListener;
        int resolutionPosition = tVCastView$ITVCastListener != null ? tVCastView$ITVCastListener.getResolutionPosition() : 1;
        BasePlayerDialogView clarityChoiceView = new ClarityChoiceView(getContext(), resolutionPosition);
        clarityChoiceView.setData(this.resourceList);
        clarityChoiceView.setPlayerDialogCallback(new TVCastView$showResolution$1(this, resolutionPosition));
        ((PlayerDialogFrameLayout) _$_findCachedViewById(R.id.player_dialog_container)).addContentView(clarityChoiceView);
        ((PlayerDialogFrameLayout) _$_findCachedViewById(R.id.player_dialog_container)).hasNoTitle().setCanceledOnTouchOutside(true).show();
    }

    public final void showVerticalView() {
        TextView textView = (TextView) _$_findCachedViewById(R.id.iv_cling_title);
        Intrinsics.checkNotNullExpressionValue(textView, "iv_cling_title");
        textView.setVisibility(8);
        ImageView imageView = (ImageView) _$_findCachedViewById(R.id.fullscreen);
        Intrinsics.checkNotNullExpressionValue(imageView, "fullscreen");
        imageView.setVisibility(0);
        LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(R.id.rll_cling_tv_top_container);
        String str = "rll_cling_tv_top_container";
        Intrinsics.checkNotNullExpressionValue(linearLayout, str);
        LayoutParams layoutParams = linearLayout.getLayoutParams();
        if (layoutParams != null) {
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
            layoutParams2.height = ArmsUtils.dip2px(getContext(), 90.0f);
            LinearLayout linearLayout2 = (LinearLayout) _$_findCachedViewById(R.id.rll_cling_tv_top_container);
            Intrinsics.checkNotNullExpressionValue(linearLayout2, str);
            linearLayout2.setLayoutParams(layoutParams2);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
    }

    public final void showHorizontalView() {
        TextView textView = (TextView) _$_findCachedViewById(R.id.iv_cling_title);
        Intrinsics.checkNotNullExpressionValue(textView, "iv_cling_title");
        textView.setVisibility(0);
        ImageView imageView = (ImageView) _$_findCachedViewById(R.id.fullscreen);
        Intrinsics.checkNotNullExpressionValue(imageView, "fullscreen");
        imageView.setVisibility(8);
        LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(R.id.rll_cling_tv_top_container);
        String str = "rll_cling_tv_top_container";
        Intrinsics.checkNotNullExpressionValue(linearLayout, str);
        LayoutParams layoutParams = linearLayout.getLayoutParams();
        if (layoutParams != null) {
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
            layoutParams2.height = ArmsUtils.dip2px(getContext(), 170.0f);
            LinearLayout linearLayout2 = (LinearLayout) _$_findCachedViewById(R.id.rll_cling_tv_top_container);
            Intrinsics.checkNotNullExpressionValue(linearLayout2, str);
            linearLayout2.setLayoutParams(layoutParams2);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
    }

    private final void onClickUiToggle() {
        LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(R.id.ll_cling_title_container);
        Intrinsics.checkNotNullExpressionValue(linearLayout, "ll_cling_title_container");
        linearLayout.setVisibility(0);
        linearLayout = (LinearLayout) _$_findCachedViewById(R.id.layout_bottom);
        Intrinsics.checkNotNullExpressionValue(linearLayout, "layout_bottom");
        linearLayout.setVisibility(0);
    }

    private final void uiToggleClear() {
        LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(R.id.ll_cling_title_container);
        Intrinsics.checkNotNullExpressionValue(linearLayout, "ll_cling_title_container");
        linearLayout.setVisibility(8);
        linearLayout = (LinearLayout) _$_findCachedViewById(R.id.layout_bottom);
        Intrinsics.checkNotNullExpressionValue(linearLayout, "layout_bottom");
        linearLayout.setVisibility(8);
    }

    private final void startDismissControlViewTimer() {
        cancelDismissControlViewTimer();
        this.uiHandler.postDelayed(this.dismissControlViewRunnable, 2000);
    }

    public final void cancelDismissControlViewTimer() {
        this.uiHandler.removeCallbacks(this.dismissControlViewRunnable);
    }

    @Subscriber(tag = "net_on_disconnected")
    public final void noNetWorkDis(@Nullable NetworkType networkType) {
        Tree tag = Timber.tag("TTT");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("TVCastView networkType ");
        stringBuilder.append(networkType);
        stringBuilder.append(" NET_ON_DISCONNECTED");
        tag.i(stringBuilder.toString(), new Object[0]);
        ToastUtils.showShort("WIFI网络已改变，投屏断开了！");
        networkType = this.tvCastListener;
        if (networkType != null) {
            networkType.disconnectedDevice();
        }
    }

    public final void release() {
        EventBusManager.getInstance().unregister(this);
    }
}
