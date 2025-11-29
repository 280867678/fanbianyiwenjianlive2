package com.google.android.exoplayer2.p013ui.spherical;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.SurfaceTexture;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.opengl.Matrix;
import android.os.Handler;
import android.os.Looper;
import android.support.annotation.AnyThread;
import android.support.annotation.BinderThread;
import android.support.annotation.Nullable;
import android.support.annotation.UiThread;
import android.util.AttributeSet;
import android.view.Display;
import android.view.Surface;
import android.view.WindowManager;
import com.google.android.exoplayer2.p013ui.spherical.SphericalSurfaceView;
import io.agora.rtc.Constants;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
import p067e.p170j.p171a.p172a.Player;
import p067e.p170j.p171a.p172a.p215u0.p216h.SceneRenderer;
import p067e.p170j.p171a.p172a.p215u0.p216h.SingleTapListener;
import p067e.p170j.p171a.p172a.p215u0.p216h.TouchTracker;
import p067e.p170j.p171a.p172a.p219w0.Assertions;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;
import p067e.p170j.p171a.p172a.p220x0.VideoFrameMetadataListener;
import p067e.p170j.p171a.p172a.p220x0.p221p.CameraMotionListener;

@TargetApi(15)
/* renamed from: com.google.android.exoplayer2.ui.spherical.SphericalSurfaceView */
/* loaded from: classes.dex */
public final class SphericalSurfaceView extends GLSurfaceView {

    /* renamed from: b */
    public final SensorManager f3724b;
    @Nullable

    /* renamed from: c */
    public final Sensor f3725c;

    /* renamed from: d */
    public final C1503a f3726d;

    /* renamed from: e */
    public final C1504b f3727e;

    /* renamed from: f */
    public final Handler f3728f;

    /* renamed from: g */
    public final TouchTracker f3729g;

    /* renamed from: h */
    public final SceneRenderer f3730h;
    @Nullable

    /* renamed from: i */
    public AbstractC1505c f3731i;
    @Nullable

    /* renamed from: j */
    public SurfaceTexture f3732j;
    @Nullable

    /* renamed from: k */
    public Surface f3733k;
    @Nullable

    /* renamed from: l */
    public Player.AbstractC4635e f3734l;

    /* renamed from: com.google.android.exoplayer2.ui.spherical.SphericalSurfaceView$a */
    /* loaded from: classes.dex */
    public static class C1503a implements SensorEventListener {

        /* renamed from: a */
        public final float[] f3735a = new float[16];

        /* renamed from: b */
        public final float[] f3736b = new float[16];

        /* renamed from: c */
        public final float[] f3737c = new float[3];

        /* renamed from: d */
        public final Display f3738d;

        /* renamed from: e */
        public final TouchTracker f3739e;

        /* renamed from: f */
        public final C1504b f3740f;

        public C1503a(Display display, TouchTracker hVar, C1504b bVar) {
            this.f3738d = display;
            this.f3739e = hVar;
            this.f3740f = bVar;
        }

        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i) {
        }

        @Override // android.hardware.SensorEventListener
        @BinderThread
        public void onSensorChanged(SensorEvent sensorEvent) {
            SensorManager.getRotationMatrixFromVector(this.f3736b, sensorEvent.values);
            int rotation = this.f3738d.getRotation();
            int i = Constants.ERR_ENCRYPTED_STREAM_NOT_ALLOWED_PUBLISHED;
            int i2 = Constants.ERR_WATERMARK_READ;
            if (rotation == 1) {
                i = 2;
            } else if (rotation == 2) {
                i = Constants.ERR_WATERMARK_READ;
                i2 = Constants.ERR_ENCRYPTED_STREAM_NOT_ALLOWED_PUBLISHED;
            } else if (rotation != 3) {
                i = 1;
                i2 = 2;
            } else {
                i2 = 1;
            }
            SensorManager.remapCoordinateSystem(this.f3736b, i, i2, this.f3735a);
            SensorManager.remapCoordinateSystem(this.f3735a, 1, 131, this.f3736b);
            SensorManager.getOrientation(this.f3736b, this.f3737c);
            float f = this.f3737c[2];
            this.f3739e.m6591a(f);
            Matrix.rotateM(this.f3735a, 0, 90.0f, 1.0f, 0.0f, 0.0f);
            this.f3740f.m18902a(this.f3735a, f);
        }
    }

    /* renamed from: com.google.android.exoplayer2.ui.spherical.SphericalSurfaceView$c */
    /* loaded from: classes.dex */
    public interface AbstractC1505c {
        /* renamed from: a */
        void mo18901a(@Nullable Surface surface);
    }

    public SphericalSurfaceView(Context context) {
        this(context, null);
    }

    /* renamed from: b */
    public final void m18905b(final SurfaceTexture surfaceTexture) {
        this.f3728f.post(new Runnable() { // from class: e.j.a.a.u0.h.b
            @Override // java.lang.Runnable
            public final void run() {
                SphericalSurfaceView.this.m18908a(surfaceTexture);
            }
        });
    }

    @Override // android.opengl.GLSurfaceView, android.view.SurfaceView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f3728f.post(new Runnable() { // from class: e.j.a.a.u0.h.c
            @Override // java.lang.Runnable
            public final void run() {
                SphericalSurfaceView.this.m18909a();
            }
        });
    }

    @Override // android.opengl.GLSurfaceView
    public void onPause() {
        if (this.f3725c != null) {
            this.f3724b.unregisterListener(this.f3726d);
        }
        super.onPause();
    }

    @Override // android.opengl.GLSurfaceView
    public void onResume() {
        super.onResume();
        Sensor sensor = this.f3725c;
        if (sensor != null) {
            this.f3724b.registerListener(this.f3726d, sensor, 0);
        }
    }

    public void setDefaultStereoMode(int i) {
        this.f3730h.m6596a(i);
    }

    public void setSingleTapListener(@Nullable SingleTapListener gVar) {
        this.f3729g.m6590a(gVar);
    }

    public void setSurfaceListener(@Nullable AbstractC1505c cVar) {
        this.f3731i = cVar;
    }

    public void setVideoComponent(@Nullable Player.AbstractC4635e eVar) {
        Player.AbstractC4635e eVar2 = this.f3734l;
        if (eVar != eVar2) {
            if (eVar2 != null) {
                Surface surface = this.f3733k;
                if (surface != null) {
                    eVar2.mo6361b(surface);
                }
                this.f3734l.mo6358b((VideoFrameMetadataListener) this.f3730h);
                this.f3734l.mo6356b((CameraMotionListener) this.f3730h);
            }
            this.f3734l = eVar;
            Player.AbstractC4635e eVar3 = this.f3734l;
            if (eVar3 != null) {
                eVar3.mo6364a((VideoFrameMetadataListener) this.f3730h);
                this.f3734l.mo6362a((CameraMotionListener) this.f3730h);
                this.f3734l.mo6367a(this.f3733k);
            }
        }
    }

    public SphericalSurfaceView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3728f = new Handler(Looper.getMainLooper());
        Object systemService = context.getSystemService("sensor");
        Assertions.m6345a(systemService);
        this.f3724b = (SensorManager) systemService;
        Sensor defaultSensor = C4643i0.f16423a >= 18 ? this.f3724b.getDefaultSensor(15) : null;
        this.f3725c = defaultSensor == null ? this.f3724b.getDefaultSensor(11) : defaultSensor;
        this.f3730h = new SceneRenderer();
        this.f3727e = new C1504b(this.f3730h);
        this.f3729g = new TouchTracker(context, this.f3727e, 25.0f);
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        Assertions.m6345a(windowManager);
        this.f3726d = new C1503a(windowManager.getDefaultDisplay(), this.f3729g, this.f3727e);
        setEGLContextClientVersion(2);
        setRenderer(this.f3727e);
        setOnTouchListener(this.f3729g);
    }

    /* renamed from: a */
    public /* synthetic */ void m18909a() {
        if (this.f3733k != null) {
            AbstractC1505c cVar = this.f3731i;
            if (cVar != null) {
                cVar.mo18901a(null);
            }
            m18907a(this.f3732j, this.f3733k);
            this.f3732j = null;
            this.f3733k = null;
        }
    }

    /* renamed from: com.google.android.exoplayer2.ui.spherical.SphericalSurfaceView$b */
    /* loaded from: classes.dex */
    public class C1504b implements GLSurfaceView.Renderer, TouchTracker.AbstractC4615a {

        /* renamed from: b */
        public final SceneRenderer f3741b;

        /* renamed from: h */
        public float f3747h;

        /* renamed from: c */
        public final float[] f3742c = new float[16];

        /* renamed from: d */
        public final float[] f3743d = new float[16];

        /* renamed from: e */
        public final float[] f3744e = new float[16];

        /* renamed from: f */
        public final float[] f3745f = new float[16];

        /* renamed from: g */
        public final float[] f3746g = new float[16];

        /* renamed from: j */
        public final float[] f3749j = new float[16];

        /* renamed from: k */
        public final float[] f3750k = new float[16];

        /* renamed from: i */
        public float f3748i = 3.1415927f;

        public C1504b(SceneRenderer fVar) {
            this.f3741b = fVar;
            Matrix.setIdentityM(this.f3744e, 0);
            Matrix.setIdentityM(this.f3745f, 0);
            Matrix.setIdentityM(this.f3746g, 0);
        }

        @BinderThread
        /* renamed from: a */
        public synchronized void m18902a(float[] fArr, float f) {
            System.arraycopy(fArr, 0, this.f3744e, 0, this.f3744e.length);
            this.f3748i = -f;
            m18904a();
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onDrawFrame(GL10 gl10) {
            synchronized (this) {
                Matrix.multiplyMM(this.f3750k, 0, this.f3744e, 0, this.f3746g, 0);
                Matrix.multiplyMM(this.f3749j, 0, this.f3745f, 0, this.f3750k, 0);
            }
            Matrix.multiplyMM(this.f3743d, 0, this.f3742c, 0, this.f3749j, 0);
            this.f3741b.m6593a(this.f3743d, 0);
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onSurfaceChanged(GL10 gl10, int i, int i2) {
            GLES20.glViewport(0, 0, i, i2);
            float f = i / i2;
            Matrix.perspectiveM(this.f3742c, 0, m18903a(f), f, 0.1f, 100.0f);
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public synchronized void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
            SphericalSurfaceView.this.m18905b(this.f3741b.m6592b());
        }

        @AnyThread
        /* renamed from: a */
        public final void m18904a() {
            Matrix.setRotateM(this.f3745f, 0, -this.f3747h, (float) Math.cos(this.f3748i), (float) Math.sin(this.f3748i), 0.0f);
        }

        @Override // p067e.p170j.p171a.p172a.p215u0.p216h.TouchTracker.AbstractC4615a
        @UiThread
        /* renamed from: a */
        public synchronized void mo6589a(PointF pointF) {
            this.f3747h = pointF.y;
            m18904a();
            Matrix.setRotateM(this.f3746g, 0, -pointF.x, 0.0f, 1.0f, 0.0f);
        }

        /* renamed from: a */
        public final float m18903a(float f) {
            if (!(f > 1.0f)) {
                return 90.0f;
            }
            double tan = Math.tan(Math.toRadians(45.0d));
            double d = f;
            Double.isNaN(d);
            return (float) (Math.toDegrees(Math.atan(tan / d)) * 2.0d);
        }
    }

    /* renamed from: a */
    public /* synthetic */ void m18908a(SurfaceTexture surfaceTexture) {
        SurfaceTexture surfaceTexture2 = this.f3732j;
        Surface surface = this.f3733k;
        this.f3732j = surfaceTexture;
        this.f3733k = new Surface(surfaceTexture);
        AbstractC1505c cVar = this.f3731i;
        if (cVar != null) {
            cVar.mo18901a(this.f3733k);
        }
        m18907a(surfaceTexture2, surface);
    }

    /* renamed from: a */
    public static void m18907a(@Nullable SurfaceTexture surfaceTexture, @Nullable Surface surface) {
        if (surfaceTexture != null) {
            surfaceTexture.release();
        }
        if (surface != null) {
            surface.release();
        }
    }
}
