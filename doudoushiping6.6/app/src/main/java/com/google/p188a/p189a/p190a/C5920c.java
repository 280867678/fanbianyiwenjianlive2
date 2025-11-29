package com.google.p188a.p189a.p190a;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.opengl.Matrix;
import android.view.Display;
import android.view.WindowManager;
import com.google.p188a.p189a.p190a.p191a.C5909a;
import com.google.p188a.p189a.p190a.p191a.C5912c;
import com.google.p188a.p189a.p190a.p191a.C5913d;
import com.google.p188a.p189a.p190a.p191a.C5916g;
import com.umeng.commonsdk.proguard.C16041ao;

/* renamed from: com.google.a.a.a.c */
/* loaded from: classes4.dex */
public class C5920c implements SensorEventListener {

    /* renamed from: a */
    private static final float f17091a = 0.08f;

    /* renamed from: b */
    private static final float f17092b = 0.075f;

    /* renamed from: c */
    private static final float f17093c = 1.0f;

    /* renamed from: d */
    private static final float f17094d = 0.058f;

    /* renamed from: e */
    private final Display f17095e;

    /* renamed from: n */
    private volatile boolean f17104n;

    /* renamed from: q */
    private C5909a f17107q;

    /* renamed from: r */
    private AbstractC5921d f17108r;

    /* renamed from: s */
    private AbstractC5908a f17109s;

    /* renamed from: t */
    private long f17110t;

    /* renamed from: f */
    private final float[] f17096f = new float[16];

    /* renamed from: g */
    private final float[] f17097g = new float[16];

    /* renamed from: h */
    private float f17098h = -1.0f;

    /* renamed from: i */
    private final float[] f17099i = new float[16];

    /* renamed from: j */
    private final float[] f17100j = new float[16];

    /* renamed from: k */
    private final float[] f17101k = new float[16];

    /* renamed from: l */
    private float f17102l = 1.0f;

    /* renamed from: m */
    private final Object f17103m = new Object();

    /* renamed from: p */
    private final Object f17106p = new Object();

    /* renamed from: u */
    private volatile boolean f17111u = true;

    /* renamed from: v */
    private float[] f17112v = new float[3];

    /* renamed from: w */
    private final C5916g f17113w = new C5916g();

    /* renamed from: x */
    private final C5916g f17114x = new C5916g();

    /* renamed from: y */
    private final C5916g f17115y = new C5916g();

    /* renamed from: o */
    private final C5913d f17105o = new C5913d();

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
    }

    /* renamed from: a */
    public static C5920c m51226a(Context context) {
        return new C5920c(new C5917b((SensorManager) context.getSystemService(C16041ao.f49848aa)), new C5922e(), ((WindowManager) context.getSystemService("window")).getDefaultDisplay());
    }

    public C5920c(AbstractC5921d dVar, AbstractC5908a aVar, Display display) {
        this.f17109s = aVar;
        this.f17108r = dVar;
        this.f17095e = display;
        m51221b(true);
        Matrix.setIdentityM(this.f17099i, 0);
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        if (sensorEvent.sensor.getType() == 1) {
            this.f17115y.m51247a(sensorEvent.values[0], sensorEvent.values[1], sensorEvent.values[2]);
            this.f17105o.m51267b(this.f17115y, sensorEvent.timestamp);
            synchronized (this.f17106p) {
                if (this.f17107q != null) {
                    this.f17107q.m51305b(this.f17115y, sensorEvent.timestamp);
                }
            }
        } else if (sensorEvent.sensor.getType() == 4 || sensorEvent.sensor.getType() == 16) {
            this.f17110t = this.f17109s.mo51212a();
            if (sensorEvent.sensor.getType() == 16) {
                if (this.f17111u && sensorEvent.values.length == 6) {
                    this.f17112v[0] = sensorEvent.values[3];
                    this.f17112v[1] = sensorEvent.values[4];
                    this.f17112v[2] = sensorEvent.values[5];
                }
                this.f17114x.m51247a(sensorEvent.values[0] - this.f17112v[0], sensorEvent.values[1] - this.f17112v[1], sensorEvent.values[2] - this.f17112v[2]);
            } else {
                this.f17114x.m51247a(sensorEvent.values[0], sensorEvent.values[1], sensorEvent.values[2]);
            }
            this.f17111u = false;
            synchronized (this.f17106p) {
                if (this.f17107q != null) {
                    this.f17107q.m51306a(this.f17114x, sensorEvent.timestamp);
                    this.f17107q.m51307a(this.f17113w);
                    C5916g.m51239b(this.f17114x, this.f17113w, this.f17114x);
                }
            }
            this.f17105o.m51273a(this.f17114x, sensorEvent.timestamp);
        }
    }

    /* renamed from: a */
    public void m51228a() {
        if (!this.f17104n) {
            this.f17105o.m51278a();
            synchronized (this.f17106p) {
                if (this.f17107q != null) {
                    this.f17107q.m51308a();
                }
            }
            this.f17111u = true;
            this.f17108r.mo51215a(this);
            this.f17108r.mo51216a();
            this.f17104n = true;
        }
    }

    /* renamed from: b */
    public void m51222b() {
        this.f17105o.m51278a();
    }

    /* renamed from: c */
    public void m51220c() {
        if (this.f17104n) {
            this.f17108r.mo51213b(this);
            this.f17108r.mo51214b();
            this.f17104n = false;
        }
    }

    /* renamed from: a */
    public void m51224a(boolean z) {
        if (z) {
            m51227a(1.0f);
        } else {
            m51227a(0.0f);
        }
    }

    /* renamed from: d */
    public float m51219d() {
        float f;
        synchronized (this.f17103m) {
            f = this.f17102l;
        }
        return f;
    }

    /* renamed from: a */
    public void m51227a(float f) {
        synchronized (this.f17103m) {
            if (f < 0.0f || f > 1.0f) {
                throw new IllegalArgumentException("factor should be within [0.0, 1.0]");
            }
            this.f17102l = f;
        }
    }

    /* renamed from: b */
    public void m51221b(boolean z) {
        synchronized (this.f17106p) {
            if (!z) {
                this.f17107q = null;
            } else if (this.f17107q == null) {
                this.f17107q = new C5909a();
            }
        }
    }

    /* renamed from: e */
    public boolean m51218e() {
        boolean z;
        synchronized (this.f17106p) {
            z = this.f17107q != null;
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x003e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m51223a(float[] r17, int r18) {
        /*
            Method dump skipped, instructions count: 208
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.p188a.p189a.p190a.C5920c.m51223a(float[], int):void");
    }

    /* renamed from: f */
    C5912c m51217f() {
        return new C5912c(this.f17105o.m51263e());
    }

    /* renamed from: a */
    void m51225a(C5909a aVar) {
        synchronized (this.f17106p) {
            this.f17107q = aVar;
        }
    }
}
