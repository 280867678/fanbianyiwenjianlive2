package com.pili.pldroid.player.widget;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import com.amap.api.maps.utils.SpatialRelationUtil;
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

@TargetApi(16)
/* loaded from: classes.dex */
public class PLVideoTextureView extends PLBaseVideoView {
    public static final int SPLIT_MODE_HORIZONTAL = 5678;
    public static final int SPLIT_MODE_NONE = 6789;
    public static final int SPLIT_MODE_VERTICAL = 4567;

    /* renamed from: c */
    private View f17311c;

    /* renamed from: d */
    private C3718a f17312d;

    /* renamed from: f */
    private SurfaceTexture f17314f;

    /* renamed from: e */
    private int f17313e = 0;

    /* renamed from: g */
    private int f17315g = SPLIT_MODE_NONE;

    /* renamed from: h */
    private int f17316h = -1;

    /* renamed from: i */
    private int f17317i = -1;

    /* renamed from: j */
    private Matrix f17318j = new Matrix();

    /* renamed from: k */
    private float f17319k = -1.0f;

    /* renamed from: l */
    private float f17320l = -1.0f;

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

    public PLVideoTextureView(Context context) {
        super(context);
    }

    public PLVideoTextureView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public PLVideoTextureView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @TargetApi(21)
    public PLVideoTextureView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }

    public TextureView getTextureView() {
        return this.f17312d;
    }

    public void setMirror(boolean z) {
        setScaleX(z ? -1.0f : 1.0f);
    }

    public boolean setDisplayOrientation(int i) {
        if (i != 0 && i != 90 && i != 180 && i != 270) {
            return false;
        }
        int i2 = i % SpatialRelationUtil.A_CIRCLE_DEGREE;
        if (this.f17313e == i2) {
            return true;
        }
        this.f17313e = i2;
        invalidate();
        requestLayout();
        return true;
    }

    public int getDisplayOrientation() {
        return this.f17313e;
    }

    public void setSplitMode(int i, int i2, int i3) {
        this.f17315g = i;
        this.f17316h = i2;
        this.f17317i = i3;
    }

    public void disableSplitMode() {
        this.f17315g = SPLIT_MODE_NONE;
        this.f17316h = -1;
        this.f17317i = -1;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        this.f17311c = getChildAt(0);
        View view = this.f17311c;
        if (view != null) {
            view.setPivotX(0.0f);
            this.f17311c.setPivotY(0.0f);
        }
        super.onAttachedToWindow();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (this.f17311c == null) {
            super.onLayout(z, i, i2, i3, i4);
            return;
        }
        int i5 = i3 - i;
        int i6 = i4 - i2;
        int i7 = this.f17313e;
        if (i7 != 0) {
            if (i7 != 90) {
                if (i7 != 180) {
                    if (i7 != 270) {
                        return;
                    }
                }
            }
            this.f17311c.layout(0, 0, i6, i5);
            return;
        }
        this.f17311c.layout(0, 0, i5, i6);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0072  */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void onMeasure(int r6, int r7) {
        /*
            r5 = this;
            android.view.View r0 = r5.f17311c
            if (r0 != 0) goto L_0x0008
            super.onMeasure(r6, r7)
            return
        L_0x0008:
            int r0 = r5.f17313e
            r1 = 270(0x10e, float:3.78E-43)
            r2 = 180(0xb4, float:2.52E-43)
            r3 = 90
            r4 = 0
            if (r0 == 0) goto L_0x002d
            if (r0 == r3) goto L_0x001b
            if (r0 == r2) goto L_0x002d
            if (r0 == r1) goto L_0x001b
            r6 = 0
            goto L_0x003e
        L_0x001b:
            android.view.View r0 = r5.f17311c
            r5.measureChild(r0, r7, r6)
            android.view.View r6 = r5.f17311c
            int r4 = r6.getMeasuredHeight()
            android.view.View r6 = r5.f17311c
            int r6 = r6.getMeasuredWidth()
            goto L_0x003e
        L_0x002d:
            android.view.View r0 = r5.f17311c
            r5.measureChild(r0, r6, r7)
            android.view.View r6 = r5.f17311c
            int r4 = r6.getMeasuredWidth()
            android.view.View r6 = r5.f17311c
            int r6 = r6.getMeasuredHeight()
        L_0x003e:
            r5.setMeasuredDimension(r4, r6)
            int r7 = r5.f17313e
            r0 = 0
            if (r7 == 0) goto L_0x0072
            if (r7 == r3) goto L_0x0066
            if (r7 == r2) goto L_0x0059
            if (r7 == r1) goto L_0x004d
            goto L_0x007c
        L_0x004d:
            android.view.View r6 = r5.f17311c
            float r7 = (float) r4
            r6.setTranslationX(r7)
            android.view.View r6 = r5.f17311c
            r6.setTranslationY(r0)
            goto L_0x007c
        L_0x0059:
            android.view.View r7 = r5.f17311c
            float r0 = (float) r4
            r7.setTranslationX(r0)
            android.view.View r7 = r5.f17311c
            float r6 = (float) r6
            r7.setTranslationY(r6)
            goto L_0x007c
        L_0x0066:
            android.view.View r7 = r5.f17311c
            r7.setTranslationX(r0)
            android.view.View r7 = r5.f17311c
            float r6 = (float) r6
            r7.setTranslationY(r6)
            goto L_0x007c
        L_0x0072:
            android.view.View r6 = r5.f17311c
            r6.setTranslationX(r0)
            android.view.View r6 = r5.f17311c
            r6.setTranslationY(r0)
        L_0x007c:
            android.view.View r6 = r5.f17311c
            int r7 = r5.f17313e
            int r7 = -r7
            float r7 = (float) r7
            r6.setRotation(r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pili.pldroid.player.widget.PLVideoTextureView.onMeasure(int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.pili.pldroid.player.widget.PLBaseVideoView
    /* renamed from: a */
    public void mo6746a(Context context) {
        this.f17312d = new C3718a(context);
        super.mo6746a(context);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m6753d();
    }

    /* renamed from: d */
    private void m6753d() {
        SurfaceTexture surfaceTexture = this.f17314f;
        if (surfaceTexture != null) {
            surfaceTexture.release();
            this.f17314f = null;
        }
    }

    @Override // com.pili.pldroid.player.widget.PLBaseVideoView
    protected PLBaseVideoView.AbstractC3733a getRenderView() {
        return this.f17312d;
    }

    /* renamed from: com.pili.pldroid.player.widget.PLVideoTextureView$a */
    /* loaded from: classes.dex */
    protected class C3718a extends TextureView implements PLBaseVideoView.AbstractC3733a {

        /* renamed from: b */
        private PLBaseVideoView.AbstractC3733a.AbstractC3734a f17322b;

        /* renamed from: c */
        private int f17323c = 0;

        /* renamed from: d */
        private int f17324d = 0;

        /* renamed from: e */
        private TextureView.SurfaceTextureListener f17325e = new TextureView.SurfaceTextureListener() { // from class: com.pili.pldroid.player.widget.PLVideoTextureView.a.1
            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
                PLVideoTextureView.this.f17314f = surfaceTexture;
                if (C3718a.this.f17322b != null) {
                    C3718a.this.f17322b.mo6709a(new Surface(surfaceTexture), i, i2);
                }
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
                if (C3718a.this.f17322b != null) {
                    C3718a.this.f17322b.mo6708b(new Surface(surfaceTexture), i, i2);
                }
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
                if (C3718a.this.f17322b == null) {
                    return false;
                }
                C3718a.this.f17322b.mo6710a(new Surface(surfaceTexture));
                return false;
            }
        };

        @Override // com.pili.pldroid.player.widget.PLBaseVideoView.AbstractC3733a
        public View getView() {
            return this;
        }

        public C3718a(Context context) {
            super(context);
            setSurfaceTextureListener(this.f17325e);
        }

        @Override // android.view.View
        protected void onMeasure(int i, int i2) {
            ViewMeasurer.C3717a a = ViewMeasurer.m6760a(PLVideoTextureView.this.getDisplayAspectRatio(), i, i2, this.f17323c, this.f17324d, PLVideoTextureView.this.f17315g, PLVideoTextureView.this.f17316h, PLVideoTextureView.this.f17317i);
            if (a.f17307a == 0 || a.f17308b == 0 || a.f17309c == 0 || a.f17310d == 0) {
                setMeasuredDimension(a.f17307a, a.f17308b);
                return;
            }
            int i3 = PLVideoTextureView.this.f17315g;
            if (i3 == 4567) {
                PLVideoTextureView.this.f17319k = (a.f17309c / a.f17307a) * (a.f17308b / a.f17310d);
                PLVideoTextureView.this.f17320l = 1.0f;
                if (((int) (a.f17309c * PLVideoTextureView.this.f17319k)) <= a.f17307a) {
                    PLVideoTextureView.this.f17319k = 1.0f;
                    PLVideoTextureView.this.f17320l = (a.f17310d / a.f17308b) * (a.f17307a / a.f17309c);
                }
            } else if (i3 == 5678) {
                PLVideoTextureView.this.f17319k = 1.0f;
                PLVideoTextureView.this.f17320l = (a.f17310d / a.f17308b) * (a.f17307a / a.f17309c);
                if (((int) (a.f17310d * PLVideoTextureView.this.f17320l)) <= a.f17308b) {
                    PLVideoTextureView.this.f17319k = (a.f17309c / a.f17307a) * (a.f17308b / a.f17310d);
                    PLVideoTextureView.this.f17320l = 1.0f;
                }
            } else if (i3 == 6789) {
                PLVideoTextureView.this.f17319k = -1.0f;
                PLVideoTextureView.this.f17320l = -1.0f;
            }
            if (PLVideoTextureView.this.f17319k == -1.0f && PLVideoTextureView.this.f17320l == -1.0f) {
                PLVideoTextureView.this.f17318j.setScale(1.0f, 1.0f);
            } else {
                PLVideoTextureView.this.f17318j.setScale(PLVideoTextureView.this.f17319k, PLVideoTextureView.this.f17320l, a.f17307a / 2.0f, a.f17308b / 2.0f);
            }
            setTransform(PLVideoTextureView.this.f17318j);
            setMeasuredDimension(a.f17307a, a.f17308b);
        }

        @Override // com.pili.pldroid.player.widget.PLBaseVideoView.AbstractC3733a
        /* renamed from: a */
        public void mo6711a(int i, int i2) {
            this.f17323c = i;
            this.f17324d = i2;
            requestLayout();
        }

        @Override // com.pili.pldroid.player.widget.PLBaseVideoView.AbstractC3733a
        public void setRenderCallback(PLBaseVideoView.AbstractC3733a.AbstractC3734a aVar) {
            this.f17322b = aVar;
        }
    }
}
