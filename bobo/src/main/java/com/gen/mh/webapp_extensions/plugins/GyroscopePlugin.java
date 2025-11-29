package com.gen.mh.webapp_extensions.plugins;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.gen.mh.webapps.Plugin;
import com.gg.ssp.video.a.x;
import com.google.gson.Gson;
import java.util.HashMap;
import java.util.Map;

public class GyroscopePlugin extends Plugin implements SensorEventListener {
    private boolean isRunning = false;
    private SensorManager sensorManager;

    public void onAccuracyChanged(Sensor sensor, int i) {
    }

    public GyroscopePlugin() {
        super("gyroscope");
    }

    @Override // com.gen.mh.webapps.Plugin
    public void process(String str, Plugin.PluginCallback pluginCallback) {
        Map map = (Map) new Gson().fromJson(str, Map.class);
        String str2 = (String) map.get("action");
        if ("start".equals(str2)) {
            startGyro((String) map.get("interval"));
        } else if ("stop".equals(str2)) {
            stopGyro();
        }
        HashMap hashMap = new HashMap();
        hashMap.put("code", 0);
        pluginCallback.response(hashMap);
    }

    private void startGyro(String str) {
        int i;
        if (!this.isRunning && getWebViewFragment().getContext() != null) {
            if ("game".equals(str)) {
                i = 1;
            } else {
                i = "ui".equals(str) ? 2 : 3;
            }
            if (this.sensorManager == null) {
                this.sensorManager = (SensorManager) getWebViewFragment().getContext().getSystemService("sensor");
            }
            this.isRunning = true;
            SensorManager sensorManager2 = this.sensorManager;
            sensorManager2.registerListener(this, sensorManager2.getDefaultSensor(4), i);
        }
    }

    private void stopGyro() {
        if (this.isRunning) {
            this.isRunning = false;
            this.sensorManager.unregisterListener(this);
        }
    }

    @Override // com.gen.mh.webapps.Plugin
    public void unload() {
        stopGyro();
    }

    public void onSensorChanged(SensorEvent sensorEvent) {
        if (sensorEvent.sensor.getType() == 4) {
            float[] fArr = sensorEvent.values;
            HashMap hashMap = new HashMap();
            hashMap.put(x.a, Float.valueOf(fArr[0]));
            hashMap.put("y", Float.valueOf(fArr[1]));
            hashMap.put("z", Float.valueOf(fArr[2]));
            this.executor.executeEvent("gyroscope", hashMap, null);
        }
    }
}
