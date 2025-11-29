package com.mh.webappStart.util.sensor.accelerometer;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.gen.mh.webapp_extensions.WebApplication;
import com.gen.mh.webapps.utils.Logger;
import com.mh.webappStart.util.sensor.SensorUtil;

public class AccelerometerSensorManager implements SensorEventListener {
    private static final AccelerometerSensorManager ourInstance = new AccelerometerSensorManager();
    private Sensor accelerometer_sensor;
    private AccelerometerSensorEventValueListener orientationSensorEventValueListener;
    private SensorManager sensorManager;

    public interface AccelerometerSensorEventValueListener {
        void onSensorValueChanged(float[] fArr);
    }

    public void onAccuracyChanged(Sensor sensor, int i) {
    }

    public static AccelerometerSensorManager getInstance() {
        return ourInstance;
    }

    private AccelerometerSensorManager() {
    }

    public boolean startListen(AccelerometerSensorEventValueListener accelerometerSensorEventValueListener, String str) {
        this.orientationSensorEventValueListener = accelerometerSensorEventValueListener;
        this.sensorManager = (SensorManager) WebApplication.getInstance().getApplication().getSystemService("sensor");
        this.accelerometer_sensor = this.sensorManager.getDefaultSensor(1);
        accelerometerSensorEventValueListener = this.accelerometer_sensor;
        if (accelerometerSensorEventValueListener == null) {
            Logger.i("OrientationSensorManage", "当前手机不支持加速度传感器: ");
            return null;
        }
        this.sensorManager.registerListener(this, accelerometerSensorEventValueListener, SensorUtil.getSensorDelayValue(str));
        return true;
    }

    public void stopListen() {
        SensorManager sensorManager = this.sensorManager;
        if (sensorManager != null) {
            Sensor sensor = this.accelerometer_sensor;
            if (sensor != null) {
                sensorManager.unregisterListener(this, sensor);
            }
        }
        this.orientationSensorEventValueListener = null;
    }

    public void onSensorChanged(SensorEvent sensorEvent) {
        if (sensorEvent.sensor.getType() == 1) {
            AccelerometerSensorEventValueListener accelerometerSensorEventValueListener = this.orientationSensorEventValueListener;
            if (accelerometerSensorEventValueListener != null) {
                accelerometerSensorEventValueListener.onSensorValueChanged(sensorEvent.values);
            }
        }
    }
}
