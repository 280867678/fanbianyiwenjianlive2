package com.google.android.exoplayer2.video.spherical;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.SurfaceTexture;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.opengl.Matrix;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.WindowManager;
import androidx.annotation.AnyThread;
import androidx.annotation.BinderThread;
import androidx.annotation.Nullable;
import androidx.annotation.UiThread;
import androidx.annotation.VisibleForTesting;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.video.VideoFrameMetadataListener;
import com.google.android.exoplayer2.video.spherical.OrientationListener;
import com.google.android.exoplayer2.video.spherical.SphericalGLSurfaceView;
import com.google.android.exoplayer2.video.spherical.TouchTracker;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/* loaded from: classes.dex */
public final class SphericalGLSurfaceView extends GLSurfaceView {

    /* renamed from: a */
    public final CopyOnWriteArrayList<VideoSurfaceListener> f19827a;

    /* renamed from: b */
    public final SensorManager f19828b;
    @Nullable

    /* renamed from: c */
    public final Sensor f19829c;

    /* renamed from: d */
    public final OrientationListener f19830d;

    /* renamed from: e */
    public final Handler f19831e;

    /* renamed from: f */
    public final TouchTracker f19832f;

    /* renamed from: g */
    public final SceneRenderer f19833g;
    @Nullable

    /* renamed from: h */
    public SurfaceTexture f19834h;
    @Nullable

    /* renamed from: i */
    public Surface f19835i;

    /* renamed from: j */
    public boolean f19836j;

    /* renamed from: k */
    public boolean f19837k;

    /* renamed from: l */
    public boolean f19838l;

    /* loaded from: classes.dex */
    public interface VideoSurfaceListener {
        /* renamed from: a */
        void mo25012a(Surface surface);

        /* renamed from: b */
        void mo25011b(Surface surface);
    }

    public SphericalGLSurfaceView(Context context) {
        this(context, null);
    }

    /* renamed from: b */
    public void m25015b(VideoSurfaceListener videoSurfaceListener) {
        this.f19827a.remove(videoSurfaceListener);
    }

    public CameraMotionListener getCameraMotionListener() {
        return this.f19833g;
    }

    public VideoFrameMetadataListener getVideoFrameMetadataListener() {
        return this.f19833g;
    }

    @Nullable
    public Surface getVideoSurface() {
        return this.f19835i;
    }

    @Override // android.opengl.GLSurfaceView, android.view.SurfaceView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f19831e.post(new Runnable() { // from class: c.b.a.a.q.a.c
            @Override // java.lang.Runnable
            public final void run() {
                SphericalGLSurfaceView.this.m25022a();
            }
        });
    }

    @Override // android.opengl.GLSurfaceView
    public void onPause() {
        this.f19837k = false;
        m25017b();
        super.onPause();
    }

    @Override // android.opengl.GLSurfaceView
    public void onResume() {
        super.onResume();
        this.f19837k = true;
        m25017b();
    }

    public void setDefaultStereoMode(int i) {
        this.f19833g.m25029a(i);
    }

    public void setUseSensorRotation(boolean z) {
        this.f19836j = z;
        m25017b();
    }

    public SphericalGLSurfaceView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f19827a = new CopyOnWriteArrayList<>();
        this.f19831e = new Handler(Looper.getMainLooper());
        Object systemService = context.getSystemService("sensor");
        Assertions.m25717a(systemService);
        this.f19828b = (SensorManager) systemService;
        Sensor defaultSensor = Util.f19577a >= 18 ? this.f19828b.getDefaultSensor(15) : null;
        this.f19829c = defaultSensor == null ? this.f19828b.getDefaultSensor(11) : defaultSensor;
        this.f19833g = new SceneRenderer();
        Renderer renderer = new Renderer(this.f19833g);
        this.f19832f = new TouchTracker(context, renderer, 25.0f);
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        Assertions.m25717a(windowManager);
        this.f19830d = new OrientationListener(windowManager.getDefaultDisplay(), this.f19832f, renderer);
        this.f19836j = true;
        setEGLContextClientVersion(2);
        setRenderer(renderer);
        setOnTouchListener(this.f19832f);
    }

    /* renamed from: a */
    public void m25019a(VideoSurfaceListener videoSurfaceListener) {
        this.f19827a.add(videoSurfaceListener);
    }

    /* renamed from: b */
    public final void m25017b() {
        boolean z = this.f19836j && this.f19837k;
        Sensor sensor = this.f19829c;
        if (sensor != null && z != this.f19838l) {
            if (z) {
                this.f19828b.registerListener(this.f19830d, sensor, 0);
            } else {
                this.f19828b.unregisterListener(this.f19830d);
            }
            this.f19838l = z;
        }
    }

    /* renamed from: a */
    public /* synthetic */ void m25022a() {
        Surface surface = this.f19835i;
        if (surface != null) {
            Iterator<VideoSurfaceListener> it = this.f19827a.iterator();
            while (it.hasNext()) {
                it.next().mo25012a(surface);
            }
        }
        m25020a(this.f19834h, surface);
        this.f19834h = null;
        this.f19835i = null;
    }

    @VisibleForTesting
    /* loaded from: classes.dex */
    final class Renderer implements GLSurfaceView.Renderer, TouchTracker.Listener, OrientationListener.Listener {

        /* renamed from: a */
        public final SceneRenderer f19839a;

        /* renamed from: g */
        public float f19845g;

        /* renamed from: b */
        public final float[] f19840b = new float[16];

        /* renamed from: c */
        public final float[] f19841c = new float[16];

        /* renamed from: d */
        public final float[] f19842d = new float[16];

        /* renamed from: e */
        public final float[] f19843e = new float[16];

        /* renamed from: f */
        public final float[] f19844f = new float[16];

        /* renamed from: i */
        public final float[] f19847i = new float[16];

        /* renamed from: j */
        public final float[] f19848j = new float[16];

        /* renamed from: h */
        public float f19846h = 3.1415927f;

        public Renderer(SceneRenderer sceneRenderer) {
            this.f19839a = sceneRenderer;
            Matrix.setIdentityM(this.f19842d, 0);
            Matrix.setIdentityM(this.f19843e, 0);
            Matrix.setIdentityM(this.f19844f, 0);
        }

        @Override // com.google.android.exoplayer2.video.spherical.OrientationListener.Listener
        @BinderThread
        /* renamed from: a */
        public synchronized void mo25010a(float[] fArr, float f) {
            System.arraycopy(fArr, 0, this.f19842d, 0, this.f19842d.length);
            this.f19846h = -f;
            m25014a();
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onDrawFrame(GL10 gl10) {
            synchronized (this) {
                Matrix.multiplyMM(this.f19848j, 0, this.f19842d, 0, this.f19844f, 0);
                Matrix.multiplyMM(this.f19847i, 0, this.f19843e, 0, this.f19848j, 0);
            }
            Matrix.multiplyMM(this.f19841c, 0, this.f19840b, 0, this.f19847i, 0);
            this.f19839a.m25024a(this.f19841c, false);
        }

        @Override // com.google.android.exoplayer2.video.spherical.TouchTracker.Listener
        @UiThread
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            return SphericalGLSurfaceView.this.performClick();
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onSurfaceChanged(GL10 gl10, int i, int i2) {
            GLES20.glViewport(0, 0, i, i2);
            float f = i / i2;
            Matrix.perspectiveM(this.f19840b, 0, m25013a(f), f, 0.1f, 100.0f);
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public synchronized void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
            SphericalGLSurfaceView.this.m25016b(this.f19839a.m25023b());
        }

        @AnyThread
        /* renamed from: a */
        public final void m25014a() {
            Matrix.setRotateM(this.f19843e, 0, -this.f19845g, (float) Math.cos(this.f19846h), (float) Math.sin(this.f19846h), 0.0f);
        }

        @Override // com.google.android.exoplayer2.video.spherical.TouchTracker.Listener
        @UiThread
        /* renamed from: a */
        public synchronized void mo25009a(PointF pointF) {
            this.f19845g = pointF.y;
            m25014a();
            Matrix.setRotateM(this.f19844f, 0, -pointF.x, 0.0f, 1.0f, 0.0f);
        }

        /* renamed from: a */
        public final float m25013a(float f) {
            if (f > 1.0f) {
                return (float) (Math.toDegrees(Math.atan(Math.tan(Math.toRadians(45.0d)) / f)) * 2.0d);
            }
            return 90.0f;
        }
    }

    /* renamed from: b */
    public final void m25016b(final SurfaceTexture surfaceTexture) {
        this.f19831e.post(new Runnable() { // from class: c.b.a.a.q.a.b
            @Override // java.lang.Runnable
            public final void run() {
                SphericalGLSurfaceView.this.m25021a(surfaceTexture);
            }
        });
    }

    /* renamed from: a */
    public /* synthetic */ void m25021a(SurfaceTexture surfaceTexture) {
        SurfaceTexture surfaceTexture2 = this.f19834h;
        Surface surface = this.f19835i;
        Surface surface2 = new Surface(surfaceTexture);
        this.f19834h = surfaceTexture;
        this.f19835i = surface2;
        Iterator<VideoSurfaceListener> it = this.f19827a.iterator();
        while (it.hasNext()) {
            it.next().mo25011b(surface2);
        }
        m25020a(surfaceTexture2, surface);
    }

    /* renamed from: a */
    public static void m25020a(@Nullable SurfaceTexture surfaceTexture, @Nullable Surface surface) {
        if (surfaceTexture != null) {
            surfaceTexture.release();
        }
        if (surface != null) {
            surface.release();
        }
    }
}
