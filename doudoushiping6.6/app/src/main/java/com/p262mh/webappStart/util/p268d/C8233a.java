package com.p262mh.webappStart.util.p268d;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.gen.p172mh.webapp_extensions.WebApplication;
import com.gen.p172mh.webapps.utils.Logger;
import com.umeng.commonsdk.proguard.C16041ao;

/* renamed from: com.mh.webappStart.util.d.a */
/* loaded from: classes4.dex */
public class C8233a implements SensorEventListener {

    /* renamed from: a */
    private static final C8233a f26462a = new C8233a();

    /* renamed from: b */
    private SensorManager f26463b;

    /* renamed from: c */
    private Sensor f26464c;

    /* renamed from: d */
    private AbstractC8234a f26465d;

    /* renamed from: e */
    private int f26466e = -1;

    /* renamed from: com.mh.webappStart.util.d.a$a */
    /* loaded from: classes4.dex */
    public interface AbstractC8234a {
        void onSensorValueChanged(float[] fArr, int i);
    }

    /* renamed from: a */
    public static C8233a m43381a() {
        return f26462a;
    }

    private C8233a() {
    }

    /* renamed from: a */
    public boolean m43380a(AbstractC8234a aVar, String str) {
        this.f26465d = aVar;
        this.f26463b = (SensorManager) WebApplication.getInstance().getApplication().getSystemService(C16041ao.f49848aa);
        this.f26464c = this.f26463b.getDefaultSensor(3);
        Sensor sensor = this.f26464c;
        if (sensor == null) {
            Logger.m51440i("OrientationSensorManage", "当前手机不支持方向传感器: ");
            return false;
        }
        this.f26463b.registerListener(this, sensor, C8237b.m43374a(str));
        return true;
    }

    /* renamed from: b */
    public void m43379b() {
        Sensor sensor;
        SensorManager sensorManager = this.f26463b;
        if (!(sensorManager == null || (sensor = this.f26464c) == null)) {
            sensorManager.unregisterListener(this, sensor);
        }
        this.f26465d = null;
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        AbstractC8234a aVar;
        if (sensorEvent.sensor.getType() == 3 && (aVar = this.f26465d) != null) {
            aVar.onSensorValueChanged(sensorEvent.values, this.f26466e);
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
        this.f26466e = i;
    }
}
