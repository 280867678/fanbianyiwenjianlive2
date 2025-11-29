package com.tencent.qcloud.tim.uikit.component.video;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.util.AttributeSet;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import com.tencent.qcloud.tim.uikit.component.video.proxy.IPlayer;
import com.tencent.qcloud.tim.uikit.component.video.proxy.MediaPlayerProxy;
import com.tencent.qcloud.tim.uikit.utils.TUIKitLog;

/* loaded from: classes.dex */
public class UIKitVideoView extends TextureView {
    private static int STATE_ERROR = -1;
    private static int STATE_IDLE = 0;
    private static int STATE_PAUSED = 4;
    private static int STATE_PLAYBACK_COMPLETED = 5;
    private static int STATE_PLAYING = 3;
    private static int STATE_PREPARED = 2;
    private static int STATE_PREPARING = 1;
    private static int STATE_STOPPED = 6;
    private static final String TAG = "UIKitVideoView";
    private Context mContext;
    private MediaPlayerProxy mMediaPlayer;
    private IPlayer.OnCompletionListener mOutOnCompletionListener;
    private IPlayer.OnErrorListener mOutOnErrorListener;
    private IPlayer.OnPreparedListener mOutOnPreparedListener;
    private Surface mSurface;
    private Uri mUri;
    private int mVideoHeight;
    private int mVideoRotationDegree;
    private int mVideoWidth;
    private int mCurrentState = STATE_IDLE;
    private IPlayer.OnPreparedListener mOnPreparedListener = new IPlayer.OnPreparedListener() { // from class: com.tencent.qcloud.tim.uikit.component.video.UIKitVideoView.1
        @Override // com.tencent.qcloud.tim.uikit.component.video.proxy.IPlayer.OnPreparedListener
        public void onPrepared(IPlayer iPlayer) {
            UIKitVideoView.this.mCurrentState = UIKitVideoView.STATE_PREPARED;
            UIKitVideoView.this.mVideoHeight = iPlayer.getVideoHeight();
            UIKitVideoView.this.mVideoWidth = iPlayer.getVideoWidth();
            String str = UIKitVideoView.TAG;
            TUIKitLog.m5412i(str, "onPrepared mVideoWidth: " + UIKitVideoView.this.mVideoWidth + " mVideoHeight: " + UIKitVideoView.this.mVideoHeight + " mVideoRotationDegree: " + UIKitVideoView.this.mVideoRotationDegree);
            if (UIKitVideoView.this.mOutOnPreparedListener != null) {
                UIKitVideoView.this.mOutOnPreparedListener.onPrepared(iPlayer);
            }
        }
    };
    private IPlayer.OnErrorListener mOnErrorListener = new IPlayer.OnErrorListener() { // from class: com.tencent.qcloud.tim.uikit.component.video.UIKitVideoView.2
        @Override // com.tencent.qcloud.tim.uikit.component.video.proxy.IPlayer.OnErrorListener
        public boolean onError(IPlayer iPlayer, int i, int i2) {
            String str = UIKitVideoView.TAG;
            TUIKitLog.m5410w(str, "onError: what/extra: " + i + "/" + i2);
            UIKitVideoView.this.mCurrentState = UIKitVideoView.STATE_ERROR;
            UIKitVideoView.this.stop_l();
            if (UIKitVideoView.this.mOutOnErrorListener == null) {
                return true;
            }
            UIKitVideoView.this.mOutOnErrorListener.onError(iPlayer, i, i2);
            return true;
        }
    };
    private IPlayer.OnInfoListener mOnInfoListener = new IPlayer.OnInfoListener() { // from class: com.tencent.qcloud.tim.uikit.component.video.UIKitVideoView.3
        @Override // com.tencent.qcloud.tim.uikit.component.video.proxy.IPlayer.OnInfoListener
        public void onInfo(IPlayer iPlayer, int i, int i2) {
            String str = UIKitVideoView.TAG;
            TUIKitLog.m5410w(str, "onInfo: what/extra: " + i + "/" + i2);
            if (i == 10001) {
                UIKitVideoView.this.mVideoRotationDegree = i2;
                UIKitVideoView uIKitVideoView = UIKitVideoView.this;
                uIKitVideoView.setRotation(uIKitVideoView.mVideoRotationDegree);
                UIKitVideoView.this.requestLayout();
            }
        }
    };
    private IPlayer.OnCompletionListener mOnCompletionListener = new IPlayer.OnCompletionListener() { // from class: com.tencent.qcloud.tim.uikit.component.video.UIKitVideoView.4
        @Override // com.tencent.qcloud.tim.uikit.component.video.proxy.IPlayer.OnCompletionListener
        public void onCompletion(IPlayer iPlayer) {
            TUIKitLog.m5412i(UIKitVideoView.TAG, "onCompletion");
            UIKitVideoView.this.mCurrentState = UIKitVideoView.STATE_PLAYBACK_COMPLETED;
            if (UIKitVideoView.this.mOutOnCompletionListener != null) {
                UIKitVideoView.this.mOutOnCompletionListener.onCompletion(iPlayer);
            }
        }
    };
    private IPlayer.OnVideoSizeChangedListener mOnVideoSizeChangedListener = new IPlayer.OnVideoSizeChangedListener() { // from class: com.tencent.qcloud.tim.uikit.component.video.UIKitVideoView.5
        @Override // com.tencent.qcloud.tim.uikit.component.video.proxy.IPlayer.OnVideoSizeChangedListener
        public void onVideoSizeChanged(IPlayer iPlayer, int i, int i2) {
        }
    };
    private TextureView.SurfaceTextureListener mSurfaceTextureListener = new TextureView.SurfaceTextureListener() { // from class: com.tencent.qcloud.tim.uikit.component.video.UIKitVideoView.6
        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
            TUIKitLog.m5412i(UIKitVideoView.TAG, "onSurfaceTextureAvailable");
            UIKitVideoView.this.mSurface = new Surface(surfaceTexture);
            UIKitVideoView.this.openVideo();
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
            TUIKitLog.m5412i(UIKitVideoView.TAG, "onSurfaceTextureSizeChanged");
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            TUIKitLog.m5412i(UIKitVideoView.TAG, "onSurfaceTextureDestroyed");
            return true;
        }
    };

    public UIKitVideoView(Context context) {
        super(context);
        initVideoView(context);
    }

    public UIKitVideoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        initVideoView(context);
    }

    public UIKitVideoView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        initVideoView(context);
    }

    private void initVideoView(Context context) {
        TUIKitLog.m5412i(TAG, "initVideoView");
        this.mContext = context;
        setSurfaceTextureListener(this.mSurfaceTextureListener);
        this.mCurrentState = STATE_IDLE;
    }

    public void setOnPreparedListener(IPlayer.OnPreparedListener onPreparedListener) {
        this.mOutOnPreparedListener = onPreparedListener;
    }

    public void setOnErrorListener(IPlayer.OnErrorListener onErrorListener) {
        this.mOutOnErrorListener = onErrorListener;
    }

    public void setOnCompletionListener(IPlayer.OnCompletionListener onCompletionListener) {
        this.mOutOnCompletionListener = onCompletionListener;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0060, code lost:
        if (r0 > r7) goto L_0x0062;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void onMeasure(int r7, int r8) {
        /*
            Method dump skipped, instructions count: 236
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.qcloud.tim.uikit.component.video.UIKitVideoView.onMeasure(int, int):void");
    }

    public void setVideoURI(Uri uri) {
        this.mUri = uri;
        openVideo();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void openVideo() {
        String str = TAG;
        TUIKitLog.m5412i(str, "openVideo: mUri: " + this.mUri.getPath() + " mSurface: " + this.mSurface);
        if (this.mSurface != null) {
            stop_l();
            try {
                this.mMediaPlayer = new MediaPlayerProxy();
                this.mMediaPlayer.setOnPreparedListener(this.mOnPreparedListener);
                this.mMediaPlayer.setOnCompletionListener(this.mOnCompletionListener);
                this.mMediaPlayer.setOnErrorListener(this.mOnErrorListener);
                this.mMediaPlayer.setOnInfoListener(this.mOnInfoListener);
                this.mMediaPlayer.setOnVideoSizeChangedListener(this.mOnVideoSizeChangedListener);
                this.mMediaPlayer.setSurface(this.mSurface);
                this.mMediaPlayer.setDataSource(getContext(), this.mUri);
                this.mMediaPlayer.prepareAsync();
                this.mCurrentState = STATE_PREPARING;
            } catch (Exception e) {
                TUIKitLog.m5410w(TAG, e.getMessage());
                this.mCurrentState = STATE_ERROR;
            }
        }
    }

    public boolean start() {
        String str = TAG;
        TUIKitLog.m5412i(str, "start mCurrentState:" + this.mCurrentState);
        MediaPlayerProxy mediaPlayerProxy = this.mMediaPlayer;
        if (mediaPlayerProxy == null) {
            return true;
        }
        mediaPlayerProxy.start();
        this.mCurrentState = STATE_PLAYING;
        return true;
    }

    public boolean stop() {
        String str = TAG;
        TUIKitLog.m5412i(str, "stop mCurrentState:" + this.mCurrentState);
        stop_l();
        return true;
    }

    public boolean pause() {
        String str = TAG;
        TUIKitLog.m5412i(str, "pause mCurrentState:" + this.mCurrentState);
        MediaPlayerProxy mediaPlayerProxy = this.mMediaPlayer;
        if (mediaPlayerProxy == null) {
            return true;
        }
        mediaPlayerProxy.pause();
        this.mCurrentState = STATE_PAUSED;
        return true;
    }

    public void stop_l() {
        MediaPlayerProxy mediaPlayerProxy = this.mMediaPlayer;
        if (mediaPlayerProxy != null) {
            mediaPlayerProxy.stop();
            this.mMediaPlayer.release();
            this.mMediaPlayer = null;
            this.mCurrentState = STATE_IDLE;
        }
    }

    public boolean isPlaying() {
        MediaPlayerProxy mediaPlayerProxy = this.mMediaPlayer;
        if (mediaPlayerProxy != null) {
            return mediaPlayerProxy.isPlaying();
        }
        return false;
    }

    @Override // android.view.TextureView, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (Build.VERSION.SDK_INT < 24 && drawable != null) {
            super.setBackgroundDrawable(drawable);
        }
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        super.setOnClickListener(onClickListener);
    }
}
