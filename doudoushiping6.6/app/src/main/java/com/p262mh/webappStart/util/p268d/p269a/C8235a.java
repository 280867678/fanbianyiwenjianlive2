package com.p262mh.webappStart.util.p268d.p269a;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.gen.p172mh.webapp_extensions.WebApplication;
import com.gen.p172mh.webapps.utils.Logger;
import com.p262mh.webappStart.util.p268d.C8237b;
import com.umeng.commonsdk.proguard.C16041ao;

/* renamed from: com.mh.webappStart.util.d.a.a */
/* loaded from: classes4.dex */
public class C8235a implements SensorEventListener {

    /* renamed from: a */
    private static final C8235a f26467a = new C8235a();

    /* renamed from: b */
    private SensorManager f26468b;

    /* renamed from: c */
    private Sensor f26469c;

    /* renamed from: d */
    private AbstractC8236a f26470d;

    /* renamed from: com.mh.webappStart.util.d.a.a$a */
    /* loaded from: classes4.dex */
    public interface AbstractC8236a {
        void onSensorValueChanged(float[] fArr);
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
    }

    /* renamed from: a */
    public static C8235a m43378a() {
        return f26467a;
    }

    private C8235a() {
    }

    /* renamed from: a */
    public boolean m43377a(AbstractC8236a aVar, String str) {
        this.f26470d = aVar;
        this.f26468b = (SensorManager) WebApplication.getInstance().getApplication().getSystemService(C16041ao.f49848aa);
        this.f26469c = this.f26468b.getDefaultSensor(1);
        Sensor sensor = this.f26469c;
        if (sensor == null) {
            Logger.m51440i("OrientationSensorManage", "当前手机不支持加速度传感器: ");
            return false;
        }
        this.f26468b.registerListener(this, sensor, C8237b.m43374a(str));
        return true;
    }

    /* renamed from: b */
    public void m43376b() {
        Sensor sensor;
        SensorManager sensorManager = this.f26468b;
        if (!(sensorManager == null || (sensor = this.f26469c) == null)) {
            sensorManager.unregisterListener(this, sensor);
        }
        this.f26470d = null;
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        AbstractC8236a aVar;
        if (sensorEvent.sensor.getType() == 1 && (aVar = this.f26470d) != null) {
            aVar.onSensorValueChanged(sensorEvent.values);
        }
    }
}
