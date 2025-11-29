package com.limit.cache.p343ui.widget;

import android.content.Context;
import android.graphics.Point;
import android.util.AttributeSet;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import com.basics.frame.bean.UpdateUserLocalDataEvent;
import com.limit.cache.ApplicationC5319b;
import com.limit.cache.bean.VideoPauseEvent;
import com.limit.cache.p337d.C5358m;
import com.limit.cache.p341h.C5508k;
import com.p486fq.p000x2d5a7ca1.R;
import com.shuyu.gsyvideoplayer.utils.CommonUtil;
import com.shuyu.gsyvideoplayer.utils.Debuger;
import com.shuyu.gsyvideoplayer.utils.GSYVideoType;
import com.shuyu.gsyvideoplayer.utils.OrientationUtils;
import com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer;
import com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer;
import org.greenrobot.eventbus.AbstractC7775m;
import org.greenrobot.eventbus.C7759c;
import org.greenrobot.eventbus.ThreadMode;
import p063c.p089d.p090a.p093l.C1441g;
import p063c.p089d.p090a.p093l.C1465z;

/* renamed from: com.limit.cache.ui.widget.CustomGSYVideoPlayer */
/* loaded from: classes.dex */
public class CustomGSYVideoPlayer extends StandardGSYVideoPlayer {

    /* renamed from: a */
    ImageView f22365a;

    /* renamed from: b */
    private View f22366b;

    /* renamed from: c */
    private boolean f22367c = true;

    /* renamed from: d */
    protected boolean f22368d;

    /* renamed from: com.limit.cache.ui.widget.CustomGSYVideoPlayer$a */
    /* loaded from: classes.dex */
    class RunnableC6098a implements Runnable {
        RunnableC6098a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            CustomGSYVideoPlayer.this.backToNormal();
        }
    }

    public CustomGSYVideoPlayer(Context context) {
        super(context);
    }

    public CustomGSYVideoPlayer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public CustomGSYVideoPlayer(Context context, Boolean bool) {
        super(context, bool);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public /* synthetic */ void mo21828d() {
        this.mThumbImageViewLayout.setVisibility(4);
    }

    /* renamed from: b */
    public boolean mo21824b() {
        return this.f22367c;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void changeUiToCompleteShow() {
        super.changeUiToCompleteShow();
        Debuger.printfLog("Sample changeUiToCompleteShow");
        setViewShowState(this.mBottomContainer, 4);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void changeUiToNormal() {
        super.changeUiToNormal();
        this.f22368d = false;
        setViewShowState(this.f22366b, 4);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer
    public void changeUiToPauseClear() {
        super.changeUiToPauseClear();
        clickStartIcon();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void changeUiToPauseShow() {
        super.changeUiToPauseShow();
        setViewShowState(this.f22366b, 4);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void changeUiToPlayingBufferingShow() {
        super.changeUiToPlayingBufferingShow();
        Debuger.printfLog("Sample changeUiToPlayingBufferingShow");
        if (!this.f22368d) {
            setViewShowState(this.mBottomContainer, 4);
            setViewShowState(this.mStartButton, 4);
        }
        setViewShowState(this.f22366b, 0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer
    public void changeUiToPlayingClear() {
        super.changeUiToPlayingClear();
        if (getCurrentPlayer().isInPlayingState()) {
            onVideoPause();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void changeUiToPlayingShow() {
        super.changeUiToPlayingShow();
        getTitleTextView().setVisibility(0);
        Debuger.printfLog("Sample changeUiToPlayingShow");
        if (!this.f22368d) {
            setViewShowState(this.mBottomContainer, 4);
            setViewShowState(this.mStartButton, 4);
        }
        setViewShowState(this.f22366b, 4);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void changeUiToPreparingShow() {
        super.changeUiToPreparingShow();
        if (getGSYVideoManager().getBufferedPercentage() <= 20) {
            this.f22366b.setVisibility(0);
        }
        C1441g.m7354b("CustomGSY", getGSYVideoManager().getBufferedPercentage() + "");
        Debuger.printfLog("Sample changeUiToPreparingShow");
        setViewShowState(this.mBottomContainer, 4);
        setViewShowState(this.mStartButton, 4);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer
    protected void clearFullscreenLayout() {
        int i;
        if (!this.mFullAnimEnd) {
            return;
        }
        this.mIfCurrentIsFullscreen = false;
        OrientationUtils orientationUtils = this.mOrientationUtils;
        if (orientationUtils != null) {
            i = orientationUtils.backToProtVideo();
            this.mOrientationUtils.setEnable(false);
            OrientationUtils orientationUtils2 = this.mOrientationUtils;
            if (orientationUtils2 != null) {
                orientationUtils2.releaseListener();
                this.mOrientationUtils = null;
            }
        } else {
            i = 0;
        }
        if (!this.mShowFullAnimation) {
            i = 0;
        }
        View findViewById = ((ViewGroup) CommonUtil.scanForActivity(getContext()).findViewById(16908290)).findViewById(getFullId());
        if (findViewById != null) {
            ((CustomGSYVideoPlayer) findViewById).mIfCurrentIsFullscreen = false;
        }
        if (i == 0) {
            backToNormal();
        } else {
            postDelayed(new RunnableC6098a(), i);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void clickStartIcon() {
        if (this.f22367c || ApplicationC5319b.f20658h.mo12206i()) {
            super.clickStartIcon();
        } else {
            C5358m.m23908q(getContext());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer
    public void cloneParams(GSYBaseVideoPlayer gSYBaseVideoPlayer, GSYBaseVideoPlayer gSYBaseVideoPlayer2) {
        super.cloneParams(gSYBaseVideoPlayer, gSYBaseVideoPlayer2);
        ((CustomGSYVideoPlayer) gSYBaseVideoPlayer2).mShowFullAnimation = ((CustomGSYVideoPlayer) gSYBaseVideoPlayer).mShowFullAnimation;
    }

    public ImageView getCoverImage() {
        return this.f22365a;
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public int getLayoutId() {
        return R.layout.video_layout_custom;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public void init(Context context) {
        int i;
        super.init(context);
        C7759c.m32683c().mo26426p(this);
        this.f22365a = (ImageView) findViewById(R.id.thumbImage);
        this.f22366b = findViewById(R.id.loadingView);
        getFullscreenButton().setVisibility(8);
        setLooping(true);
        RelativeLayout relativeLayout = this.mThumbImageViewLayout;
        if (relativeLayout != null && ((i = this.mCurrentState) == -1 || i == 0 || i == 7)) {
            relativeLayout.setVisibility(0);
        }
        if (this.f22367c) {
            setThumbPlay(true);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.shuyu.gsyvideoplayer.p359m.AbstractC6210a
    public void onError(int i, int i2) {
        super.onError(i, i2);
        C1465z.m7463e(this.mContext, "播放错误，请重试");
        setViewShowState(this.f22366b, 4);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
        this.f22368d = true;
        super.onStartTrackingTouch(seekBar);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYTextureRenderView, com.shuyu.gsyvideoplayer.render.view.p366b.AbstractC6242c
    public void onSurfaceAvailable(Surface surface) {
        RelativeLayout relativeLayout;
        super.onSurfaceAvailable(surface);
        if (GSYVideoType.getRenderType() == 0 || (relativeLayout = this.mThumbImageViewLayout) == null || relativeLayout.getVisibility() != 0) {
            return;
        }
        postDelayed(new Runnable() { // from class: com.limit.cache.ui.widget.b
            @Override // java.lang.Runnable
            public final void run() {
                CustomGSYVideoPlayer.this.mo21828d();
            }
        }, 150L);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYTextureRenderView, com.shuyu.gsyvideoplayer.render.view.p366b.AbstractC6242c
    public void onSurfaceUpdated(Surface surface) {
        super.onSurfaceUpdated(surface);
        RelativeLayout relativeLayout = this.mThumbImageViewLayout;
        if (relativeLayout == null || relativeLayout.getVisibility() != 0) {
            return;
        }
        this.mThumbImageViewLayout.setVisibility(4);
    }

    @AbstractC7775m
    public void onVideoPauseEvent(VideoPauseEvent videoPauseEvent) {
        setVisibility(videoPauseEvent.getType() == 0 ? 0 : 4);
        updateStartImage();
    }

    public void setVideoEnable(boolean z) {
        this.f22367c = z;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void setViewShowState(View view, int i) {
        if (view != this.mThumbImageViewLayout || i == 0) {
            super.setViewShowState(view, i);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer
    public GSYBaseVideoPlayer showSmallVideo(Point point, boolean z, boolean z2) {
        CustomGSYVideoPlayer customGSYVideoPlayer = (CustomGSYVideoPlayer) super.showSmallVideo(point, z, z2);
        customGSYVideoPlayer.mStartButton.setVisibility(8);
        customGSYVideoPlayer.mStartButton = null;
        return customGSYVideoPlayer;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public void startAfterPrepared() {
        super.startAfterPrepared();
        Debuger.printfLog("Sample startAfterPrepared");
        setViewShowState(this.mBottomContainer, 4);
        setViewShowState(this.mStartButton, 4);
        setViewShowState(this.mBottomProgressBar, 0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public void startPrepare() {
        this.mMapHeadData = C5508k.m24457g();
        super.startPrepare();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void touchSurfaceMoveFullLogic(float f, float f2) {
        super.touchSurfaceMoveFullLogic(f, f2);
        this.mChangePosition = false;
        this.mChangeVolume = false;
        this.mBrightness = false;
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer
    protected void updateStartImage() {
        View view = this.mStartButton;
        if (view instanceof ImageView) {
            ImageView imageView = (ImageView) view;
            int i = this.mCurrentState;
            if (i == 2 || (i != 7 && i != 5)) {
                setViewShowState(imageView, 4);
                return;
            }
            setViewShowState(imageView, 0);
            imageView.setImageResource(R.drawable.icon_play);
        }
    }

    @AbstractC7775m(threadMode = ThreadMode.MAIN)
    public void updateUserInfo(UpdateUserLocalDataEvent updateUserLocalDataEvent) {
        if (this.f22367c || getVisibility() != 0) {
            return;
        }
        setVideoEnable(true);
    }
}
