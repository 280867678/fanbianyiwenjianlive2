package com.google.android.exoplayer2.p322ui.spherical;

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
import com.google.android.exoplayer2.p322ui.spherical.C4468d;
import com.google.android.exoplayer2.p322ui.spherical.View$OnTouchListenerC4474h;
import com.umeng.analytics.pro.C6475am;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
import p063c.p118i.p119a.p120a.AbstractC2201m1;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: com.google.android.exoplayer2.ui.spherical.SphericalGLSurfaceView */
/* loaded from: classes.dex */
public final class SphericalGLSurfaceView extends GLSurfaceView {

    /* renamed from: a */
    private final SensorManager f17234a;

    /* renamed from: b */
    private final Sensor f17235b;

    /* renamed from: c */
    private final C4468d f17236c;

    /* renamed from: d */
    private final Handler f17237d;

    /* renamed from: e */
    private final View$OnTouchListenerC4474h f17238e;

    /* renamed from: f */
    private final C4472f f17239f;

    /* renamed from: g */
    private SurfaceTexture f17240g;

    /* renamed from: h */
    private Surface f17241h;

    /* renamed from: i */
    private AbstractC2201m1.AbstractC2205d f17242i;

    /* renamed from: j */
    private boolean f17243j;

    /* renamed from: k */
    private boolean f17244k;

    /* renamed from: l */
    private boolean f17245l;

    /* renamed from: com.google.android.exoplayer2.ui.spherical.SphericalGLSurfaceView$a */
    /* loaded from: classes.dex */
    class C4464a implements GLSurfaceView.Renderer, View$OnTouchListenerC4474h.AbstractC4475a, C4468d.AbstractC4469a {

        /* renamed from: a */
        private final C4472f f17246a;

        /* renamed from: d */
        private final float[] f17249d;

        /* renamed from: e */
        private final float[] f17250e;

        /* renamed from: f */
        private final float[] f17251f;

        /* renamed from: g */
        private float f17252g;

        /* renamed from: b */
        private final float[] f17247b = new float[16];

        /* renamed from: c */
        private final float[] f17248c = new float[16];

        /* renamed from: i */
        private final float[] f17254i = new float[16];

        /* renamed from: j */
        private final float[] f17255j = new float[16];

        /* renamed from: h */
        private float f17253h = 3.1415927f;

        public C4464a(C4472f c4472f) {
            float[] fArr = new float[16];
            this.f17249d = fArr;
            float[] fArr2 = new float[16];
            this.f17250e = fArr2;
            float[] fArr3 = new float[16];
            this.f17251f = fArr3;
            this.f17246a = c4472f;
            Matrix.setIdentityM(fArr, 0);
            Matrix.setIdentityM(fArr2, 0);
            Matrix.setIdentityM(fArr3, 0);
        }

        /* renamed from: c */
        private float m11280c(float f) {
            if (f > 1.0f) {
                return (float) (Math.toDegrees(Math.atan(Math.tan(Math.toRadians(45.0d)) / f)) * 2.0d);
            }
            return 90.0f;
        }

        /* renamed from: d */
        private void m11279d() {
            Matrix.setRotateM(this.f17250e, 0, -this.f17252g, (float) Math.cos(this.f17253h), (float) Math.sin(this.f17253h), 0.0f);
        }

        @Override // com.google.android.exoplayer2.p322ui.spherical.C4468d.AbstractC4469a
        /* renamed from: a */
        public synchronized void mo11259a(float[] fArr, float f) {
            float[] fArr2 = this.f17249d;
            System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
            this.f17253h = -f;
            m11279d();
        }

        @Override // com.google.android.exoplayer2.p322ui.spherical.View$OnTouchListenerC4474h.AbstractC4475a
        /* renamed from: b */
        public synchronized void mo11257b(PointF pointF) {
            this.f17252g = pointF.y;
            m11279d();
            Matrix.setRotateM(this.f17251f, 0, -pointF.x, 0.0f, 1.0f, 0.0f);
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onDrawFrame(GL10 gl10) {
            synchronized (this) {
                Matrix.multiplyMM(this.f17255j, 0, this.f17249d, 0, this.f17251f, 0);
                Matrix.multiplyMM(this.f17254i, 0, this.f17250e, 0, this.f17255j, 0);
            }
            Matrix.multiplyMM(this.f17248c, 0, this.f17247b, 0, this.f17254i, 0);
            this.f17246a.m11265d(this.f17248c, false);
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onSurfaceChanged(GL10 gl10, int i, int i2) {
            GLES20.glViewport(0, 0, i, i2);
            float f = i / i2;
            Matrix.perspectiveM(this.f17247b, 0, m11280c(f), f, 0.1f, 100.0f);
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public synchronized void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
            SphericalGLSurfaceView.this.m11283f(this.f17246a.m11264e());
        }
    }

    public SphericalGLSurfaceView(Context context) {
        this(context, null);
    }

    public SphericalGLSurfaceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f17237d = new Handler(Looper.getMainLooper());
        SensorManager sensorManager = (SensorManager) C2445f.m17560e(context.getSystemService(C6475am.f26161ac));
        this.f17234a = sensorManager;
        Sensor defaultSensor = C2476p0.f10472a >= 18 ? sensorManager.getDefaultSensor(15) : null;
        this.f17235b = defaultSensor == null ? sensorManager.getDefaultSensor(11) : defaultSensor;
        C4472f c4472f = new C4472f();
        this.f17239f = c4472f;
        C4464a c4464a = new C4464a(c4472f);
        View$OnTouchListenerC4474h view$OnTouchListenerC4474h = new View$OnTouchListenerC4474h(context, c4464a, 25.0f);
        this.f17238e = view$OnTouchListenerC4474h;
        this.f17236c = new C4468d(((WindowManager) C2445f.m17560e((WindowManager) context.getSystemService("window"))).getDefaultDisplay(), view$OnTouchListenerC4474h, c4464a);
        this.f17243j = true;
        setEGLContextClientVersion(2);
        setRenderer(c4464a);
        setOnTouchListener(view$OnTouchListenerC4474h);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m11286c() {
        Surface surface = this.f17241h;
        if (surface != null) {
            AbstractC2201m1.AbstractC2205d abstractC2205d = this.f17242i;
            if (abstractC2205d != null) {
                abstractC2205d.mo16909k(surface);
            }
            m11282g(this.f17240g, this.f17241h);
            this.f17240g = null;
            this.f17241h = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public /* synthetic */ void m11284e(SurfaceTexture surfaceTexture) {
        SurfaceTexture surfaceTexture2 = this.f17240g;
        Surface surface = this.f17241h;
        this.f17240g = surfaceTexture;
        Surface surface2 = new Surface(surfaceTexture);
        this.f17241h = surface2;
        AbstractC2201m1.AbstractC2205d abstractC2205d = this.f17242i;
        if (abstractC2205d != null) {
            abstractC2205d.mo16927a(surface2);
        }
        m11282g(surfaceTexture2, surface);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m11283f(final SurfaceTexture surfaceTexture) {
        this.f17237d.post(new Runnable() { // from class: com.google.android.exoplayer2.ui.spherical.c
            @Override // java.lang.Runnable
            public final void run() {
                SphericalGLSurfaceView.this.m11284e(surfaceTexture);
            }
        });
    }

    /* renamed from: g */
    private static void m11282g(SurfaceTexture surfaceTexture, Surface surface) {
        if (surfaceTexture != null) {
            surfaceTexture.release();
        }
        if (surface != null) {
            surface.release();
        }
    }

    /* renamed from: h */
    private void m11281h() {
        boolean z = this.f17243j && this.f17244k;
        Sensor sensor = this.f17235b;
        if (sensor == null || z == this.f17245l) {
            return;
        }
        if (z) {
            this.f17234a.registerListener(this.f17236c, sensor, 0);
        } else {
            this.f17234a.unregisterListener(this.f17236c);
        }
        this.f17245l = z;
    }

    @Override // android.opengl.GLSurfaceView, android.view.SurfaceView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f17237d.post(new Runnable() { // from class: com.google.android.exoplayer2.ui.spherical.b
            @Override // java.lang.Runnable
            public final void run() {
                SphericalGLSurfaceView.this.m11286c();
            }
        });
    }

    @Override // android.opengl.GLSurfaceView
    public void onPause() {
        this.f17244k = false;
        m11281h();
        super.onPause();
    }

    @Override // android.opengl.GLSurfaceView
    public void onResume() {
        super.onResume();
        this.f17244k = true;
        m11281h();
    }

    public void setDefaultStereoMode(int i) {
        this.f17239f.m11261h(i);
    }

    public void setSingleTapListener(AbstractC4473g abstractC4473g) {
        this.f17238e.m11258b(abstractC4473g);
    }

    public void setUseSensorRotation(boolean z) {
        this.f17243j = z;
        m11281h();
    }

    public void setVideoComponent(AbstractC2201m1.AbstractC2205d abstractC2205d) {
        AbstractC2201m1.AbstractC2205d abstractC2205d2 = this.f17242i;
        if (abstractC2205d == abstractC2205d2) {
            return;
        }
        if (abstractC2205d2 != null) {
            Surface surface = this.f17241h;
            if (surface != null) {
                abstractC2205d2.mo16909k(surface);
            }
            this.f17242i.mo16962I(this.f17239f);
            this.f17242i.mo16899p(this.f17239f);
        }
        this.f17242i = abstractC2205d;
        if (abstractC2205d == null) {
            return;
        }
        abstractC2205d.mo16913i(this.f17239f);
        this.f17242i.mo16925b(this.f17239f);
        this.f17242i.mo16927a(this.f17241h);
    }
}
