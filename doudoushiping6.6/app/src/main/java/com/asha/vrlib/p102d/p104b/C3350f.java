package com.asha.vrlib.p102d.p104b;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.util.Log;
import android.view.WindowManager;
import com.asha.vrlib.C3285b;
import com.asha.vrlib.common.C3325d;
import com.asha.vrlib.common.C3327f;
import com.asha.vrlib.p102d.p104b.C3346e;
import com.umeng.commonsdk.proguard.C16041ao;

/* renamed from: com.asha.vrlib.d.b.f */
/* loaded from: classes2.dex */
public class C3350f extends AbstractC3340a implements SensorEventListener {

    /* renamed from: a */
    private static final String f9978a = "MotionStrategy";

    /* renamed from: b */
    private WindowManager f9979b;

    /* renamed from: h */
    private boolean f9985h;

    /* renamed from: c */
    private float[] f9980c = new float[16];

    /* renamed from: d */
    private float[] f9981d = new float[16];

    /* renamed from: e */
    private boolean f9982e = false;

    /* renamed from: f */
    private Boolean f9983f = null;

    /* renamed from: g */
    private final Object f9984g = new Object();

    /* renamed from: i */
    private Runnable f9986i = new Runnable() { // from class: com.asha.vrlib.d.b.f.2
        @Override // java.lang.Runnable
        public void run() {
            if (C3350f.this.f9982e && C3350f.this.f9985h) {
                synchronized (C3350f.this.f9984g) {
                    for (C3285b bVar : C3350f.this.m60822c()) {
                        bVar.mo60794a(C3350f.this.f9981d);
                    }
                }
            }
        }
    };

    @Override // com.asha.vrlib.p102d.p104b.AbstractC3345d
    /* renamed from: a */
    public boolean mo60801a(int i, int i2) {
        return false;
    }

    @Override // com.asha.vrlib.p102d.p104b.AbstractC3345d
    /* renamed from: f */
    public void mo60800f(Context context) {
    }

    public C3350f(C3346e.C3348a aVar) {
        super(aVar);
    }

    @Override // com.asha.vrlib.p102d.AbstractC3330a
    /* renamed from: d */
    public void mo60799d(Context context) {
        m60803g(context);
    }

    @Override // com.asha.vrlib.p102d.AbstractC3330a
    /* renamed from: e */
    public void mo60798e(Context context) {
        m60802h(context);
    }

    @Override // com.asha.vrlib.p102d.AbstractC3330a
    /* renamed from: a */
    public void mo60772a(Context context) {
        this.f9985h = true;
        this.f9979b = (WindowManager) context.getSystemService("window");
        for (C3285b bVar : m60822c()) {
            bVar.m61090l();
        }
    }

    @Override // com.asha.vrlib.p102d.AbstractC3330a
    /* renamed from: b */
    public void mo60769b(final Context context) {
        this.f9985h = false;
        m60824a(new Runnable() { // from class: com.asha.vrlib.d.b.f.1
            @Override // java.lang.Runnable
            public void run() {
                C3350f.this.m60802h(context);
            }
        });
    }

    @Override // com.asha.vrlib.p102d.AbstractC3330a
    /* renamed from: c */
    public boolean mo60768c(Context context) {
        if (this.f9983f == null) {
            this.f9983f = Boolean.valueOf(((SensorManager) context.getSystemService(C16041ao.f49848aa)).getDefaultSensor(11) != null);
        }
        return this.f9983f.booleanValue();
    }

    /* renamed from: g */
    protected void m60803g(Context context) {
        if (!this.f9982e) {
            SensorManager sensorManager = (SensorManager) context.getSystemService(C16041ao.f49848aa);
            Sensor defaultSensor = sensorManager.getDefaultSensor(11);
            if (defaultSensor == null) {
                Log.e(f9978a, "TYPE_ROTATION_VECTOR sensor not support!");
                return;
            }
            sensorManager.registerListener(this, defaultSensor, m60823b().f9971a, C3325d.m60871b());
            this.f9982e = true;
        }
    }

    /* renamed from: h */
    protected void m60802h(Context context) {
        if (this.f9982e) {
            ((SensorManager) context.getSystemService(C16041ao.f49848aa)).unregisterListener(this);
            this.f9982e = false;
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        if (this.f9985h && sensorEvent.accuracy != 0) {
            if (m60823b().f9972b != null) {
                m60823b().f9972b.onSensorChanged(sensorEvent);
            }
            if (sensorEvent.sensor.getType() == 11) {
                C3327f.m60866a(sensorEvent, this.f9979b.getDefaultDisplay().getRotation(), this.f9980c);
                synchronized (this.f9984g) {
                    System.arraycopy(this.f9980c, 0, this.f9981d, 0, 16);
                }
                m60823b().f9974d.m60874a(this.f9986i);
            }
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
        if (m60823b().f9972b != null) {
            m60823b().f9972b.onAccuracyChanged(sensor, i);
        }
    }
}
