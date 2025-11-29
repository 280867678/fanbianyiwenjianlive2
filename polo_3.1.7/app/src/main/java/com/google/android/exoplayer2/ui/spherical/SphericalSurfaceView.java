package com.google.android.exoplayer2.ui.spherical;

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
import com.google.android.exoplayer2.ui.spherical.SphericalSurfaceView;
import e.j.a.a.u0.h.f;
import e.j.a.a.u0.h.g;
import e.j.a.a.u0.h.h;
import e.j.a.a.w;
import e.j.a.a.w0.e;
import e.j.a.a.w0.i0;
import e.j.a.a.x0.k;
import io.agora.rtc.Constants;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

@TargetApi(15)
/* loaded from: classes.dex */
public final class SphericalSurfaceView extends GLSurfaceView {

    /* renamed from: b  reason: collision with root package name */
    public final SensorManager f2620b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    public final Sensor f2621c;

    /* renamed from: d  reason: collision with root package name */
    public final a f2622d;

    /* renamed from: e  reason: collision with root package name */
    public final b f2623e;

    /* renamed from: f  reason: collision with root package name */
    public final Handler f2624f;

    /* renamed from: g  reason: collision with root package name */
    public final h f2625g;

    /* renamed from: h  reason: collision with root package name */
    public final f f2626h;
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    public c f2627i;
    @Nullable
    public SurfaceTexture j;
    @Nullable
    public Surface k;
    @Nullable
    public w.e l;

    /* loaded from: classes.dex */
    public static class a implements SensorEventListener {

        /* renamed from: a  reason: collision with root package name */
        public final float[] f2628a = new float[16];

        /* renamed from: b  reason: collision with root package name */
        public final float[] f2629b = new float[16];

        /* renamed from: c  reason: collision with root package name */
        public final float[] f2630c = new float[3];

        /* renamed from: d  reason: collision with root package name */
        public final Display f2631d;

        /* renamed from: e  reason: collision with root package name */
        public final h f2632e;

        /* renamed from: f  reason: collision with root package name */
        public final b f2633f;

        public a(Display display, h hVar, b bVar) {
            this.f2631d = display;
            this.f2632e = hVar;
            this.f2633f = bVar;
        }

        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i2) {
        }

        @Override // android.hardware.SensorEventListener
        @BinderThread
        public void onSensorChanged(SensorEvent sensorEvent) {
            SensorManager.getRotationMatrixFromVector(this.f2629b, sensorEvent.values);
            int rotation = this.f2631d.getRotation();
            int i2 = Constants.ERR_ENCRYPTED_STREAM_NOT_ALLOWED_PUBLISHED;
            int i3 = Constants.ERR_WATERMARK_READ;
            if (rotation == 1) {
                i2 = 2;
            } else if (rotation == 2) {
                i2 = Constants.ERR_WATERMARK_READ;
                i3 = Constants.ERR_ENCRYPTED_STREAM_NOT_ALLOWED_PUBLISHED;
            } else if (rotation != 3) {
                i2 = 1;
                i3 = 2;
            } else {
                i3 = 1;
            }
            SensorManager.remapCoordinateSystem(this.f2629b, i2, i3, this.f2628a);
            SensorManager.remapCoordinateSystem(this.f2628a, 1, 131, this.f2629b);
            SensorManager.getOrientation(this.f2629b, this.f2630c);
            float f2 = this.f2630c[2];
            this.f2632e.a(f2);
            Matrix.rotateM(this.f2628a, 0, 90.0f, 1.0f, 0.0f, 0.0f);
            this.f2633f.a(this.f2628a, f2);
        }
    }

    /* loaded from: classes.dex */
    public interface c {
        void a(@Nullable Surface surface);
    }

    public SphericalSurfaceView(Context context) {
        this(context, null);
    }

    public final void b(final SurfaceTexture surfaceTexture) {
        this.f2624f.post(new Runnable() { // from class: e.j.a.a.u0.h.b
            @Override // java.lang.Runnable
            public final void run() {
                SphericalSurfaceView.this.a(surfaceTexture);
            }
        });
    }

    @Override // android.opengl.GLSurfaceView, android.view.SurfaceView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f2624f.post(new Runnable() { // from class: e.j.a.a.u0.h.c
            @Override // java.lang.Runnable
            public final void run() {
                SphericalSurfaceView.this.a();
            }
        });
    }

    @Override // android.opengl.GLSurfaceView
    public void onPause() {
        if (this.f2621c != null) {
            this.f2620b.unregisterListener(this.f2622d);
        }
        super.onPause();
    }

    @Override // android.opengl.GLSurfaceView
    public void onResume() {
        super.onResume();
        Sensor sensor = this.f2621c;
        if (sensor != null) {
            this.f2620b.registerListener(this.f2622d, sensor, 0);
        }
    }

    public void setDefaultStereoMode(int i2) {
        this.f2626h.a(i2);
    }

    public void setSingleTapListener(@Nullable g gVar) {
        this.f2625g.a(gVar);
    }

    public void setSurfaceListener(@Nullable c cVar) {
        this.f2627i = cVar;
    }

    public void setVideoComponent(@Nullable w.e eVar) {
        w.e eVar2 = this.l;
        if (eVar != eVar2) {
            if (eVar2 != null) {
                Surface surface = this.k;
                if (surface != null) {
                    eVar2.b(surface);
                }
                this.l.b((k) this.f2626h);
                this.l.b((e.j.a.a.x0.p.a) this.f2626h);
            }
            this.l = eVar;
            w.e eVar3 = this.l;
            if (eVar3 != null) {
                eVar3.a((k) this.f2626h);
                this.l.a((e.j.a.a.x0.p.a) this.f2626h);
                this.l.a(this.k);
            }
        }
    }

    public SphericalSurfaceView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2624f = new Handler(Looper.getMainLooper());
        Object systemService = context.getSystemService("sensor");
        e.a(systemService);
        this.f2620b = (SensorManager) systemService;
        Sensor defaultSensor = i0.f10860a >= 18 ? this.f2620b.getDefaultSensor(15) : null;
        this.f2621c = defaultSensor == null ? this.f2620b.getDefaultSensor(11) : defaultSensor;
        this.f2626h = new f();
        this.f2623e = new b(this.f2626h);
        this.f2625g = new h(context, this.f2623e, 25.0f);
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        e.a(windowManager);
        this.f2622d = new a(windowManager.getDefaultDisplay(), this.f2625g, this.f2623e);
        setEGLContextClientVersion(2);
        setRenderer(this.f2623e);
        setOnTouchListener(this.f2625g);
    }

    public /* synthetic */ void a() {
        if (this.k != null) {
            c cVar = this.f2627i;
            if (cVar != null) {
                cVar.a(null);
            }
            a(this.j, this.k);
            this.j = null;
            this.k = null;
        }
    }

    /* loaded from: classes.dex */
    public class b implements GLSurfaceView.Renderer, h.a {

        /* renamed from: b  reason: collision with root package name */
        public final f f2634b;

        /* renamed from: h  reason: collision with root package name */
        public float f2640h;

        /* renamed from: c  reason: collision with root package name */
        public final float[] f2635c = new float[16];

        /* renamed from: d  reason: collision with root package name */
        public final float[] f2636d = new float[16];

        /* renamed from: e  reason: collision with root package name */
        public final float[] f2637e = new float[16];

        /* renamed from: f  reason: collision with root package name */
        public final float[] f2638f = new float[16];

        /* renamed from: g  reason: collision with root package name */
        public final float[] f2639g = new float[16];
        public final float[] j = new float[16];
        public final float[] k = new float[16];

        /* renamed from: i  reason: collision with root package name */
        public float f2641i = 3.1415927f;

        public b(f fVar) {
            this.f2634b = fVar;
            Matrix.setIdentityM(this.f2637e, 0);
            Matrix.setIdentityM(this.f2638f, 0);
            Matrix.setIdentityM(this.f2639g, 0);
        }

        @BinderThread
        public synchronized void a(float[] fArr, float f2) {
            System.arraycopy(fArr, 0, this.f2637e, 0, this.f2637e.length);
            this.f2641i = -f2;
            a();
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onDrawFrame(GL10 gl10) {
            synchronized (this) {
                Matrix.multiplyMM(this.k, 0, this.f2637e, 0, this.f2639g, 0);
                Matrix.multiplyMM(this.j, 0, this.f2638f, 0, this.k, 0);
            }
            Matrix.multiplyMM(this.f2636d, 0, this.f2635c, 0, this.j, 0);
            this.f2634b.a(this.f2636d, 0);
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onSurfaceChanged(GL10 gl10, int i2, int i3) {
            GLES20.glViewport(0, 0, i2, i3);
            float f2 = i2 / i3;
            Matrix.perspectiveM(this.f2635c, 0, a(f2), f2, 0.1f, 100.0f);
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public synchronized void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
            SphericalSurfaceView.this.b(this.f2634b.b());
        }

        @AnyThread
        public final void a() {
            Matrix.setRotateM(this.f2638f, 0, -this.f2640h, (float) Math.cos(this.f2641i), (float) Math.sin(this.f2641i), 0.0f);
        }

        @Override // e.j.a.a.u0.h.h.a
        @UiThread
        public synchronized void a(PointF pointF) {
            this.f2640h = pointF.y;
            a();
            Matrix.setRotateM(this.f2639g, 0, -pointF.x, 0.0f, 1.0f, 0.0f);
        }

        public final float a(float f2) {
            if (!(f2 > 1.0f)) {
                return 90.0f;
            }
            double tan = Math.tan(Math.toRadians(45.0d));
            double d2 = f2;
            Double.isNaN(d2);
            return (float) (Math.toDegrees(Math.atan(tan / d2)) * 2.0d);
        }
    }

    public /* synthetic */ void a(SurfaceTexture surfaceTexture) {
        SurfaceTexture surfaceTexture2 = this.j;
        Surface surface = this.k;
        this.j = surfaceTexture;
        this.k = new Surface(surfaceTexture);
        c cVar = this.f2627i;
        if (cVar != null) {
            cVar.a(this.k);
        }
        a(surfaceTexture2, surface);
    }

    public static void a(@Nullable SurfaceTexture surfaceTexture, @Nullable Surface surface) {
        if (surfaceTexture != null) {
            surfaceTexture.release();
        }
        if (surface != null) {
            surface.release();
        }
    }
}
