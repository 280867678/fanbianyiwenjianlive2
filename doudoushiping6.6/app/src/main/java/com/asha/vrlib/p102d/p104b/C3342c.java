package com.asha.vrlib.p102d.p104b;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.opengl.Matrix;
import android.util.Log;
import android.view.WindowManager;
import com.asha.vrlib.C3285b;
import com.asha.vrlib.p102d.p104b.C3346e;
import com.google.p188a.p189a.p190a.C5917b;
import com.google.p188a.p189a.p190a.C5920c;
import com.google.p188a.p189a.p190a.C5922e;
import com.umeng.commonsdk.proguard.C16041ao;

/* renamed from: com.asha.vrlib.d.b.c */
/* loaded from: classes2.dex */
public class C3342c extends AbstractC3340a implements SensorEventListener {

    /* renamed from: a */
    private static final String f9953a = "CardboardMotionStrategy";

    /* renamed from: f */
    private C5920c f9958f;

    /* renamed from: g */
    private C5917b f9959g;

    /* renamed from: h */
    private boolean f9960h;

    /* renamed from: b */
    private boolean f9954b = false;

    /* renamed from: c */
    private Boolean f9955c = null;

    /* renamed from: d */
    private float[] f9956d = new float[16];

    /* renamed from: e */
    private final Object f9957e = new Object();

    /* renamed from: i */
    private Runnable f9961i = new Runnable() { // from class: com.asha.vrlib.d.b.c.2
        @Override // java.lang.Runnable
        public void run() {
            if (C3342c.this.f9954b && C3342c.this.f9960h) {
                synchronized (C3342c.this.f9957e) {
                    for (C3285b bVar : C3342c.this.m60822c()) {
                        bVar.mo60794a(C3342c.this.f9956d);
                    }
                }
            }
        }
    };

    /* renamed from: a */
    public boolean mo60801a(int i, int i2) {
        return false;
    }

    @Override // com.asha.vrlib.p102d.p104b.AbstractC3345d
    /* renamed from: f */
    public void mo60800f(Context context) {
    }

    public C3342c(C3346e.C3348a aVar) {
        super(aVar);
    }

    @Override // com.asha.vrlib.p102d.AbstractC3330a
    /* renamed from: d */
    public void mo60799d(Context context) {
        m60816g(context);
    }

    @Override // com.asha.vrlib.p102d.AbstractC3330a
    /* renamed from: e */
    public void mo60798e(Context context) {
        m60815h(context);
    }

    @Override // com.asha.vrlib.p102d.AbstractC3330a
    /* renamed from: a */
    public void mo60772a(Context context) {
        this.f9960h = true;
        for (C3285b bVar : m60822c()) {
            bVar.m61090l();
        }
    }

    @Override // com.asha.vrlib.p102d.AbstractC3330a
    /* renamed from: b */
    public void mo60769b(final Context context) {
        this.f9960h = false;
        m60824a(new Runnable() { // from class: com.asha.vrlib.d.b.c.1
            @Override // java.lang.Runnable
            public void run() {
                C3342c.this.m60815h(context);
            }
        });
    }

    @Override // com.asha.vrlib.p102d.AbstractC3330a
    /* renamed from: c */
    public boolean mo60768c(Context context) {
        if (this.f9955c == null) {
            SensorManager sensorManager = (SensorManager) context.getSystemService(C16041ao.f49848aa);
            boolean z = true;
            Sensor defaultSensor = sensorManager.getDefaultSensor(1);
            Sensor defaultSensor2 = sensorManager.getDefaultSensor(4);
            if (defaultSensor == null && defaultSensor2 == null) {
                z = false;
            }
            this.f9955c = Boolean.valueOf(z);
        }
        return this.f9955c.booleanValue();
    }

    /* renamed from: g */
    private void m60816g(Context context) {
        if (!this.f9954b) {
            SensorManager sensorManager = (SensorManager) context.getSystemService(C16041ao.f49848aa);
            Sensor defaultSensor = sensorManager.getDefaultSensor(1);
            Sensor defaultSensor2 = sensorManager.getDefaultSensor(4);
            if (defaultSensor == null && defaultSensor2 == null) {
                Log.e(f9953a, "TYPE_ACCELEROMETER TYPE_GYROSCOPE sensor not support!");
                return;
            }
            if (this.f9959g == null) {
                this.f9959g = new C5917b(sensorManager, m60823b().f9971a);
            }
            if (this.f9958f == null) {
                this.f9958f = new C5920c(this.f9959g, new C5922e(), ((WindowManager) context.getSystemService("window")).getDefaultDisplay());
            }
            this.f9959g.mo51215a(this);
            this.f9958f.m51228a();
            this.f9954b = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public void m60815h(Context context) {
        if (this.f9954b) {
            this.f9959g.mo51213b(this);
            this.f9958f.m51220c();
            this.f9954b = false;
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        if (this.f9960h && sensorEvent.accuracy != 0) {
            if (m60823b().f9972b != null) {
                m60823b().f9972b.onSensorChanged(sensorEvent);
            }
            synchronized (this.f9957e) {
                Matrix.setIdentityM(this.f9956d, 0);
                this.f9958f.m51223a(this.f9956d, 0);
            }
            m60823b().f9974d.m60874a(this.f9961i);
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
        if (m60823b().f9972b != null) {
            m60823b().f9972b.onAccuracyChanged(sensor, i);
        }
        synchronized (this.f9957e) {
            Matrix.setIdentityM(this.f9956d, 0);
            this.f9958f.m51223a(this.f9956d, 0);
        }
        m60823b().f9974d.m60874a(this.f9961i);
    }
}
