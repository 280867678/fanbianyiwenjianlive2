package com.seven.movie.player.mvp.p099ui.widget;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import com.common.use.delayclick.HOnClickListener;
import com.common.use.util.NetworkUtils;
import com.common.use.util.StringUtils;
import com.common.use.util.ToastUtils;
import com.jess.arms.integration.EventBusManager;
import com.jess.arms.utils.ArmsUtils;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonservice.p069ad.bean.ResourceEntity;
import com.seven.movie.player.C5255R;
import com.seven.movie.player.mvp.p099ui.widget.ClarityChoiceView;
import com.seven.movie.player.mvp.p099ui.widget.TVCastView;
import com.shuyu.gsyvideoplayer.utils.CommonUtil;
import com.slzhibo.library.analytics.AopConstants;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.Subscriber;
import timber.log.Timber;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\r\u0018\u00002\u00020\u0001:\u0002FGB\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\b\u0010+\u001a\u00020,H\u0002J\u0006\u0010-\u001a\u00020,J\u0006\u0010.\u001a\u00020,J\u0006\u0010/\u001a\u00020,J\u0006\u00100\u001a\u00020,J\b\u00101\u001a\u00020,H\u0002J\u0012\u00102\u001a\u00020,2\b\u00103\u001a\u0004\u0018\u000104H\u0007J\b\u00105\u001a\u00020,H\u0002J\u0006\u00106\u001a\u00020,J\u0006\u00107\u001a\u00020,J\u0006\u00108\u001a\u00020,J\u000e\u00109\u001a\u00020,2\u0006\u0010:\u001a\u00020;J\u000e\u0010<\u001a\u00020,2\u0006\u0010=\u001a\u00020;J\u000e\u0010>\u001a\u00020,2\u0006\u0010?\u001a\u00020;J\u001e\u0010@\u001a\u00020,2\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\tJ\u0006\u0010A\u001a\u00020,J\u0006\u0010B\u001a\u00020,J\u0006\u0010C\u001a\u00020,J\b\u0010D\u001a\u00020,H\u0002J\b\u0010E\u001a\u00020,H\u0002R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\n\u001a\u00060\u000bR\u00020\u0000X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0015\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u000e\u0010\u001e\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u001f\u001a\u0004\u0018\u00010 X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001a\u0010%\u001a\u00020&X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*¨\u0006H"}, m104d2 = {"Lcom/seven/movie/player/mvp/ui/widget/TVCastView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "currentTime", "", "dismissControlViewRunnable", "Lcom/seven/movie/player/mvp/ui/widget/TVCastView$DismissControlViewRunnable;", "getDismissControlViewRunnable", "()Lcom/seven/movie/player/mvp/ui/widget/TVCastView$DismissControlViewRunnable;", "setDismissControlViewRunnable", "(Lcom/seven/movie/player/mvp/ui/widget/TVCastView$DismissControlViewRunnable;)V", "isPlay", "", "()Z", "setPlay", "(Z)V", "mHadSeekTouch", NotificationCompat.CATEGORY_PROGRESS, "resourceList", "", "Lcom/seven/movie/commonservice/ad/bean/ResourceEntity;", "getResourceList", "()Ljava/util/List;", "setResourceList", "(Ljava/util/List;)V", "totalTime", "tvCastListener", "Lcom/seven/movie/player/mvp/ui/widget/TVCastView$ITVCastListener;", "getTvCastListener", "()Lcom/seven/movie/player/mvp/ui/widget/TVCastView$ITVCastListener;", "setTvCastListener", "(Lcom/seven/movie/player/mvp/ui/widget/TVCastView$ITVCastListener;)V", "uiHandler", "Landroid/os/Handler;", "getUiHandler", "()Landroid/os/Handler;", "setUiHandler", "(Landroid/os/Handler;)V", "addVolume", "", "cancelDismissControlViewTimer", "changeDevice", "exitClingCastDevice", "initView", "minVolume", "noNetWorkDis", AopConstants.NETWORK_TYPE, "Lcom/common/use/util/NetworkUtils$NetworkType;", "onClickUiToggle", "pauseVideo", "playVideo", "release", "setDeviceName", "deviceName", "", "setResolutionSelectName", "resolutionName", "setVideoName", "videoName", "setVideoProgress", "showHorizontalView", "showResolution", "showVerticalView", "startDismissControlViewTimer", "uiToggleClear", "DismissControlViewRunnable", "ITVCastListener", "module_player_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.player.mvp.ui.widget.TVCastView */
/* loaded from: classes.dex */
public final class TVCastView extends FrameLayout {
    private HashMap _$_findViewCache;
    private int currentTime;
    private boolean isPlay;
    private boolean mHadSeekTouch;
    private int progress;
    @Nullable
    private List<ResourceEntity> resourceList;
    private int totalTime;
    @Nullable
    private ITVCastListener tvCastListener;
    @NotNull
    private Handler uiHandler = new Handler(Looper.getMainLooper());
    @NotNull
    private DismissControlViewRunnable dismissControlViewRunnable = new DismissControlViewRunnable();

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\b\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\bH&J\b\u0010\t\u001a\u00020\u0003H&J\b\u0010\n\u001a\u00020\u0003H&J\b\u0010\u000b\u001a\u00020\u0003H&J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\bH&J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0010H&J\b\u0010\u0011\u001a\u00020\u0003H&J\b\u0010\u0012\u001a\u00020\u0003H&J\b\u0010\u0013\u001a\u00020\u0003H&J\b\u0010\u0014\u001a\u00020\u0003H&¨\u0006\u0015"}, m104d2 = {"Lcom/seven/movie/player/mvp/ui/widget/TVCastView$ITVCastListener;", "", "addVolume", "", "changeDevice", "disconnectedDevice", "exitDevice", "getResolutionPosition", "", "minVolume", "onPause", "onPlay", "onSeekTo", AopConstants.TIME_KEY, "playFormResolution", "model", "Lcom/seven/movie/commonservice/ad/bean/ResourceEntity;", "rePlay", "toBack", "toFull", "toFullScreen", "module_player_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* renamed from: com.seven.movie.player.mvp.ui.widget.TVCastView$ITVCastListener */
    /* loaded from: classes3.dex */
    public interface ITVCastListener {
        void addVolume();

        void changeDevice();

        void disconnectedDevice();

        void exitDevice();

        int getResolutionPosition();

        void minVolume();

        void onPause();

        void onPlay();

        void onSeekTo(int i);

        void playFormResolution(@NotNull ResourceEntity resourceEntity);

        void rePlay();

        void toBack();

        void toFull();

        void toFullScreen();
    }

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

    @Nullable
    public final ITVCastListener getTvCastListener() {
        return this.tvCastListener;
    }

    public final void setTvCastListener(@Nullable ITVCastListener iTVCastListener) {
        this.tvCastListener = iTVCastListener;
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
    public final DismissControlViewRunnable getDismissControlViewRunnable() {
        return this.dismissControlViewRunnable;
    }

    public final void setDismissControlViewRunnable(@NotNull DismissControlViewRunnable dismissControlViewRunnable) {
        Intrinsics.checkNotNullParameter(dismissControlViewRunnable, "<set-?>");
        this.dismissControlViewRunnable = dismissControlViewRunnable;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TVCastView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        initView();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TVCastView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        initView();
    }

    public final void initView() {
        LayoutInflater.from(getContext()).inflate(C5255R.C5262layout.view_cling_tv, (ViewGroup) this, true);
        EventBusManager.getInstance().register(this);
        exitClingCastDevice();
        changeDevice();
        addVolume();
        minVolume();
        startDismissControlViewTimer();
        ((RelativeLayout) _$_findCachedViewById(C5255R.C5260id.rl_cling_container)).setOnTouchListener(new View.OnTouchListener() { // from class: com.seven.movie.player.mvp.ui.widget.TVCastView$initView$1
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(@Nullable View view, @Nullable MotionEvent motionEvent) {
                TVCastView.this.startDismissControlViewTimer();
                TVCastView.this.onClickUiToggle();
                return true;
            }
        });
        ((ImageView) _$_findCachedViewById(C5255R.C5260id.start)).setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.player.mvp.ui.widget.TVCastView$initView$2
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(@Nullable View view) {
                if (TVCastView.this.isPlay()) {
                    TVCastView.this.pauseVideo();
                    TVCastView.ITVCastListener tvCastListener = TVCastView.this.getTvCastListener();
                    if (tvCastListener != null) {
                        tvCastListener.onPause();
                        return;
                    }
                    return;
                }
                TVCastView.this.playVideo();
                TVCastView.ITVCastListener tvCastListener2 = TVCastView.this.getTvCastListener();
                if (tvCastListener2 != null) {
                    tvCastListener2.onPlay();
                }
            }
        });
        ((ImageView) _$_findCachedViewById(C5255R.C5260id.iv_player_seek_back)).setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.player.mvp.ui.widget.TVCastView$initView$3
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(@Nullable View view) {
                int i;
                int i2;
                i = TVCastView.this.currentTime;
                int i3 = i - 15;
                if (i3 <= 0) {
                    TVCastView.ITVCastListener tvCastListener = TVCastView.this.getTvCastListener();
                    if (tvCastListener != null) {
                        tvCastListener.rePlay();
                        return;
                    }
                    return;
                }
                i2 = TVCastView.this.totalTime;
                if (i3 >= i2) {
                    TVCastView.ITVCastListener tvCastListener2 = TVCastView.this.getTvCastListener();
                    if (tvCastListener2 != null) {
                        tvCastListener2.rePlay();
                        return;
                    }
                    return;
                }
                TVCastView.ITVCastListener tvCastListener3 = TVCastView.this.getTvCastListener();
                if (tvCastListener3 != null) {
                    tvCastListener3.onSeekTo(i3 * 1000);
                }
            }
        });
        ((ImageView) _$_findCachedViewById(C5255R.C5260id.iv_player_seek_to)).setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.player.mvp.ui.widget.TVCastView$initView$4
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(@Nullable View view) {
                int i;
                int i2;
                i = TVCastView.this.currentTime;
                int i3 = i + 15;
                if (i3 <= 0) {
                    TVCastView.ITVCastListener tvCastListener = TVCastView.this.getTvCastListener();
                    if (tvCastListener != null) {
                        tvCastListener.rePlay();
                        return;
                    }
                    return;
                }
                i2 = TVCastView.this.totalTime;
                if (i3 >= i2) {
                    TVCastView.ITVCastListener tvCastListener2 = TVCastView.this.getTvCastListener();
                    if (tvCastListener2 != null) {
                        tvCastListener2.rePlay();
                        return;
                    }
                    return;
                }
                TVCastView.ITVCastListener tvCastListener3 = TVCastView.this.getTvCastListener();
                if (tvCastListener3 != null) {
                    tvCastListener3.onSeekTo(i3 * 1000);
                }
            }
        });
        ((TextView) _$_findCachedViewById(C5255R.C5260id.tv_player_resolution)).setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.player.mvp.ui.widget.TVCastView$initView$5
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(@Nullable View view) {
                TVCastView.this.showResolution();
            }
        });
        ((ImageView) _$_findCachedViewById(C5255R.C5260id.fullscreen)).setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.player.mvp.ui.widget.TVCastView$initView$6
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(@Nullable View view) {
                TVCastView.ITVCastListener tvCastListener = TVCastView.this.getTvCastListener();
                if (tvCastListener != null) {
                    tvCastListener.toFull();
                }
            }
        });
        ((SeekBar) _$_findCachedViewById(C5255R.C5260id.sbProgress)).setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.seven.movie.player.mvp.ui.widget.TVCastView$initView$7
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(@Nullable SeekBar seekBar, int i, boolean z) {
                int i2;
                int i3;
                int i4;
                i2 = TVCastView.this.totalTime;
                String stringForTime = CommonUtil.stringForTime(((i * i2) / 100) * 1000);
                i3 = TVCastView.this.totalTime;
                i4 = TVCastView.this.currentTime;
                if (1 <= i4 && i3 >= i4) {
                    TextView tvCurrent = (TextView) TVCastView.this._$_findCachedViewById(C5255R.C5260id.tvCurrent);
                    Intrinsics.checkNotNullExpressionValue(tvCurrent, "tvCurrent");
                    tvCurrent.setText(stringForTime);
                }
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(@Nullable SeekBar seekBar) {
                TVCastView.this.mHadSeekTouch = true;
                TVCastView.this.cancelDismissControlViewTimer();
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(@Nullable SeekBar seekBar) {
                int i;
                int i2;
                int progress = seekBar != null ? seekBar.getProgress() : 0;
                i = TVCastView.this.totalTime;
                int i3 = (progress * i) / 100;
                if (i3 <= 0) {
                    TVCastView.this.mHadSeekTouch = false;
                    TVCastView.ITVCastListener tvCastListener = TVCastView.this.getTvCastListener();
                    if (tvCastListener != null) {
                        tvCastListener.rePlay();
                        return;
                    }
                    return;
                }
                i2 = TVCastView.this.totalTime;
                if (i3 >= i2) {
                    TVCastView.this.mHadSeekTouch = false;
                    TVCastView.ITVCastListener tvCastListener2 = TVCastView.this.getTvCastListener();
                    if (tvCastListener2 != null) {
                        tvCastListener2.rePlay();
                        return;
                    }
                    return;
                }
                TVCastView.ITVCastListener tvCastListener3 = TVCastView.this.getTvCastListener();
                if (tvCastListener3 != null) {
                    tvCastListener3.onSeekTo(i3 * 1000);
                }
                TVCastView.this.mHadSeekTouch = false;
                TVCastView.this.startDismissControlViewTimer();
            }
        });
        ((LinearLayout) _$_findCachedViewById(C5255R.C5260id.ll_cling_title_container)).setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.player.mvp.ui.widget.TVCastView$initView$8
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(@Nullable View view) {
                TVCastView.ITVCastListener tvCastListener = TVCastView.this.getTvCastListener();
                if (tvCastListener != null) {
                    tvCastListener.toBack();
                }
            }
        });
    }

    public final void setResolutionSelectName(@NotNull String resolutionName) {
        Intrinsics.checkNotNullParameter(resolutionName, "resolutionName");
        if (!StringUtils.isEmpty(resolutionName)) {
            TextView tv_player_resolution = (TextView) _$_findCachedViewById(C5255R.C5260id.tv_player_resolution);
            Intrinsics.checkNotNullExpressionValue(tv_player_resolution, "tv_player_resolution");
            tv_player_resolution.setText(resolutionName);
        }
    }

    public final void setDeviceName(@NotNull String deviceName) {
        boolean isBlank;
        Intrinsics.checkNotNullParameter(deviceName, "deviceName");
        isBlank = StringsKt__StringsJVMKt.isBlank(deviceName);
        if (!isBlank) {
            TextView tvClingTVDeviceName = (TextView) _$_findCachedViewById(C5255R.C5260id.tvClingTVDeviceName);
            Intrinsics.checkNotNullExpressionValue(tvClingTVDeviceName, "tvClingTVDeviceName");
            tvClingTVDeviceName.setText(deviceName);
        }
    }

    public final void setVideoName(@NotNull String videoName) {
        boolean isBlank;
        Intrinsics.checkNotNullParameter(videoName, "videoName");
        isBlank = StringsKt__StringsJVMKt.isBlank(videoName);
        if (!isBlank) {
            TextView iv_cling_title = (TextView) _$_findCachedViewById(C5255R.C5260id.iv_cling_title);
            Intrinsics.checkNotNullExpressionValue(iv_cling_title, "iv_cling_title");
            iv_cling_title.setText(videoName);
        }
    }

    public final void setVideoProgress(final int i, final int i2, final int i3) {
        this.progress = i;
        this.currentTime = i2;
        this.totalTime = i3;
        if (!this.mHadSeekTouch) {
            post(new Runnable() { // from class: com.seven.movie.player.mvp.ui.widget.TVCastView$setVideoProgress$1
                @Override // java.lang.Runnable
                public final void run() {
                    if (i >= 0) {
                        SeekBar sbProgress = (SeekBar) TVCastView.this._$_findCachedViewById(C5255R.C5260id.sbProgress);
                        Intrinsics.checkNotNullExpressionValue(sbProgress, "sbProgress");
                        sbProgress.setProgress(i);
                    }
                    String stringForTime = CommonUtil.stringForTime(i2 * 1000);
                    int i4 = i3;
                    int i5 = i2;
                    if (1 <= i5 && i4 >= i5) {
                        TextView tvCurrent = (TextView) TVCastView.this._$_findCachedViewById(C5255R.C5260id.tvCurrent);
                        Intrinsics.checkNotNullExpressionValue(tvCurrent, "tvCurrent");
                        tvCurrent.setText(stringForTime);
                    }
                    String stringForTime2 = CommonUtil.stringForTime(i3 * 1000);
                    int i6 = i3;
                    if (i6 > 1 && i6 > i2) {
                        TextView tvTotal = (TextView) TVCastView.this._$_findCachedViewById(C5255R.C5260id.tvTotal);
                        Intrinsics.checkNotNullExpressionValue(tvTotal, "tvTotal");
                        tvTotal.setText(stringForTime2);
                    }
                    Timber.Tree tag = Timber.tag("Cast");
                    tag.mo18i("progress: " + i + " , currentTimeShow: " + stringForTime + " , totalTimeShow:" + stringForTime2, new Object[0]);
                }
            });
        }
    }

    private final void addVolume() {
        ((ImageView) _$_findCachedViewById(C5255R.C5260id.ivClingTVAddVolume)).setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.player.mvp.ui.widget.TVCastView$addVolume$1
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(@Nullable View view) {
                TVCastView.ITVCastListener tvCastListener = TVCastView.this.getTvCastListener();
                if (tvCastListener != null) {
                    tvCastListener.addVolume();
                }
            }
        });
    }

    private final void minVolume() {
        ((ImageView) _$_findCachedViewById(C5255R.C5260id.ivClingTVMinVolume)).setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.player.mvp.ui.widget.TVCastView$minVolume$1
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(@Nullable View view) {
                TVCastView.ITVCastListener tvCastListener = TVCastView.this.getTvCastListener();
                if (tvCastListener != null) {
                    tvCastListener.minVolume();
                }
            }
        });
    }

    public final void exitClingCastDevice() {
        ((LinearLayout) _$_findCachedViewById(C5255R.C5260id.llClingTVExit)).setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.player.mvp.ui.widget.TVCastView$exitClingCastDevice$1
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(@Nullable View view) {
                TVCastView.ITVCastListener tvCastListener = TVCastView.this.getTvCastListener();
                if (tvCastListener != null) {
                    tvCastListener.exitDevice();
                }
            }
        });
    }

    public final void changeDevice() {
        ((TextView) _$_findCachedViewById(C5255R.C5260id.tvClingTVChangeDevice)).setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.player.mvp.ui.widget.TVCastView$changeDevice$1
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(@Nullable View view) {
                TVCastView.ITVCastListener tvCastListener = TVCastView.this.getTvCastListener();
                if (tvCastListener != null) {
                    tvCastListener.changeDevice();
                }
            }
        });
    }

    public final void pauseVideo() {
        this.isPlay = false;
        post(new Runnable() { // from class: com.seven.movie.player.mvp.ui.widget.TVCastView$pauseVideo$1
            @Override // java.lang.Runnable
            public final void run() {
                ((ImageView) TVCastView.this._$_findCachedViewById(C5255R.C5260id.start)).setImageResource(C5255R.mipmap.player_ic_play);
            }
        });
    }

    public final void playVideo() {
        this.isPlay = true;
        post(new Runnable() { // from class: com.seven.movie.player.mvp.ui.widget.TVCastView$playVideo$1
            @Override // java.lang.Runnable
            public final void run() {
                ((ImageView) TVCastView.this._$_findCachedViewById(C5255R.C5260id.start)).setImageResource(C5255R.mipmap.player_ic_pause);
            }
        });
    }

    public final void showResolution() {
        ITVCastListener iTVCastListener = this.tvCastListener;
        final int resolutionPosition = iTVCastListener != null ? iTVCastListener.getResolutionPosition() : 1;
        ClarityChoiceView clarityChoiceView = new ClarityChoiceView(getContext(), resolutionPosition);
        clarityChoiceView.setData(this.resourceList);
        clarityChoiceView.setPlayerDialogCallback(new ClarityChoiceView.ClarityChoiceViewCallback() { // from class: com.seven.movie.player.mvp.ui.widget.TVCastView$showResolution$1
            @Override // com.seven.movie.player.mvp.p099ui.widget.ClarityChoiceView.ClarityChoiceViewCallback
            public final void onChoiceClarity(int i) {
                TVCastView.ITVCastListener tvCastListener;
                List<ResourceEntity> resourceList = TVCastView.this.getResourceList();
                ResourceEntity resourceEntity = resourceList != null ? resourceList.get(i) : null;
                if (resourceEntity == null || resourceEntity.getUrl() == null || Intrinsics.areEqual(resourceEntity.getUrl(), "")) {
                    ToastUtils.showShort("很抱歉，影片无此清晰度");
                    return;
                }
                if (!(resourceEntity.getResolution() == resolutionPosition || (tvCastListener = TVCastView.this.getTvCastListener()) == null)) {
                    tvCastListener.playFormResolution(resourceEntity);
                }
                ((PlayerDialogFrameLayout) TVCastView.this._$_findCachedViewById(C5255R.C5260id.player_dialog_container)).dismissView();
            }
        });
        ((PlayerDialogFrameLayout) _$_findCachedViewById(C5255R.C5260id.player_dialog_container)).addContentView(clarityChoiceView);
        ((PlayerDialogFrameLayout) _$_findCachedViewById(C5255R.C5260id.player_dialog_container)).hasNoTitle().setCanceledOnTouchOutside(true).show();
    }

    public final void showVerticalView() {
        TextView iv_cling_title = (TextView) _$_findCachedViewById(C5255R.C5260id.iv_cling_title);
        Intrinsics.checkNotNullExpressionValue(iv_cling_title, "iv_cling_title");
        iv_cling_title.setVisibility(8);
        ImageView fullscreen = (ImageView) _$_findCachedViewById(C5255R.C5260id.fullscreen);
        Intrinsics.checkNotNullExpressionValue(fullscreen, "fullscreen");
        fullscreen.setVisibility(0);
        LinearLayout rll_cling_tv_top_container = (LinearLayout) _$_findCachedViewById(C5255R.C5260id.rll_cling_tv_top_container);
        Intrinsics.checkNotNullExpressionValue(rll_cling_tv_top_container, "rll_cling_tv_top_container");
        ViewGroup.LayoutParams layoutParams = rll_cling_tv_top_container.getLayoutParams();
        if (layoutParams != null) {
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
            layoutParams2.height = ArmsUtils.dip2px(getContext(), 90.0f);
            LinearLayout rll_cling_tv_top_container2 = (LinearLayout) _$_findCachedViewById(C5255R.C5260id.rll_cling_tv_top_container);
            Intrinsics.checkNotNullExpressionValue(rll_cling_tv_top_container2, "rll_cling_tv_top_container");
            rll_cling_tv_top_container2.setLayoutParams(layoutParams2);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
    }

    public final void showHorizontalView() {
        TextView iv_cling_title = (TextView) _$_findCachedViewById(C5255R.C5260id.iv_cling_title);
        Intrinsics.checkNotNullExpressionValue(iv_cling_title, "iv_cling_title");
        iv_cling_title.setVisibility(0);
        ImageView fullscreen = (ImageView) _$_findCachedViewById(C5255R.C5260id.fullscreen);
        Intrinsics.checkNotNullExpressionValue(fullscreen, "fullscreen");
        fullscreen.setVisibility(8);
        LinearLayout rll_cling_tv_top_container = (LinearLayout) _$_findCachedViewById(C5255R.C5260id.rll_cling_tv_top_container);
        Intrinsics.checkNotNullExpressionValue(rll_cling_tv_top_container, "rll_cling_tv_top_container");
        ViewGroup.LayoutParams layoutParams = rll_cling_tv_top_container.getLayoutParams();
        if (layoutParams != null) {
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
            layoutParams2.height = ArmsUtils.dip2px(getContext(), 170.0f);
            LinearLayout rll_cling_tv_top_container2 = (LinearLayout) _$_findCachedViewById(C5255R.C5260id.rll_cling_tv_top_container);
            Intrinsics.checkNotNullExpressionValue(rll_cling_tv_top_container2, "rll_cling_tv_top_container");
            rll_cling_tv_top_container2.setLayoutParams(layoutParams2);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onClickUiToggle() {
        LinearLayout ll_cling_title_container = (LinearLayout) _$_findCachedViewById(C5255R.C5260id.ll_cling_title_container);
        Intrinsics.checkNotNullExpressionValue(ll_cling_title_container, "ll_cling_title_container");
        ll_cling_title_container.setVisibility(0);
        LinearLayout layout_bottom = (LinearLayout) _$_findCachedViewById(C5255R.C5260id.layout_bottom);
        Intrinsics.checkNotNullExpressionValue(layout_bottom, "layout_bottom");
        layout_bottom.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void uiToggleClear() {
        LinearLayout ll_cling_title_container = (LinearLayout) _$_findCachedViewById(C5255R.C5260id.ll_cling_title_container);
        Intrinsics.checkNotNullExpressionValue(ll_cling_title_container, "ll_cling_title_container");
        ll_cling_title_container.setVisibility(8);
        LinearLayout layout_bottom = (LinearLayout) _$_findCachedViewById(C5255R.C5260id.layout_bottom);
        Intrinsics.checkNotNullExpressionValue(layout_bottom, "layout_bottom");
        layout_bottom.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startDismissControlViewTimer() {
        cancelDismissControlViewTimer();
        this.uiHandler.postDelayed(this.dismissControlViewRunnable, 2000L);
    }

    public final void cancelDismissControlViewTimer() {
        this.uiHandler.removeCallbacks(this.dismissControlViewRunnable);
    }

    @Subscriber(tag = EventBusHub.SYS_MSG.NET_ON_DISCONNECTED)
    public final void noNetWorkDis(@Nullable NetworkUtils.NetworkType networkType) {
        Timber.Tree tag = Timber.tag("TTT");
        tag.mo18i("TVCastView networkType " + networkType + " NET_ON_DISCONNECTED", new Object[0]);
        ToastUtils.showShort("WIFI网络已改变，投屏断开了！");
        ITVCastListener iTVCastListener = this.tvCastListener;
        if (iTVCastListener != null) {
            iTVCastListener.disconnectedDevice();
        }
    }

    public final void release() {
        EventBusManager.getInstance().unregister(this);
    }

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, m104d2 = {"Lcom/seven/movie/player/mvp/ui/widget/TVCastView$DismissControlViewRunnable;", "Ljava/lang/Runnable;", "(Lcom/seven/movie/player/mvp/ui/widget/TVCastView;)V", "run", "", "module_player_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* renamed from: com.seven.movie.player.mvp.ui.widget.TVCastView$DismissControlViewRunnable */
    /* loaded from: classes3.dex */
    public final class DismissControlViewRunnable implements Runnable {
        public DismissControlViewRunnable() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TVCastView.this.uiToggleClear();
        }
    }
}
