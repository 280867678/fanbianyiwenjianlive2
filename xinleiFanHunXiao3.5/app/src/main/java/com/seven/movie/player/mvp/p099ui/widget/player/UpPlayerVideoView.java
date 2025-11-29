package com.seven.movie.player.mvp.p099ui.widget.player;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import androidx.core.widget.TextViewCompat;
import com.alipay.sdk.widget.C1065j;
import com.amazonaws.mobileconnectors.p024s3.transferutility.TransferTable;
import com.common.use.delayclick.HOnClickListener;
import com.jess.arms.utils.ArmsUtils;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.commonres.C4053R;
import com.seven.movie.commonres.widget.dialog.JumpDialog;
import com.seven.movie.commonres.widget.dialog.LoginDialog;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.player.C5255R;
import com.seven.movie.player.mvp.presenter.ClingDeviceCtl;
import com.shuyu.gsyvideoplayer.listener.VideoAllCallBack;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoView;
import java.util.Arrays;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0016\u0018\u00002\u00020\u0001:\u0003YZ[B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\b\u0010-\u001a\u00020.H\u0014J\u0006\u0010/\u001a\u00020.J\u0006\u0010\u0013\u001a\u00020.J\b\u00100\u001a\u00020\bH\u0002J\b\u00101\u001a\u00020\bH\u0002J\u0006\u00102\u001a\u00020.J\u0006\u00103\u001a\u00020.J\u000e\u0010\u001a\u001a\u00020.2\u0006\u00104\u001a\u00020\u0016J\u0006\u00105\u001a\u00020\u0016J\b\u00106\u001a\u00020.H\u0016J\b\u00107\u001a\u00020.H\u0016J\b\u00108\u001a\u00020.H\u0016J\b\u00109\u001a\u00020.H\u0016J\u0012\u0010:\u001a\u00020.2\b\u0010;\u001a\u0004\u0018\u00010<H\u0016J\u0012\u0010=\u001a\u00020.2\b\u0010;\u001a\u0004\u0018\u00010<H\u0016J\b\u0010>\u001a\u00020.H\u0002J\b\u0010?\u001a\u00020.H\u0016J\u0016\u0010@\u001a\u00020.2\u0006\u0010A\u001a\u00020\b2\u0006\u0010B\u001a\u00020\u0016J\u000e\u0010C\u001a\u00020.2\u0006\u0010D\u001a\u00020\u0014J\u000e\u0010E\u001a\u00020.2\u0006\u0010F\u001a\u00020'J\u0010\u0010G\u001a\u00020.2\u0006\u0010(\u001a\u00020\bH\u0016J(\u0010H\u001a\u00020.2\u0006\u0010I\u001a\u00020\b2\u0006\u0010J\u001a\u00020\b2\u0006\u0010K\u001a\u00020\b2\u0006\u0010L\u001a\u00020\bH\u0014J\u0010\u0010M\u001a\u00020.2\u0006\u0010N\u001a\u00020\bH\u0016J\u0012\u0010O\u001a\u00020.2\b\u0010P\u001a\u0004\u0018\u00010QH\u0016J\u0018\u0010R\u001a\u00020.2\u0006\u0010S\u001a\u00020\u000e2\u0006\u0010T\u001a\u00020\bH\u0014J\u0012\u0010U\u001a\u00020.2\b\u0010V\u001a\u0004\u0018\u00010QH\u0016J\b\u0010W\u001a\u00020.H\u0016J\b\u0010X\u001a\u00020.H\u0014R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0015\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0017\"\u0004\b\u001b\u0010\u0019R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020%X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010&\u001a\u0004\u0018\u00010'X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010)\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u0010\"\u0004\b+\u0010\u0012R\u000e\u0010,\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\\"}, m104d2 = {"Lcom/seven/movie/player/mvp/ui/widget/player/UpPlayerVideoView;", "Lcom/seven/movie/player/mvp/ui/widget/player/HVideoViewNew;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "dp20", "", "dp32", "dp40", "dp8", "dp92", "errorView", "Landroid/view/View;", "getErrorView", "()Landroid/view/View;", "setErrorView", "(Landroid/view/View;)V", "finishScreen", "Lcom/seven/movie/player/mvp/ui/widget/player/FinishScreenListener;", "isAutoComplete", "", "()Z", "setAutoComplete", "(Z)V", "isFree", "setFree", "ivUpPlayControl", "Landroid/widget/ImageView;", "llBuy", "Landroid/widget/LinearLayout;", "llBuyContainer", "Landroid/widget/RelativeLayout;", "modelProxy", "Lcom/seven/movie/player/mvp/ui/widget/player/IPlayerModelProxy;", "playTime", "", "playerControl", "Lcom/seven/movie/player/mvp/ui/widget/player/UpPlayerControl;", "playerModel", "resolutionView", "getResolutionView", "setResolutionView", "startUserSeek", "changeUiToError", "", "closeAds", "getBuyBtnAnimEndHeight", "getBuyBtnAnimStartHeight", "goBackPortrait", "goBackPortraitVip", "free", "isPlaying", "onAutoCompletion", "onCompletion", "onFullScreen", "onPrepared", "onStartTrackingTouch", "seekBar", "Landroid/widget/SeekBar;", "onStopTrackingTouch", "playComplete", "quiteFullScreen", "setBuyBtnMargin", "marginHeight", "isShow", "setFinishScreen", "finishString", "setPlayerControl", "control", "setPlayerModel", "setProgressAndTime", NotificationCompat.CATEGORY_PROGRESS, "secProgress", "currentTime", "totalTime", "setStateAndUi", TransferTable.COLUMN_STATE, C1065j.f695d, "title", "", "setViewShowState", "view", "visibility", "showPromotionShareDialog", "text", "showUserLoadingDialog", "updateStartImage", "ColumnModelProxyImpl", "DetailModelProxyImpl", "PlayerModelProxyImpl", "module_player_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.player.mvp.ui.widget.player.UpPlayerVideoView */
/* loaded from: classes3.dex */
public class UpPlayerVideoView extends HVideoViewNew {
    private HashMap _$_findViewCache;
    private int dp20;
    private int dp32;
    private int dp40;
    private int dp8;
    private int dp92;
    @Nullable
    private View errorView;
    private FinishScreenListener finishScreen;
    private boolean isAutoComplete;
    private boolean isFree;
    private ImageView ivUpPlayControl;
    private LinearLayout llBuy;
    private RelativeLayout llBuyContainer;
    private IPlayerModelProxy modelProxy;
    private long playTime;
    private UpPlayerControl playerControl;
    private int playerModel;
    @Nullable
    private View resolutionView;
    private boolean startUserSeek;

    private final void playComplete() {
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

    public UpPlayerVideoView(@Nullable final Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.playerModel = 2;
        this.modelProxy = new PlayerModelProxyImpl();
        this.playTime = 0L;
        this.modelProxy.initNormalState();
        ((ImageView) _$_findCachedViewById(C5255R.C5260id.iv_right_full_screen)).setOnClickListener(new HOnClickListener(1000) { // from class: com.seven.movie.player.mvp.ui.widget.player.UpPlayerVideoView.1
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(@Nullable View view) {
                UpPlayerControl upPlayerControl = UpPlayerVideoView.this.playerControl;
                if (upPlayerControl != null) {
                    upPlayerControl.fullScreen();
                }
            }
        });
        this.ivUpPlayControl = new ImageView(context);
        if (context != null) {
            this.dp20 = ArmsUtils.dip2px(context, 20.0f);
            this.dp40 = ArmsUtils.dip2px(context, 40.0f);
            this.dp32 = ArmsUtils.dip2px(context, 32.0f);
            this.dp92 = ArmsUtils.dip2px(context, 92.0f);
            this.dp8 = ArmsUtils.dip2px(context, 8.0f);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(ArmsUtils.dip2px(context, 32.0f), ArmsUtils.dip2px(context, 32.0f));
            ImageView imageView = this.ivUpPlayControl;
            if (imageView != null) {
                imageView.setSelected(false);
            }
            ImageView imageView2 = this.ivUpPlayControl;
            if (imageView2 != null) {
                imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.player.mvp.ui.widget.player.UpPlayerVideoView$$special$$inlined$let$lambda$1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View it2) {
                        if (((GSYVideoView) UpPlayerVideoView.this).mCurrentState == 6) {
                            UpPlayerVideoView.this.startPlayLogic();
                            return;
                        }
                        Intrinsics.checkNotNullExpressionValue(it2, "it");
                        if (it2.isSelected()) {
                            UpPlayerVideoView.this.onVideoPause();
                        } else {
                            UpPlayerVideoView.this.onVideoResume();
                        }
                    }
                });
            }
            layoutParams.addRule(13, -1);
            ((RelativeLayout) _$_findCachedViewById(C5255R.C5260id.layout_main)).addView(this.ivUpPlayControl, layoutParams);
        }
        this.isShowPauseAd = false;
        this.isShowAds = false;
        setVideoAllCallBack(new VideoAllCallBack() { // from class: com.seven.movie.player.mvp.ui.widget.player.UpPlayerVideoView.3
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
            public /* synthetic */ void onPlayError(String str, Object... objArr) {
                VideoAllCallBack.CC.$default$onPlayError(this, str, objArr);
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
            public void onAutoComplete(@Nullable String str, @NotNull Object... objects) {
                Intrinsics.checkNotNullParameter(objects, "objects");
                VideoAllCallBack.CC.$default$onAutoComplete(this, str, Arrays.copyOf(objects, objects.length));
                UpPlayerVideoView.this.setAutoComplete(true);
            }
        });
        this.errorView = (ImageView) _$_findCachedViewById(C5255R.C5260id.img_error);
        this.resolutionView = (TextView) _$_findCachedViewById(C5255R.C5260id.tv_player_resolution);
    }

    public /* synthetic */ UpPlayerVideoView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    public final boolean isAutoComplete() {
        return this.isAutoComplete;
    }

    public final void setAutoComplete(boolean z) {
        this.isAutoComplete = z;
    }

    @Nullable
    public final View getErrorView() {
        return this.errorView;
    }

    public final void setErrorView(@Nullable View view) {
        this.errorView = view;
    }

    @Nullable
    public final View getResolutionView() {
        return this.resolutionView;
    }

    public final void setResolutionView(@Nullable View view) {
        this.resolutionView = view;
    }

    public final boolean isFree() {
        return this.isFree;
    }

    public final void setFree(boolean z) {
        this.isFree = z;
    }

    public final void setFinishScreen(@NotNull FinishScreenListener finishString) {
        Intrinsics.checkNotNullParameter(finishString, "finishString");
        this.finishScreen = finishString;
    }

    public final void setPlayerControl(@NotNull UpPlayerControl control) {
        Intrinsics.checkNotNullParameter(control, "control");
        this.playerControl = control;
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.player.HVideoView, com.shuyu.gsyvideoplayer.video.HVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.shuyu.gsyvideoplayer.listener.GSYMediaPlayerListener
    public void onPrepared() {
        super.onPrepared();
        if (isIfCurrentIsFullscreen()) {
            ImageView imageView = this.imgClingTV;
            if (imageView != null) {
                imageView.setVisibility(0);
                return;
            }
            return;
        }
        ImageView imageView2 = this.imgClingTV;
        if (imageView2 != null) {
            imageView2.setVisibility(8);
        }
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.player.HVideoViewNew
    public void setPlayerModel(int i) {
        super.setPlayerModel(i);
        this.playerModel = i;
        this.modelProxy.initNormalState();
        this.modelProxy.updateStartImage();
        this.modelProxy.syncState();
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.player.HVideoView, com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer
    protected void updateStartImage() {
        super.updateStartImage();
        this.modelProxy.updateStartImage();
    }

    public final void closeAds() {
        updateOtherAds(8);
        RelativeLayout rlAds = this.rlAds;
        Intrinsics.checkNotNullExpressionValue(rlAds, "rlAds");
        setViewShowState(rlAds, 8);
        this.isShowPauseAd = false;
        this.isShowAds = false;
        this.otherAdsModel = false;
        this.adModel = false;
        setGSYVideoProgressListener(null);
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.player.HVideoView
    public void setTitle(@Nullable String str) {
        TextView tv_video_title = (TextView) _$_findCachedViewById(C5255R.C5260id.tv_video_title);
        Intrinsics.checkNotNullExpressionValue(tv_video_title, "tv_video_title");
        ViewGroup.LayoutParams layoutParams = tv_video_title.getLayoutParams();
        if (layoutParams != null) {
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
            if (layoutParams2 != null) {
                layoutParams2.width = -1;
            }
            if (layoutParams2 != null) {
                layoutParams2.setMargins(ArmsUtils.dip2px(this.mContext, 12.0f), 0, 0, 0);
            }
            TextView textView = (TextView) _$_findCachedViewById(C5255R.C5260id.tv_video_title);
            if (textView != null) {
                textView.setLayoutParams(layoutParams2);
            }
            TextView textView2 = (TextView) _$_findCachedViewById(C5255R.C5260id.tv_video_title);
            if (textView2 != null) {
                textView2.setMaxLines(2);
            }
            TextView textView3 = (TextView) _$_findCachedViewById(C5255R.C5260id.tv_video_title);
            if (textView3 != null) {
                textView3.setEllipsize(TextUtils.TruncateAt.END);
            }
            TextView textView4 = (TextView) _$_findCachedViewById(C5255R.C5260id.tv_video_title);
            if (textView4 != null) {
                textView4.setText(str);
            }
            TextView textView5 = (TextView) _$_findCachedViewById(C5255R.C5260id.tv_video_title);
            if (textView5 != null) {
                textView5.setSingleLine(false);
                return;
            }
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.player.HVideoView, com.seven.movie.player.mvp.p099ui.widget.player.IPlayerLifeController
    public void onFullScreen() {
        this.verticalScreen = false;
        super.onFullScreen();
        this.modelProxy.onFullScreen();
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.player.HVideoViewNew, com.seven.movie.player.mvp.p099ui.widget.player.HVideoView, com.seven.movie.player.mvp.p099ui.widget.player.IPlayerLifeController
    public void quiteFullScreen() {
        super.quiteFullScreen();
        this.modelProxy.initNormalState();
        ClingDeviceCtl clingDeviceCtl = this.mClingDeviceCtl;
        if (clingDeviceCtl != null && clingDeviceCtl.isConnectDevice()) {
            release();
            setVisibility(8);
        }
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.player.HVideoView, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public void setStateAndUi(int i) {
        super.setStateAndUi(i);
        if (getCurrentState() == 6) {
            playComplete();
        }
    }

    public final void finishScreen() {
        FinishScreenListener finishScreenListener = this.finishScreen;
        if (finishScreenListener != null) {
            finishScreenListener.finishScreen();
            this.finishScreen = null;
        }
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.player.HVideoView, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    protected void setViewShowState(@NotNull View view, int i) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.setViewShowState(view, i);
        this.modelProxy.setViewShowState(view, i);
    }

    public final void setBuyBtnMargin(int i, boolean z) {
        RelativeLayout relativeLayout = this.llBuyContainer;
        if (relativeLayout != null) {
            relativeLayout.setPadding(0, 0, isIfCurrentIsFullscreen() ? this.dp20 : this.dp8, i);
            relativeLayout.invalidate();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getBuyBtnAnimStartHeight() {
        return isIfCurrentIsFullscreen() ? this.dp32 : this.dp20;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getBuyBtnAnimEndHeight() {
        return isIfCurrentIsFullscreen() ? this.dp92 : this.dp40;
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.player.HVideoView, com.shuyu.gsyvideoplayer.video.HVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.shuyu.gsyvideoplayer.listener.GSYMediaPlayerListener
    public void onAutoCompletion() {
        super.onAutoCompletion();
        if (this.isAutoComplete) {
            setStateAndUi(6);
            this.isAutoComplete = false;
        }
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.player.HVideoView, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    protected void setProgressAndTime(int i, int i2, int i3, int i4) {
        super.setProgressAndTime(i, i2, i3, i4);
        this.playTime = i3;
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.player.HVideoView, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(@Nullable SeekBar seekBar) {
        super.onStartTrackingTouch(seekBar);
        this.startUserSeek = true;
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.player.HVideoView, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(@Nullable SeekBar seekBar) {
        super.onStopTrackingTouch(seekBar);
        this.startUserSeek = false;
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.player.HVideoView, com.shuyu.gsyvideoplayer.video.HVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.shuyu.gsyvideoplayer.listener.GSYMediaPlayerListener
    public void onCompletion() {
        UpPlayerControl upPlayerControl;
        super.onCompletion();
        if (!this.isAutoComplete) {
            SeekBar seekBar = (SeekBar) _$_findCachedViewById(C5255R.C5260id.progress);
            Intrinsics.checkNotNull(seekBar);
            if (seekBar.getProgress() != 100 && !this.startUserSeek && (upPlayerControl = this.playerControl) != null) {
                upPlayerControl.complete(this.playTime);
            }
        }
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.player.HVideoView
    public void showUserLoadingDialog() {
        boolean z = false;
        this.isShowPauseAd = false;
        if (getPlayerState() == 5) {
            z = true;
        }
        this.isPaused = z;
        super.onVideoPause();
        if (this.loginDialog == null) {
            this.loginDialog = new LoginDialog(getContext());
            this.loginDialog.setText("使用此功能，请先登录");
            this.loginDialog.setLeftOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.player.mvp.ui.widget.player.UpPlayerVideoView$showUserLoadingDialog$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    UpPlayerVideoView upPlayerVideoView = UpPlayerVideoView.this;
                    if (!upPlayerVideoView.isPaused) {
                        upPlayerVideoView.onVideoResume();
                    }
                }
            });
            this.loginDialog.setRightOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.player.mvp.ui.widget.player.UpPlayerVideoView$showUserLoadingDialog$2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    UpPlayerVideoView.this.getBackButton().callOnClick();
                    UpPlayerVideoView.this.getBackButton().postDelayed(new Runnable() { // from class: com.seven.movie.player.mvp.ui.widget.player.UpPlayerVideoView$showUserLoadingDialog$2.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            Context context;
                            Bundle bundle = new Bundle();
                            bundle.putInt("type", 1);
                            context = ((GSYVideoView) UpPlayerVideoView.this).mContext;
                            Utils.navigation(context, RouterHub.USER_NEW_LOGIN_ACTIVITY, bundle);
                        }
                    }, 400L);
                }
            });
            this.loginDialog.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.seven.movie.player.mvp.ui.widget.player.UpPlayerVideoView$showUserLoadingDialog$3
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    UpPlayerVideoView upPlayerVideoView = UpPlayerVideoView.this;
                    if (!upPlayerVideoView.isPaused) {
                        upPlayerVideoView.onVideoResume();
                    }
                }
            });
            this.loginDialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.seven.movie.player.mvp.ui.widget.player.UpPlayerVideoView$showUserLoadingDialog$4
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    UpPlayerVideoView.this.isShowPauseAd = false;
                }
            });
        }
        this.loginDialog.show();
    }

    public final void isFree(boolean z) {
        this.isFree = z;
        RelativeLayout relativeLayout = this.llBuyContainer;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(this.isFree ? 0 : 8);
        }
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.player.HVideoView, com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    protected void changeUiToError() {
        super.changeUiToError();
        this.modelProxy.changeUiToError();
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.player.HVideoView
    public void showPromotionShareDialog(@Nullable String str) {
        this.isShowPauseAd = false;
        this.isPaused = getPlayerState() == 5;
        super.onVideoPause();
        if (this.jumpDialog == null) {
            this.jumpDialog = new JumpDialog(getContext(), true, false);
            this.jumpDialog.setRightText("立即分享");
            this.jumpDialog.onCancelClickListener(new View.OnClickListener() { // from class: com.seven.movie.player.mvp.ui.widget.player.UpPlayerVideoView$showPromotionShareDialog$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    UpPlayerVideoView upPlayerVideoView = UpPlayerVideoView.this;
                    if (!upPlayerVideoView.isPaused) {
                        upPlayerVideoView.onVideoResume();
                    }
                }
            });
            this.jumpDialog.onConfirmClickListener(UpPlayerVideoView$showPromotionShareDialog$2.INSTANCE);
            this.jumpDialog.onTipCliclistener(null, ChannelInfoMgr.getPaySwitch(), UpPlayerVideoView$showPromotionShareDialog$3.INSTANCE);
            this.jumpDialog.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.seven.movie.player.mvp.ui.widget.player.UpPlayerVideoView$showPromotionShareDialog$4
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    UpPlayerVideoView upPlayerVideoView = UpPlayerVideoView.this;
                    if (!upPlayerVideoView.isPaused) {
                        upPlayerVideoView.onVideoResume();
                    }
                }
            });
            this.jumpDialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.seven.movie.player.mvp.ui.widget.player.UpPlayerVideoView$showPromotionShareDialog$5
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    UpPlayerVideoView.this.isShowPauseAd = false;
                }
            });
        }
        this.jumpDialog.setOnlyContent(str);
        this.jumpDialog.show();
    }

    public final void goBackPortraitVip() {
        if (this.mLockCurScreen) {
            lockTouchLogic();
        }
        getBackButton().callOnClick();
        getBackButton().postDelayed(UpPlayerVideoView$goBackPortraitVip$1.INSTANCE, 400L);
    }

    public final void goBackPortrait() {
        if (this.mLockCurScreen) {
            lockTouchLogic();
        }
        getBackButton().callOnClick();
    }

    public final boolean isPlaying() {
        int i = this.mCurrentState;
        return i == 1 || i == 2 || i == 3;
    }

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\b\u0010\u0007\u001a\u00020\u0001H\u0002J\b\u0010\b\u001a\u00020\u0006H\u0016J\b\u0010\t\u001a\u00020\u0006H\u0016J\u0018\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u0006H\u0016J\b\u0010\u0010\u001a\u00020\u0006H\u0016R\u000e\u0010\u0003\u001a\u00020\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0001X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, m104d2 = {"Lcom/seven/movie/player/mvp/ui/widget/player/UpPlayerVideoView$PlayerModelProxyImpl;", "Lcom/seven/movie/player/mvp/ui/widget/player/IPlayerModelProxy;", "(Lcom/seven/movie/player/mvp/ui/widget/player/UpPlayerVideoView;)V", "columnModel", "detailModel", "changeUiToError", "", "getProxy", "initNormalState", "onFullScreen", "setViewShowState", "view", "Landroid/view/View;", "visibility", "", "syncState", "updateStartImage", "module_player_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* renamed from: com.seven.movie.player.mvp.ui.widget.player.UpPlayerVideoView$PlayerModelProxyImpl */
    /* loaded from: classes3.dex */
    public final class PlayerModelProxyImpl implements IPlayerModelProxy {
        private IPlayerModelProxy columnModel;
        private IPlayerModelProxy detailModel;

        public PlayerModelProxyImpl() {
            this.detailModel = new DetailModelProxyImpl();
            this.columnModel = new ColumnModelProxyImpl();
        }

        private final IPlayerModelProxy getProxy() {
            int i = UpPlayerVideoView.this.playerModel;
            if (i == 1) {
                return this.detailModel;
            }
            if (i != 2) {
                return this.columnModel;
            }
            return this.columnModel;
        }

        @Override // com.seven.movie.player.mvp.p099ui.widget.player.IPlayerModelProxy
        public void initNormalState() {
            getProxy().initNormalState();
        }

        @Override // com.seven.movie.player.mvp.p099ui.widget.player.IPlayerModelProxy
        public void onFullScreen() {
            getProxy().onFullScreen();
        }

        @Override // com.seven.movie.player.mvp.p099ui.widget.player.IPlayerModelProxy
        public void setViewShowState(@NotNull View view, int i) {
            Intrinsics.checkNotNullParameter(view, "view");
            getProxy().setViewShowState(view, i);
        }

        @Override // com.seven.movie.player.mvp.p099ui.widget.player.IPlayerModelProxy
        public void changeUiToError() {
            getProxy().changeUiToError();
        }

        @Override // com.seven.movie.player.mvp.p099ui.widget.player.IPlayerModelProxy
        public void updateStartImage() {
            getProxy().updateStartImage();
        }

        @Override // com.seven.movie.player.mvp.p099ui.widget.player.IPlayerModelProxy
        public void syncState() {
            getProxy().syncState();
        }
    }

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\b\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\u0006\u001a\u00020\u0004H\u0016J\u0018\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\u0004H\u0016J\b\u0010\r\u001a\u00020\u0004H\u0016¨\u0006\u000e"}, m104d2 = {"Lcom/seven/movie/player/mvp/ui/widget/player/UpPlayerVideoView$DetailModelProxyImpl;", "Lcom/seven/movie/player/mvp/ui/widget/player/IPlayerModelProxy;", "(Lcom/seven/movie/player/mvp/ui/widget/player/UpPlayerVideoView;)V", "changeUiToError", "", "initNormalState", "onFullScreen", "setViewShowState", "view", "Landroid/view/View;", "visibility", "", "syncState", "updateStartImage", "module_player_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* renamed from: com.seven.movie.player.mvp.ui.widget.player.UpPlayerVideoView$DetailModelProxyImpl */
    /* loaded from: classes3.dex */
    public final class DetailModelProxyImpl implements IPlayerModelProxy {
        public DetailModelProxyImpl() {
        }

        @Override // com.seven.movie.player.mvp.p099ui.widget.player.IPlayerModelProxy
        public void initNormalState() {
            UpPlayerVideoView upPlayerVideoView = UpPlayerVideoView.this;
            boolean z = true;
            upPlayerVideoView.isShowPauseAd = true;
            upPlayerVideoView.isShowAds = true;
            upPlayerVideoView.enableLongClick();
            RelativeLayout relativeLayout = (RelativeLayout) UpPlayerVideoView.this._$_findCachedViewById(C5255R.C5260id.rl_bottom_menu);
            if (relativeLayout != null) {
                relativeLayout.setVisibility(0);
            }
            LinearLayout linearLayout = (LinearLayout) UpPlayerVideoView.this._$_findCachedViewById(C5255R.C5260id.title_layout);
            if (linearLayout != null) {
                linearLayout.setVisibility(8);
            }
            ImageView imageView = (ImageView) UpPlayerVideoView.this._$_findCachedViewById(C5255R.C5260id.back);
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            TextView textView = (TextView) UpPlayerVideoView.this._$_findCachedViewById(C5255R.C5260id.tv_video_network);
            if (textView != null) {
                textView.setVisibility(0);
            }
            LinearLayout linearLayout2 = (LinearLayout) UpPlayerVideoView.this._$_findCachedViewById(C5255R.C5260id.ll_right_info);
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(0);
            }
            ImageView imageView2 = (ImageView) UpPlayerVideoView.this._$_findCachedViewById(C5255R.C5260id.img_error);
            if (imageView2 != null) {
                imageView2.setVisibility(0);
            }
            ImageView imageView3 = (ImageView) UpPlayerVideoView.this._$_findCachedViewById(C5255R.C5260id.iv_right_full_screen);
            if (imageView3 != null) {
                imageView3.setVisibility(8);
            }
            ImageView imageView4 = UpPlayerVideoView.this.ivUpPlayControl;
            if (imageView4 != null) {
                imageView4.setVisibility(8);
            }
            if (UpPlayerVideoView.this.llBuyContainer == null) {
                UpPlayerVideoView upPlayerVideoView2 = UpPlayerVideoView.this;
                upPlayerVideoView2.llBuyContainer = new RelativeLayout(upPlayerVideoView2.getContext());
                LinearLayout layout_top = (LinearLayout) UpPlayerVideoView.this._$_findCachedViewById(C5255R.C5260id.layout_top);
                Intrinsics.checkNotNullExpressionValue(layout_top, "layout_top");
                if (layout_top.getVisibility() != 0) {
                    z = false;
                }
                RelativeLayout relativeLayout2 = UpPlayerVideoView.this.llBuyContainer;
                if (relativeLayout2 != null) {
                    relativeLayout2.setPadding(0, 0, UpPlayerVideoView.this.dp8, z ? UpPlayerVideoView.this.dp40 : UpPlayerVideoView.this.dp20);
                }
                UpPlayerVideoView upPlayerVideoView3 = UpPlayerVideoView.this;
                upPlayerVideoView3.llBuy = new LinearLayout(upPlayerVideoView3.getContext());
                LinearLayout linearLayout3 = UpPlayerVideoView.this.llBuy;
                if (linearLayout3 != null) {
                    linearLayout3.setGravity(17);
                }
                LinearLayout linearLayout4 = UpPlayerVideoView.this.llBuy;
                if (linearLayout4 != null) {
                    linearLayout4.setBackgroundResource(C5255R.C5259drawable.buy_complete_bg);
                }
                ImageView imageView5 = new ImageView(UpPlayerVideoView.this.getContext());
                imageView5.setImageResource(C5255R.mipmap.iv_icon_complete_buy);
                LinearLayout linearLayout5 = UpPlayerVideoView.this.llBuy;
                if (linearLayout5 != null) {
                    linearLayout5.addView(imageView5);
                }
                TextView textView2 = new TextView(UpPlayerVideoView.this.getContext());
                TextViewCompat.setTextAppearance(textView2, C4053R.C4061style.text_theme2_14_bold);
                textView2.setGravity(17);
                textView2.setText("购买完整版");
                textView2.setPadding(ArmsUtils.dip2px(UpPlayerVideoView.this.getContext(), 6.0f), 0, 0, 0);
                LinearLayout linearLayout6 = UpPlayerVideoView.this.llBuy;
                if (linearLayout6 != null) {
                    linearLayout6.addView(textView2);
                }
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(ArmsUtils.dip2px(UpPlayerVideoView.this.getContext(), 116.0f), ArmsUtils.dip2px(UpPlayerVideoView.this.getContext(), 28.0f));
                RelativeLayout relativeLayout3 = UpPlayerVideoView.this.llBuyContainer;
                if (relativeLayout3 != null) {
                    relativeLayout3.addView(UpPlayerVideoView.this.llBuy, layoutParams);
                }
                RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
                layoutParams2.addRule(11, -1);
                layoutParams2.addRule(12, -1);
                ((RelativeLayout) UpPlayerVideoView.this._$_findCachedViewById(C5255R.C5260id.layout_main)).addView(UpPlayerVideoView.this.llBuyContainer, layoutParams2);
                LinearLayout linearLayout7 = UpPlayerVideoView.this.llBuy;
                if (linearLayout7 != null) {
                    linearLayout7.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.player.mvp.ui.widget.player.UpPlayerVideoView$DetailModelProxyImpl$initNormalState$2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            UpPlayerControl upPlayerControl = UpPlayerVideoView.this.playerControl;
                            if (upPlayerControl != null) {
                                upPlayerControl.buyComplete();
                            }
                        }
                    });
                }
            }
            ImageView img_error = (ImageView) UpPlayerVideoView.this._$_findCachedViewById(C5255R.C5260id.img_error);
            Intrinsics.checkNotNullExpressionValue(img_error, "img_error");
            img_error.setVisibility(0);
            ImageView img_share = (ImageView) UpPlayerVideoView.this._$_findCachedViewById(C5255R.C5260id.img_share);
            Intrinsics.checkNotNullExpressionValue(img_share, "img_share");
            img_share.setVisibility(0);
            RelativeLayout relativeLayout4 = UpPlayerVideoView.this.llBuyContainer;
            if (relativeLayout4 != null) {
                relativeLayout4.setVisibility(8);
            }
            ImageView imageView6 = UpPlayerVideoView.this.imgClingTV;
            if (imageView6 != null) {
                imageView6.setVisibility(0);
            }
        }

        @Override // com.seven.movie.player.mvp.p099ui.widget.player.IPlayerModelProxy
        public void onFullScreen() {
            RelativeLayout relativeLayout = (RelativeLayout) UpPlayerVideoView.this._$_findCachedViewById(C5255R.C5260id.rl_bottom_menu);
            if (relativeLayout != null) {
                relativeLayout.setVisibility(0);
            }
            ImageView imageView = (ImageView) UpPlayerVideoView.this._$_findCachedViewById(C5255R.C5260id.back);
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            TextView textView = (TextView) UpPlayerVideoView.this._$_findCachedViewById(C5255R.C5260id.tv_video_network);
            if (textView != null) {
                textView.setVisibility(0);
            }
            LinearLayout linearLayout = (LinearLayout) UpPlayerVideoView.this._$_findCachedViewById(C5255R.C5260id.ll_right_info);
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
            }
            ImageView imageView2 = (ImageView) UpPlayerVideoView.this._$_findCachedViewById(C5255R.C5260id.img_error);
            if (imageView2 != null) {
                imageView2.setVisibility(0);
            }
            ImageView iv_right_full_screen = (ImageView) UpPlayerVideoView.this._$_findCachedViewById(C5255R.C5260id.iv_right_full_screen);
            Intrinsics.checkNotNullExpressionValue(iv_right_full_screen, "iv_right_full_screen");
            iv_right_full_screen.setVisibility(8);
            ImageView img_error = (ImageView) UpPlayerVideoView.this._$_findCachedViewById(C5255R.C5260id.img_error);
            Intrinsics.checkNotNullExpressionValue(img_error, "img_error");
            img_error.setVisibility(8);
            ImageView img_share = (ImageView) UpPlayerVideoView.this._$_findCachedViewById(C5255R.C5260id.img_share);
            Intrinsics.checkNotNullExpressionValue(img_share, "img_share");
            img_share.setVisibility(0);
            ImageView imageView3 = UpPlayerVideoView.this.ivUpPlayControl;
            if (imageView3 != null) {
                imageView3.setVisibility(8);
            }
            ImageView imageView4 = UpPlayerVideoView.this.imgClingTV;
            if (imageView4 != null) {
                imageView4.setVisibility(0);
            }
        }

        @Override // com.seven.movie.player.mvp.p099ui.widget.player.IPlayerModelProxy
        public void setViewShowState(@NotNull View view, int i) {
            Intrinsics.checkNotNullParameter(view, "view");
            ImageView imageView = UpPlayerVideoView.this.ivUpPlayControl;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
        }

        @Override // com.seven.movie.player.mvp.p099ui.widget.player.IPlayerModelProxy
        public void changeUiToError() {
            View findViewById = UpPlayerVideoView.this.findViewById(C5255R.C5260id.iv_back);
            Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById<View>(R.id.iv_back)");
            findViewById.setVisibility(0);
            RelativeLayout relativeLayout = UpPlayerVideoView.this.llBuyContainer;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(8);
            }
        }

        @Override // com.seven.movie.player.mvp.p099ui.widget.player.IPlayerModelProxy
        public void updateStartImage() {
            if (((GSYVideoView) UpPlayerVideoView.this).mCurrentState == 6) {
                View view = ((GSYVideoControlView) UpPlayerVideoView.this).mStartButton;
                if (view != null) {
                    ImageView imageView = (ImageView) view;
                    if (imageView != null) {
                        imageView.setImageResource(C5255R.mipmap.home_lv_ic_play);
                        return;
                    }
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type android.widget.ImageView");
            }
        }

        @Override // com.seven.movie.player.mvp.p099ui.widget.player.IPlayerModelProxy
        public void syncState() {
            UpPlayerVideoView.this.hideAllWidget();
        }
    }

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\b\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\u0006\u001a\u00020\u0004H\u0016J\u0018\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\u0004H\u0016J\b\u0010\r\u001a\u00020\u0004H\u0016¨\u0006\u000e"}, m104d2 = {"Lcom/seven/movie/player/mvp/ui/widget/player/UpPlayerVideoView$ColumnModelProxyImpl;", "Lcom/seven/movie/player/mvp/ui/widget/player/IPlayerModelProxy;", "(Lcom/seven/movie/player/mvp/ui/widget/player/UpPlayerVideoView;)V", "changeUiToError", "", "initNormalState", "onFullScreen", "setViewShowState", "view", "Landroid/view/View;", "visibility", "", "syncState", "updateStartImage", "module_player_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* renamed from: com.seven.movie.player.mvp.ui.widget.player.UpPlayerVideoView$ColumnModelProxyImpl */
    /* loaded from: classes3.dex */
    public final class ColumnModelProxyImpl implements IPlayerModelProxy {
        public ColumnModelProxyImpl() {
        }

        @Override // com.seven.movie.player.mvp.p099ui.widget.player.IPlayerModelProxy
        public void initNormalState() {
            UpPlayerVideoView upPlayerVideoView = UpPlayerVideoView.this;
            int i = 0;
            upPlayerVideoView.isShowPauseAd = false;
            upPlayerVideoView.isShowAds = false;
            upPlayerVideoView.disableLongClick();
            RelativeLayout relativeLayout = (RelativeLayout) UpPlayerVideoView.this._$_findCachedViewById(C5255R.C5260id.rl_bottom_menu);
            if (relativeLayout != null) {
                relativeLayout.setVisibility(8);
            }
            LinearLayout linearLayout = (LinearLayout) UpPlayerVideoView.this._$_findCachedViewById(C5255R.C5260id.title_layout);
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
            }
            ImageView imageView = (ImageView) UpPlayerVideoView.this._$_findCachedViewById(C5255R.C5260id.back);
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            TextView textView = (TextView) UpPlayerVideoView.this._$_findCachedViewById(C5255R.C5260id.tv_video_network);
            if (textView != null) {
                textView.setVisibility(8);
            }
            LinearLayout linearLayout2 = (LinearLayout) UpPlayerVideoView.this._$_findCachedViewById(C5255R.C5260id.ll_right_info);
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(0);
            }
            ImageView imageView2 = (ImageView) UpPlayerVideoView.this._$_findCachedViewById(C5255R.C5260id.img_error);
            if (imageView2 != null) {
                imageView2.setVisibility(8);
            }
            ImageView imageView3 = (ImageView) UpPlayerVideoView.this._$_findCachedViewById(C5255R.C5260id.iv_right_full_screen);
            if (imageView3 != null) {
                imageView3.setVisibility(0);
            }
            ImageView imageView4 = (ImageView) UpPlayerVideoView.this._$_findCachedViewById(C5255R.C5260id.iv_right_full_screen);
            if (imageView4 != null) {
                imageView4.setImageResource(C4053R.mipmap.home_lv_ic_fullscreen);
            }
            ImageView imageView5 = UpPlayerVideoView.this.ivUpPlayControl;
            if (imageView5 != null) {
                View findViewById = UpPlayerVideoView.this.findViewById(C5255R.C5260id.layout_top);
                Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById<View>(R.id.layout_top)");
                imageView5.setVisibility(findViewById.getVisibility());
            }
            if (UpPlayerVideoView.this.llBuyContainer == null) {
                UpPlayerVideoView upPlayerVideoView2 = UpPlayerVideoView.this;
                upPlayerVideoView2.llBuyContainer = new RelativeLayout(upPlayerVideoView2.getContext());
                LinearLayout layout_top = (LinearLayout) UpPlayerVideoView.this._$_findCachedViewById(C5255R.C5260id.layout_top);
                Intrinsics.checkNotNullExpressionValue(layout_top, "layout_top");
                boolean z = layout_top.getVisibility() == 0;
                RelativeLayout relativeLayout2 = UpPlayerVideoView.this.llBuyContainer;
                if (relativeLayout2 != null) {
                    relativeLayout2.setPadding(0, 0, UpPlayerVideoView.this.dp8, z ? UpPlayerVideoView.this.dp40 : UpPlayerVideoView.this.dp20);
                }
                UpPlayerVideoView upPlayerVideoView3 = UpPlayerVideoView.this;
                upPlayerVideoView3.llBuy = new LinearLayout(upPlayerVideoView3.getContext());
                LinearLayout linearLayout3 = UpPlayerVideoView.this.llBuy;
                if (linearLayout3 != null) {
                    linearLayout3.setGravity(17);
                }
                LinearLayout linearLayout4 = UpPlayerVideoView.this.llBuy;
                if (linearLayout4 != null) {
                    linearLayout4.setBackgroundResource(C5255R.C5259drawable.buy_complete_bg);
                }
                ImageView imageView6 = new ImageView(UpPlayerVideoView.this.getContext());
                imageView6.setImageResource(C5255R.mipmap.iv_icon_complete_buy);
                LinearLayout linearLayout5 = UpPlayerVideoView.this.llBuy;
                if (linearLayout5 != null) {
                    linearLayout5.addView(imageView6);
                }
                TextView textView2 = new TextView(UpPlayerVideoView.this.getContext());
                TextViewCompat.setTextAppearance(textView2, C4053R.C4061style.text_theme2_14_bold);
                textView2.setGravity(17);
                textView2.setText("购买完整版");
                textView2.setPadding(ArmsUtils.dip2px(UpPlayerVideoView.this.getContext(), 6.0f), 0, 0, 0);
                LinearLayout linearLayout6 = UpPlayerVideoView.this.llBuy;
                if (linearLayout6 != null) {
                    linearLayout6.addView(textView2);
                }
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(ArmsUtils.dip2px(UpPlayerVideoView.this.getContext(), 116.0f), ArmsUtils.dip2px(UpPlayerVideoView.this.getContext(), 28.0f));
                RelativeLayout relativeLayout3 = UpPlayerVideoView.this.llBuyContainer;
                if (relativeLayout3 != null) {
                    relativeLayout3.addView(UpPlayerVideoView.this.llBuy, layoutParams);
                }
                RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
                layoutParams2.addRule(11, -1);
                layoutParams2.addRule(12, -1);
                ((RelativeLayout) UpPlayerVideoView.this._$_findCachedViewById(C5255R.C5260id.layout_main)).addView(UpPlayerVideoView.this.llBuyContainer, layoutParams2);
                LinearLayout linearLayout7 = UpPlayerVideoView.this.llBuy;
                if (linearLayout7 != null) {
                    linearLayout7.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.player.mvp.ui.widget.player.UpPlayerVideoView$ColumnModelProxyImpl$initNormalState$2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            UpPlayerControl upPlayerControl = UpPlayerVideoView.this.playerControl;
                            if (upPlayerControl != null) {
                                upPlayerControl.buyComplete();
                            }
                        }
                    });
                }
            }
            UpPlayerVideoView upPlayerVideoView4 = UpPlayerVideoView.this;
            upPlayerVideoView4.setBuyBtnMargin(upPlayerVideoView4.dp40, true);
            RelativeLayout relativeLayout4 = UpPlayerVideoView.this.llBuyContainer;
            if (relativeLayout4 != null) {
                if (!UpPlayerVideoView.this.isFree()) {
                    i = 8;
                }
                relativeLayout4.setVisibility(i);
            }
            ImageView img_error = (ImageView) UpPlayerVideoView.this._$_findCachedViewById(C5255R.C5260id.img_error);
            Intrinsics.checkNotNullExpressionValue(img_error, "img_error");
            img_error.setVisibility(8);
            ImageView img_share = (ImageView) UpPlayerVideoView.this._$_findCachedViewById(C5255R.C5260id.img_share);
            Intrinsics.checkNotNullExpressionValue(img_share, "img_share");
            img_share.setVisibility(8);
            ImageView imageView7 = UpPlayerVideoView.this.imgClingTV;
            if (imageView7 != null) {
                imageView7.setVisibility(8);
            }
        }

        @Override // com.seven.movie.player.mvp.p099ui.widget.player.IPlayerModelProxy
        public void onFullScreen() {
            RelativeLayout relativeLayout = (RelativeLayout) UpPlayerVideoView.this._$_findCachedViewById(C5255R.C5260id.rl_bottom_menu);
            boolean z = false;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(0);
            }
            ImageView imageView = (ImageView) UpPlayerVideoView.this._$_findCachedViewById(C5255R.C5260id.back);
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            TextView textView = (TextView) UpPlayerVideoView.this._$_findCachedViewById(C5255R.C5260id.tv_video_network);
            if (textView != null) {
                textView.setVisibility(0);
            }
            LinearLayout linearLayout = (LinearLayout) UpPlayerVideoView.this._$_findCachedViewById(C5255R.C5260id.ll_right_info);
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
            }
            ImageView imageView2 = (ImageView) UpPlayerVideoView.this._$_findCachedViewById(C5255R.C5260id.img_error);
            if (imageView2 != null) {
                imageView2.setVisibility(0);
            }
            ImageView iv_right_full_screen = (ImageView) UpPlayerVideoView.this._$_findCachedViewById(C5255R.C5260id.iv_right_full_screen);
            Intrinsics.checkNotNullExpressionValue(iv_right_full_screen, "iv_right_full_screen");
            iv_right_full_screen.setVisibility(8);
            ImageView img_error = (ImageView) UpPlayerVideoView.this._$_findCachedViewById(C5255R.C5260id.img_error);
            Intrinsics.checkNotNullExpressionValue(img_error, "img_error");
            img_error.setVisibility(0);
            ImageView img_share = (ImageView) UpPlayerVideoView.this._$_findCachedViewById(C5255R.C5260id.img_share);
            Intrinsics.checkNotNullExpressionValue(img_share, "img_share");
            img_share.setVisibility(8);
            ImageView imageView3 = UpPlayerVideoView.this.ivUpPlayControl;
            if (imageView3 != null) {
                imageView3.setVisibility(8);
            }
            ImageView imageView4 = UpPlayerVideoView.this.imgClingTV;
            if (imageView4 != null) {
                imageView4.setVisibility(0);
            }
            LinearLayout layout_top = (LinearLayout) UpPlayerVideoView.this._$_findCachedViewById(C5255R.C5260id.layout_top);
            Intrinsics.checkNotNullExpressionValue(layout_top, "layout_top");
            if (layout_top.getVisibility() == 0) {
                z = true;
            }
            UpPlayerVideoView upPlayerVideoView = UpPlayerVideoView.this;
            upPlayerVideoView.setBuyBtnMargin(z ? upPlayerVideoView.dp92 : upPlayerVideoView.dp32, z);
        }

        @Override // com.seven.movie.player.mvp.p099ui.widget.player.IPlayerModelProxy
        public void setViewShowState(@NotNull View view, int i) {
            ImageView imageView;
            ImageView imageView2;
            Intrinsics.checkNotNullParameter(view, "view");
            if (view.getId() != C5255R.C5260id.layout_top) {
                return;
            }
            if (i == 0) {
                if (!UpPlayerVideoView.this.isIfCurrentIsFullscreen() && (imageView2 = UpPlayerVideoView.this.ivUpPlayControl) != null) {
                    imageView2.setVisibility(0);
                }
                UpPlayerVideoView upPlayerVideoView = UpPlayerVideoView.this;
                upPlayerVideoView.setBuyBtnMargin(upPlayerVideoView.getBuyBtnAnimEndHeight(), true);
                return;
            }
            if (!UpPlayerVideoView.this.isIfCurrentIsFullscreen() && (imageView = UpPlayerVideoView.this.ivUpPlayControl) != null) {
                imageView.setVisibility(8);
            }
            UpPlayerVideoView upPlayerVideoView2 = UpPlayerVideoView.this;
            upPlayerVideoView2.setBuyBtnMargin(upPlayerVideoView2.getBuyBtnAnimStartHeight(), false);
        }

        @Override // com.seven.movie.player.mvp.p099ui.widget.player.IPlayerModelProxy
        public void changeUiToError() {
            View findViewById = UpPlayerVideoView.this.findViewById(C5255R.C5260id.iv_back);
            Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById<View>(R.id.iv_back)");
            findViewById.setVisibility(8);
            RelativeLayout relativeLayout = UpPlayerVideoView.this.llBuyContainer;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(8);
            }
        }

        @Override // com.seven.movie.player.mvp.p099ui.widget.player.IPlayerModelProxy
        public void updateStartImage() {
            int i = ((GSYVideoView) UpPlayerVideoView.this).mCurrentState;
            if (i == 2) {
                ImageView imageView = UpPlayerVideoView.this.ivUpPlayControl;
                if (imageView != null) {
                    imageView.setImageResource(C5255R.mipmap.home_lv_ic_pause);
                }
                ImageView imageView2 = UpPlayerVideoView.this.ivUpPlayControl;
                if (imageView2 != null) {
                    imageView2.setSelected(true);
                }
            } else if (i != 6) {
                ImageView imageView3 = UpPlayerVideoView.this.ivUpPlayControl;
                if (imageView3 != null) {
                    imageView3.setImageResource(C5255R.mipmap.home_lv_ic_play);
                }
                ImageView imageView4 = UpPlayerVideoView.this.ivUpPlayControl;
                if (imageView4 != null) {
                    imageView4.setSelected(false);
                }
            } else {
                View view = ((GSYVideoControlView) UpPlayerVideoView.this).mStartButton;
                if (view != null) {
                    ImageView imageView5 = (ImageView) view;
                    if (imageView5 != null) {
                        imageView5.setImageResource(C5255R.mipmap.player_ic_replay);
                    }
                    ImageView imageView6 = UpPlayerVideoView.this.ivUpPlayControl;
                    if (imageView6 != null) {
                        imageView6.setImageResource(C5255R.mipmap.home_lv_ic_replay);
                        return;
                    }
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type android.widget.ImageView");
            }
        }

        @Override // com.seven.movie.player.mvp.p099ui.widget.player.IPlayerModelProxy
        public void syncState() {
            UpPlayerVideoView.this.hideAllWidget();
        }
    }
}
