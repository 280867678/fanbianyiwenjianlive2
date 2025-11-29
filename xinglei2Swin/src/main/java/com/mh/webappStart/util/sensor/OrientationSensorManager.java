package com.mh.webappStart.util.sensor;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.gen.mh.webapp_extensions.WebApplication;
import com.gen.mh.webapps.utils.Logger;

public class OrientationSensorManager implements SensorEventListener {
    private static final OrientationSensorManager ourInstance = new OrientationSensorManager();
    private int curAccuracy = -1;
    private OrientationSensorEventValueListener orientationSensorEventValueListener;
    private Sensor orientation_sensor;
    private SensorManager sensorManager;

    public interface OrientationSensorEventValueListener {
        void onSensorValueChanged(float[] fArr, int i);
    }

    public static OrientationSensorManager getInstance() {
        return ourInstance;
    }

    private OrientationSensorManager() {
    }

    public boolean startListen(OrientationSensorEventValueListener orientationSensorEventValueListener, String str) {
        this.orientationSensorEventValueListener = orientationSensorEventValueListener;
        this.sensorManager = (SensorManager) WebApplication.getInstance().getApplication().getSystemService("sensor");
        this.orientation_sensor = this.sensorManager.getDefaultSensor(3);
        orientationSensorEventValueListener = this.orientation_sensor;
        if (orientationSensorEventValueListener == null) {
            Logger.i("OrientationSensorManage", "当前手机不支持方向传感器: ");
            return null;
        }
        this.sensorManager.registerListener(this, orientationSensorEventValueListener, SensorUtil.getSensorDelayValue(str));
        return true;
    }

    public void stopListen() {
        SensorManager sensorManager = this.sensorManager;
        if (sensorManager != null) {
            Sensor sensor = this.orientation_sensor;
            if (sensor != null) {
                sensorManager.unregisterListener(this, sensor);
            }
        }
        this.orientationSensorEventValueListener = null;
    }

    public void onSensorChanged(SensorEvent sensorEvent) {
        if (sensorEvent.sensor.getType() == 3) {
            OrientationSensorEventValueListener orientationSensorEventValueListener = this.orientationSensorEventValueListener;
            if (orientationSensorEventValueListener != null) {
                orientationSensorEventValueListener.onSensorValueChanged(sensorEvent.values, this.curAccuracy);
            }
        }
    }

    public void onAccuracyChanged(Sensor sensor, int i) {
        this.curAccuracy = i;
    }
}
