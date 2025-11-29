package com.seven.movie.player.mvp.ui.widget.player;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils.TruncateAt;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import com.airbnb.lottie.LottieAnimationView;
import com.common.use.util.AnimatorUtils;
import com.common.use.util.StringUtils;
import com.common.use.util.ToastUtils;
import com.danikula.videocache.proxy.ProxyCacheDefaultManager;
import com.flyco.roundview.RoundLinearLayout;
import com.seven.movie.commonres.utils.AnimationUtil;
import com.seven.movie.commonservice.dialog.service.AuditListener;
import com.seven.movie.player.R;
import com.seven.movie.player.mvp.ui.widget.AuditNewView;
import com.seven.movie.player.mvp.ui.widget.BasePlayerDialogView;
import com.seven.movie.player.mvp.ui.widget.PlayerDialogFrameLayout;
import com.seven.movie.player.mvp.ui.widget.VideoSpeedPlayView;
import com.shuyu.gsyvideoplayer.utils.CommonUtil;
import com.shuyu.gsyvideoplayer.utils.GSYVideoType;
import com.shuyu.gsyvideoplayer.video.HVideoPlayer;
import com.video.ipfs.IPFSManager;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001hB\u001d\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\u0012\u0010$\u001a\u00020\f2\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u0014J\b\u0010%\u001a\u00020&H\u0014J\b\u0010'\u001a\u00020&H\u0014J\b\u0010(\u001a\u00020&H\u0014J\b\u0010)\u001a\u00020&H\u0014J\b\u0010*\u001a\u00020&H\u0014J\b\u0010+\u001a\u00020&H\u0014J\b\u0010,\u001a\u00020&H\u0014J\b\u0010-\u001a\u00020&H\u0014J\b\u0010.\u001a\u00020&H\u0014J\b\u0010/\u001a\u0004\u0018\u00010\tJ\b\u00100\u001a\u00020\u001fH\u0016J\b\u00101\u001a\u00020&H\u0002J\b\u00102\u001a\u00020&H\u0002J\b\u00103\u001a\u00020&H\u0014J\u0012\u00104\u001a\u00020&2\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u0014J\u0006\u0010\r\u001a\u00020\fJ\b\u00105\u001a\u00020&H\u0016J\b\u00106\u001a\u00020&H\u0014J\b\u00107\u001a\u00020&H\u0016J\b\u00108\u001a\u00020&H\u0002J\b\u00109\u001a\u00020&H\u0016J\"\u0010:\u001a\u00020&2\b\u0010;\u001a\u0004\u0018\u00010<2\u0006\u0010=\u001a\u00020\u001f2\u0006\u0010>\u001a\u00020\fH\u0016J\u0012\u0010?\u001a\u00020&2\b\u0010;\u001a\u0004\u0018\u00010<H\u0016J\u0012\u0010@\u001a\u00020&2\b\u0010;\u001a\u0004\u0018\u00010<H\u0016J \u0010A\u001a\u00020&2\u0006\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u00020C2\b\u0010E\u001a\u0004\u0018\u00010\tJ\"\u0010F\u001a\u00020&2\u0006\u0010G\u001a\u00020\u001f2\b\u0010H\u001a\u0004\u0018\u00010\t2\b\u0010I\u001a\u0004\u0018\u00010\tJ\u0018\u0010J\u001a\u00020&2\u0006\u0010\u0017\u001a\u00020\t2\b\u0010K\u001a\u0004\u0018\u00010\tJ\u0016\u0010L\u001a\u00020&2\u0006\u0010M\u001a\u00020\u001f2\u0006\u0010N\u001a\u00020OJ\u000e\u0010P\u001a\u00020&2\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010Q\u001a\u00020&2\u0006\u0010R\u001a\u00020\fJ(\u0010S\u001a\u00020&2\u0006\u0010=\u001a\u00020\u001f2\u0006\u0010T\u001a\u00020\u001f2\u0006\u0010U\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001fH\u0014J\u0006\u0010V\u001a\u00020&J\u0010\u0010W\u001a\u00020&2\u0006\u0010X\u001a\u00020\u001fH\u0016J\u0010\u0010Y\u001a\u00020&2\b\u0010Z\u001a\u0004\u0018\u00010\tJ\u000e\u0010[\u001a\u00020&2\u0006\u0010\\\u001a\u00020\u001fJ\b\u0010]\u001a\u00020&H\u0002J\b\u0010^\u001a\u00020&H\u0014J\b\u0010_\u001a\u00020&H\u0002J\u0006\u0010`\u001a\u00020&J\b\u0010a\u001a\u00020&H\u0002J\b\u0010b\u001a\u00020&H\u0002J\u0010\u0010c\u001a\u00020&2\u0006\u0010d\u001a\u00020eH\u0014J\u0006\u0010f\u001a\u00020&J\b\u0010g\u001a\u00020&H\u0014R\u000e\u0010\b\u001a\u00020\tXD¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tXD¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\fX\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\tX\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u000e\u0010\u001e\u001a\u00020\u001fX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u001fX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010\"X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\fX\u000e¢\u0006\u0002\n\u0000¨\u0006i"}, d2 = {"Lcom/seven/movie/player/mvp/ui/widget/player/LongVideoView;", "Lcom/shuyu/gsyvideoplayer/video/HVideoPlayer;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "(Landroid/content/Context;)V", "PLAY_TAG", "", "TAG", "hasLoadingAnimation", "", "isFirstLoop", "isLoopPlay", "longVideoActionCallBack", "Lcom/seven/movie/player/mvp/ui/widget/player/LongVideoView$LongVideoActionCallBack;", "getLongVideoActionCallBack", "()Lcom/seven/movie/player/mvp/ui/widget/player/LongVideoView$LongVideoActionCallBack;", "setLongVideoActionCallBack", "(Lcom/seven/movie/player/mvp/ui/widget/player/LongVideoView$LongVideoActionCallBack;)V", "mCoverImage", "Landroid/widget/ImageView;", "playTypeTag", "playerDialogFrameLayout", "Lcom/seven/movie/player/mvp/ui/widget/PlayerDialogFrameLayout;", "getPlayerDialogFrameLayout", "()Lcom/seven/movie/player/mvp/ui/widget/PlayerDialogFrameLayout;", "setPlayerDialogFrameLayout", "(Lcom/seven/movie/player/mvp/ui/widget/PlayerDialogFrameLayout;)V", "sRotate", "", "totalTime", "tvSpeed", "Landroid/widget/TextView;", "verticalScreen", "backFromFull", "changeUiToCompleteClear", "", "changeUiToCompleteShow", "changeUiToError", "changeUiToNormal", "changeUiToPauseShow", "changeUiToPlayingBufferingShow", "changeUiToPlayingShow", "changeUiToPreparingShow", "dismissLongTouchDialog", "getKey", "getLayoutId", "hiddenLoading", "hiddenThumbImage", "hideAllWidget", "init", "onAutoCompletion", "onClickUiToggle", "onCompletion", "onFinish", "onPrepared", "onProgressChanged", "seekBar", "Landroid/widget/SeekBar;", "progress", "fromUser", "onStartTrackingTouch", "onStopTrackingTouch", "onVideoSpeedPlay", "speedPlay", "", "danmuSpeedPlay", "speedSign", "playUrl", "videoId", "playAddr", "ipfsAddr", "prepare", "videoUrl", "reviewReasonView", "type", "auditListener", "Lcom/seven/movie/commonservice/dialog/service/AuditListener;", "setHasLoadingAnimation", "setLoopPlay", "loopPlay", "setProgressAndTime", "secProgress", "currentTime", "setProgressBarLocal", "setRotate", "rotate", "setTitle", "title", "setVideoPlaySpeedType", "speedType", "showLoading", "showLongTouchDialog", "showThumbImage", "start", "startPlayNowAnimation", "startSpeedUI", "touchDoubleUp", "e", "Landroid/view/MotionEvent;", "uiToPlayingShow", "updateStartImage", "LongVideoActionCallBack", "module_player_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class LongVideoView extends HVideoPlayer {
    private final String PLAY_TAG;
    private final String TAG;
    private HashMap _$_findViewCache;
    private boolean hasLoadingAnimation;
    private boolean isFirstLoop;
    private boolean isLoopPlay;
    @Nullable
    private LongVideoView$LongVideoActionCallBack longVideoActionCallBack;
    private ImageView mCoverImage;
    private String playTypeTag;
    @Nullable
    private PlayerDialogFrameLayout playerDialogFrameLayout;
    private int sRotate;
    private int totalTime;
    private TextView tvSpeed;
    private boolean verticalScreen;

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

    protected boolean backFromFull(@Nullable Context context) {
        return false;
    }

    public final void setProgressBarLocal() {
    }

    @Nullable
    public final PlayerDialogFrameLayout getPlayerDialogFrameLayout() {
        return this.playerDialogFrameLayout;
    }

    public final void setPlayerDialogFrameLayout(@Nullable PlayerDialogFrameLayout playerDialogFrameLayout) {
        this.playerDialogFrameLayout = playerDialogFrameLayout;
    }

    @Nullable
    public final LongVideoView$LongVideoActionCallBack getLongVideoActionCallBack() {
        return this.longVideoActionCallBack;
    }

    public final void setLongVideoActionCallBack(@Nullable LongVideoView$LongVideoActionCallBack longVideoView$LongVideoActionCallBack) {
        this.longVideoActionCallBack = longVideoView$LongVideoActionCallBack;
    }

    public LongVideoView(@Nullable Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        context = "LongVideoView";
        this.TAG = context;
        this.PLAY_TAG = context;
        this.playTypeTag = "LongViewTypeTag";
        this.isFirstLoop = true;
    }

    public /* synthetic */ LongVideoView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            attributeSet = null;
        }
        this(context, attributeSet);
    }

    public LongVideoView(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super(context);
        context = "LongVideoView";
        this.TAG = context;
        this.PLAY_TAG = context;
        this.playTypeTag = "LongViewTypeTag";
        this.isFirstLoop = true;
    }

    public int getLayoutId() {
        return R.layout.view_video_long_review;
    }

    protected void init(@Nullable Context context) {
        super.init(context);
        GSYVideoType.setShowType(0);
        this.mCoverImage = (ImageView) findViewById(R.id.img_thumb);
        if (this.mThumbImageViewLayout != null) {
            int i = this.mCurrentState;
            if (i == -1 || i == 0 || i == 7) {
                RelativeLayout relativeLayout = this.mThumbImageViewLayout;
                Intrinsics.checkNotNullExpressionValue(relativeLayout, "mThumbImageViewLayout");
                relativeLayout.setVisibility(0);
            }
        }
        getBackButton().setOnClickListener(new LongVideoView$init$1(this));
        ((ImageView) findViewById(R.id.iv_player_seek_back)).setOnClickListener(new LongVideoView$init$2(this));
        ((ImageView) findViewById(R.id.iv_player_seek_to)).setOnClickListener(new LongVideoView$init$3(this));
        this.playerDialogFrameLayout = (PlayerDialogFrameLayout) findViewById(R.id.player_dialog_container);
        this.tvSpeed = (TextView) findViewById(R.id.tv_player_speed);
        context = this.tvSpeed;
        if (context != null) {
            context.setOnClickListener(new LongVideoView$init$4(this));
        }
    }

    private final void startSpeedUI() {
        hideAllWidget();
        LongVideoView$LongVideoActionCallBack longVideoView$LongVideoActionCallBack = this.longVideoActionCallBack;
        if (longVideoView$LongVideoActionCallBack != null) {
            longVideoView$LongVideoActionCallBack.showReviewCtl(false);
        }
        BasePlayerDialogView videoSpeedPlayView = new VideoSpeedPlayView(getActivityContext());
        videoSpeedPlayView.setPlayerDialogCallback(new LongVideoView$startSpeedUI$1(this));
        PlayerDialogFrameLayout playerDialogFrameLayout = this.playerDialogFrameLayout;
        Intrinsics.checkNotNull(playerDialogFrameLayout);
        playerDialogFrameLayout.addContentView(videoSpeedPlayView);
        PlayerDialogFrameLayout playerDialogFrameLayout2 = this.playerDialogFrameLayout;
        Intrinsics.checkNotNull(playerDialogFrameLayout2);
        playerDialogFrameLayout2.setCallback(new LongVideoView$startSpeedUI$2(this));
        playerDialogFrameLayout2 = this.playerDialogFrameLayout;
        Intrinsics.checkNotNull(playerDialogFrameLayout2);
        playerDialogFrameLayout2.setCanceledOnTouchOutside(true);
        playerDialogFrameLayout2 = this.playerDialogFrameLayout;
        Intrinsics.checkNotNull(playerDialogFrameLayout2);
        playerDialogFrameLayout2.show();
    }

    public final void reviewReasonView(int i, @NotNull AuditListener auditListener) {
        Intrinsics.checkNotNullParameter(auditListener, "auditListener");
        hideAllWidget();
        Context activityContext = getActivityContext();
        Intrinsics.checkNotNullExpressionValue(activityContext, "activityContext");
        BasePlayerDialogView auditNewView = new AuditNewView(activityContext, i);
        auditNewView.setRightOnClickListener(new LongVideoView$reviewReasonView$1(this, auditListener));
        i = this.playerDialogFrameLayout;
        Intrinsics.checkNotNull(i);
        i.setCallback(new LongVideoView$reviewReasonView$2(auditListener));
        i = this.playerDialogFrameLayout;
        Intrinsics.checkNotNull(i);
        i.addChildFullView(auditNewView);
        i = this.playerDialogFrameLayout;
        Intrinsics.checkNotNull(i);
        i.setCanceledOnTouchOutside(true);
        i = this.playerDialogFrameLayout;
        Intrinsics.checkNotNull(i);
        i.show();
    }

    public final void onVideoSpeedPlay(float f, float f2, @Nullable String str) {
        super.onVideoSpeedPlay(f);
        f = this.tvSpeed;
        if (f != null) {
            f.setText(str);
        }
    }

    public void onPrepared() {
        super.onPrepared();
        boolean z = false;
        ImageView imageView;
        if (this.hasLoadingAnimation) {
            imageView = this.mCoverImage;
            Intrinsics.checkNotNull(imageView);
            imageView.setVisibility(0);
        } else {
            imageView = this.mCoverImage;
            Intrinsics.checkNotNull(imageView);
            imageView.setVisibility(8);
        }
        if (getCurrentVideoHeight() > getCurrentVideoWidth()) {
            z = true;
        }
        this.verticalScreen = z;
        if (this.verticalScreen) {
            GSYVideoType.setShowType(4);
            changeTextureViewShowType();
        }
    }

    protected void hideAllWidget() {
        super.hideAllWidget();
    }

    protected void changeUiToNormal() {
        super.changeUiToNormal();
    }

    protected void changeUiToPreparingShow() {
        super.changeUiToPreparingShow();
        setViewShowState(this.mTopContainer, 0);
    }

    protected void changeUiToPlayingBufferingShow() {
        super.changeUiToPlayingBufferingShow();
        showLoading();
    }

    protected void changeUiToCompleteShow() {
        super.changeUiToCompleteShow();
    }

    protected void changeUiToCompleteClear() {
        super.changeUiToCompleteClear();
    }

    protected void touchDoubleUp(@NotNull MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, "e");
        super.touchDoubleUp(motionEvent);
    }

    protected void changeUiToPauseShow() {
        super.changeUiToPauseShow();
    }

    protected void changeUiToPlayingShow() {
        super.changeUiToPlayingShow();
        if (this.hasLoadingAnimation) {
            startPlayNowAnimation();
            hiddenLoading();
        }
    }

    protected void changeUiToError() {
        super.changeUiToError();
        setViewShowState(this.mThumbImageViewLayout, 0);
        ToastUtils.showShort("播放失败");
    }

    protected void onClickUiToggle() {
        super.onClickUiToggle();
    }

    private final void startPlayNowAnimation() {
        if (this.isFirstLoop) {
            AnimationUtil.doActionListener(this.mCoverImage, AnimatorUtils.ALPHA, 1.0f, 0.0f, 500, new LongVideoView$startPlayNowAnimation$1(this));
            return;
        }
        hiddenThumbImage();
    }

    public void onAutoCompletion() {
        onFinish();
    }

    public void onCompletion() {
        onFinish();
    }

    private final void onFinish() {
        if (this.mCurrentState != 0) {
            super.onAutoCompletion();
            changeUiToNormal();
            ProxyCacheDefaultManager.getInstance().clearMemCache();
            this.isFirstLoop = false;
            showThumbImage();
            if (this.isLoopPlay) {
                new Handler().postDelayed(new LongVideoView$onFinish$1(this), 0);
            }
        }
    }

    public final void uiToPlayingShow() {
        super.changeUiToPlayingShow();
    }

    @Nullable
    public final String getKey() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.playTypeTag);
        stringBuilder.append(this.TAG);
        stringBuilder.append(this.mPlayPosition);
        stringBuilder.append(this.mPlayTag);
        return stringBuilder.toString();
    }

    public void setRotate(int i) {
        super.setRotate(i);
        this.sRotate = i;
    }

    public final void start() {
        setRotate(this.sRotate);
        clickStartIcon();
    }

    public final void playUrl(int i, @Nullable String str, @Nullable String str2) {
        setNeedShowWifiTip(false);
        if (StringUtils.isNotEmpty(str2)) {
            IPFSManager.getInstance().addMovie(str2, str);
        }
        prepare(String.valueOf(i), str);
        start();
    }

    public final void prepare(@NotNull String str, @Nullable String str2) {
        Intrinsics.checkNotNullParameter(str, "playTypeTag");
        this.playTypeTag = str;
        setPlayTag(this.PLAY_TAG);
        setUp(str2, true, "");
        setRotateViewAuto(false);
        setLockLand(false);
        setNeedLockFull(false);
        setShowFullAnimation(false);
        setReleaseWhenLossAudio(false);
    }

    protected void setProgressAndTime(int i, int i2, int i3, int i4) {
        super.setProgressAndTime(i, i2, i3, i4);
        this.totalTime = i4;
        i2 = this.mProgressBar;
        Intrinsics.checkNotNullExpressionValue(i2, "mProgressBar");
        i2.setProgress(i);
    }

    public void onStartTrackingTouch(@Nullable SeekBar seekBar) {
        super.onStartTrackingTouch(seekBar);
        onVideoPause();
    }

    public void onProgressChanged(@Nullable SeekBar seekBar, int i, boolean z) {
        super.onProgressChanged(seekBar, i, z);
        if (z) {
            seekBar = this.mCurrentTimeTextView;
            Intrinsics.checkNotNullExpressionValue(seekBar, "mCurrentTimeTextView");
            seekBar.setText(CommonUtil.stringForTime((this.totalTime * i) / 100));
        }
    }

    public void onStopTrackingTouch(@Nullable SeekBar seekBar) {
        super.onStopTrackingTouch(seekBar);
        onVideoResume(null);
    }

    private final void showLoading() {
        if (!this.hasLoadingAnimation) {
        }
    }

    private final void hiddenLoading() {
        if (!this.hasLoadingAnimation) {
        }
    }

    private final void showThumbImage() {
        if (this.hasLoadingAnimation) {
            post(new LongVideoView$showThumbImage$1(this));
        }
    }

    private final void hiddenThumbImage() {
        if (this.hasLoadingAnimation) {
            post(new LongVideoView$hiddenThumbImage$1(this));
        }
    }

    protected void showLongTouchDialog() {
        super.showLongTouchDialog();
        RoundLinearLayout roundLinearLayout = (RoundLinearLayout) _$_findCachedViewById(R.id.rll_video_player_long_touch_container);
        Intrinsics.checkNotNullExpressionValue(roundLinearLayout, "rll_video_player_long_touch_container");
        roundLinearLayout.setVisibility(0);
        ((LottieAnimationView) _$_findCachedViewById(R.id.lav_video_player_long_touch)).playAnimation();
        onVideoSpeedPlay((float) 4);
    }

    protected void dismissLongTouchDialog() {
        super.dismissLongTouchDialog();
        RoundLinearLayout roundLinearLayout = (RoundLinearLayout) _$_findCachedViewById(R.id.rll_video_player_long_touch_container);
        Intrinsics.checkNotNullExpressionValue(roundLinearLayout, "rll_video_player_long_touch_container");
        roundLinearLayout.setVisibility(8);
        ((LottieAnimationView) _$_findCachedViewById(R.id.lav_video_player_long_touch)).cancelAnimation();
        if (this.mCurrentState == 2) {
            onVideoSpeedPlay(VideoSpeedPlayView.getVideoSpeed());
        }
    }

    public final void setHasLoadingAnimation(boolean z) {
        this.hasLoadingAnimation = z;
    }

    public final void setLoopPlay(boolean z) {
        this.isLoopPlay = z;
    }

    public final boolean isFirstLoop() {
        return this.isFirstLoop;
    }

    protected void updateStartImage() {
        View view = this.mStartButton;
        if (!(view instanceof ImageView)) {
            return;
        }
        if (view != null) {
            ImageView imageView = (ImageView) view;
            String str = "mStartButton";
            if (this.mCurrentState == 2) {
                Intrinsics.checkNotNullExpressionValue(view, str);
                view.setSelected(true);
                imageView.setImageResource(R.mipmap.player_ic_pause);
                return;
            }
            imageView.setImageResource(R.mipmap.player_ic_play);
            view = this.mStartButton;
            Intrinsics.checkNotNullExpressionValue(view, str);
            view.setSelected(false);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.widget.ImageView");
    }

    public final void setTitle(@Nullable String str) {
        View findViewById = findViewById(R.id.tv_video_title);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(R.id.tv_video_title)");
        TextView textView = (TextView) findViewById;
        textView.setText(str);
        textView.setEllipsize(TruncateAt.MARQUEE);
        textView.setSingleLine(true);
        textView.setSelected(true);
    }

    public final void setVideoPlaySpeedType(int i) {
        VideoSpeedPlayView.videoPlaySpeedType = i;
    }
}
