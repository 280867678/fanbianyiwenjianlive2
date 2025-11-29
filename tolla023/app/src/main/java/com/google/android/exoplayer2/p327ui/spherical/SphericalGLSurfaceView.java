package com.google.android.exoplayer2.p327ui.spherical;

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
import android.view.Surface;
import android.view.WindowManager;
import com.google.android.exoplayer2.p327ui.spherical.C4541d;
import com.google.android.exoplayer2.p327ui.spherical.View$OnTouchListenerC4547h;
import com.umeng.analytics.pro.C6817am;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
import p063c.p120j.p121a.p122a.AbstractC2225m1;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: com.google.android.exoplayer2.ui.spherical.SphericalGLSurfaceView */
/* loaded from: classes.dex */
public final class SphericalGLSurfaceView extends GLSurfaceView {

    /* renamed from: a */
    private final SensorManager f17407a;

    /* renamed from: b */
    private final Sensor f17408b;

    /* renamed from: c */
    private final C4541d f17409c;

    /* renamed from: d */
    private final Handler f17410d;

    /* renamed from: e */
    private final View$OnTouchListenerC4547h f17411e;

    /* renamed from: f */
    private final C4545f f17412f;

    /* renamed from: g */
    private SurfaceTexture f17413g;

    /* renamed from: h */
    private Surface f17414h;

    /* renamed from: i */
    private AbstractC2225m1.AbstractC2229d f17415i;

    /* renamed from: j */
    private boolean f17416j;

    /* renamed from: k */
    private boolean f17417k;

    /* renamed from: l */
    private boolean f17418l;

    /* renamed from: com.google.android.exoplayer2.ui.spherical.SphericalGLSurfaceView$a */
    /* loaded from: classes.dex */
    class C4537a implements GLSurfaceView.Renderer, View$OnTouchListenerC4547h.AbstractC4548a, C4541d.AbstractC4542a {

        /* renamed from: a */
        private final C4545f f17419a;

        /* renamed from: d */
        private final float[] f17422d;

        /* renamed from: e */
        private final float[] f17423e;

        /* renamed from: f */
        private final float[] f17424f;

        /* renamed from: g */
        private float f17425g;

        /* renamed from: b */
        private final float[] f17420b = new float[16];

        /* renamed from: c */
        private final float[] f17421c = new float[16];

        /* renamed from: i */
        private final float[] f17427i = new float[16];

        /* renamed from: j */
        private final float[] f17428j = new float[16];

        /* renamed from: h */
        private float f17426h = 3.1415927f;

        public C4537a(C4545f c4545f) {
            float[] fArr = new float[16];
            this.f17422d = fArr;
            float[] fArr2 = new float[16];
            this.f17423e = fArr2;
            float[] fArr3 = new float[16];
            this.f17424f = fArr3;
            this.f17419a = c4545f;
            Matrix.setIdentityM(fArr, 0);
            Matrix.setIdentityM(fArr2, 0);
            Matrix.setIdentityM(fArr3, 0);
        }

        /* renamed from: c */
        private float m12190c(float f) {
            if (f > 1.0f) {
                return (float) (Math.toDegrees(Math.atan(Math.tan(Math.toRadians(45.0d)) / f)) * 2.0d);
            }
            return 90.0f;
        }

        /* renamed from: d */
        private void m12189d() {
            Matrix.setRotateM(this.f17423e, 0, -this.f17425g, (float) Math.cos(this.f17426h), (float) Math.sin(this.f17426h), 0.0f);
        }

        @Override // com.google.android.exoplayer2.p327ui.spherical.C4541d.AbstractC4542a
        /* renamed from: a */
        public synchronized void mo12169a(float[] fArr, float f) {
            float[] fArr2 = this.f17422d;
            System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
            this.f17426h = -f;
            m12189d();
        }

        @Override // com.google.android.exoplayer2.p327ui.spherical.View$OnTouchListenerC4547h.AbstractC4548a
        /* renamed from: b */
        public synchronized void mo12167b(PointF pointF) {
            this.f17425g = pointF.y;
            m12189d();
            Matrix.setRotateM(this.f17424f, 0, -pointF.x, 0.0f, 1.0f, 0.0f);
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onDrawFrame(GL10 gl10) {
            synchronized (this) {
                Matrix.multiplyMM(this.f17428j, 0, this.f17422d, 0, this.f17424f, 0);
                Matrix.multiplyMM(this.f17427i, 0, this.f17423e, 0, this.f17428j, 0);
            }
            Matrix.multiplyMM(this.f17421c, 0, this.f17420b, 0, this.f17427i, 0);
            this.f17419a.m12175d(this.f17421c, false);
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onSurfaceChanged(GL10 gl10, int i, int i2) {
            GLES20.glViewport(0, 0, i, i2);
            float f = i / i2;
            Matrix.perspectiveM(this.f17420b, 0, m12190c(f), f, 0.1f, 100.0f);
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public synchronized void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
            SphericalGLSurfaceView.this.m12193f(this.f17419a.m12174e());
        }
    }

    public SphericalGLSurfaceView(Context context) {
        this(context, null);
    }

    public SphericalGLSurfaceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f17410d = new Handler(Looper.getMainLooper());
        SensorManager sensorManager = (SensorManager) C2469f.m18567e(context.getSystemService(C6817am.f26919ac));
        this.f17407a = sensorManager;
        Sensor defaultSensor = C2500p0.f10500a >= 18 ? sensorManager.getDefaultSensor(15) : null;
        this.f17408b = defaultSensor == null ? sensorManager.getDefaultSensor(11) : defaultSensor;
        C4545f c4545f = new C4545f();
        this.f17412f = c4545f;
        C4537a c4537a = new C4537a(c4545f);
        View$OnTouchListenerC4547h view$OnTouchListenerC4547h = new View$OnTouchListenerC4547h(context, c4537a, 25.0f);
        this.f17411e = view$OnTouchListenerC4547h;
        this.f17409c = new C4541d(((WindowManager) C2469f.m18567e((WindowManager) context.getSystemService("window"))).getDefaultDisplay(), view$OnTouchListenerC4547h, c4537a);
        this.f17416j = true;
        setEGLContextClientVersion(2);
        setRenderer(c4537a);
        setOnTouchListener(view$OnTouchListenerC4547h);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m12196c() {
        Surface surface = this.f17414h;
        if (surface != null) {
            AbstractC2225m1.AbstractC2229d abstractC2229d = this.f17415i;
            if (abstractC2229d != null) {
                abstractC2229d.mo17916k(surface);
            }
            m12192g(this.f17413g, this.f17414h);
            this.f17413g = null;
            this.f17414h = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public /* synthetic */ void m12194e(SurfaceTexture surfaceTexture) {
        SurfaceTexture surfaceTexture2 = this.f17413g;
        Surface surface = this.f17414h;
        this.f17413g = surfaceTexture;
        Surface surface2 = new Surface(surfaceTexture);
        this.f17414h = surface2;
        AbstractC2225m1.AbstractC2229d abstractC2229d = this.f17415i;
        if (abstractC2229d != null) {
            abstractC2229d.mo17934a(surface2);
        }
        m12192g(surfaceTexture2, surface);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m12193f(final SurfaceTexture surfaceTexture) {
        this.f17410d.post(new Runnable() { // from class: com.google.android.exoplayer2.ui.spherical.c
            @Override // java.lang.Runnable
            public final void run() {
                SphericalGLSurfaceView.this.m12194e(surfaceTexture);
            }
        });
    }

    /* renamed from: g */
    private static void m12192g(SurfaceTexture surfaceTexture, Surface surface) {
        if (surfaceTexture != null) {
            surfaceTexture.release();
        }
        if (surface != null) {
            surface.release();
        }
    }

    /* renamed from: h */
    private void m12191h() {
        boolean z = this.f17416j && this.f17417k;
        Sensor sensor = this.f17408b;
        if (sensor == null || z == this.f17418l) {
            return;
        }
        if (z) {
            this.f17407a.registerListener(this.f17409c, sensor, 0);
        } else {
            this.f17407a.unregisterListener(this.f17409c);
        }
        this.f17418l = z;
    }

    @Override // android.opengl.GLSurfaceView, android.view.SurfaceView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f17410d.post(new Runnable() { // from class: com.google.android.exoplayer2.ui.spherical.b
            @Override // java.lang.Runnable
            public final void run() {
                SphericalGLSurfaceView.this.m12196c();
            }
        });
    }

    @Override // android.opengl.GLSurfaceView
    public void onPause() {
        this.f17417k = false;
        m12191h();
        super.onPause();
    }

    @Override // android.opengl.GLSurfaceView
    public void onResume() {
        super.onResume();
        this.f17417k = true;
        m12191h();
    }

    public void setDefaultStereoMode(int i) {
        this.f17412f.m12171h(i);
    }

    public void setSingleTapListener(AbstractC4546g abstractC4546g) {
        this.f17411e.m12168b(abstractC4546g);
    }

    public void setUseSensorRotation(boolean z) {
        this.f17416j = z;
        m12191h();
    }

    public void setVideoComponent(AbstractC2225m1.AbstractC2229d abstractC2229d) {
        AbstractC2225m1.AbstractC2229d abstractC2229d2 = this.f17415i;
        if (abstractC2229d == abstractC2229d2) {
            return;
        }
        if (abstractC2229d2 != null) {
            Surface surface = this.f17414h;
            if (surface != null) {
                abstractC2229d2.mo17916k(surface);
            }
            this.f17415i.mo17969I(this.f17412f);
            this.f17415i.mo17906p(this.f17412f);
        }
        this.f17415i = abstractC2229d;
        if (abstractC2229d == null) {
            return;
        }
        abstractC2229d.mo17920i(this.f17412f);
        this.f17415i.mo17932b(this.f17412f);
        this.f17415i.mo17934a(this.f17414h);
    }
}
