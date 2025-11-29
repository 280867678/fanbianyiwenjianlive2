package com.google.android.exoplayer2.p323ui.spherical;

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
import com.google.android.exoplayer2.p323ui.spherical.C4446d;
import com.google.android.exoplayer2.p323ui.spherical.View$OnTouchListenerC4452h;
import com.umeng.analytics.pro.C6448am;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
import p063c.p118i.p119a.p120a.AbstractC2183m1;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: com.google.android.exoplayer2.ui.spherical.SphericalGLSurfaceView */
/* loaded from: classes.dex */
public final class SphericalGLSurfaceView extends GLSurfaceView {

    /* renamed from: a */
    private final SensorManager f17221a;

    /* renamed from: b */
    private final Sensor f17222b;

    /* renamed from: c */
    private final C4446d f17223c;

    /* renamed from: d */
    private final Handler f17224d;

    /* renamed from: e */
    private final View$OnTouchListenerC4452h f17225e;

    /* renamed from: f */
    private final C4450f f17226f;

    /* renamed from: g */
    private SurfaceTexture f17227g;

    /* renamed from: h */
    private Surface f17228h;

    /* renamed from: i */
    private AbstractC2183m1.AbstractC2187d f17229i;

    /* renamed from: j */
    private boolean f17230j;

    /* renamed from: k */
    private boolean f17231k;

    /* renamed from: l */
    private boolean f17232l;

    /* renamed from: com.google.android.exoplayer2.ui.spherical.SphericalGLSurfaceView$a */
    /* loaded from: classes.dex */
    class C4442a implements GLSurfaceView.Renderer, View$OnTouchListenerC4452h.AbstractC4453a, C4446d.AbstractC4447a {

        /* renamed from: a */
        private final C4450f f17233a;

        /* renamed from: d */
        private final float[] f17236d;

        /* renamed from: e */
        private final float[] f17237e;

        /* renamed from: f */
        private final float[] f17238f;

        /* renamed from: g */
        private float f17239g;

        /* renamed from: b */
        private final float[] f17234b = new float[16];

        /* renamed from: c */
        private final float[] f17235c = new float[16];

        /* renamed from: i */
        private final float[] f17241i = new float[16];

        /* renamed from: j */
        private final float[] f17242j = new float[16];

        /* renamed from: h */
        private float f17240h = 3.1415927f;

        public C4442a(C4450f c4450f) {
            float[] fArr = new float[16];
            this.f17236d = fArr;
            float[] fArr2 = new float[16];
            this.f17237e = fArr2;
            float[] fArr3 = new float[16];
            this.f17238f = fArr3;
            this.f17233a = c4450f;
            Matrix.setIdentityM(fArr, 0);
            Matrix.setIdentityM(fArr2, 0);
            Matrix.setIdentityM(fArr3, 0);
        }

        /* renamed from: c */
        private float m19388c(float f) {
            if (f > 1.0f) {
                return (float) (Math.toDegrees(Math.atan(Math.tan(Math.toRadians(45.0d)) / f)) * 2.0d);
            }
            return 90.0f;
        }

        /* renamed from: d */
        private void m19389d() {
            Matrix.setRotateM(this.f17237e, 0, -this.f17239g, (float) Math.cos(this.f17240h), (float) Math.sin(this.f17240h), 0.0f);
        }

        @Override // com.google.android.exoplayer2.p323ui.spherical.C4446d.AbstractC4447a
        /* renamed from: a */
        public synchronized void mo15674a(float[] fArr, float f) {
            float[] fArr2 = this.f17236d;
            System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
            this.f17240h = -f;
            m19389d();
        }

        @Override // com.google.android.exoplayer2.p323ui.spherical.View$OnTouchListenerC4452h.AbstractC4453a
        /* renamed from: b */
        public synchronized void mo15675b(PointF pointF) {
            this.f17239g = pointF.y;
            m19389d();
            Matrix.setRotateM(this.f17238f, 0, -pointF.x, 0.0f, 1.0f, 0.0f);
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onDrawFrame(GL10 gl10) {
            synchronized (this) {
                Matrix.multiplyMM(this.f17242j, 0, this.f17236d, 0, this.f17238f, 0);
                Matrix.multiplyMM(this.f17241i, 0, this.f17237e, 0, this.f17242j, 0);
            }
            Matrix.multiplyMM(this.f17235c, 0, this.f17234b, 0, this.f17241i, 0);
            this.f17233a.mo15690d(this.f17235c, false);
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onSurfaceChanged(GL10 gl10, int i, int i2) {
            GLES20.glViewport(0, 0, i, i2);
            float f = i / i2;
            Matrix.perspectiveM(this.f17234b, 0, m19388c(f), f, 0.1f, 100.0f);
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public synchronized void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
            SphericalGLSurfaceView.this.m19383f(this.f17233a.mo15691e());
        }
    }

    public SphericalGLSurfaceView(Context context) {
        this(context, null);
    }

    public SphericalGLSurfaceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f17224d = new Handler(Looper.getMainLooper());
        SensorManager sensorManager = (SensorManager) C2427f.m11766e(context.getSystemService(C6448am.f24000ac));
        this.f17221a = sensorManager;
        Sensor defaultSensor = C2458p0.f10466a >= 18 ? sensorManager.getDefaultSensor(15) : null;
        this.f17222b = defaultSensor == null ? sensorManager.getDefaultSensor(11) : defaultSensor;
        C4450f c4450f = new C4450f();
        this.f17226f = c4450f;
        C4442a c4442a = new C4442a(c4450f);
        View$OnTouchListenerC4452h view$OnTouchListenerC4452h = new View$OnTouchListenerC4452h(context, c4442a, 25.0f);
        this.f17225e = view$OnTouchListenerC4452h;
        this.f17223c = new C4446d(((WindowManager) C2427f.m11766e((WindowManager) context.getSystemService("window"))).getDefaultDisplay(), view$OnTouchListenerC4452h, c4442a);
        this.f17230j = true;
        setEGLContextClientVersion(2);
        setRenderer(c4442a);
        setOnTouchListener(view$OnTouchListenerC4452h);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void mo15665c() {
        Surface surface = this.f17228h;
        if (surface != null) {
            AbstractC2183m1.AbstractC2187d abstractC2187d = this.f17229i;
            if (abstractC2187d != null) {
                abstractC2187d.mo8273k(surface);
            }
            m19384g(this.f17227g, this.f17228h);
            this.f17227g = null;
            this.f17228h = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public /* synthetic */ void mo15666e(SurfaceTexture surfaceTexture) {
        SurfaceTexture surfaceTexture2 = this.f17227g;
        Surface surface = this.f17228h;
        this.f17227g = surfaceTexture;
        Surface surface2 = new Surface(surfaceTexture);
        this.f17228h = surface2;
        AbstractC2183m1.AbstractC2187d abstractC2187d = this.f17229i;
        if (abstractC2187d != null) {
            abstractC2187d.mo8270a(surface2);
        }
        m19384g(surfaceTexture2, surface);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m19383f(final SurfaceTexture surfaceTexture) {
        this.f17224d.post(new Runnable() { // from class: com.google.android.exoplayer2.ui.spherical.c
            @Override // java.lang.Runnable
            public final void run() {
                SphericalGLSurfaceView.this.mo15666e(surfaceTexture);
            }
        });
    }

    /* renamed from: g */
    private static void m19384g(SurfaceTexture surfaceTexture, Surface surface) {
        if (surfaceTexture != null) {
            surfaceTexture.release();
        }
        if (surface != null) {
            surface.release();
        }
    }

    /* renamed from: h */
    private void m19385h() {
        boolean z = this.f17230j && this.f17231k;
        Sensor sensor = this.f17222b;
        if (sensor == null || z == this.f17232l) {
            return;
        }
        if (z) {
            this.f17221a.registerListener(this.f17223c, sensor, 0);
        } else {
            this.f17221a.unregisterListener(this.f17223c);
        }
        this.f17232l = z;
    }

    @Override // android.opengl.GLSurfaceView, android.view.SurfaceView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f17224d.post(new Runnable() { // from class: com.google.android.exoplayer2.ui.spherical.b
            @Override // java.lang.Runnable
            public final void run() {
                SphericalGLSurfaceView.this.mo15665c();
            }
        });
    }

    @Override // android.opengl.GLSurfaceView
    public void onPause() {
        this.f17231k = false;
        m19385h();
        super.onPause();
    }

    @Override // android.opengl.GLSurfaceView
    public void onResume() {
        super.onResume();
        this.f17231k = true;
        m19385h();
    }

    public void setDefaultStereoMode(int i) {
        this.f17226f.mo15693h(i);
    }

    public void setSingleTapListener(AbstractC4451g abstractC4451g) {
        this.f17225e.mo15694b(abstractC4451g);
    }

    public void setUseSensorRotation(boolean z) {
        this.f17230j = z;
        m19385h();
    }

    public void setVideoComponent(AbstractC2183m1.AbstractC2187d abstractC2187d) {
        AbstractC2183m1.AbstractC2187d abstractC2187d2 = this.f17229i;
        if (abstractC2187d == abstractC2187d2) {
            return;
        }
        if (abstractC2187d2 != null) {
            Surface surface = this.f17228h;
            if (surface != null) {
                abstractC2187d2.mo8273k(surface);
            }
            this.f17229i.mo8266I(this.f17226f);
            this.f17229i.mo8274p(this.f17226f);
        }
        this.f17229i = abstractC2187d;
        if (abstractC2187d == null) {
            return;
        }
        abstractC2187d.mo8272i(this.f17226f);
        this.f17229i.mo8271b(this.f17226f);
        this.f17229i.mo8270a(this.f17228h);
    }
}
