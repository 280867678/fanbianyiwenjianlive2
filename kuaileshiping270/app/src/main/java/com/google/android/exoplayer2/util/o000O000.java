package com.google.android.exoplayer2.util;

import android.graphics.SurfaceTexture;
import android.media.MediaPlayer;
import android.media.PlaybackParams;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;
import java.util.Map;

/* loaded from: classes3.dex */
public class o000O000 extends o000 implements MediaPlayer.OnPreparedListener, MediaPlayer.OnCompletionListener, MediaPlayer.OnBufferingUpdateListener, MediaPlayer.OnSeekCompleteListener, MediaPlayer.OnErrorListener, MediaPlayer.OnInfoListener, MediaPlayer.OnVideoSizeChangedListener {
    public MediaPlayer OooO0Oo;

    public static /* synthetic */ void OooOO0(MediaPlayer mediaPlayer, HandlerThread handlerThread) {
        mediaPlayer.setSurface(null);
        mediaPlayer.release();
        handlerThread.quit();
    }

    public /* synthetic */ void OooO() {
        try {
            MediaPlayer mediaPlayer = new MediaPlayer();
            this.OooO0Oo = mediaPlayer;
            mediaPlayer.setAudioStreamType(3);
            this.OooO0Oo.setLooping(this.jzvd.jzDataSource.OooO0o0);
            this.OooO0Oo.setOnPreparedListener(this);
            this.OooO0Oo.setOnCompletionListener(this);
            this.OooO0Oo.setOnBufferingUpdateListener(this);
            this.OooO0Oo.setScreenOnWhilePlaying(true);
            this.OooO0Oo.setOnSeekCompleteListener(this);
            this.OooO0Oo.setOnErrorListener(this);
            this.OooO0Oo.setOnInfoListener(this);
            this.OooO0Oo.setOnVideoSizeChangedListener(this);
            MediaPlayer.class.getDeclaredMethod("setDataSource", String.class, Map.class).invoke(this.OooO0Oo, this.jzvd.jzDataSource.OooO0Oo().toString(), this.jzvd.jzDataSource.OooO0Oo);
            this.OooO0Oo.prepareAsync();
            this.OooO0Oo.setSurface(new Surface(o000.SAVED_SURFACE));
        } catch (Exception e) {
            e.printStackTrace();
        }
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

    public /* synthetic */ void OooO0oO(int i, int i2) {
        this.jzvd.onVideoSizeChanged(i, i2);
    }

    public /* synthetic */ void OooO0oo() {
        this.OooO0Oo.pause();
    }

    public /* synthetic */ void OooOO0O(long j) {
        try {
            this.OooO0Oo.seekTo((int) j);
        } catch (IllegalStateException e) {
            e.printStackTrace();
        }
    }

    public /* synthetic */ void OooOO0o(float f, float f2) {
        MediaPlayer mediaPlayer = this.OooO0Oo;
        if (mediaPlayer != null) {
            mediaPlayer.setVolume(f, f2);
        }
    }

    public /* synthetic */ void OooOOO0() {
        this.OooO0Oo.start();
    }

    @Override // com.google.android.exoplayer2.util.o000
    public long getCurrentPosition() {
        MediaPlayer mediaPlayer = this.OooO0Oo;
        if (mediaPlayer != null) {
            return mediaPlayer.getCurrentPosition();
        }
        return 0L;
    }

    @Override // com.google.android.exoplayer2.util.o000
    public long getDuration() {
        MediaPlayer mediaPlayer = this.OooO0Oo;
        if (mediaPlayer != null) {
            return mediaPlayer.getDuration();
        }
        return 0L;
    }

    @Override // com.google.android.exoplayer2.util.o000
    public boolean isPlaying() {
        return this.OooO0Oo.isPlaying();
    }

    @Override // android.media.MediaPlayer.OnBufferingUpdateListener
    public void onBufferingUpdate(MediaPlayer mediaPlayer, final int i) {
        this.handler.post(new Runnable() { // from class: com.google.android.exoplayer2.util.o00000
            @Override // java.lang.Runnable
            public final void run() {
                o000O000.this.OooO00o(i);
            }
        });
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public void onCompletion(MediaPlayer mediaPlayer) {
        this.handler.post(new Runnable() { // from class: com.google.android.exoplayer2.util.o0000Ooo
            @Override // java.lang.Runnable
            public final void run() {
                o000O000.this.OooO0O0();
            }
        });
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public boolean onError(MediaPlayer mediaPlayer, final int i, final int i2) {
        this.handler.post(new Runnable() { // from class: com.google.android.exoplayer2.util.o000OOo
            @Override // java.lang.Runnable
            public final void run() {
                o000O000.this.OooO0OO(i, i2);
            }
        });
        return true;
    }

    @Override // android.media.MediaPlayer.OnInfoListener
    public boolean onInfo(MediaPlayer mediaPlayer, final int i, final int i2) {
        this.handler.post(new Runnable() { // from class: com.google.android.exoplayer2.util.o000000
            @Override // java.lang.Runnable
            public final void run() {
                o000O000.this.OooO0Oo(i, i2);
            }
        });
        return false;
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public void onPrepared(MediaPlayer mediaPlayer) {
        this.handler.post(new Runnable() { // from class: com.google.android.exoplayer2.util.o0000O00
            @Override // java.lang.Runnable
            public final void run() {
                o000O000.this.OooO0o0();
            }
        });
    }

    @Override // android.media.MediaPlayer.OnSeekCompleteListener
    public void onSeekComplete(MediaPlayer mediaPlayer) {
        this.handler.post(new Runnable() { // from class: com.google.android.exoplayer2.util.o00000OO
            @Override // java.lang.Runnable
            public final void run() {
                o000O000.this.OooO0o();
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

    @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
    public void onVideoSizeChanged(MediaPlayer mediaPlayer, final int i, final int i2) {
        this.handler.post(new Runnable() { // from class: com.google.android.exoplayer2.util.o0000
            @Override // java.lang.Runnable
            public final void run() {
                o000O000.this.OooO0oO(i, i2);
            }
        });
    }

    @Override // com.google.android.exoplayer2.util.o000
    public void pause() {
        this.mMediaHandler.post(new Runnable() { // from class: com.google.android.exoplayer2.util.o00000O
            @Override // java.lang.Runnable
            public final void run() {
                o000O000.this.OooO0oo();
            }
        });
    }

    @Override // com.google.android.exoplayer2.util.o000
    public void prepare() {
        release();
        HandlerThread handlerThread = new HandlerThread(o000O00.TAG);
        this.mMediaHandlerThread = handlerThread;
        handlerThread.start();
        this.mMediaHandler = new Handler(this.mMediaHandlerThread.getLooper());
        this.handler = new Handler();
        this.mMediaHandler.post(new Runnable() { // from class: com.google.android.exoplayer2.util.o0OO00O
            @Override // java.lang.Runnable
            public final void run() {
                o000O000.this.OooO();
            }
        });
    }

    @Override // com.google.android.exoplayer2.util.o000
    public void release() {
        final HandlerThread handlerThread;
        final MediaPlayer mediaPlayer;
        Handler handler = this.mMediaHandler;
        if (handler != null && (handlerThread = this.mMediaHandlerThread) != null && (mediaPlayer = this.OooO0Oo) != null) {
            o000.SAVED_SURFACE = null;
            handler.post(new Runnable() { // from class: com.google.android.exoplayer2.util.o00000O0
                @Override // java.lang.Runnable
                public final void run() {
                    o000O000.OooOO0(mediaPlayer, handlerThread);
                }
            });
            this.OooO0Oo = null;
        }
    }

    @Override // com.google.android.exoplayer2.util.o000
    public void seekTo(final long j) {
        this.mMediaHandler.post(new Runnable() { // from class: com.google.android.exoplayer2.util.o0O0O00
            @Override // java.lang.Runnable
            public final void run() {
                o000O000.this.OooOO0O(j);
            }
        });
    }

    @Override // com.google.android.exoplayer2.util.o000
    public void setSpeed(float f) {
        if (Build.VERSION.SDK_INT >= 23) {
            PlaybackParams playbackParams = this.OooO0Oo.getPlaybackParams();
            playbackParams.setSpeed(f);
            this.OooO0Oo.setPlaybackParams(playbackParams);
        }
    }

    @Override // com.google.android.exoplayer2.util.o000
    public void setSurface(Surface surface) {
        this.OooO0Oo.setSurface(surface);
    }

    @Override // com.google.android.exoplayer2.util.o000
    public void setVolume(final float f, final float f2) {
        Handler handler = this.mMediaHandler;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.google.android.exoplayer2.util.oo0o0Oo
                @Override // java.lang.Runnable
                public final void run() {
                    o000O000.this.OooOO0o(f, f2);
                }
            });
        }
    }

    @Override // com.google.android.exoplayer2.util.o000
    public void start() {
        this.mMediaHandler.post(new Runnable() { // from class: com.google.android.exoplayer2.util.o000000O
            @Override // java.lang.Runnable
            public final void run() {
                o000O000.this.OooOOO0();
            }
        });
    }
}
