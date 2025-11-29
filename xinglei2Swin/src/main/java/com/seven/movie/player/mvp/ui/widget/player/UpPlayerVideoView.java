package com.seven.movie.player.mvp.ui.widget.player;

import android.content.Context;
import android.text.TextUtils.TruncateAt;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import com.jess.arms.utils.ArmsUtils;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.commonres.widget.dialog.JumpDialog;
import com.seven.movie.commonres.widget.dialog.LoginDialog;
import com.seven.movie.player.R;
import com.seven.movie.player.mvp.presenter.ClingDeviceCtl;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0016\u0018\u00002\u00020\u0001:\u0003YZ[B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\b\u0010-\u001a\u00020.H\u0014J\u0006\u0010/\u001a\u00020.J\u0006\u0010\u0013\u001a\u00020.J\b\u00100\u001a\u00020\bH\u0002J\b\u00101\u001a\u00020\bH\u0002J\u0006\u00102\u001a\u00020.J\u0006\u00103\u001a\u00020.J\u000e\u0010\u001a\u001a\u00020.2\u0006\u00104\u001a\u00020\u0016J\u0006\u00105\u001a\u00020\u0016J\b\u00106\u001a\u00020.H\u0016J\b\u00107\u001a\u00020.H\u0016J\b\u00108\u001a\u00020.H\u0016J\b\u00109\u001a\u00020.H\u0016J\u0012\u0010:\u001a\u00020.2\b\u0010;\u001a\u0004\u0018\u00010<H\u0016J\u0012\u0010=\u001a\u00020.2\b\u0010;\u001a\u0004\u0018\u00010<H\u0016J\b\u0010>\u001a\u00020.H\u0002J\b\u0010?\u001a\u00020.H\u0016J\u0016\u0010@\u001a\u00020.2\u0006\u0010A\u001a\u00020\b2\u0006\u0010B\u001a\u00020\u0016J\u000e\u0010C\u001a\u00020.2\u0006\u0010D\u001a\u00020\u0014J\u000e\u0010E\u001a\u00020.2\u0006\u0010F\u001a\u00020'J\u0010\u0010G\u001a\u00020.2\u0006\u0010(\u001a\u00020\bH\u0016J(\u0010H\u001a\u00020.2\u0006\u0010I\u001a\u00020\b2\u0006\u0010J\u001a\u00020\b2\u0006\u0010K\u001a\u00020\b2\u0006\u0010L\u001a\u00020\bH\u0014J\u0010\u0010M\u001a\u00020.2\u0006\u0010N\u001a\u00020\bH\u0016J\u0012\u0010O\u001a\u00020.2\b\u0010P\u001a\u0004\u0018\u00010QH\u0016J\u0018\u0010R\u001a\u00020.2\u0006\u0010S\u001a\u00020\u000e2\u0006\u0010T\u001a\u00020\bH\u0014J\u0012\u0010U\u001a\u00020.2\b\u0010V\u001a\u0004\u0018\u00010QH\u0016J\b\u0010W\u001a\u00020.H\u0016J\b\u0010X\u001a\u00020.H\u0014R\u000e\u0010\u0007\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0015\u001a\u00020\u0016X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\u00020\u0016X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0017\"\u0004\b\u001b\u0010\u0019R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u0004\u0018\u00010!X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020%X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010&\u001a\u0004\u0018\u00010'X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u001c\u0010)\u001a\u0004\u0018\u00010\u000eX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u0010\"\u0004\b+\u0010\u0012R\u000e\u0010,\u001a\u00020\u0016X\u000e¢\u0006\u0002\n\u0000¨\u0006\\"}, d2 = {"Lcom/seven/movie/player/mvp/ui/widget/player/UpPlayerVideoView;", "Lcom/seven/movie/player/mvp/ui/widget/player/HVideoViewNew;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "dp20", "", "dp32", "dp40", "dp8", "dp92", "errorView", "Landroid/view/View;", "getErrorView", "()Landroid/view/View;", "setErrorView", "(Landroid/view/View;)V", "finishScreen", "Lcom/seven/movie/player/mvp/ui/widget/player/FinishScreenListener;", "isAutoComplete", "", "()Z", "setAutoComplete", "(Z)V", "isFree", "setFree", "ivUpPlayControl", "Landroid/widget/ImageView;", "llBuy", "Landroid/widget/LinearLayout;", "llBuyContainer", "Landroid/widget/RelativeLayout;", "modelProxy", "Lcom/seven/movie/player/mvp/ui/widget/player/IPlayerModelProxy;", "playTime", "", "playerControl", "Lcom/seven/movie/player/mvp/ui/widget/player/UpPlayerControl;", "playerModel", "resolutionView", "getResolutionView", "setResolutionView", "startUserSeek", "changeUiToError", "", "closeAds", "getBuyBtnAnimEndHeight", "getBuyBtnAnimStartHeight", "goBackPortrait", "goBackPortraitVip", "free", "isPlaying", "onAutoCompletion", "onCompletion", "onFullScreen", "onPrepared", "onStartTrackingTouch", "seekBar", "Landroid/widget/SeekBar;", "onStopTrackingTouch", "playComplete", "quiteFullScreen", "setBuyBtnMargin", "marginHeight", "isShow", "setFinishScreen", "finishString", "setPlayerControl", "control", "setPlayerModel", "setProgressAndTime", "progress", "secProgress", "currentTime", "totalTime", "setStateAndUi", "state", "setTitle", "title", "", "setViewShowState", "view", "visibility", "showPromotionShareDialog", "text", "showUserLoadingDialog", "updateStartImage", "ColumnModelProxyImpl", "DetailModelProxyImpl", "PlayerModelProxyImpl", "module_player_hlwRelease"}, k = 1, mv = {1, 4, 0})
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
        view = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), view);
        return view;
    }

    public UpPlayerVideoView(@Nullable Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.playerModel = 2;
        this.modelProxy = new UpPlayerVideoView$PlayerModelProxyImpl(this);
        this.playTime = 0;
        this.modelProxy.initNormalState();
        ((ImageView) _$_findCachedViewById(R.id.iv_right_full_screen)).setOnClickListener(new UpPlayerVideoView$1(this, 1000));
        this.ivUpPlayControl = new ImageView(context);
        if (context != null) {
            this.dp20 = ArmsUtils.dip2px(context, 20.0f);
            this.dp40 = ArmsUtils.dip2px(context, 40.0f);
            this.dp32 = ArmsUtils.dip2px(context, 32.0f);
            this.dp92 = ArmsUtils.dip2px(context, 92.0f);
            this.dp8 = ArmsUtils.dip2px(context, 8.0f);
            LayoutParams layoutParams = new RelativeLayout.LayoutParams(ArmsUtils.dip2px(context, 32.0f), ArmsUtils.dip2px(context, 32.0f));
            ImageView imageView = this.ivUpPlayControl;
            if (imageView != null) {
                imageView.setSelected(false);
            }
            imageView = this.ivUpPlayControl;
            if (imageView != null) {
                imageView.setOnClickListener(new UpPlayerVideoView$$special$$inlined$let$lambda$1(this, context));
            }
            layoutParams.addRule(13, -1);
            ((RelativeLayout) _$_findCachedViewById(R.id.layout_main)).addView(this.ivUpPlayControl, layoutParams);
        }
        this.isShowPauseAd = false;
        this.isShowAds = false;
        setVideoAllCallBack(new UpPlayerVideoView$3(this));
        this.errorView = (ImageView) _$_findCachedViewById(R.id.img_error);
        this.resolutionView = (TextView) _$_findCachedViewById(R.id.tv_player_resolution);
    }

    public /* synthetic */ UpPlayerVideoView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            attributeSet = null;
        }
        this(context, attributeSet);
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

    public final void setFinishScreen(@NotNull FinishScreenListener finishScreenListener) {
        Intrinsics.checkNotNullParameter(finishScreenListener, "finishString");
        this.finishScreen = finishScreenListener;
    }

    public final void setPlayerControl(@NotNull UpPlayerControl upPlayerControl) {
        Intrinsics.checkNotNullParameter(upPlayerControl, "control");
        this.playerControl = upPlayerControl;
    }

    public void onPrepared() {
        super.onPrepared();
        ImageView imageView;
        if (isIfCurrentIsFullscreen()) {
            imageView = this.imgClingTV;
            if (imageView != null) {
                imageView.setVisibility(0);
                return;
            }
            return;
        }
        imageView = this.imgClingTV;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
    }

    public void setPlayerModel(int i) {
        super.setPlayerModel(i);
        this.playerModel = i;
        this.modelProxy.initNormalState();
        this.modelProxy.updateStartImage();
        this.modelProxy.syncState();
    }

    protected void updateStartImage() {
        super.updateStartImage();
        this.modelProxy.updateStartImage();
    }

    public final void closeAds() {
        updateOtherAds(8);
        View view = this.rlAds;
        Intrinsics.checkNotNullExpressionValue(view, "rlAds");
        setViewShowState(view, 8);
        this.isShowPauseAd = false;
        this.isShowAds = false;
        this.otherAdsModel = false;
        this.adModel = false;
        setGSYVideoProgressListener(null);
    }

    public void setTitle(@Nullable String str) {
        TextView textView = (TextView) _$_findCachedViewById(R.id.tv_video_title);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_video_title");
        LayoutParams layoutParams = textView.getLayoutParams();
        if (layoutParams != null) {
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
            if (layoutParams2 != null) {
                layoutParams2.width = -1;
            }
            if (layoutParams2 != null) {
                layoutParams2.setMargins(ArmsUtils.dip2px(this.mContext, 12.0f), 0, 0, 0);
            }
            TextView textView2 = (TextView) _$_findCachedViewById(R.id.tv_video_title);
            if (textView2 != null) {
                textView2.setLayoutParams(layoutParams2);
            }
            textView = (TextView) _$_findCachedViewById(R.id.tv_video_title);
            if (textView != null) {
                textView.setMaxLines(2);
            }
            textView = (TextView) _$_findCachedViewById(R.id.tv_video_title);
            if (textView != null) {
                textView.setEllipsize(TruncateAt.END);
            }
            textView = (TextView) _$_findCachedViewById(R.id.tv_video_title);
            if (textView != null) {
                textView.setText(str);
            }
            TextView textView3 = (TextView) _$_findCachedViewById(R.id.tv_video_title);
            if (textView3 != null) {
                textView3.setSingleLine(false);
                return;
            }
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
    }

    public void onFullScreen() {
        this.verticalScreen = false;
        super.onFullScreen();
        this.modelProxy.onFullScreen();
    }

    public void quiteFullScreen() {
        super.quiteFullScreen();
        this.modelProxy.initNormalState();
        ClingDeviceCtl clingDeviceCtl = this.mClingDeviceCtl;
        if (clingDeviceCtl != null && clingDeviceCtl.isConnectDevice()) {
            release();
            setVisibility(8);
        }
    }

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

    protected void setViewShowState(@NotNull View view, int i) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.setViewShowState(view, i);
        this.modelProxy.setViewShowState(view, i);
    }

    public final void setBuyBtnMargin(int i, boolean z) {
        z = this.llBuyContainer;
        if (z) {
            z.setPadding(0, 0, isIfCurrentIsFullscreen() ? this.dp20 : this.dp8, i);
            z.invalidate();
        }
    }

    private final int getBuyBtnAnimStartHeight() {
        return isIfCurrentIsFullscreen() ? this.dp32 : this.dp20;
    }

    private final int getBuyBtnAnimEndHeight() {
        return isIfCurrentIsFullscreen() ? this.dp92 : this.dp40;
    }

    public void onAutoCompletion() {
        super.onAutoCompletion();
        if (this.isAutoComplete) {
            setStateAndUi(6);
            this.isAutoComplete = false;
        }
    }

    protected void setProgressAndTime(int i, int i2, int i3, int i4) {
        super.setProgressAndTime(i, i2, i3, i4);
        this.playTime = (long) i3;
    }

    public void onStartTrackingTouch(@Nullable SeekBar seekBar) {
        super.onStartTrackingTouch(seekBar);
        this.startUserSeek = true;
    }

    public void onStopTrackingTouch(@Nullable SeekBar seekBar) {
        super.onStopTrackingTouch(seekBar);
        this.startUserSeek = null;
    }

    public void onCompletion() {
        super.onCompletion();
        if (!this.isAutoComplete) {
            SeekBar seekBar = (SeekBar) _$_findCachedViewById(R.id.progress);
            Intrinsics.checkNotNull(seekBar);
            if (!(seekBar.getProgress() == 100 || this.startUserSeek)) {
                UpPlayerControl upPlayerControl = this.playerControl;
                if (upPlayerControl != null) {
                    upPlayerControl.complete(this.playTime);
                }
            }
        }
    }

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
            this.loginDialog.setLeftOnClickListener(new UpPlayerVideoView$showUserLoadingDialog$1(this));
            this.loginDialog.setRightOnClickListener(new UpPlayerVideoView$showUserLoadingDialog$2(this));
            this.loginDialog.setOnCancelListener(new UpPlayerVideoView$showUserLoadingDialog$3(this));
            this.loginDialog.setOnDismissListener(new UpPlayerVideoView$showUserLoadingDialog$4(this));
        }
        this.loginDialog.show();
    }

    public final void isFree(boolean z) {
        this.isFree = z;
        z = this.llBuyContainer;
        if (z) {
            z.setVisibility(this.isFree ? 0 : 8);
        }
    }

    protected void changeUiToError() {
        super.changeUiToError();
        this.modelProxy.changeUiToError();
    }

    public void showPromotionShareDialog(@Nullable String str) {
        this.isShowPauseAd = false;
        this.isPaused = getPlayerState() == 5;
        super.onVideoPause();
        if (this.jumpDialog == null) {
            this.jumpDialog = new JumpDialog(getContext(), true, false);
            this.jumpDialog.setRightText("立即分享");
            this.jumpDialog.onCancelClickListener(new UpPlayerVideoView$showPromotionShareDialog$1(this));
            this.jumpDialog.onConfirmClickListener(UpPlayerVideoView$showPromotionShareDialog$2.INSTANCE);
            this.jumpDialog.onTipCliclistener(null, ChannelInfoMgr.getPaySwitch(), UpPlayerVideoView$showPromotionShareDialog$3.INSTANCE);
            this.jumpDialog.setOnCancelListener(new UpPlayerVideoView$showPromotionShareDialog$4(this));
            this.jumpDialog.setOnDismissListener(new UpPlayerVideoView$showPromotionShareDialog$5(this));
        }
        this.jumpDialog.setOnlyContent(str);
        this.jumpDialog.show();
    }

    public final void goBackPortraitVip() {
        if (this.mLockCurScreen) {
            lockTouchLogic();
        }
        getBackButton().callOnClick();
        getBackButton().postDelayed(UpPlayerVideoView$goBackPortraitVip$1.INSTANCE, 400);
    }

    public final void goBackPortrait() {
        if (this.mLockCurScreen) {
            lockTouchLogic();
        }
        getBackButton().callOnClick();
    }

    public final boolean isPlaying() {
        int i = this.mCurrentState;
        if (i == 1 || i == 2) {
            return true;
        }
        return i == 3;
    }
}
