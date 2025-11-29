package com.gen.mh.webapp_extensions.plugins;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.gen.mh.webapps.Plugin;
import com.gen.mh.webapps.Plugin.PluginCallback;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.gson.Gson;
import com.seven.movie.commonres.utils.OpenInstallDataUtils;
import java.util.HashMap;
import java.util.Map;
import org.apache.commons.compress.compressors.CompressorStreamFactory;

public class GyroscopePlugin extends Plugin implements SensorEventListener {
    private boolean isRunning = false;
    private SensorManager sensorManager;

    public void onAccuracyChanged(Sensor sensor, int i) {
    }

    public GyroscopePlugin() {
        super("gyroscope");
    }

    public void process(String str, PluginCallback pluginCallback) {
        Map map = (Map) new Gson().fromJson(str, Map.class);
        String str2 = (String) map.get("action");
        if (TtmlNode.START.equals(str2)) {
            startGyro((String) map.get("interval"));
        } else if ("stop".equals(str2) != null) {
            stopGyro();
        }
        str = new HashMap();
        str.put("code", Integer.valueOf(0));
        pluginCallback.response(str);
    }

    private void startGyro(String str) {
        if (!this.isRunning && getWebViewFragment().getContext() != null) {
            str = OpenInstallDataUtils.GAME.equals(str) ? true : "ui".equals(str) != null ? 2 : 3;
            if (this.sensorManager == null) {
                this.sensorManager = (SensorManager) getWebViewFragment().getContext().getSystemService("sensor");
            }
            this.isRunning = true;
            SensorManager sensorManager = this.sensorManager;
            sensorManager.registerListener(this, sensorManager.getDefaultSensor(4), str);
        }
    }

    private void stopGyro() {
        if (this.isRunning) {
            this.isRunning = false;
            this.sensorManager.unregisterListener(this);
        }
    }

    public void unload() {
        stopGyro();
    }

    public void onSensorChanged(SensorEvent sensorEvent) {
        if (sensorEvent.sensor.getType() == 4) {
            sensorEvent = sensorEvent.values;
            Map hashMap = new HashMap();
            hashMap.put("x", Float.valueOf(sensorEvent[0]));
            hashMap.put("y", Float.valueOf(sensorEvent[1]));
            hashMap.put(CompressorStreamFactory.Z, Float.valueOf(sensorEvent[2]));
            this.executor.executeEvent("gyroscope", hashMap, null);
        }
    }
}
