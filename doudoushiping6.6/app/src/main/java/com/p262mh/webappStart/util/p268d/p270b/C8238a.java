package com.p262mh.webappStart.util.p268d.p270b;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.gen.p172mh.webapp_extensions.WebApplication;
import com.gen.p172mh.webapps.utils.Logger;
import com.p262mh.webappStart.util.p268d.C8237b;
import com.umeng.commonsdk.proguard.C16041ao;

/* renamed from: com.mh.webappStart.util.d.b.a */
/* loaded from: classes4.dex */
public class C8238a {

    /* renamed from: b */
    private static final C8238a f26471b = new C8238a();

    /* renamed from: c */
    private SensorManager f26473c;

    /* renamed from: d */
    private AbstractC8240a f26474d;

    /* renamed from: f */
    private Sensor f26476f;

    /* renamed from: g */
    private Sensor f26477g;

    /* renamed from: e */
    private int f26475e = -1;

    /* renamed from: h */
    private float[] f26478h = new float[3];

    /* renamed from: i */
    private float[] f26479i = new float[3];

    /* renamed from: a */
    final SensorEventListener f26472a = new SensorEventListener() { // from class: com.mh.webappStart.util.d.b.a.1
        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            if (sensorEvent.sensor.getType() == 2) {
                C8238a.this.f26479i = sensorEvent.values;
            }
            if (sensorEvent.sensor.getType() == 1) {
                C8238a.this.f26478h = sensorEvent.values;
            }
            C8238a.this.m43365c();
        }

        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i) {
            C8238a.this.f26475e = i;
        }
    };

    /* renamed from: com.mh.webappStart.util.d.b.a$a */
    /* loaded from: classes4.dex */
    public interface AbstractC8240a {
        void onSensorValueChanged(float f, int i);
    }

    /* renamed from: a */
    private float m43372a(float f) {
        return f >= 0.0f ? f : f + 360.0f;
    }

    /* renamed from: a */
    public static C8238a m43373a() {
        return f26471b;
    }

    private C8238a() {
    }

    /* renamed from: a */
    public boolean m43371a(AbstractC8240a aVar, String str) {
        this.f26474d = aVar;
        this.f26473c = (SensorManager) WebApplication.getInstance().getApplication().getSystemService(C16041ao.f49848aa);
        this.f26476f = this.f26473c.getDefaultSensor(1);
        this.f26477g = this.f26473c.getDefaultSensor(2);
        Sensor sensor = this.f26476f;
        if (sensor == null || this.f26477g == null) {
            Logger.m51440i("OrientationSensorManage", "当前手机不支持罗盘: ");
            return false;
        }
        this.f26473c.registerListener(this.f26472a, sensor, C8237b.m43374a(str));
        this.f26473c.registerListener(this.f26472a, this.f26477g, C8237b.m43374a(str));
        return true;
    }

    /* renamed from: b */
    public void m43367b() {
        SensorEventListener sensorEventListener;
        Sensor sensor;
        SensorManager sensorManager = this.f26473c;
        if (!(sensorManager == null || (sensorEventListener = this.f26472a) == null || (sensor = this.f26476f) == null || this.f26477g == null)) {
            sensorManager.unregisterListener(sensorEventListener, sensor);
            this.f26473c.unregisterListener(this.f26472a, this.f26477g);
        }
        this.f26474d = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m43365c() {
        float[] fArr = new float[9];
        SensorManager.getRotationMatrix(fArr, null, this.f26478h, this.f26479i);
        SensorManager.getOrientation(fArr, r0);
        float[] fArr2 = {(float) Math.toDegrees(fArr2[0])};
        Logger.m51440i("OrientationSensorManage", "罗盘方向:" + m43372a(fArr2[0]) + "");
        AbstractC8240a aVar = this.f26474d;
        if (aVar != null) {
            aVar.onSensorValueChanged(m43372a(fArr2[0]), this.f26475e);
        }
    }
}
