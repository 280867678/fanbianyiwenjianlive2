package defpackage;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.gen.mh.webapp_extensions.WebApplication;

/* renamed from: n8  reason: default package */
/* loaded from: classes.dex */
public class n8 implements SensorEventListener {
    private static final n8 d = new n8();
    private SensorManager a = (SensorManager) WebApplication.getInstance().getApplication().getSystemService("sensor");
    private Sensor b;
    private a c;

    /* renamed from: n8$a */
    /* loaded from: classes.dex */
    public interface a {
        void onSensorValueChanged(float[] fArr);
    }

    private n8() {
    }

    public static n8 b() {
        return d;
    }

    public void a() {
        Sensor sensor;
        SensorManager sensorManager = this.a;
        if (!(sensorManager == null || (sensor = this.b) == null)) {
            sensorManager.unregisterListener(this, sensor);
            this.b = null;
        }
        this.c = null;
    }

    public void a(a aVar) {
        this.c = aVar;
        this.b = this.a.getDefaultSensor(3);
        this.a.registerListener(this, this.b, 2);
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        a aVar;
        if (sensorEvent.sensor.getType() == 3 && (aVar = this.c) != null) {
            aVar.onSensorValueChanged(sensorEvent.values);
        }
    }
}
