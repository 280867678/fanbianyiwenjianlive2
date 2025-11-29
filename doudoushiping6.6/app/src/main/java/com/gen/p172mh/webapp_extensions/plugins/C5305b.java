package com.gen.p172mh.webapp_extensions.plugins;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.gen.p172mh.webapps.Plugin;
import com.google.android.exoplayer2.text.p214f.C6639b;
import com.google.gson.Gson;
import com.umeng.commonsdk.proguard.C16041ao;
import com.umeng.socialize.p421e.p425d.C16323b;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.gen.mh.webapp_extensions.plugins.b */
/* loaded from: classes4.dex */
public class C5305b extends Plugin implements SensorEventListener {

    /* renamed from: a */
    private SensorManager f15684a;

    /* renamed from: b */
    private boolean f15685b = false;

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
    }

    public C5305b() {
        super("gyroscope");
    }

    @Override // com.gen.p172mh.webapps.Plugin
    public void process(String str, Plugin.AbstractC5681b bVar) {
        Map map = (Map) new Gson().fromJson(str, (Class<Object>) Map.class);
        String str2 = (String) map.get("action");
        if (C6639b.f21503L.equals(str2)) {
            m52185a((String) map.get(C16041ao.f49873az));
        } else if ("stop".equals(str2)) {
            m52186a();
        }
        HashMap hashMap = new HashMap();
        hashMap.put(C16323b.f50960t, 0);
        bVar.response(hashMap);
    }

    /* renamed from: a */
    private void m52185a(String str) {
        int i;
        if (!this.f15685b && getWebViewFragment().getContext() != null) {
            if ("game".equals(str)) {
                i = 1;
            } else {
                i = "ui".equals(str) ? 2 : 3;
            }
            if (this.f15684a == null) {
                this.f15684a = (SensorManager) getWebViewFragment().getContext().getSystemService(C16041ao.f49848aa);
            }
            this.f15685b = true;
            SensorManager sensorManager = this.f15684a;
            sensorManager.registerListener(this, sensorManager.getDefaultSensor(4), i);
        }
    }

    /* renamed from: a */
    private void m52186a() {
        if (this.f15685b) {
            this.f15685b = false;
            this.f15684a.unregisterListener(this);
        }
    }

    @Override // com.gen.p172mh.webapps.Plugin
    public void unload() {
        m52186a();
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        if (sensorEvent.sensor.getType() == 4) {
            float[] fArr = sensorEvent.values;
            HashMap hashMap = new HashMap();
            hashMap.put("x", Float.valueOf(fArr[0]));
            hashMap.put("y", Float.valueOf(fArr[1]));
            hashMap.put("z", Float.valueOf(fArr[2]));
            this.executor.executeEvent("gyroscope", hashMap, null);
        }
    }
}
