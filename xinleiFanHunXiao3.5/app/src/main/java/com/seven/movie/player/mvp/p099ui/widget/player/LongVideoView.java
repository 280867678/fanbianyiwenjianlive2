package com.seven.movie.player.mvp.p099ui.widget.player;

import android.animation.Animator;
import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import com.airbnb.lottie.LottieAnimationView;
import com.alipay.sdk.widget.C1065j;
import com.common.use.delayclick.HOnClickListener;
import com.common.use.util.AnimatorUtils;
import com.common.use.util.StringUtils;
import com.common.use.util.ToastUtils;
import com.danikula.videocache.proxy.ProxyCacheDefaultManager;
import com.flyco.roundview.RoundLinearLayout;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.seven.movie.commonres.utils.AnimationUtil;
import com.seven.movie.commonservice.dialog.service.AuditListener;
import com.seven.movie.player.C5255R;
import com.seven.movie.player.mvp.p099ui.widget.AuditNewView;
import com.seven.movie.player.mvp.p099ui.widget.PlayerDialogFrameLayout;
import com.seven.movie.player.mvp.p099ui.widget.VideoSpeedPlayView;
import com.seven.movie.player.mvp.p099ui.widget.player.LongVideoView;
import com.shuyu.gsyvideoplayer.model.PlayRecord;
import com.shuyu.gsyvideoplayer.utils.CommonUtil;
import com.shuyu.gsyvideoplayer.utils.GSYVideoType;
import com.shuyu.gsyvideoplayer.video.HVideoPlayer;
import com.video.ipfs.IPFSManager;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001hB\u001d\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\u0012\u0010$\u001a\u00020\f2\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u0014J\b\u0010%\u001a\u00020&H\u0014J\b\u0010'\u001a\u00020&H\u0014J\b\u0010(\u001a\u00020&H\u0014J\b\u0010)\u001a\u00020&H\u0014J\b\u0010*\u001a\u00020&H\u0014J\b\u0010+\u001a\u00020&H\u0014J\b\u0010,\u001a\u00020&H\u0014J\b\u0010-\u001a\u00020&H\u0014J\b\u0010.\u001a\u00020&H\u0014J\b\u0010/\u001a\u0004\u0018\u00010\tJ\b\u00100\u001a\u00020\u001fH\u0016J\b\u00101\u001a\u00020&H\u0002J\b\u00102\u001a\u00020&H\u0002J\b\u00103\u001a\u00020&H\u0014J\u0012\u00104\u001a\u00020&2\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u0014J\u0006\u0010\r\u001a\u00020\fJ\b\u00105\u001a\u00020&H\u0016J\b\u00106\u001a\u00020&H\u0014J\b\u00107\u001a\u00020&H\u0016J\b\u00108\u001a\u00020&H\u0002J\b\u00109\u001a\u00020&H\u0016J\"\u0010:\u001a\u00020&2\b\u0010;\u001a\u0004\u0018\u00010<2\u0006\u0010=\u001a\u00020\u001f2\u0006\u0010>\u001a\u00020\fH\u0016J\u0012\u0010?\u001a\u00020&2\b\u0010;\u001a\u0004\u0018\u00010<H\u0016J\u0012\u0010@\u001a\u00020&2\b\u0010;\u001a\u0004\u0018\u00010<H\u0016J \u0010A\u001a\u00020&2\u0006\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u00020C2\b\u0010E\u001a\u0004\u0018\u00010\tJ\"\u0010F\u001a\u00020&2\u0006\u0010G\u001a\u00020\u001f2\b\u0010H\u001a\u0004\u0018\u00010\t2\b\u0010I\u001a\u0004\u0018\u00010\tJ\u0018\u0010J\u001a\u00020&2\u0006\u0010\u0017\u001a\u00020\t2\b\u0010K\u001a\u0004\u0018\u00010\tJ\u0016\u0010L\u001a\u00020&2\u0006\u0010M\u001a\u00020\u001f2\u0006\u0010N\u001a\u00020OJ\u000e\u0010P\u001a\u00020&2\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010Q\u001a\u00020&2\u0006\u0010R\u001a\u00020\fJ(\u0010S\u001a\u00020&2\u0006\u0010=\u001a\u00020\u001f2\u0006\u0010T\u001a\u00020\u001f2\u0006\u0010U\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001fH\u0014J\u0006\u0010V\u001a\u00020&J\u0010\u0010W\u001a\u00020&2\u0006\u0010X\u001a\u00020\u001fH\u0016J\u0010\u0010Y\u001a\u00020&2\b\u0010Z\u001a\u0004\u0018\u00010\tJ\u000e\u0010[\u001a\u00020&2\u0006\u0010\\\u001a\u00020\u001fJ\b\u0010]\u001a\u00020&H\u0002J\b\u0010^\u001a\u00020&H\u0014J\b\u0010_\u001a\u00020&H\u0002J\u0006\u0010`\u001a\u00020&J\b\u0010a\u001a\u00020&H\u0002J\b\u0010b\u001a\u00020&H\u0002J\u0010\u0010c\u001a\u00020&2\u0006\u0010d\u001a\u00020eH\u0014J\u0006\u0010f\u001a\u00020&J\b\u0010g\u001a\u00020&H\u0014R\u000e\u0010\b\u001a\u00020\tX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006i"}, m104d2 = {"Lcom/seven/movie/player/mvp/ui/widget/player/LongVideoView;", "Lcom/shuyu/gsyvideoplayer/video/HVideoPlayer;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "(Landroid/content/Context;)V", "PLAY_TAG", "", "TAG", "hasLoadingAnimation", "", "isFirstLoop", "isLoopPlay", "longVideoActionCallBack", "Lcom/seven/movie/player/mvp/ui/widget/player/LongVideoView$LongVideoActionCallBack;", "getLongVideoActionCallBack", "()Lcom/seven/movie/player/mvp/ui/widget/player/LongVideoView$LongVideoActionCallBack;", "setLongVideoActionCallBack", "(Lcom/seven/movie/player/mvp/ui/widget/player/LongVideoView$LongVideoActionCallBack;)V", "mCoverImage", "Landroid/widget/ImageView;", "playTypeTag", "playerDialogFrameLayout", "Lcom/seven/movie/player/mvp/ui/widget/PlayerDialogFrameLayout;", "getPlayerDialogFrameLayout", "()Lcom/seven/movie/player/mvp/ui/widget/PlayerDialogFrameLayout;", "setPlayerDialogFrameLayout", "(Lcom/seven/movie/player/mvp/ui/widget/PlayerDialogFrameLayout;)V", "sRotate", "", "totalTime", "tvSpeed", "Landroid/widget/TextView;", "verticalScreen", "backFromFull", "changeUiToCompleteClear", "", "changeUiToCompleteShow", "changeUiToError", "changeUiToNormal", "changeUiToPauseShow", "changeUiToPlayingBufferingShow", "changeUiToPlayingShow", "changeUiToPreparingShow", "dismissLongTouchDialog", "getKey", "getLayoutId", "hiddenLoading", "hiddenThumbImage", "hideAllWidget", "init", "onAutoCompletion", "onClickUiToggle", "onCompletion", "onFinish", "onPrepared", "onProgressChanged", "seekBar", "Landroid/widget/SeekBar;", NotificationCompat.CATEGORY_PROGRESS, "fromUser", "onStartTrackingTouch", "onStopTrackingTouch", "onVideoSpeedPlay", "speedPlay", "", "danmuSpeedPlay", "speedSign", "playUrl", "videoId", "playAddr", "ipfsAddr", PlayRecord.FLOW_TAG_PREPARE, "videoUrl", "reviewReasonView", "type", "auditListener", "Lcom/seven/movie/commonservice/dialog/service/AuditListener;", "setHasLoadingAnimation", "setLoopPlay", "loopPlay", "setProgressAndTime", "secProgress", "currentTime", "setProgressBarLocal", "setRotate", "rotate", C1065j.f695d, "title", "setVideoPlaySpeedType", "speedType", "showLoading", "showLongTouchDialog", "showThumbImage", TtmlNode.START, "startPlayNowAnimation", "startSpeedUI", "touchDoubleUp", "e", "Landroid/view/MotionEvent;", "uiToPlayingShow", "updateStartImage", "LongVideoActionCallBack", "module_player_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.player.mvp.ui.widget.player.LongVideoView */
/* loaded from: classes3.dex */
public final class LongVideoView extends HVideoPlayer {
    private final String PLAY_TAG;
    private final String TAG;
    private HashMap _$_findViewCache;
    private boolean hasLoadingAnimation;
    private boolean isFirstLoop;
    private boolean isLoopPlay;
    @Nullable
    private LongVideoActionCallBack longVideoActionCallBack;
    private ImageView mCoverImage;
    private String playTypeTag;
    @Nullable
    private PlayerDialogFrameLayout playerDialogFrameLayout;
    private int sRotate;
    private int totalTime;
    private TextView tvSpeed;
    private boolean verticalScreen;

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&¨\u0006\u0007"}, m104d2 = {"Lcom/seven/movie/player/mvp/ui/widget/player/LongVideoView$LongVideoActionCallBack;", "", "onBackClick", "", "showReviewCtl", "isCtlShow", "", "module_player_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* renamed from: com.seven.movie.player.mvp.ui.widget.player.LongVideoView$LongVideoActionCallBack */
    /* loaded from: classes3.dex */
    public interface LongVideoActionCallBack {
        void onBackClick();

        void showReviewCtl(boolean z);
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

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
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
    public final LongVideoActionCallBack getLongVideoActionCallBack() {
        return this.longVideoActionCallBack;
    }

    public final void setLongVideoActionCallBack(@Nullable LongVideoActionCallBack longVideoActionCallBack) {
        this.longVideoActionCallBack = longVideoActionCallBack;
    }

    public LongVideoView(@Nullable Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.TAG = "LongVideoView";
        this.PLAY_TAG = "LongVideoView";
        this.playTypeTag = "LongViewTypeTag";
        this.isFirstLoop = true;
    }

    public /* synthetic */ LongVideoView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LongVideoView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.TAG = "LongVideoView";
        this.PLAY_TAG = "LongVideoView";
        this.playTypeTag = "LongViewTypeTag";
        this.isFirstLoop = true;
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public int getLayoutId() {
        return C5255R.C5262layout.view_video_long_review;
    }

    @Override // com.shuyu.gsyvideoplayer.video.HVideoPlayer, com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    protected void init(@Nullable Context context) {
        int i;
        super.init(context);
        GSYVideoType.setShowType(0);
        this.mCoverImage = (ImageView) findViewById(C5255R.C5260id.img_thumb);
        if (this.mThumbImageViewLayout != null && ((i = this.mCurrentState) == -1 || i == 0 || i == 7)) {
            RelativeLayout mThumbImageViewLayout = this.mThumbImageViewLayout;
            Intrinsics.checkNotNullExpressionValue(mThumbImageViewLayout, "mThumbImageViewLayout");
            mThumbImageViewLayout.setVisibility(0);
        }
        getBackButton().setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.player.mvp.ui.widget.player.LongVideoView$init$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LongVideoView.LongVideoActionCallBack longVideoActionCallBack = LongVideoView.this.getLongVideoActionCallBack();
                if (longVideoActionCallBack != null) {
                    longVideoActionCallBack.onBackClick();
                }
            }
        });
        ((ImageView) findViewById(C5255R.C5260id.iv_player_seek_back)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.player.mvp.ui.widget.player.LongVideoView$init$2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int currentPositionWhenPlaying = LongVideoView.this.getCurrentPositionWhenPlaying();
                if (currentPositionWhenPlaying - 15000 >= 0) {
                    LongVideoView.this.seekTo(currentPositionWhenPlaying - 15000);
                }
            }
        });
        ((ImageView) findViewById(C5255R.C5260id.iv_player_seek_to)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.player.mvp.ui.widget.player.LongVideoView$init$3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int duration = LongVideoView.this.getDuration();
                int currentPositionWhenPlaying = LongVideoView.this.getCurrentPositionWhenPlaying();
                if (currentPositionWhenPlaying + 15000 < duration) {
                    LongVideoView.this.seekTo(currentPositionWhenPlaying + 15000);
                }
            }
        });
        this.playerDialogFrameLayout = (PlayerDialogFrameLayout) findViewById(C5255R.C5260id.player_dialog_container);
        this.tvSpeed = (TextView) findViewById(C5255R.C5260id.tv_player_speed);
        TextView textView = this.tvSpeed;
        if (textView != null) {
            textView.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.player.mvp.ui.widget.player.LongVideoView$init$4
                @Override // com.common.use.delayclick.HOnClickListener
                public void onMultiClick(@Nullable View view) {
                    LongVideoView.this.startSpeedUI();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startSpeedUI() {
        hideAllWidget();
        LongVideoActionCallBack longVideoActionCallBack = this.longVideoActionCallBack;
        if (longVideoActionCallBack != null) {
            longVideoActionCallBack.showReviewCtl(false);
        }
        VideoSpeedPlayView videoSpeedPlayView = new VideoSpeedPlayView(getActivityContext());
        videoSpeedPlayView.setPlayerDialogCallback(new VideoSpeedPlayView.VideoSpeedPlayCallback() { // from class: com.seven.movie.player.mvp.ui.widget.player.LongVideoView$startSpeedUI$1
            @Override // com.seven.movie.player.mvp.p099ui.widget.VideoSpeedPlayView.VideoSpeedPlayCallback
            public void speedPlay(float f, float f2, @Nullable String str, @NotNull String tip) {
                Intrinsics.checkNotNullParameter(tip, "tip");
                LongVideoView.this.onVideoSpeedPlay(f, f2, str);
                PlayerDialogFrameLayout playerDialogFrameLayout = LongVideoView.this.getPlayerDialogFrameLayout();
                Intrinsics.checkNotNull(playerDialogFrameLayout);
                playerDialogFrameLayout.dismissView();
                LongVideoView.LongVideoActionCallBack longVideoActionCallBack2 = LongVideoView.this.getLongVideoActionCallBack();
                if (longVideoActionCallBack2 != null) {
                    longVideoActionCallBack2.showReviewCtl(true);
                }
                ToastUtils.showShort(tip);
            }
        });
        PlayerDialogFrameLayout playerDialogFrameLayout = this.playerDialogFrameLayout;
        Intrinsics.checkNotNull(playerDialogFrameLayout);
        playerDialogFrameLayout.addContentView(videoSpeedPlayView);
        PlayerDialogFrameLayout playerDialogFrameLayout2 = this.playerDialogFrameLayout;
        Intrinsics.checkNotNull(playerDialogFrameLayout2);
        playerDialogFrameLayout2.setCallback(new PlayerDialogFrameLayout.Callback() { // from class: com.seven.movie.player.mvp.ui.widget.player.LongVideoView$startSpeedUI$2
            @Override // com.seven.movie.player.mvp.p099ui.widget.PlayerDialogFrameLayout.Callback
            public final void showControlWidget() {
                LongVideoView.this.onClickUiToggle();
                LongVideoView.LongVideoActionCallBack longVideoActionCallBack2 = LongVideoView.this.getLongVideoActionCallBack();
                if (longVideoActionCallBack2 != null) {
                    longVideoActionCallBack2.showReviewCtl(true);
                }
            }
        });
        PlayerDialogFrameLayout playerDialogFrameLayout3 = this.playerDialogFrameLayout;
        Intrinsics.checkNotNull(playerDialogFrameLayout3);
        playerDialogFrameLayout3.setCanceledOnTouchOutside(true);
        PlayerDialogFrameLayout playerDialogFrameLayout4 = this.playerDialogFrameLayout;
        Intrinsics.checkNotNull(playerDialogFrameLayout4);
        playerDialogFrameLayout4.show();
    }

    public final void reviewReasonView(int i, @NotNull final AuditListener auditListener) {
        Intrinsics.checkNotNullParameter(auditListener, "auditListener");
        hideAllWidget();
        Context activityContext = getActivityContext();
        Intrinsics.checkNotNullExpressionValue(activityContext, "activityContext");
        AuditNewView auditNewView = new AuditNewView(activityContext, i);
        auditNewView.setRightOnClickListener(new AuditListener() { // from class: com.seven.movie.player.mvp.ui.widget.player.LongVideoView$reviewReasonView$1
            @Override // com.seven.movie.commonservice.dialog.service.AuditListener
            public void getAuditData(@NotNull ArrayList<Integer> types) {
                Intrinsics.checkNotNullParameter(types, "types");
                auditListener.getAuditData(types);
            }

            @Override // com.seven.movie.commonservice.dialog.service.AuditListener
            public void isSelectData(boolean z) {
                auditListener.isSelectData(z);
            }

            @Override // com.seven.movie.commonservice.dialog.service.AuditListener
            public void dismiss() {
                auditListener.dismiss();
                PlayerDialogFrameLayout playerDialogFrameLayout = LongVideoView.this.getPlayerDialogFrameLayout();
                Intrinsics.checkNotNull(playerDialogFrameLayout);
                playerDialogFrameLayout.dismissView();
            }
        });
        PlayerDialogFrameLayout playerDialogFrameLayout = this.playerDialogFrameLayout;
        Intrinsics.checkNotNull(playerDialogFrameLayout);
        playerDialogFrameLayout.setCallback(new PlayerDialogFrameLayout.Callback() { // from class: com.seven.movie.player.mvp.ui.widget.player.LongVideoView$reviewReasonView$2
            @Override // com.seven.movie.player.mvp.p099ui.widget.PlayerDialogFrameLayout.Callback
            public final void showControlWidget() {
                AuditListener.this.dismiss();
            }
        });
        PlayerDialogFrameLayout playerDialogFrameLayout2 = this.playerDialogFrameLayout;
        Intrinsics.checkNotNull(playerDialogFrameLayout2);
        playerDialogFrameLayout2.addChildFullView(auditNewView);
        PlayerDialogFrameLayout playerDialogFrameLayout3 = this.playerDialogFrameLayout;
        Intrinsics.checkNotNull(playerDialogFrameLayout3);
        playerDialogFrameLayout3.setCanceledOnTouchOutside(true);
        PlayerDialogFrameLayout playerDialogFrameLayout4 = this.playerDialogFrameLayout;
        Intrinsics.checkNotNull(playerDialogFrameLayout4);
        playerDialogFrameLayout4.show();
    }

    public final void onVideoSpeedPlay(float f, float f2, @Nullable String str) {
        super.onVideoSpeedPlay(f);
        TextView textView = this.tvSpeed;
        if (textView != null) {
            textView.setText(str);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.HVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.shuyu.gsyvideoplayer.listener.GSYMediaPlayerListener
    public void onPrepared() {
        super.onPrepared();
        boolean z = false;
        if (this.hasLoadingAnimation) {
            ImageView imageView = this.mCoverImage;
            Intrinsics.checkNotNull(imageView);
            imageView.setVisibility(0);
        } else {
            ImageView imageView2 = this.mCoverImage;
            Intrinsics.checkNotNull(imageView2);
            imageView2.setVisibility(8);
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

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.gen.p031mh.webapp_extensions.views.player.IPlayer
    protected void hideAllWidget() {
        super.hideAllWidget();
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    protected void changeUiToNormal() {
        super.changeUiToNormal();
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    protected void changeUiToPreparingShow() {
        super.changeUiToPreparingShow();
        setViewShowState(this.mTopContainer, 0);
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    protected void changeUiToPlayingBufferingShow() {
        super.changeUiToPlayingBufferingShow();
        showLoading();
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    protected void changeUiToCompleteShow() {
        super.changeUiToCompleteShow();
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer
    protected void changeUiToCompleteClear() {
        super.changeUiToCompleteClear();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    protected void touchDoubleUp(@NotNull MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        super.touchDoubleUp(e);
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    protected void changeUiToPauseShow() {
        super.changeUiToPauseShow();
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    protected void changeUiToPlayingShow() {
        super.changeUiToPlayingShow();
        if (this.hasLoadingAnimation) {
            startPlayNowAnimation();
            hiddenLoading();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    protected void changeUiToError() {
        super.changeUiToError();
        setViewShowState(this.mThumbImageViewLayout, 0);
        ToastUtils.showShort("播放失败");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.HVideoPlayer, com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.gen.p031mh.webapp_extensions.views.player.IPlayer
    public void onClickUiToggle() {
        super.onClickUiToggle();
    }

    private final void startPlayNowAnimation() {
        if (!this.isFirstLoop) {
            hiddenThumbImage();
        } else {
            AnimationUtil.doActionListener(this.mCoverImage, AnimatorUtils.ALPHA, 1.0f, 0.0f, 500, new Animator.AnimatorListener() { // from class: com.seven.movie.player.mvp.ui.widget.player.LongVideoView$startPlayNowAnimation$1
                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationCancel(@NotNull Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationRepeat(@NotNull Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationStart(@NotNull Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationEnd(@NotNull Animator animation) {
                    ImageView imageView;
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    imageView = LongVideoView.this.mCoverImage;
                    Intrinsics.checkNotNull(imageView);
                    imageView.setAlpha(1.0f);
                    LongVideoView.this.hiddenThumbImage();
                }
            });
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.HVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.shuyu.gsyvideoplayer.listener.GSYMediaPlayerListener
    public void onAutoCompletion() {
        onFinish();
    }

    @Override // com.shuyu.gsyvideoplayer.video.HVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.shuyu.gsyvideoplayer.listener.GSYMediaPlayerListener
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
                new Handler().postDelayed(new Runnable() { // from class: com.seven.movie.player.mvp.ui.widget.player.LongVideoView$onFinish$1
                    @Override // java.lang.Runnable
                    public final void run() {
                        LongVideoView.this.start();
                    }
                }, 0L);
            }
        }
    }

    public final void uiToPlayingShow() {
        super.changeUiToPlayingShow();
    }

    @Nullable
    public final String getKey() {
        return this.playTypeTag + this.TAG + this.mPlayPosition + this.mPlayTag;
    }

    @Override // com.shuyu.gsyvideoplayer.video.HVideoPlayer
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

    public final void prepare(@NotNull String playTypeTag, @Nullable String str) {
        Intrinsics.checkNotNullParameter(playTypeTag, "playTypeTag");
        this.playTypeTag = playTypeTag;
        setPlayTag(this.PLAY_TAG);
        setUp(str, true, "");
        setRotateViewAuto(false);
        setLockLand(false);
        setNeedLockFull(false);
        setShowFullAnimation(false);
        setReleaseWhenLossAudio(false);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    protected void setProgressAndTime(int i, int i2, int i3, int i4) {
        super.setProgressAndTime(i, i2, i3, i4);
        this.totalTime = i4;
        SeekBar mProgressBar = this.mProgressBar;
        Intrinsics.checkNotNullExpressionValue(mProgressBar, "mProgressBar");
        mProgressBar.setProgress(i);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(@Nullable SeekBar seekBar) {
        super.onStartTrackingTouch(seekBar);
        onVideoPause();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(@Nullable SeekBar seekBar, int i, boolean z) {
        super.onProgressChanged(seekBar, i, z);
        if (z) {
            TextView mCurrentTimeTextView = this.mCurrentTimeTextView;
            Intrinsics.checkNotNullExpressionValue(mCurrentTimeTextView, "mCurrentTimeTextView");
            mCurrentTimeTextView.setText(CommonUtil.stringForTime((this.totalTime * i) / 100));
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(@Nullable SeekBar seekBar) {
        super.onStopTrackingTouch(seekBar);
        onVideoResume(false);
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
            post(new Runnable() { // from class: com.seven.movie.player.mvp.ui.widget.player.LongVideoView$showThumbImage$1
                @Override // java.lang.Runnable
                public final void run() {
                    ImageView imageView;
                    imageView = LongVideoView.this.mCoverImage;
                    Intrinsics.checkNotNull(imageView);
                    imageView.setVisibility(0);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hiddenThumbImage() {
        if (this.hasLoadingAnimation) {
            post(new Runnable() { // from class: com.seven.movie.player.mvp.ui.widget.player.LongVideoView$hiddenThumbImage$1
                @Override // java.lang.Runnable
                public final void run() {
                    ImageView imageView;
                    imageView = LongVideoView.this.mCoverImage;
                    Intrinsics.checkNotNull(imageView);
                    imageView.setVisibility(8);
                }
            });
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    protected void showLongTouchDialog() {
        super.showLongTouchDialog();
        RoundLinearLayout rll_video_player_long_touch_container = (RoundLinearLayout) _$_findCachedViewById(C5255R.C5260id.rll_video_player_long_touch_container);
        Intrinsics.checkNotNullExpressionValue(rll_video_player_long_touch_container, "rll_video_player_long_touch_container");
        rll_video_player_long_touch_container.setVisibility(0);
        ((LottieAnimationView) _$_findCachedViewById(C5255R.C5260id.lav_video_player_long_touch)).playAnimation();
        onVideoSpeedPlay(4);
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    protected void dismissLongTouchDialog() {
        super.dismissLongTouchDialog();
        RoundLinearLayout rll_video_player_long_touch_container = (RoundLinearLayout) _$_findCachedViewById(C5255R.C5260id.rll_video_player_long_touch_container);
        Intrinsics.checkNotNullExpressionValue(rll_video_player_long_touch_container, "rll_video_player_long_touch_container");
        rll_video_player_long_touch_container.setVisibility(8);
        ((LottieAnimationView) _$_findCachedViewById(C5255R.C5260id.lav_video_player_long_touch)).cancelAnimation();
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

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer
    protected void updateStartImage() {
        View mStartButton = this.mStartButton;
        if (!(mStartButton instanceof ImageView)) {
            return;
        }
        if (mStartButton != null) {
            ImageView imageView = (ImageView) mStartButton;
            if (this.mCurrentState == 2) {
                Intrinsics.checkNotNullExpressionValue(mStartButton, "mStartButton");
                mStartButton.setSelected(true);
                imageView.setImageResource(C5255R.mipmap.player_ic_pause);
                return;
            }
            imageView.setImageResource(C5255R.mipmap.player_ic_play);
            View mStartButton2 = this.mStartButton;
            Intrinsics.checkNotNullExpressionValue(mStartButton2, "mStartButton");
            mStartButton2.setSelected(false);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.widget.ImageView");
    }

    public final void setTitle(@Nullable String str) {
        View findViewById = findViewById(C5255R.C5260id.tv_video_title);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(R.id.tv_video_title)");
        TextView textView = (TextView) findViewById;
        textView.setText(str);
        textView.setEllipsize(TextUtils.TruncateAt.MARQUEE);
        textView.setSingleLine(true);
        textView.setSelected(true);
    }

    public final void setVideoPlaySpeedType(int i) {
        VideoSpeedPlayView.videoPlaySpeedType = i;
    }
}
