package com.cxw.comment.video;

import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.view.Surface;
import com.aliyun.player.AliPlayer;
import com.aliyun.player.AliPlayerFactory;
import com.aliyun.player.IPlayer;
import com.aliyun.player.bean.ErrorInfo;
import com.aliyun.player.bean.InfoBean;
import com.aliyun.player.bean.InfoCode;
import com.aliyun.player.nativeclass.PlayerConfig;
import com.aliyun.player.source.UrlSource;
import com.cxw.comment.video.JZMediaAly;
import com.google.android.exoplayer2.util.o000;
import com.google.android.exoplayer2.util.o000O00;

/* loaded from: classes3.dex */
public class JZMediaAly extends o000 implements IPlayer.OnPreparedListener, IPlayer.OnVideoSizeChangedListener, IPlayer.OnCompletionListener, IPlayer.OnErrorListener, IPlayer.OnInfoListener, IPlayer.OnSeekCompleteListener, IPlayer.OnRenderingStartListener, IPlayer.OnLoadingStatusListener {
    public static final int FROM_ALY_PLAYER_INFO = 5768;
    public static final String TAG = JZMediaAly.class.getSimpleName();
    public AliPlayer alyMediaPlayer;
    public boolean isPlaying;
    public long mCurrentPosition;

    public JZMediaAly(o000O00 o000o00) {
        super(o000o00);
    }

    public static /* synthetic */ void OooOO0(AliPlayer aliPlayer) {
        aliPlayer.setSurface(null);
        aliPlayer.release();
    }

    public /* synthetic */ void OooO() {
        AliPlayer createAliPlayer = AliPlayerFactory.createAliPlayer(this.jzvd.getContext());
        this.alyMediaPlayer = createAliPlayer;
        PlayerConfig config = createAliPlayer.getConfig();
        config.mNetworkTimeout = 5000;
        config.mNetworkRetryCount = 2;
        config.mMaxDelayTime = 5000;
        config.mMaxBufferDuration = 50000;
        config.mHighBufferDuration = 3000;
        config.mStartBufferDuration = 500;
        this.alyMediaPlayer.setConfig(config);
        this.alyMediaPlayer.setLoop(this.jzvd.jzDataSource.OooO0o0);
        this.alyMediaPlayer.setOnPreparedListener(this);
        this.alyMediaPlayer.setOnVideoSizeChangedListener(this);
        this.alyMediaPlayer.setOnCompletionListener(this);
        this.alyMediaPlayer.setOnErrorListener(this);
        this.alyMediaPlayer.setOnInfoListener(this);
        this.alyMediaPlayer.setOnSeekCompleteListener(this);
        this.alyMediaPlayer.setOnRenderingStartListener(this);
        this.alyMediaPlayer.setOnLoadingStatusListener(this);
        this.alyMediaPlayer.setScaleMode(IPlayer.ScaleMode.SCALE_ASPECT_FIT);
        UrlSource urlSource = new UrlSource();
        urlSource.setUri(this.jzvd.jzDataSource.OooO0Oo().toString());
        this.alyMediaPlayer.setDataSource(urlSource);
        this.alyMediaPlayer.setSurface(new Surface(o000.SAVED_SURFACE));
        this.alyMediaPlayer.prepare();
    }

    public /* synthetic */ void OooO00o() {
        this.jzvd.onCompletion();
    }

    public /* synthetic */ void OooO0O0(ErrorInfo errorInfo) {
        this.jzvd.onError(errorInfo.getCode().getValue(), errorInfo.getCode().getValue());
    }

    public /* synthetic */ void OooO0OO(long j) {
        this.jzvd.setBufferProgress((int) j);
    }

    public /* synthetic */ void OooO0Oo(InfoBean infoBean) {
        this.jzvd.onInfo(FROM_ALY_PLAYER_INFO, infoBean.getCode().getValue());
    }

    public /* synthetic */ void OooO0o() {
        this.jzvd.onPrepared();
    }

    public /* synthetic */ void OooO0o0(int i) {
        this.jzvd.setBufferProgress(i);
    }

    public /* synthetic */ void OooO0oO() {
        this.jzvd.onSeekComplete();
    }

    public /* synthetic */ void OooO0oo() {
        this.jzvd.onVideoSizeChanged(this.alyMediaPlayer.getVideoWidth(), this.alyMediaPlayer.getVideoHeight());
    }

    public /* synthetic */ void OooOO0O() {
        this.jzvd.onStatePlaying();
    }

    @Override // com.google.android.exoplayer2.util.o000
    public long getCurrentPosition() {
        if (this.alyMediaPlayer != null) {
            return this.mCurrentPosition;
        }
        return 0L;
    }

    @Override // com.google.android.exoplayer2.util.o000
    public long getDuration() {
        AliPlayer aliPlayer = this.alyMediaPlayer;
        if (aliPlayer != null) {
            return aliPlayer.getDuration();
        }
        return 0L;
    }

    @Override // com.google.android.exoplayer2.util.o000
    public boolean isPlaying() {
        return this.isPlaying;
    }

    @Override // com.aliyun.player.IPlayer.OnCompletionListener
    public void onCompletion() {
        this.isPlaying = false;
        this.mCurrentPosition = 0L;
        this.handler.post(new Runnable() { // from class: com.google.android.exoplayer2.util.m1
            @Override // java.lang.Runnable
            public final void run() {
                JZMediaAly.this.OooO00o();
            }
        });
    }

    @Override // com.aliyun.player.IPlayer.OnErrorListener
    public void onError(final ErrorInfo errorInfo) {
        this.isPlaying = false;
        this.mCurrentPosition = 0L;
        this.handler.post(new Runnable() { // from class: com.google.android.exoplayer2.util.v1
            @Override // java.lang.Runnable
            public final void run() {
                JZMediaAly.this.OooO0O0(errorInfo);
            }
        });
    }

    @Override // com.aliyun.player.IPlayer.OnInfoListener
    public void onInfo(final InfoBean infoBean) {
        if (infoBean.getCode() == InfoCode.AutoPlayStart) {
            this.isPlaying = true;
        } else if (infoBean.getCode() == InfoCode.BufferedPosition) {
            final long extraValue = infoBean.getExtraValue();
            this.handler.post(new Runnable() { // from class: com.google.android.exoplayer2.util.o1
                @Override // java.lang.Runnable
                public final void run() {
                    JZMediaAly.this.OooO0OO(extraValue);
                }
            });
        } else if (infoBean.getCode() == InfoCode.CurrentPosition) {
            this.mCurrentPosition = infoBean.getExtraValue();
        } else {
            this.handler.post(new Runnable() { // from class: com.google.android.exoplayer2.util.w1
                @Override // java.lang.Runnable
                public final void run() {
                    JZMediaAly.this.OooO0Oo(infoBean);
                }
            });
        }
    }

    @Override // com.aliyun.player.IPlayer.OnLoadingStatusListener
    public void onLoadingBegin() {
    }

    @Override // com.aliyun.player.IPlayer.OnLoadingStatusListener
    public void onLoadingEnd() {
    }

    @Override // com.aliyun.player.IPlayer.OnLoadingStatusListener
    public void onLoadingProgress(final int i, float f) {
        this.handler.post(new Runnable() { // from class: com.google.android.exoplayer2.util.t1
            @Override // java.lang.Runnable
            public final void run() {
                JZMediaAly.this.OooO0o0(i);
            }
        });
    }

    @Override // com.aliyun.player.IPlayer.OnPreparedListener
    public void onPrepared() {
        this.handler.post(new Runnable() { // from class: com.google.android.exoplayer2.util.n1
            @Override // java.lang.Runnable
            public final void run() {
                JZMediaAly.this.OooO0o();
            }
        });
    }

    @Override // com.aliyun.player.IPlayer.OnRenderingStartListener
    public void onRenderingStart() {
    }

    @Override // com.aliyun.player.IPlayer.OnSeekCompleteListener
    public void onSeekComplete() {
        this.handler.post(new Runnable() { // from class: com.google.android.exoplayer2.util.u1
            @Override // java.lang.Runnable
            public final void run() {
                JZMediaAly.this.OooO0oO();
            }
        });
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        SurfaceTexture surfaceTexture2 = o000.SAVED_SURFACE;
        if (surfaceTexture2 == null) {
            o000.SAVED_SURFACE = surfaceTexture;
            prepare();
            return;
        }
        this.jzvd.textureView.setSurfaceTexture(surfaceTexture2);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        AliPlayer aliPlayer = this.alyMediaPlayer;
        if (aliPlayer != null) {
            aliPlayer.redraw();
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // com.aliyun.player.IPlayer.OnVideoSizeChangedListener
    public void onVideoSizeChanged(int i, int i2) {
        this.handler.post(new Runnable() { // from class: com.google.android.exoplayer2.util.p1
            @Override // java.lang.Runnable
            public final void run() {
                JZMediaAly.this.OooO0oo();
            }
        });
    }

    @Override // com.google.android.exoplayer2.util.o000
    public void pause() {
        AliPlayer aliPlayer = this.alyMediaPlayer;
        if (aliPlayer != null) {
            this.isPlaying = false;
            aliPlayer.pause();
        }
    }

    @Override // com.google.android.exoplayer2.util.o000
    public void prepare() {
        release();
        this.mMediaHandler = new Handler();
        this.handler = new Handler();
        this.mMediaHandler.post(new Runnable() { // from class: com.google.android.exoplayer2.util.q1
            @Override // java.lang.Runnable
            public final void run() {
                JZMediaAly.this.OooO();
            }
        });
    }

    @Override // com.google.android.exoplayer2.util.o000
    public void release() {
        final AliPlayer aliPlayer;
        Handler handler = this.mMediaHandler;
        if (handler != null && (aliPlayer = this.alyMediaPlayer) != null) {
            o000.SAVED_SURFACE = null;
            this.isPlaying = false;
            this.mCurrentPosition = 0L;
            handler.post(new Runnable() { // from class: com.google.android.exoplayer2.util.s1
                @Override // java.lang.Runnable
                public final void run() {
                    JZMediaAly.OooOO0(AliPlayer.this);
                }
            });
            this.alyMediaPlayer = null;
        }
    }

    @Override // com.google.android.exoplayer2.util.o000
    public void seekTo(long j) {
        AliPlayer aliPlayer = this.alyMediaPlayer;
        if (aliPlayer != null) {
            aliPlayer.seekTo(j);
        }
    }

    @Override // com.google.android.exoplayer2.util.o000
    public void setSpeed(float f) {
        AliPlayer aliPlayer = this.alyMediaPlayer;
        if (aliPlayer != null) {
            aliPlayer.setSpeed(f);
        }
    }

    @Override // com.google.android.exoplayer2.util.o000
    public void setSurface(Surface surface) {
        AliPlayer aliPlayer = this.alyMediaPlayer;
        if (aliPlayer != null) {
            aliPlayer.setSurface(surface);
        }
    }

    @Override // com.google.android.exoplayer2.util.o000
    public void setVolume(float f, float f2) {
        this.alyMediaPlayer.setVolume(Math.max(f, f2));
    }

    @Override // com.google.android.exoplayer2.util.o000
    public void start() {
        AliPlayer aliPlayer = this.alyMediaPlayer;
        if (aliPlayer != null) {
            this.isPlaying = true;
            aliPlayer.start();
            this.handler.post(new Runnable() { // from class: com.google.android.exoplayer2.util.r1
                @Override // java.lang.Runnable
                public final void run() {
                    JZMediaAly.this.OooOO0O();
                }
            });
        }
    }
}
