package com.pili.pldroid.player.widget;

import android.annotation.TargetApi;
import android.content.Context;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import com.pili.pldroid.player.AVOptions;
import com.pili.pldroid.player.IMediaController;
import com.pili.pldroid.player.PLOnAudioFrameListener;
import com.pili.pldroid.player.PLOnBufferingUpdateListener;
import com.pili.pldroid.player.PLOnCompletionListener;
import com.pili.pldroid.player.PLOnErrorListener;
import com.pili.pldroid.player.PLOnImageCapturedListener;
import com.pili.pldroid.player.PLOnInfoListener;
import com.pili.pldroid.player.PLOnPreparedListener;
import com.pili.pldroid.player.PLOnSeekCompleteListener;
import com.pili.pldroid.player.PLOnVideoFrameListener;
import com.pili.pldroid.player.PLOnVideoSizeChangedListener;
import com.pili.pldroid.player.PlayerState;
import com.pili.pldroid.player.common.ViewMeasurer;
import com.pili.pldroid.player.widget.PLBaseVideoView;
import java.math.BigInteger;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class PLVideoView extends PLBaseVideoView {

    /* renamed from: c */
    private C3720a f17327c;

    @Override // com.pili.pldroid.player.widget.PLBaseVideoView
    public /* bridge */ /* synthetic */ void addCache(String str) {
        super.addCache(str);
    }

    @Override // com.pili.pldroid.player.widget.PLBaseVideoView
    public /* bridge */ /* synthetic */ void addIOCache(String str) {
        super.addIOCache(str);
    }

    @Override // com.pili.pldroid.player.widget.PLBaseVideoView, com.pili.pldroid.player.IMediaController.MediaPlayerControl
    public /* bridge */ /* synthetic */ boolean canPause() {
        return super.canPause();
    }

    @Override // com.pili.pldroid.player.widget.PLBaseVideoView, com.pili.pldroid.player.IMediaController.MediaPlayerControl
    public /* bridge */ /* synthetic */ boolean canSeekBackward() {
        return super.canSeekBackward();
    }

    @Override // com.pili.pldroid.player.widget.PLBaseVideoView, com.pili.pldroid.player.IMediaController.MediaPlayerControl
    public /* bridge */ /* synthetic */ boolean canSeekForward() {
        return super.canSeekForward();
    }

    @Override // com.pili.pldroid.player.widget.PLBaseVideoView
    public /* bridge */ /* synthetic */ void captureImage(long j) {
        super.captureImage(j);
    }

    @Override // com.pili.pldroid.player.widget.PLBaseVideoView
    public /* bridge */ /* synthetic */ void delCache(String str) {
        super.delCache(str);
    }

    @Override // com.pili.pldroid.player.widget.PLBaseVideoView
    public /* bridge */ /* synthetic */ void delIOCache(String str) {
        super.delIOCache(str);
    }

    @Override // com.pili.pldroid.player.widget.PLBaseVideoView, com.pili.pldroid.player.IMediaController.MediaPlayerControl
    public /* bridge */ /* synthetic */ int getBufferPercentage() {
        return super.getBufferPercentage();
    }

    @Override // com.pili.pldroid.player.widget.PLBaseVideoView, com.pili.pldroid.player.IMediaController.MediaPlayerControl
    public /* bridge */ /* synthetic */ long getCurrentPosition() {
        return super.getCurrentPosition();
    }

    @Override // com.pili.pldroid.player.widget.PLBaseVideoView
    public /* bridge */ /* synthetic */ int getDisplayAspectRatio() {
        return super.getDisplayAspectRatio();
    }

    @Override // com.pili.pldroid.player.widget.PLBaseVideoView, com.pili.pldroid.player.IMediaController.MediaPlayerControl
    public /* bridge */ /* synthetic */ long getDuration() {
        return super.getDuration();
    }

    @Override // com.pili.pldroid.player.widget.PLBaseVideoView
    public /* bridge */ /* synthetic */ BigInteger getHttpBufferSize() {
        return super.getHttpBufferSize();
    }

    @Override // com.pili.pldroid.player.widget.PLBaseVideoView
    public /* bridge */ /* synthetic */ HashMap getMetadata() {
        return super.getMetadata();
    }

    @Override // com.pili.pldroid.player.widget.PLBaseVideoView
    public /* bridge */ /* synthetic */ PlayerState getPlayerState() {
        return super.getPlayerState();
    }

    @Override // com.pili.pldroid.player.widget.PLBaseVideoView
    public /* bridge */ /* synthetic */ String getResponseInfo() {
        return super.getResponseInfo();
    }

    @Override // com.pili.pldroid.player.widget.PLBaseVideoView
    public /* bridge */ /* synthetic */ long getRtmpAudioTimestamp() {
        return super.getRtmpAudioTimestamp();
    }

    @Override // com.pili.pldroid.player.widget.PLBaseVideoView
    public /* bridge */ /* synthetic */ long getRtmpVideoTimestamp() {
        return super.getRtmpVideoTimestamp();
    }

    @Override // com.pili.pldroid.player.widget.PLBaseVideoView
    public /* bridge */ /* synthetic */ long getVideoBitrate() {
        return super.getVideoBitrate();
    }

    @Override // com.pili.pldroid.player.widget.PLBaseVideoView
    public /* bridge */ /* synthetic */ int getVideoFps() {
        return super.getVideoFps();
    }

    @Override // com.pili.pldroid.player.widget.PLBaseVideoView
    public /* bridge */ /* synthetic */ boolean isLooping() {
        return super.isLooping();
    }

    @Override // com.pili.pldroid.player.widget.PLBaseVideoView, com.pili.pldroid.player.IMediaController.MediaPlayerControl
    public /* bridge */ /* synthetic */ boolean isPlaying() {
        return super.isPlaying();
    }

    @Override // com.pili.pldroid.player.widget.PLBaseVideoView, android.view.View, android.view.KeyEvent.Callback
    public /* bridge */ /* synthetic */ boolean onKeyDown(int i, KeyEvent keyEvent) {
        return super.onKeyDown(i, keyEvent);
    }

    @Override // com.pili.pldroid.player.widget.PLBaseVideoView, android.view.View
    public /* bridge */ /* synthetic */ boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.pili.pldroid.player.widget.PLBaseVideoView, android.view.View
    public /* bridge */ /* synthetic */ boolean onTrackballEvent(MotionEvent motionEvent) {
        return super.onTrackballEvent(motionEvent);
    }

    @Override // com.pili.pldroid.player.widget.PLBaseVideoView, com.pili.pldroid.player.IMediaController.MediaPlayerControl
    public /* bridge */ /* synthetic */ void pause() {
        super.pause();
    }

    @Override // com.pili.pldroid.player.widget.PLBaseVideoView, com.pili.pldroid.player.IMediaController.MediaPlayerControl
    public /* bridge */ /* synthetic */ void seekTo(long j) {
        super.seekTo(j);
    }

    @Override // com.pili.pldroid.player.widget.PLBaseVideoView
    public /* bridge */ /* synthetic */ void setAVOptions(AVOptions aVOptions) {
        super.setAVOptions(aVOptions);
    }

    @Override // com.pili.pldroid.player.widget.PLBaseVideoView
    public /* bridge */ /* synthetic */ void setBufferingEnabled(boolean z) {
        super.setBufferingEnabled(z);
    }

    @Override // com.pili.pldroid.player.widget.PLBaseVideoView
    public /* bridge */ /* synthetic */ void setBufferingIndicator(View view) {
        super.setBufferingIndicator(view);
    }

    @Override // com.pili.pldroid.player.widget.PLBaseVideoView
    public /* bridge */ /* synthetic */ void setCoverView(View view) {
        super.setCoverView(view);
    }

    @Override // com.pili.pldroid.player.widget.PLBaseVideoView
    public /* bridge */ /* synthetic */ void setDisplayAspectRatio(int i) {
        super.setDisplayAspectRatio(i);
    }

    @Override // com.pili.pldroid.player.widget.PLBaseVideoView
    public /* bridge */ /* synthetic */ void setIOCacheSize(long j) {
        super.setIOCacheSize(j);
    }

    @Override // com.pili.pldroid.player.widget.PLBaseVideoView
    public /* bridge */ /* synthetic */ void setLooping(boolean z) {
        super.setLooping(z);
    }

    @Override // com.pili.pldroid.player.widget.PLBaseVideoView
    public /* bridge */ /* synthetic */ void setMediaController(IMediaController iMediaController) {
        super.setMediaController(iMediaController);
    }

    @Override // com.pili.pldroid.player.widget.PLBaseVideoView
    public /* bridge */ /* synthetic */ void setOnAudioFrameListener(PLOnAudioFrameListener pLOnAudioFrameListener) {
        super.setOnAudioFrameListener(pLOnAudioFrameListener);
    }

    @Override // com.pili.pldroid.player.widget.PLBaseVideoView
    public /* bridge */ /* synthetic */ void setOnBufferingUpdateListener(PLOnBufferingUpdateListener pLOnBufferingUpdateListener) {
        super.setOnBufferingUpdateListener(pLOnBufferingUpdateListener);
    }

    @Override // com.pili.pldroid.player.widget.PLBaseVideoView
    public /* bridge */ /* synthetic */ void setOnCompletionListener(PLOnCompletionListener pLOnCompletionListener) {
        super.setOnCompletionListener(pLOnCompletionListener);
    }

    @Override // com.pili.pldroid.player.widget.PLBaseVideoView
    public /* bridge */ /* synthetic */ void setOnErrorListener(PLOnErrorListener pLOnErrorListener) {
        super.setOnErrorListener(pLOnErrorListener);
    }

    @Override // com.pili.pldroid.player.widget.PLBaseVideoView
    public /* bridge */ /* synthetic */ void setOnImageCapturedListener(PLOnImageCapturedListener pLOnImageCapturedListener) {
        super.setOnImageCapturedListener(pLOnImageCapturedListener);
    }

    @Override // com.pili.pldroid.player.widget.PLBaseVideoView
    public /* bridge */ /* synthetic */ void setOnInfoListener(PLOnInfoListener pLOnInfoListener) {
        super.setOnInfoListener(pLOnInfoListener);
    }

    @Override // com.pili.pldroid.player.widget.PLBaseVideoView
    public /* bridge */ /* synthetic */ void setOnPreparedListener(PLOnPreparedListener pLOnPreparedListener) {
        super.setOnPreparedListener(pLOnPreparedListener);
    }

    @Override // com.pili.pldroid.player.widget.PLBaseVideoView
    public /* bridge */ /* synthetic */ void setOnSeekCompleteListener(PLOnSeekCompleteListener pLOnSeekCompleteListener) {
        super.setOnSeekCompleteListener(pLOnSeekCompleteListener);
    }

    @Override // com.pili.pldroid.player.widget.PLBaseVideoView
    public /* bridge */ /* synthetic */ void setOnVideoFrameListener(PLOnVideoFrameListener pLOnVideoFrameListener) {
        super.setOnVideoFrameListener(pLOnVideoFrameListener);
    }

    @Override // com.pili.pldroid.player.widget.PLBaseVideoView
    public /* bridge */ /* synthetic */ void setOnVideoSizeChangedListener(PLOnVideoSizeChangedListener pLOnVideoSizeChangedListener) {
        super.setOnVideoSizeChangedListener(pLOnVideoSizeChangedListener);
    }

    @Override // com.pili.pldroid.player.widget.PLBaseVideoView
    public /* bridge */ /* synthetic */ boolean setPlaySpeed(float f) {
        return super.setPlaySpeed(f);
    }

    @Override // com.pili.pldroid.player.widget.PLBaseVideoView
    public /* bridge */ /* synthetic */ boolean setPlaySpeed(int i) {
        return super.setPlaySpeed(i);
    }

    @Override // com.pili.pldroid.player.widget.PLBaseVideoView
    public /* bridge */ /* synthetic */ void setScreenOnWhilePlaying(boolean z) {
        super.setScreenOnWhilePlaying(z);
    }

    @Override // com.pili.pldroid.player.widget.PLBaseVideoView
    public /* bridge */ /* synthetic */ void setVideoArea(int i, int i2, int i3, int i4) {
        super.setVideoArea(i, i2, i3, i4);
    }

    @Override // com.pili.pldroid.player.widget.PLBaseVideoView
    public /* bridge */ /* synthetic */ void setVideoEnabled(boolean z) {
        super.setVideoEnabled(z);
    }

    @Override // com.pili.pldroid.player.widget.PLBaseVideoView
    public /* bridge */ /* synthetic */ void setVideoPath(String str) {
        super.setVideoPath(str);
    }

    @Override // com.pili.pldroid.player.widget.PLBaseVideoView
    public /* bridge */ /* synthetic */ void setVideoPath(String str, Map map) {
        super.setVideoPath(str, map);
    }

    @Override // com.pili.pldroid.player.widget.PLBaseVideoView
    public /* bridge */ /* synthetic */ void setVideoURI(Uri uri) {
        super.setVideoURI(uri);
    }

    @Override // com.pili.pldroid.player.widget.PLBaseVideoView
    public /* bridge */ /* synthetic */ void setVideoURI(Uri uri, Map map) {
        super.setVideoURI(uri, map);
    }

    @Override // com.pili.pldroid.player.widget.PLBaseVideoView
    public /* bridge */ /* synthetic */ void setVolume(float f, float f2) {
        super.setVolume(f, f2);
    }

    @Override // com.pili.pldroid.player.widget.PLBaseVideoView
    public /* bridge */ /* synthetic */ void setWakeMode(Context context, int i) {
        super.setWakeMode(context, i);
    }

    @Override // com.pili.pldroid.player.widget.PLBaseVideoView, com.pili.pldroid.player.IMediaController.MediaPlayerControl
    public /* bridge */ /* synthetic */ void start() {
        super.start();
    }

    @Override // com.pili.pldroid.player.widget.PLBaseVideoView
    public /* bridge */ /* synthetic */ void stopPlayback() {
        super.stopPlayback();
    }

    public PLVideoView(Context context) {
        super(context);
    }

    public PLVideoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public PLVideoView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @TargetApi(21)
    public PLVideoView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }

    public SurfaceView getSurfaceView() {
        return this.f17327c;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.pili.pldroid.player.widget.PLBaseVideoView
    /* renamed from: a */
    public void mo6746a(Context context) {
        this.f17327c = new C3720a(context);
        super.mo6746a(context);
    }

    @Override // com.pili.pldroid.player.widget.PLBaseVideoView
    protected PLBaseVideoView.AbstractC3733a getRenderView() {
        return this.f17327c;
    }

    public void setZOrderOnTop(boolean z) {
        this.f17327c.setZOrderOnTop(z);
    }

    public void setZOrderMediaOverlay(boolean z) {
        this.f17327c.setZOrderMediaOverlay(z);
    }

    /* renamed from: com.pili.pldroid.player.widget.PLVideoView$a */
    /* loaded from: classes.dex */
    private class C3720a extends SurfaceView implements PLBaseVideoView.AbstractC3733a {

        /* renamed from: b */
        private PLBaseVideoView.AbstractC3733a.AbstractC3734a f17329b;

        /* renamed from: c */
        private int f17330c = 0;

        /* renamed from: d */
        private int f17331d = 0;

        /* renamed from: e */
        private SurfaceHolder.Callback f17332e = new SurfaceHolder.Callback() { // from class: com.pili.pldroid.player.widget.PLVideoView.a.1
            @Override // android.view.SurfaceHolder.Callback
            public void surfaceCreated(SurfaceHolder surfaceHolder) {
                if (C3720a.this.f17329b != null) {
                    C3720a.this.f17329b.mo6709a(surfaceHolder.getSurface(), 0, 0);
                }
            }

            @Override // android.view.SurfaceHolder.Callback
            public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
                if (C3720a.this.f17329b != null) {
                    C3720a.this.f17329b.mo6708b(surfaceHolder.getSurface(), i2, i3);
                }
            }

            @Override // android.view.SurfaceHolder.Callback
            public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
                if (C3720a.this.f17329b != null) {
                    C3720a.this.f17329b.mo6710a(surfaceHolder.getSurface());
                    PLVideoView.this.f17351a = null;
                }
            }
        };

        @Override // com.pili.pldroid.player.widget.PLBaseVideoView.AbstractC3733a
        public View getView() {
            return this;
        }

        public C3720a(Context context) {
            super(context);
            getHolder().addCallback(this.f17332e);
        }

        @Override // android.view.SurfaceView, android.view.View
        protected void onMeasure(int i, int i2) {
            ViewMeasurer.C3717a a = ViewMeasurer.m6760a(PLVideoView.this.getDisplayAspectRatio(), i, i2, this.f17330c, this.f17331d, PLVideoTextureView.SPLIT_MODE_NONE, -1, -1);
            setMeasuredDimension(a.f17307a, a.f17308b);
        }

        @Override // com.pili.pldroid.player.widget.PLBaseVideoView.AbstractC3733a
        /* renamed from: a */
        public void mo6711a(int i, int i2) {
            this.f17330c = i;
            this.f17331d = i2;
            getHolder().setFixedSize(i, i2);
            requestLayout();
        }

        @Override // com.pili.pldroid.player.widget.PLBaseVideoView.AbstractC3733a
        public void setRenderCallback(PLBaseVideoView.AbstractC3733a.AbstractC3734a aVar) {
            this.f17329b = aVar;
        }
    }
}
