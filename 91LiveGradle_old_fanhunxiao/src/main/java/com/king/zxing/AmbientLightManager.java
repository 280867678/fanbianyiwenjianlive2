package com.king.zxing;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.preference.PreferenceManager;
import com.king.zxing.camera.CameraManager;
import com.king.zxing.camera.FrontLightMode;

final class AmbientLightManager implements SensorEventListener {
    private float brightEnoughLux = 100.0f;
    private CameraManager cameraManager;
    private final Context context;
    private Sensor lightSensor;
    private float tooDarkLux = 45.0f;

    public void onAccuracyChanged(Sensor sensor, int i) {
    }

    AmbientLightManager(Context context2) {
        this.context = context2;
    }

    /* access modifiers changed from: package-private */
    public void start(CameraManager cameraManager2) {
        this.cameraManager = cameraManager2;
        if (FrontLightMode.readPref(PreferenceManager.getDefaultSharedPreferences(this.context)) == FrontLightMode.AUTO) {
            SensorManager sensorManager = (SensorManager) this.context.getSystemService("sensor");
            this.lightSensor = sensorManager.getDefaultSensor(5);
            Sensor sensor = this.lightSensor;
            if (sensor != null) {
                sensorManager.registerListener(this, sensor, 3);
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void stop() {
        if (this.lightSensor != null) {
            ((SensorManager) this.context.getSystemService("sensor")).unregisterListener(this);
            this.cameraManager = null;
            this.lightSensor = null;
        }
    }

    public void onSensorChanged(SensorEvent sensorEvent) {
        float f = sensorEvent.values[0];
        CameraManager cameraManager2 = this.cameraManager;
        if (cameraManager2 == null) {
            return;
        }
        if (f <= this.tooDarkLux) {
            cameraManager2.sensorChanged(true, f);
        } else if (f >= this.brightEnoughLux) {
            cameraManager2.sensorChanged(false, f);
        }
    }

    public void setTooDarkLux(float f) {
        this.tooDarkLux = f;
    }

    public void setBrightEnoughLux(float f) {
        this.brightEnoughLux = f;
    }
}
