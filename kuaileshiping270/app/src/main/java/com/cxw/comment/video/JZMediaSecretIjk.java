package com.cxw.comment.video;

import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;
import com.cxw.comment.video.JZMediaSecretIjk;
import com.google.android.exoplayer2.extractor.p029ts.PsExtractor;
import com.google.android.exoplayer2.util.C1297cs;
import com.google.android.exoplayer2.util.o000;
import com.google.android.exoplayer2.util.o000O00;
import java.io.IOException;
import tv.danmaku.ijk.media.player.IMediaPlayer;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;
import tv.danmaku.ijk.media.player.IjkTimedText;

/* loaded from: classes3.dex */
public class JZMediaSecretIjk extends o000 implements IMediaPlayer.OnPreparedListener, IMediaPlayer.OnVideoSizeChangedListener, IMediaPlayer.OnCompletionListener, IMediaPlayer.OnErrorListener, IMediaPlayer.OnInfoListener, IMediaPlayer.OnBufferingUpdateListener, IMediaPlayer.OnSeekCompleteListener, IMediaPlayer.OnTimedTextListener {
    public IjkMediaPlayer ijkMediaPlayer;

    public JZMediaSecretIjk(o000O00 o000o00) {
        super(o000o00);
    }

    public static /* synthetic */ void OooO(IjkMediaPlayer ijkMediaPlayer, HandlerThread handlerThread) {
        ijkMediaPlayer.setSurface(null);
        ijkMediaPlayer.release();
        handlerThread.quit();
    }

    public /* synthetic */ void OooO00o(int i) {
        this.jzvd.setBufferProgress(i);
    }

    public /* synthetic */ void OooO0O0() {
        this.jzvd.onCompletion();
    }

    public /* synthetic */ void OooO0OO(int i, int i2) {
        this.jzvd.onError(i, i2);
    }

    public /* synthetic */ void OooO0Oo(int i, int i2) {
        this.jzvd.onInfo(i, i2);
    }

    public /* synthetic */ void OooO0o() {
        this.jzvd.onSeekComplete();
    }

    public /* synthetic */ void OooO0o0() {
        this.jzvd.onPrepared();
    }

    public /* synthetic */ void OooO0oO(IMediaPlayer iMediaPlayer) {
        this.jzvd.onVideoSizeChanged(iMediaPlayer.getVideoWidth(), iMediaPlayer.getVideoHeight());
    }

    public /* synthetic */ void OooO0oo() {
        IjkMediaPlayer ijkMediaPlayer = new IjkMediaPlayer();
        this.ijkMediaPlayer = ijkMediaPlayer;
        ijkMediaPlayer.setAudioStreamType(3);
        this.ijkMediaPlayer.setOption(4, "mediacodec", 1L);
        this.ijkMediaPlayer.setOption(4, "mediacodec-auto-rotate", 1L);
        this.ijkMediaPlayer.setOption(4, "mediacodec-handle-resolution-change", 1L);
        this.ijkMediaPlayer.setOption(4, "opensles", 0L);
        this.ijkMediaPlayer.setOption(4, "overlay-format", 842225234L);
        this.ijkMediaPlayer.setOption(4, "framedrop", 1L);
        this.ijkMediaPlayer.setOption(4, "start-on-prepared", 0L);
        this.ijkMediaPlayer.setOption(1, "http-detect-range-support", 0L);
        this.ijkMediaPlayer.setOption(2, "skip_loop_filter", 0L);
        this.ijkMediaPlayer.setOption(4, "max-buffer-size", PsExtractor.MAX_SEARCH_LENGTH);
        this.ijkMediaPlayer.setOption(4, "enable-accurate-seek", 1L);
        this.ijkMediaPlayer.setOption(1, "reconnect", 1L);
        this.ijkMediaPlayer.setOption(1, "dns_cache_clear", 1L);
        this.ijkMediaPlayer.setOption(1, "fflags", "fastseek");
        this.ijkMediaPlayer.setOption(1, "probesize", 10240L);
        this.ijkMediaPlayer.setOption(4, "soundtouch", 1L);
        this.ijkMediaPlayer.setOption(4, "cache2-dir", "");
        this.ijkMediaPlayer.setOption(4, "cache2-dir-max-size", 209715200L);
        this.ijkMediaPlayer.setOption(4, "hls-base64-key", C1297cs.OooO0O0("saIZXc4yMvq0Iz56"));
        this.ijkMediaPlayer.setOnPreparedListener(this);
        this.ijkMediaPlayer.setOnVideoSizeChangedListener(this);
        this.ijkMediaPlayer.setOnCompletionListener(this);
        this.ijkMediaPlayer.setOnErrorListener(this);
        this.ijkMediaPlayer.setOnInfoListener(this);
        this.ijkMediaPlayer.setOnBufferingUpdateListener(this);
        this.ijkMediaPlayer.setOnSeekCompleteListener(this);
        this.ijkMediaPlayer.setOnTimedTextListener(this);
        try {
            this.ijkMediaPlayer.setDataSource(this.jzvd.jzDataSource.OooO0Oo().toString());
            this.ijkMediaPlayer.setAudioStreamType(3);
            this.ijkMediaPlayer.setScreenOnWhilePlaying(true);
            this.ijkMediaPlayer.prepareAsync();
            this.ijkMediaPlayer.setSurface(new Surface(this.jzvd.textureView.getSurfaceTexture()));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override // com.google.android.exoplayer2.util.o000
    public long getCurrentPosition() {
        return this.ijkMediaPlayer.getCurrentPosition();
    }

    @Override // com.google.android.exoplayer2.util.o000
    public long getDuration() {
        IjkMediaPlayer ijkMediaPlayer = this.ijkMediaPlayer;
        if (ijkMediaPlayer == null) {
            return 0L;
        }
        return ijkMediaPlayer.getDuration();
    }

    @Override // com.google.android.exoplayer2.util.o000
    public boolean isPlaying() {
        return this.ijkMediaPlayer.isPlaying();
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnBufferingUpdateListener
    public void onBufferingUpdate(IMediaPlayer iMediaPlayer, final int i) {
        this.handler.post(new Runnable() { // from class: com.google.android.exoplayer2.util.v2
            @Override // java.lang.Runnable
            public final void run() {
                JZMediaSecretIjk.this.OooO00o(i);
            }
        });
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnCompletionListener
    public void onCompletion(IMediaPlayer iMediaPlayer) {
        this.handler.post(new Runnable() { // from class: com.google.android.exoplayer2.util.p2
            @Override // java.lang.Runnable
            public final void run() {
                JZMediaSecretIjk.this.OooO0O0();
            }
        });
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnErrorListener
    public boolean onError(IMediaPlayer iMediaPlayer, final int i, final int i2) {
        this.handler.post(new Runnable() { // from class: com.google.android.exoplayer2.util.r2
            @Override // java.lang.Runnable
            public final void run() {
                JZMediaSecretIjk.this.OooO0OO(i, i2);
            }
        });
        return true;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnInfoListener
    public boolean onInfo(IMediaPlayer iMediaPlayer, final int i, final int i2) {
        this.handler.post(new Runnable() { // from class: com.google.android.exoplayer2.util.s2
            @Override // java.lang.Runnable
            public final void run() {
                JZMediaSecretIjk.this.OooO0Oo(i, i2);
            }
        });
        return false;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnPreparedListener
    public void onPrepared(IMediaPlayer iMediaPlayer) {
        this.handler.post(new Runnable() { // from class: com.google.android.exoplayer2.util.u2
            @Override // java.lang.Runnable
            public final void run() {
                JZMediaSecretIjk.this.OooO0o0();
            }
        });
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnSeekCompleteListener
    public void onSeekComplete(IMediaPlayer iMediaPlayer) {
        this.handler.post(new Runnable() { // from class: com.google.android.exoplayer2.util.n2
            @Override // java.lang.Runnable
            public final void run() {
                JZMediaSecretIjk.this.OooO0o();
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
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnTimedTextListener
    public void onTimedText(IMediaPlayer iMediaPlayer, IjkTimedText ijkTimedText) {
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnVideoSizeChangedListener
    public void onVideoSizeChanged(final IMediaPlayer iMediaPlayer, int i, int i2, int i3, int i4) {
        this.handler.post(new Runnable() { // from class: com.google.android.exoplayer2.util.o2
            @Override // java.lang.Runnable
            public final void run() {
                JZMediaSecretIjk.this.OooO0oO(iMediaPlayer);
            }
        });
    }

    @Override // com.google.android.exoplayer2.util.o000
    public void pause() {
        this.ijkMediaPlayer.pause();
    }

    @Override // com.google.android.exoplayer2.util.o000
    public void prepare() {
        release();
        HandlerThread handlerThread = new HandlerThread(o000O00.TAG);
        this.mMediaHandlerThread = handlerThread;
        handlerThread.start();
        this.mMediaHandler = new Handler(this.mMediaHandlerThread.getLooper());
        this.handler = new Handler();
        this.mMediaHandler.post(new Runnable() { // from class: com.google.android.exoplayer2.util.t2
            @Override // java.lang.Runnable
            public final void run() {
                JZMediaSecretIjk.this.OooO0oo();
            }
        });
    }

    @Override // com.google.android.exoplayer2.util.o000
    public void release() {
        final HandlerThread handlerThread;
        final IjkMediaPlayer ijkMediaPlayer;
        Handler handler = this.mMediaHandler;
        if (handler != null && (handlerThread = this.mMediaHandlerThread) != null && (ijkMediaPlayer = this.ijkMediaPlayer) != null) {
            o000.SAVED_SURFACE = null;
            handler.post(new Runnable() { // from class: com.google.android.exoplayer2.util.q2
                @Override // java.lang.Runnable
                public final void run() {
                    JZMediaSecretIjk.OooO(IjkMediaPlayer.this, handlerThread);
                }
            });
            this.ijkMediaPlayer = null;
        }
    }

    @Override // com.google.android.exoplayer2.util.o000
    public void seekTo(long j) {
        this.ijkMediaPlayer.seekTo(j);
    }

    @Override // com.google.android.exoplayer2.util.o000
    public void setSpeed(float f) {
        this.ijkMediaPlayer.setSpeed(f);
    }

    @Override // com.google.android.exoplayer2.util.o000
    public void setSurface(Surface surface) {
        this.ijkMediaPlayer.setSurface(surface);
    }

    @Override // com.google.android.exoplayer2.util.o000
    public void setVolume(float f, float f2) {
        this.ijkMediaPlayer.setVolume(f, f2);
    }

    @Override // com.google.android.exoplayer2.util.o000
    public void start() {
        IjkMediaPlayer ijkMediaPlayer = this.ijkMediaPlayer;
        if (ijkMediaPlayer != null) {
            ijkMediaPlayer.start();
        }
    }
}
