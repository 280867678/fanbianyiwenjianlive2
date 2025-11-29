package com.gen.p031mh.webapp_extensions.plugins;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.gen.p031mh.webapps.Plugin;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.gson.Gson;
import com.seven.movie.commonres.utils.OpenInstallDataUtils;
import java.util.HashMap;
import java.util.Map;
import org.apache.commons.compress.compressors.CompressorStreamFactory;

/* renamed from: com.gen.mh.webapp_extensions.plugins.GyroscopePlugin */
/* loaded from: classes7.dex */
public class GyroscopePlugin extends Plugin implements SensorEventListener {
    private boolean isRunning = false;
    private SensorManager sensorManager;

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
    }

    public GyroscopePlugin() {
        super("gyroscope");
    }

    @Override // com.gen.p031mh.webapps.Plugin
    public void process(String str, Plugin.PluginCallback pluginCallback) {
        Map map = (Map) new Gson().fromJson(str, (Class<Object>) Map.class);
        String str2 = (String) map.get("action");
        if (TtmlNode.START.equals(str2)) {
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
            if (OpenInstallDataUtils.GAME.equals(str)) {
                i = 1;
            } else {
                i = "ui".equals(str) ? 2 : 3;
            }
            if (this.sensorManager == null) {
                this.sensorManager = (SensorManager) getWebViewFragment().getContext().getSystemService("sensor");
            }
            this.isRunning = true;
            SensorManager sensorManager = this.sensorManager;
            sensorManager.registerListener(this, sensorManager.getDefaultSensor(4), i);
        }
    }

    private void stopGyro() {
        if (this.isRunning) {
            this.isRunning = false;
            this.sensorManager.unregisterListener(this);
        }
    }

    @Override // com.gen.p031mh.webapps.Plugin
    public void unload() {
        stopGyro();
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        if (sensorEvent.sensor.getType() == 4) {
            float[] fArr = sensorEvent.values;
            HashMap hashMap = new HashMap();
            hashMap.put("x", Float.valueOf(fArr[0]));
            hashMap.put("y", Float.valueOf(fArr[1]));
            hashMap.put(CompressorStreamFactory.f4551Z, Float.valueOf(fArr[2]));
            this.executor.executeEvent("gyroscope", hashMap, null);
        }
    }
}
