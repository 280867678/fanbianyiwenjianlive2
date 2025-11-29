package com.one.tomato.thirdpart.video.player;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.v4.view.ViewCompat;
import android.util.AttributeSet;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.TextureView;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.dueeeke.videoplayer.controller.BaseVideoController;
import com.dueeeke.videoplayer.player.AbstractPlayer;
import com.dueeeke.videoplayer.player.BaseIjkVideoView;
import com.dueeeke.videoplayer.util.WindowUtil;
import com.dueeeke.videoplayer.widget.ResizeSurfaceView;
import com.one.tomato.thirdpart.video.widget.PapaTextureView;
import com.one.tomato.utils.p;

/* loaded from: classes.dex */
public class PapaVideoView extends BaseIjkVideoView {
    private boolean a;
    protected ResizeSurfaceView b;
    protected PapaTextureView c;
    protected SurfaceTexture d;
    protected FrameLayout e;
    protected boolean f;
    protected int g;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements SurfaceHolder.Callback {
        a() {
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
            if (((BaseIjkVideoView) PapaVideoView.this).mMediaPlayer != null) {
                ((BaseIjkVideoView) PapaVideoView.this).mMediaPlayer.setDisplay(surfaceHolder);
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder surfaceHolder) {
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b implements TextureView.SurfaceTextureListener {
        b() {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
            PapaVideoView papaVideoView = PapaVideoView.this;
            SurfaceTexture surfaceTexture2 = papaVideoView.d;
            if (surfaceTexture2 != null) {
                papaVideoView.c.setSurfaceTexture(surfaceTexture2);
                return;
            }
            papaVideoView.d = surfaceTexture;
            ((BaseIjkVideoView) papaVideoView).mMediaPlayer.setSurface(new Surface(surfaceTexture));
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            return PapaVideoView.this.d == null;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }
    }

    public PapaVideoView(@NonNull Context context) {
        this(context, null);
    }

    private void addSurfaceView() {
        this.e.removeView(this.b);
        this.b = new ResizeSurfaceView(getContext());
        SurfaceHolder holder = this.b.getHolder();
        holder.addCallback(new a());
        holder.setFormat(1);
        this.e.addView(this.b, 0, new FrameLayout.LayoutParams(-1, -1, 17));
    }

    private void addTextureView() {
        this.e.removeView(this.c);
        this.d = null;
        this.c = new PapaTextureView(getContext());
        this.c.setSurfaceTextureListener(new b());
        this.e.addView(this.c, 0, new FrameLayout.LayoutParams(-1, -1, 17));
    }

    protected void addDisplay() {
        if (this.mUsingSurfaceView) {
            addSurfaceView();
        } else {
            addTextureView();
        }
    }

    @Override // com.dueeeke.videoplayer.player.BaseIjkVideoView
    protected boolean checkNetwork() {
        return false;
    }

    @Override // com.dueeeke.videoplayer.controller.MediaPlayerControl
    public Bitmap doScreenShot() {
        PapaTextureView papaTextureView = this.c;
        if (papaTextureView != null) {
            return papaTextureView.getBitmap();
        }
        return null;
    }

    @Override // com.dueeeke.videoplayer.player.BaseIjkVideoView
    public int getBufferPercentage() {
        AbstractPlayer abstractPlayer = this.mMediaPlayer;
        if (abstractPlayer != null) {
            return abstractPlayer.getBufferedPercentage();
        }
        return 0;
    }

    @Override // com.dueeeke.videoplayer.player.BaseIjkVideoView, com.dueeeke.videoplayer.controller.MediaPlayerControl
    public long getCurrentPosition() {
        if (!isInPlaybackState()) {
            return 0L;
        }
        this.mCurrentPosition = this.mMediaPlayer.getCurrentPosition();
        return this.mCurrentPosition;
    }

    @Override // com.dueeeke.videoplayer.player.BaseIjkVideoView, com.dueeeke.videoplayer.controller.MediaPlayerControl
    public long getDuration() {
        if (isInPlaybackState()) {
            return this.mMediaPlayer.getDuration();
        }
        return 0L;
    }

    @Override // com.dueeeke.videoplayer.controller.MediaPlayerControl
    public int[] getVideoSize() {
        return new int[0];
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.dueeeke.videoplayer.player.BaseIjkVideoView
    public void initPlayer() {
        super.initPlayer();
        addDisplay();
    }

    protected void initView() {
        this.e = new FrameLayout(getContext());
        this.e.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        addView(this.e, new FrameLayout.LayoutParams(-1, -1));
    }

    @Override // com.dueeeke.videoplayer.controller.MediaPlayerControl
    public boolean isFullScreen() {
        return this.f;
    }

    @Override // com.dueeeke.videoplayer.player.BaseIjkVideoView
    public boolean isInPlaybackState() {
        return super.isInPlaybackState();
    }

    @Override // com.dueeeke.videoplayer.controller.MediaPlayerControl
    public boolean isTinyScreen() {
        return false;
    }

    @Override // com.dueeeke.videoplayer.player.BaseIjkVideoView
    public boolean onBackPressed() {
        BaseVideoController baseVideoController = this.mVideoController;
        return baseVideoController != null && baseVideoController.onBackPressed();
    }

    @Override // com.dueeeke.videoplayer.listener.PlayerEventListener
    public void onVideoSizeChanged(int i, int i2) {
        if (this.mUsingSurfaceView) {
            this.b.setScreenScale(this.g);
            this.b.setVideoSize(i, i2);
            return;
        }
        if (this.a) {
            this.c.setRotation(90.0f);
        } else {
            this.c.setRotation(0.0f);
        }
        this.c.setScreenScale(this.g);
        this.c.setVideoSize(i, i2);
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z && this.f) {
            WindowUtil.hideSystemBar(getContext());
        }
    }

    @Override // com.dueeeke.videoplayer.player.BaseIjkVideoView
    public void release() {
        super.release();
        this.e.removeView(this.c);
        this.e.removeView(this.b);
        SurfaceTexture surfaceTexture = this.d;
        if (surfaceTexture != null) {
            surfaceTexture.release();
            this.d = null;
        }
        this.g = 0;
    }

    @Override // com.dueeeke.videoplayer.controller.MediaPlayerControl
    public void replay(boolean z) {
        if (z) {
            this.mCurrentPosition = 0L;
        }
        addDisplay();
        startPrepare(true);
    }

    public void setIsLand(boolean z) {
        this.a = z;
        p.b("PapaVideoView", "isLand = " + z);
    }

    @Override // com.dueeeke.videoplayer.controller.MediaPlayerControl
    public void setMirrorRotation(boolean z) {
        PapaTextureView papaTextureView = this.c;
        if (papaTextureView != null) {
            papaTextureView.setScaleX(z ? -1.0f : 1.0f);
        }
    }

    @Override // com.dueeeke.videoplayer.player.BaseIjkVideoView
    public void setPlayState(int i) {
        this.mCurrentPlayState = i;
        BaseVideoController baseVideoController = this.mVideoController;
        if (baseVideoController != null) {
            baseVideoController.setPlayState(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.dueeeke.videoplayer.player.BaseIjkVideoView
    public void setPlayerState(int i) {
        this.mCurrentPlayerState = i;
        BaseVideoController baseVideoController = this.mVideoController;
        if (baseVideoController != null) {
            baseVideoController.setPlayerState(i);
        }
    }

    @Override // com.dueeeke.videoplayer.controller.MediaPlayerControl
    public void setScreenScale(int i) {
        this.g = i;
        ResizeSurfaceView resizeSurfaceView = this.b;
        if (resizeSurfaceView != null) {
            resizeSurfaceView.setScreenScale(i);
            return;
        }
        PapaTextureView papaTextureView = this.c;
        if (papaTextureView != null) {
            papaTextureView.setScreenScale(i);
        }
    }

    public void setVideoController(@Nullable BaseVideoController baseVideoController) {
        this.e.removeView(this.mVideoController);
        this.mVideoController = baseVideoController;
        if (baseVideoController != null) {
            baseVideoController.setMediaPlayer(this);
            this.e.addView(this.mVideoController, new FrameLayout.LayoutParams(-1, -1));
        }
    }

    @Override // com.dueeeke.videoplayer.controller.MediaPlayerControl
    public void startFullScreen() {
        Activity scanForActivity;
        BaseVideoController baseVideoController = this.mVideoController;
        if (baseVideoController != null && (scanForActivity = WindowUtil.scanForActivity(baseVideoController.getContext())) != null && !this.f) {
            WindowUtil.hideSystemBar(this.mVideoController.getContext());
            removeView(this.e);
            ((ViewGroup) scanForActivity.findViewById(16908290)).addView(this.e, new FrameLayout.LayoutParams(-1, -1));
            this.mOrientationEventListener.enable();
            this.f = true;
            setPlayerState(11);
        }
    }

    @Override // com.dueeeke.videoplayer.player.BaseIjkVideoView
    public void startPlay() {
        if (this.mAddToVideoViewManager) {
            jl.b().a();
            jl.b().a(this);
        }
        if (!checkNetwork()) {
            super.startPlay();
        }
    }

    @Override // com.dueeeke.videoplayer.controller.MediaPlayerControl
    public void startTinyScreen() {
    }

    @Override // com.dueeeke.videoplayer.controller.MediaPlayerControl
    public void stopFullScreen() {
        Activity scanForActivity;
        BaseVideoController baseVideoController = this.mVideoController;
        if (baseVideoController != null && (scanForActivity = WindowUtil.scanForActivity(baseVideoController.getContext())) != null && this.f) {
            if (!this.mAutoRotate) {
                this.mOrientationEventListener.disable();
            }
            WindowUtil.showSystemBar(this.mVideoController.getContext());
            ((ViewGroup) scanForActivity.findViewById(16908290)).removeView(this.e);
            addView(this.e, new FrameLayout.LayoutParams(-1, -1));
            requestFocus();
            this.f = false;
            setPlayerState(10);
        }
    }

    @Override // com.dueeeke.videoplayer.controller.MediaPlayerControl
    public void stopTinyScreen() {
    }

    public PapaVideoView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PapaVideoView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.g = 0;
        initView();
    }
}
