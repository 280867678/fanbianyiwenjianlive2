package com;

import android.content.Context;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.net.Uri;
import android.opengl.GLES20;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.MediaController;
import java.io.IOException;
import java.util.Map;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;

/* compiled from: ۖۢۖۢۖۖۖۖۢۖۖۖۢۢۢۖۖۢۖۖۢۖۖۖۖۖۖۢۢۖ */
/* renamed from: com.qf */
/* loaded from: classes6.dex */
public class C11399qf extends TextureView implements MediaController.MediaPlayerControl {

    /* renamed from: A */
    public TextureView.SurfaceTextureListener f39003A;

    /* renamed from: a */
    public Uri f39004a;

    /* renamed from: b */
    public Map<String, String> f39005b;

    /* renamed from: c */
    public int f39006c;

    /* renamed from: d */
    public int f39007d;

    /* renamed from: e */
    public Surface f39008e;

    /* renamed from: f */
    public MediaPlayer f39009f;

    /* renamed from: g */
    public int f39010g;

    /* renamed from: h */
    public int f39011h;

    /* renamed from: i */
    public int f39012i;

    /* renamed from: j */
    public MediaController f39013j;

    /* renamed from: k */
    public MediaPlayer.OnCompletionListener f39014k;

    /* renamed from: l */
    public MediaPlayer.OnPreparedListener f39015l;

    /* renamed from: m */
    public int f39016m;

    /* renamed from: n */
    public MediaPlayer.OnErrorListener f39017n;

    /* renamed from: o */
    public MediaPlayer.OnInfoListener f39018o;

    /* renamed from: p */
    public int f39019p;

    /* renamed from: q */
    public boolean f39020q;

    /* renamed from: r */
    public boolean f39021r;

    /* renamed from: s */
    public boolean f39022s;

    /* renamed from: t */
    public boolean f39023t;

    /* renamed from: u */
    public MediaPlayer.OnVideoSizeChangedListener f39024u;

    /* renamed from: v */
    public MediaPlayer.OnPreparedListener f39025v;

    /* renamed from: w */
    public MediaPlayer.OnCompletionListener f39026w;

    /* renamed from: x */
    public MediaPlayer.OnInfoListener f39027x;

    /* renamed from: y */
    public MediaPlayer.OnErrorListener f39028y;

    /* renamed from: z */
    public MediaPlayer.OnBufferingUpdateListener f39029z;

    public C11399qf(Context context) {
        this(context, null);
    }

    public C11399qf(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public C11399qf(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f39006c = 0;
        this.f39007d = 0;
        this.f39008e = null;
        this.f39009f = null;
        this.f39023t = true;
        this.f39024u = new C11227pX(this);
        this.f39025v = new C11228pY(this);
        this.f39026w = new C11229pZ(this);
        this.f39027x = new C11394qa(this);
        this.f39028y = new C11396qc(this);
        this.f39029z = new C11397qd(this);
        TextureView$SurfaceTextureListenerC11398qe qeVar = new TextureView$SurfaceTextureListenerC11398qe(this);
        this.f39003A = qeVar;
        this.f39011h = 0;
        this.f39012i = 0;
        setSurfaceTextureListener(qeVar);
        setFocusable(true);
        setFocusableInTouchMode(true);
        requestFocus();
        this.f39006c = 0;
        this.f39007d = 0;
    }

    /* renamed from: a */
    public final void m33686a() {
        MediaController mediaController;
        if (this.f39009f != null && (mediaController = this.f39013j) != null) {
            mediaController.setMediaPlayer(this);
            this.f39013j.setAnchorView(getParent() instanceof View ? (View) getParent() : this);
            this.f39013j.setEnabled(m33684b());
        }
    }

    /* renamed from: a */
    public final void m33685a(boolean z) {
        MediaPlayer mediaPlayer = this.f39009f;
        if (mediaPlayer != null) {
            mediaPlayer.reset();
            this.f39009f.release();
            this.f39009f = null;
            this.f39006c = 0;
            if (z) {
                this.f39007d = 0;
            }
            if (this.f39023t) {
                ((AudioManager) getContext().getApplicationContext().getSystemService("audio")).abandonAudioFocus(null);
            }
        }
    }

    /* renamed from: b */
    public final boolean m33684b() {
        int i;
        return (this.f39009f == null || (i = this.f39006c) == -1 || i == 0 || i == 1) ? false : true;
    }

    /* renamed from: c */
    public final void m33683c() {
        StringBuilder sb;
        if (this.f39004a != null && this.f39008e != null) {
            m33685a(false);
            if (this.f39023t) {
                ((AudioManager) getContext().getApplicationContext().getSystemService("audio")).requestAudioFocus(null, 3, 1);
            }
            try {
                MediaPlayer mediaPlayer = new MediaPlayer();
                this.f39009f = mediaPlayer;
                if (this.f39010g != 0) {
                    mediaPlayer.setAudioSessionId(this.f39010g);
                } else {
                    this.f39010g = mediaPlayer.getAudioSessionId();
                }
                this.f39009f.setOnPreparedListener(this.f39025v);
                this.f39009f.setOnVideoSizeChangedListener(this.f39024u);
                this.f39009f.setOnCompletionListener(this.f39026w);
                this.f39009f.setOnErrorListener(this.f39028y);
                this.f39009f.setOnInfoListener(this.f39027x);
                this.f39009f.setOnBufferingUpdateListener(this.f39029z);
                this.f39016m = 0;
                this.f39009f.setDataSource(getContext().getApplicationContext(), this.f39004a, this.f39005b);
                this.f39009f.setSurface(this.f39008e);
                this.f39009f.setAudioStreamType(3);
                this.f39009f.setScreenOnWhilePlaying(true);
                this.f39009f.prepareAsync();
                this.f39006c = 1;
                m33686a();
            } catch (IOException unused) {
                sb = new StringBuilder();
                sb.append("Unable to open content: ");
                sb.append(this.f39004a);
                sb.toString();
                this.f39006c = -1;
                this.f39007d = -1;
                this.f39028y.onError(this.f39009f, 1, 0);
            } catch (IllegalArgumentException unused2) {
                sb = new StringBuilder();
                sb.append("Unable to open content: ");
                sb.append(this.f39004a);
                sb.toString();
                this.f39006c = -1;
                this.f39007d = -1;
                this.f39028y.onError(this.f39009f, 1, 0);
            }
        }
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public boolean canPause() {
        return this.f39020q;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public boolean canSeekBackward() {
        return this.f39021r;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public boolean canSeekForward() {
        return this.f39022s;
    }

    /* renamed from: d */
    public void m33682d() {
        MediaPlayer mediaPlayer = this.f39009f;
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            this.f39009f.release();
            this.f39009f = null;
            this.f39006c = 0;
            this.f39007d = 0;
            if (this.f39023t) {
                ((AudioManager) getContext().getApplicationContext().getSystemService("audio")).abandonAudioFocus(null);
            }
        }
        if (this.f39008e != null) {
            EGL10 egl10 = (EGL10) EGLContext.getEGL();
            EGLDisplay eglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
            egl10.eglInitialize(eglGetDisplay, null);
            EGLConfig[] eGLConfigArr = new EGLConfig[1];
            egl10.eglChooseConfig(eglGetDisplay, new int[]{12324, 8, 12323, 8, 12322, 8, 12321, 8, 12352, 4, 12344, 0, 12344}, eGLConfigArr, 1, new int[1]);
            EGLConfig eGLConfig = eGLConfigArr[0];
            EGLContext eglCreateContext = egl10.eglCreateContext(eglGetDisplay, eGLConfig, EGL10.EGL_NO_CONTEXT, new int[]{12440, 2, 12344});
            EGLSurface eglCreateWindowSurface = egl10.eglCreateWindowSurface(eglGetDisplay, eGLConfig, this.f39008e, new int[]{12344});
            egl10.eglMakeCurrent(eglGetDisplay, eglCreateWindowSurface, eglCreateWindowSurface, eglCreateContext);
            GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
            GLES20.glClear(16384);
            egl10.eglSwapBuffers(eglGetDisplay, eglCreateWindowSurface);
            egl10.eglDestroySurface(eglGetDisplay, eglCreateWindowSurface);
            EGLSurface eGLSurface = EGL10.EGL_NO_SURFACE;
            egl10.eglMakeCurrent(eglGetDisplay, eGLSurface, eGLSurface, EGL10.EGL_NO_CONTEXT);
            egl10.eglDestroyContext(eglGetDisplay, eglCreateContext);
            egl10.eglTerminate(eglGetDisplay);
        }
    }

    /* renamed from: e */
    public final void m33681e() {
        if (this.f39013j.isShowing()) {
            this.f39013j.hide();
        } else {
            this.f39013j.show();
        }
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getAudioSessionId() {
        if (this.f39010g == 0) {
            MediaPlayer mediaPlayer = new MediaPlayer();
            this.f39010g = mediaPlayer.getAudioSessionId();
            mediaPlayer.release();
        }
        return this.f39010g;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getBufferPercentage() {
        if (this.f39009f != null) {
            return this.f39016m;
        }
        return 0;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getCurrentPosition() {
        if (m33684b()) {
            return this.f39009f.getCurrentPosition();
        }
        return 0;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getDuration() {
        if (m33684b()) {
            return this.f39009f.getDuration();
        }
        return -1;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public boolean isPlaying() {
        return m33684b() && this.f39009f.isPlaying();
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(C11399qf.class.getName());
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(C11399qf.class.getName());
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        boolean z = (i == 4 || i == 24 || i == 25 || i == 164 || i == 82 || i == 5 || i == 6) ? false : true;
        if (m33684b() && z && this.f39013j != null) {
            if (i == 79 || i == 85) {
                if (this.f39009f.isPlaying()) {
                    pause();
                    this.f39013j.show();
                } else {
                    start();
                    this.f39013j.hide();
                }
                return true;
            } else if (i == 126) {
                if (!this.f39009f.isPlaying()) {
                    start();
                    this.f39013j.hide();
                }
                return true;
            } else if (i == 86 || i == 127) {
                if (this.f39009f.isPlaying()) {
                    pause();
                    this.f39013j.show();
                }
                return true;
            } else {
                m33681e();
            }
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        setMeasuredDimension(TextureView.getDefaultSize(0, i), TextureView.getDefaultSize(0, i2));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!m33684b() || this.f39013j == null) {
            return false;
        }
        m33681e();
        return false;
    }

    @Override // android.view.View
    public boolean onTrackballEvent(MotionEvent motionEvent) {
        if (!m33684b() || this.f39013j == null) {
            return false;
        }
        m33681e();
        return false;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public void pause() {
        if (m33684b() && this.f39009f.isPlaying()) {
            this.f39009f.pause();
            this.f39006c = 4;
        }
        this.f39007d = 4;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public void seekTo(int i) {
        if (m33684b()) {
            this.f39009f.seekTo(i);
            i = 0;
        }
        this.f39019p = i;
    }

    public void setMediaController(MediaController mediaController) {
        MediaController mediaController2 = this.f39013j;
        if (mediaController2 != null) {
            mediaController2.hide();
        }
        this.f39013j = mediaController;
        m33686a();
    }

    public void setOnCompletionListener(MediaPlayer.OnCompletionListener onCompletionListener) {
        this.f39014k = onCompletionListener;
    }

    public void setOnErrorListener(MediaPlayer.OnErrorListener onErrorListener) {
        this.f39017n = onErrorListener;
    }

    public void setOnInfoListener(MediaPlayer.OnInfoListener onInfoListener) {
        this.f39018o = onInfoListener;
    }

    public void setOnPreparedListener(MediaPlayer.OnPreparedListener onPreparedListener) {
        this.f39015l = onPreparedListener;
    }

    public void setShouldRequestAudioFocus(boolean z) {
        this.f39023t = z;
    }

    public void setVideoPath(String str) {
        setVideoURI(Uri.parse(str));
    }

    public void setVideoURI(Uri uri) {
        this.f39004a = uri;
        this.f39005b = null;
        this.f39019p = 0;
        m33683c();
        requestLayout();
        invalidate();
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public void start() {
        if (m33684b()) {
            this.f39009f.start();
            this.f39006c = 3;
        }
        this.f39007d = 3;
    }
}
