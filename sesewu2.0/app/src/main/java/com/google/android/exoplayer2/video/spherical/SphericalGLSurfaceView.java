package com.google.android.exoplayer2.video.spherical;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.opengl.Matrix;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.Surface;
import android.view.WindowManager;
import com.google.android.exoplayer2.video.spherical.SphericalGLSurfaceView;
import com.umeng.commonsdk.proguard.UMCommonContent;
import java.nio.Buffer;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
import tencent.p027a7.CameraMotionListener;
import tencent.p027a7.FrameRotationQueue;
import tencent.p027a7.OrientationListener;
import tencent.p027a7.Projection;
import tencent.p027a7.ProjectionRenderer;
import tencent.p027a7.SceneRenderer;
import tencent.p027a7.TouchTracker;
import tencent.p681v6.C5817h0;
import tencent.p774y6.C6958m0;
import tencent.p774y6.TimedValueQueue;
import tencent.p805z6.VideoFrameMetadataListener;

/* loaded from: classes.dex */
public final class SphericalGLSurfaceView extends GLSurfaceView {

    /* renamed from: a */
    public final CopyOnWriteArrayList<AbstractC0333b> f1891a;

    /* renamed from: b */
    public final SensorManager f1892b;

    /* renamed from: c */
    public final Sensor f1893c;

    /* renamed from: d */
    public final OrientationListener f1894d;

    /* renamed from: e */
    public final Handler f1895e;

    /* renamed from: f */
    public final TouchTracker f1896f;

    /* renamed from: g */
    public final SceneRenderer f1897g;

    /* renamed from: h */
    public SurfaceTexture f1898h;

    /* renamed from: i */
    public Surface f1899i;

    /* renamed from: j */
    public boolean f1900j;

    /* renamed from: k */
    public boolean f1901k;

    /* renamed from: l */
    public boolean f1902l;

    /* renamed from: com.google.android.exoplayer2.video.spherical.SphericalGLSurfaceView$a */
    /* loaded from: classes.dex */
    public final class C0332a implements GLSurfaceView.Renderer, TouchTracker.AbstractC0855a, OrientationListener.AbstractC0851a {

        /* renamed from: a */
        public final SceneRenderer f1903a;

        /* renamed from: d */
        public final float[] f1906d;

        /* renamed from: e */
        public final float[] f1907e;

        /* renamed from: f */
        public final float[] f1908f;

        /* renamed from: g */
        public float f1909g;

        /* renamed from: b */
        public final float[] f1904b = new float[16];

        /* renamed from: c */
        public final float[] f1905c = new float[16];

        /* renamed from: i */
        public final float[] f1911i = new float[16];

        /* renamed from: j */
        public final float[] f1912j = new float[16];

        /* renamed from: h */
        public float f1910h = 3.1415927f;

        public C0332a(SceneRenderer jVar) {
            float[] fArr = new float[16];
            this.f1906d = fArr;
            float[] fArr2 = new float[16];
            this.f1907e = fArr2;
            float[] fArr3 = new float[16];
            this.f1908f = fArr3;
            this.f1903a = jVar;
            Matrix.setIdentityM(fArr, 0);
            Matrix.setIdentityM(fArr2, 0);
            Matrix.setIdentityM(fArr3, 0);
        }

        @Override // tencent.p027a7.OrientationListener.AbstractC0851a
        /* renamed from: a */
        public synchronized void mo9907a(float[] fArr, float f) {
            float[] fArr2 = this.f1906d;
            System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
            this.f1910h = -f;
            m11912b();
        }

        /* renamed from: b */
        public final void m11912b() {
            Matrix.setRotateM(this.f1907e, 0, -this.f1909g, (float) Math.cos(this.f1910h), (float) Math.sin(this.f1910h), 0.0f);
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onDrawFrame(GL10 gl10) {
            float[] fArr;
            Long d;
            float[] fArr2;
            synchronized (this) {
                Matrix.multiplyMM(this.f1912j, 0, this.f1906d, 0, this.f1908f, 0);
                Matrix.multiplyMM(this.f1911i, 0, this.f1907e, 0, this.f1912j, 0);
            }
            Matrix.multiplyMM(this.f1905c, 0, this.f1904b, 0, this.f1911i, 0);
            SceneRenderer jVar = this.f1903a;
            float[] fArr3 = this.f1905c;
            Objects.requireNonNull(jVar);
            GLES20.glClear(16384);
            C5817h0.m2448j();
            if (jVar.f5401a.compareAndSet(true, false)) {
                SurfaceTexture surfaceTexture = jVar.f5410j;
                Objects.requireNonNull(surfaceTexture);
                surfaceTexture.updateTexImage();
                C5817h0.m2448j();
                if (jVar.f5402b.compareAndSet(true, false)) {
                    Matrix.setIdentityM(jVar.f5407g, 0);
                }
                long timestamp = jVar.f5410j.getTimestamp();
                TimedValueQueue<Long> k0Var = jVar.f5405e;
                synchronized (k0Var) {
                    d = k0Var.m661d(timestamp, false);
                }
                Long l = d;
                if (l != null) {
                    FrameRotationQueue fVar = jVar.f5404d;
                    float[] fArr4 = jVar.f5407g;
                    float[] e = fVar.f5363c.m660e(l.longValue());
                    if (e != null) {
                        float[] fArr5 = fVar.f5362b;
                        float f = e[0];
                        float f2 = -e[1];
                        float f3 = -e[2];
                        float length = Matrix.length(f, f2, f3);
                        if (length != 0.0f) {
                            fArr2 = fArr4;
                            Matrix.setRotateM(fArr5, 0, (float) Math.toDegrees(length), f / length, f2 / length, f3 / length);
                        } else {
                            fArr2 = fArr4;
                            Matrix.setIdentityM(fArr5, 0);
                        }
                        if (!fVar.f5364d) {
                            FrameRotationQueue.m9910a(fVar.f5361a, fVar.f5362b);
                            fVar.f5364d = true;
                        }
                        Matrix.multiplyMM(fArr2, 0, fVar.f5361a, 0, fVar.f5362b, 0);
                    }
                }
                Projection e2 = jVar.f5406f.m660e(timestamp);
                if (e2 != null) {
                    ProjectionRenderer iVar = jVar.f5403c;
                    Objects.requireNonNull(iVar);
                    if (ProjectionRenderer.m9909a(e2)) {
                        iVar.f5388a = e2.f5374c;
                        ProjectionRenderer.C0854a aVar = new ProjectionRenderer.C0854a(e2.f5372a.f5376a[0]);
                        iVar.f5389b = aVar;
                        if (!e2.f5375d) {
                            aVar = new ProjectionRenderer.C0854a(e2.f5373b.f5376a[0]);
                        }
                        iVar.f5390c = aVar;
                    }
                }
            }
            Matrix.multiplyMM(jVar.f5408h, 0, fArr3, 0, jVar.f5407g, 0);
            ProjectionRenderer iVar2 = jVar.f5403c;
            int i = jVar.f5409i;
            float[] fArr6 = jVar.f5408h;
            ProjectionRenderer.C0854a aVar2 = iVar2.f5389b;
            if (aVar2 != null) {
                GLES20.glUseProgram(iVar2.f5391d);
                C5817h0.m2448j();
                GLES20.glEnableVertexAttribArray(iVar2.f5394g);
                GLES20.glEnableVertexAttribArray(iVar2.f5395h);
                C5817h0.m2448j();
                int i2 = iVar2.f5388a;
                if (i2 == 1) {
                    fArr = ProjectionRenderer.f5384m;
                } else if (i2 == 2) {
                    fArr = ProjectionRenderer.f5386o;
                } else {
                    fArr = ProjectionRenderer.f5383l;
                }
                GLES20.glUniformMatrix3fv(iVar2.f5393f, 1, false, fArr, 0);
                GLES20.glUniformMatrix4fv(iVar2.f5392e, 1, false, fArr6, 0);
                GLES20.glActiveTexture(33984);
                GLES20.glBindTexture(36197, i);
                GLES20.glUniform1i(iVar2.f5396i, 0);
                C5817h0.m2448j();
                GLES20.glVertexAttribPointer(iVar2.f5394g, 3, 5126, false, 12, (Buffer) aVar2.f5398b);
                C5817h0.m2448j();
                GLES20.glVertexAttribPointer(iVar2.f5395h, 2, 5126, false, 8, (Buffer) aVar2.f5399c);
                C5817h0.m2448j();
                GLES20.glDrawArrays(aVar2.f5400d, 0, aVar2.f5397a);
                C5817h0.m2448j();
                GLES20.glDisableVertexAttribArray(iVar2.f5394g);
                GLES20.glDisableVertexAttribArray(iVar2.f5395h);
            }
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onSurfaceChanged(GL10 gl10, int i, int i2) {
            boolean z = false;
            GLES20.glViewport(0, 0, i, i2);
            float f = i / i2;
            if (f > 1.0f) {
                z = true;
            }
            Matrix.perspectiveM(this.f1904b, 0, z ? (float) (Math.toDegrees(Math.atan(Math.tan(Math.toRadians(45.0d)) / f)) * 2.0d) : 90.0f, f, 0.1f, 100.0f);
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public synchronized void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
            final SphericalGLSurfaceView sphericalGLSurfaceView = SphericalGLSurfaceView.this;
            final SurfaceTexture a = this.f1903a.m9908a();
            sphericalGLSurfaceView.f1895e.post(new Runnable() { // from class: tencent.a7.b
                @Override // java.lang.Runnable
                public final void run() {
                    SphericalGLSurfaceView sphericalGLSurfaceView2 = SphericalGLSurfaceView.this;
                    SurfaceTexture surfaceTexture = a;
                    SurfaceTexture surfaceTexture2 = sphericalGLSurfaceView2.f1898h;
                    Surface surface = sphericalGLSurfaceView2.f1899i;
                    Surface surface2 = new Surface(surfaceTexture);
                    sphericalGLSurfaceView2.f1898h = surfaceTexture;
                    sphericalGLSurfaceView2.f1899i = surface2;
                    Iterator<SphericalGLSurfaceView.AbstractC0333b> it = sphericalGLSurfaceView2.f1891a.iterator();
                    while (it.hasNext()) {
                        it.next().mo2588b(surface2);
                    }
                    if (surfaceTexture2 != null) {
                        surfaceTexture2.release();
                    }
                    if (surface != null) {
                        surface.release();
                    }
                }
            });
        }
    }

    /* renamed from: com.google.android.exoplayer2.video.spherical.SphericalGLSurfaceView$b */
    /* loaded from: classes.dex */
    public interface AbstractC0333b {
        /* renamed from: a */
        void mo2589a(Surface surface);

        /* renamed from: b */
        void mo2588b(Surface surface);
    }

    public SphericalGLSurfaceView(Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public final void m11913a() {
        boolean z = this.f1900j && this.f1901k;
        Sensor sensor = this.f1893c;
        if (sensor != null && z != this.f1902l) {
            if (z) {
                this.f1892b.registerListener(this.f1894d, sensor, 0);
            } else {
                this.f1892b.unregisterListener(this.f1894d);
            }
            this.f1902l = z;
        }
    }

    public CameraMotionListener getCameraMotionListener() {
        return this.f1897g;
    }

    public VideoFrameMetadataListener getVideoFrameMetadataListener() {
        return this.f1897g;
    }

    public Surface getVideoSurface() {
        return this.f1899i;
    }

    @Override // android.opengl.GLSurfaceView, android.view.SurfaceView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f1895e.post(new Runnable() { // from class: tencent.a7.c
            @Override // java.lang.Runnable
            public final void run() {
                SphericalGLSurfaceView sphericalGLSurfaceView = SphericalGLSurfaceView.this;
                Surface surface = sphericalGLSurfaceView.f1899i;
                if (surface != null) {
                    Iterator<SphericalGLSurfaceView.AbstractC0333b> it = sphericalGLSurfaceView.f1891a.iterator();
                    while (it.hasNext()) {
                        it.next().mo2589a(surface);
                    }
                }
                SurfaceTexture surfaceTexture = sphericalGLSurfaceView.f1898h;
                if (surfaceTexture != null) {
                    surfaceTexture.release();
                }
                if (surface != null) {
                    surface.release();
                }
                sphericalGLSurfaceView.f1898h = null;
                sphericalGLSurfaceView.f1899i = null;
            }
        });
    }

    @Override // android.opengl.GLSurfaceView
    public void onPause() {
        this.f1901k = false;
        m11913a();
        super.onPause();
    }

    @Override // android.opengl.GLSurfaceView
    public void onResume() {
        super.onResume();
        this.f1901k = true;
        m11913a();
    }

    public void setDefaultStereoMode(int i) {
        this.f1897g.f5411k = i;
    }

    public void setUseSensorRotation(boolean z) {
        this.f1900j = z;
        m11913a();
    }

    public SphericalGLSurfaceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1891a = new CopyOnWriteArrayList<>();
        this.f1895e = new Handler(Looper.getMainLooper());
        Object systemService = context.getSystemService(UMCommonContent.f4338aa);
        Objects.requireNonNull(systemService);
        SensorManager sensorManager = (SensorManager) systemService;
        this.f1892b = sensorManager;
        Sensor defaultSensor = C6958m0.f26345a >= 18 ? sensorManager.getDefaultSensor(15) : null;
        this.f1893c = defaultSensor == null ? sensorManager.getDefaultSensor(11) : defaultSensor;
        SceneRenderer jVar = new SceneRenderer();
        this.f1897g = jVar;
        C0332a aVar = new C0332a(jVar);
        TouchTracker kVar = new TouchTracker(context, aVar, 25.0f);
        this.f1896f = kVar;
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        Objects.requireNonNull(windowManager);
        this.f1894d = new OrientationListener(windowManager.getDefaultDisplay(), kVar, aVar);
        this.f1900j = true;
        setEGLContextClientVersion(2);
        setRenderer(aVar);
        setOnTouchListener(kVar);
    }
}
