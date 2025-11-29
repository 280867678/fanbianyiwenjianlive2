package com.blmvl.blvl.videoplayer;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.util.AttributeSet;
import android.view.Surface;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import com.blmvl.blvl.bean.VideoBean;
import com.blmvl.blvl.dialog.VideoCommentDialog;
import com.blmvl.blvl.videoplayer.LongVideoPlayer;
import com.comod.baselib.view.ResizableImageView;
import com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer;
import p067e.p103c.p104a.p113k.ImgLoader;
import p067e.p103c.p104a.p113k.ImgUrlUtil;
import p067e.p130f.p131a.p135d.L;
import p067e.p130f.p131a.p135d.ToastUtil;
import p067e.p273q.p276c.XPopup;
import p067e.p291s.p292a.p295f.GSYVideoProgressListener;
import us.ceubf.qeqeff.R;

/* loaded from: classes.dex */
public class LongVideoPlayer extends StandardGSYVideoPlayer implements View.OnClickListener {
    public Context mContext;
    public int mCurSeconds;
    public int mCurVideoDuration;
    public ImageView mImgStatus;
    public ResizableImageView mImgThumb;
    public LinearLayout mLayoutComment;
    public RelativeLayout mSurfaceContainer;
    public VideoBean mVideoBean;

    public LongVideoPlayer(Context context) {
        super(context);
        this.mContext = context;
    }

    private void hideThumbView() {
        if (this.mImgThumb.getVisibility() == 0) {
            setViewShowState(this.mImgThumb, 8);
        }
    }

    private void initAction() {
        try {
            this.mImgStatus.setOnClickListener(this);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void initSuperView() {
        this.mTitleTextView = (TextView) findViewById(R.id.title);
        this.mBackButton = (ImageView) findViewById(R.id.back);
        this.mCurrentTimeTextView = (TextView) findViewById(R.id.current);
        this.mProgressBar = (SeekBar) findViewById(R.id.progress);
        this.mTotalTimeTextView = (TextView) findViewById(R.id.total);
        this.mLockScreen = (ImageView) findViewById(R.id.lock_screen);
        this.mLoadingProgressBar = findViewById(R.id.loading);
        this.mBottomProgressBar = (ProgressBar) findViewById(R.id.bottom_progressbar);
    }

    private void initViews() {
        initSuperView();
        this.mSurfaceContainer = (RelativeLayout) findViewById(R.id.surface_container);
        this.mImgStatus = (ImageView) findViewById(R.id.img_status);
        this.mFullscreenButton = (ImageView) findViewById(R.id.fullscreen);
        this.mImgThumb = (ResizableImageView) findViewById(R.id.img_thumb);
        this.mLayoutComment = (LinearLayout) findViewById(R.id.layout_comment);
        this.mLayoutComment.setOnClickListener(this);
    }

    private void showCommentDialog() {
        try {
            if (this.mVideoBean != null) {
                VideoCommentDialog videoCommentDialog = new VideoCommentDialog(getContext(), this.mVideoBean);
                XPopup.C4735a aVar = new XPopup.C4735a(getContext());
                aVar.m4894a((Boolean) false);
                aVar.m4896a(videoCommentDialog);
                videoCommentDialog.m18624o();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void showThumbView() {
        if (this.mImgThumb.getVisibility() != 0) {
            setViewShowState(this.mImgThumb, 0);
        }
    }

    private void updateStartImg() {
        try {
            if (!(this.mCurrentState == 2 || this.mCurrentState == 0 || this.mCurrentState == 1 || this.mCurrentState == 3)) {
                this.mImgStatus.setImageResource(R.drawable.icon_video_play);
            }
            this.mImgStatus.setImageResource(R.drawable.icon_video_pause);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    public /* synthetic */ void m20176a(int i, int i2, int i3, int i4) {
        try {
            this.mCurSeconds = i3 / 1000;
            this.mCurVideoDuration = i4 / 1000;
            this.mProgressBar.setProgress(i);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer
    public void changeUiToClear() {
        super.changeUiToClear();
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer
    public void changeUiToCompleteClear() {
        super.changeUiToCompleteClear();
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void changeUiToCompleteShow() {
        super.changeUiToCompleteShow();
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer
    public void changeUiToPauseClear() {
        super.changeUiToPauseClear();
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void changeUiToPauseShow() {
        super.changeUiToPauseShow();
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer
    public void changeUiToPlayingBufferingClear() {
        super.changeUiToPlayingBufferingClear();
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void changeUiToPlayingBufferingShow() {
        super.changeUiToPlayingBufferingShow();
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer
    public void changeUiToPlayingClear() {
        super.changeUiToPlayingClear();
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void changeUiToPlayingShow() {
        super.changeUiToPlayingShow();
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer
    public void changeUiToPrepareingClear() {
        super.changeUiToPrepareingClear();
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void changeUiToPreparingShow() {
        super.changeUiToPreparingShow();
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public int getLayoutId() {
        return R.layout.view_video_player_detail;
    }

    public ImageView getLockView() {
        return this.mLockScreen;
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void hideAllWidget() {
        super.hideAllWidget();
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public void init(Context context) {
        super.init(context);
        try {
            initViews();
            initAction();
            setGSYVideoProgressListener(new GSYVideoProgressListener() { // from class: e.c.a.l.b
                @Override // p067e.p291s.p292a.p295f.GSYVideoProgressListener
                /* renamed from: a */
                public final void mo4673a(int i, int i2, int i3, int i4) {
                    LongVideoPlayer.this.m20176a(i, i2, i3, i4);
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, android.view.View.OnClickListener
    public void onClick(View view) {
        super.onClick(view);
        if (view.getId() == R.id.img_status) {
            clickStartIcon();
        } else if (view.getId() == R.id.back) {
            if (!isIfCurrentIsFullscreen()) {
                ((Activity) getContext()).finish();
            }
        } else if (view.getId() != R.id.layout_comment) {
        } else {
            if (isIfCurrentIsFullscreen()) {
                onBackFullscreen();
            } else {
                showCommentDialog();
            }
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void onClickUiToggle() {
        if (isIfCurrentIsFullscreen()) {
            super.onClickUiToggle();
        }
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYTextureRenderView, p067e.p291s.p292a.p298i.p301d.p302b.IGSYSurfaceListener
    public void onSurfaceUpdated(Surface surface) {
        super.onSurfaceUpdated(surface);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public void release() {
        super.release();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void resolveUIState(int i) {
        try {
            super.resolveUIState(i);
            if (i == 0) {
                changeUiToNormal();
                showThumbView();
                cancelDismissControlViewTimer();
            } else if (i == 1) {
                changeUiToPreparingShow();
                showThumbView();
                if (isIfCurrentIsFullscreen()) {
                    startDismissControlViewTimer();
                } else {
                    cancelDismissControlViewTimer();
                }
            } else if (i == 2) {
                changeUiToPlayingShow();
                hideThumbView();
                if (isIfCurrentIsFullscreen()) {
                    startDismissControlViewTimer();
                } else {
                    cancelDismissControlViewTimer();
                }
            } else if (i == 3) {
                changeUiToPlayingBufferingShow();
                showThumbView();
                L.m9079a("-----CURRENT_STATE_PLAYING_BUFFERING_START------");
            } else if (i == 5) {
                changeUiToPauseShow();
                showThumbView();
                cancelDismissControlViewTimer();
            } else if (i == 6) {
                changeUiToCompleteShow();
                showThumbView();
                cancelDismissControlViewTimer();
                L.m9079a("-----CURRENT_STATE_AUTO_COMPLETE------");
            } else if (i == 7) {
                try {
                    showThumbView();
                    changeUiToError();
                    ToastUtil.m9102c(getContext(), getContext().getString(R.string.str_play_fail_hint));
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            updateStartImg();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void setSimpleView() {
        this.mLayoutComment.setVisibility(8);
        this.mImgThumb.setVisibility(8);
        this.mFullscreenButton.setVisibility(8);
    }

    public void setVideoData(VideoBean videoBean) {
        try {
            this.mVideoBean = videoBean;
            ImgLoader.m9431a(getContext(), ImgUrlUtil.m9418a(videoBean.getY_cover_url(), videoBean.getCover_thumb_url()), this.mImgThumb);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void setViewShowState(View view, int i) {
        super.setViewShowState(view, i);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void startDismissControlViewTimer() {
        if (isIfCurrentIsFullscreen()) {
            super.startDismissControlViewTimer();
        }
    }

    public LongVideoPlayer(Context context, Boolean bool) {
        super(context, bool);
    }

    public LongVideoPlayer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
