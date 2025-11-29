package com.p076mh.webappStart.util.sensor.accelerometer;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.gen.p060mh.webapp_extensions.WebApplication;
import com.gen.p060mh.webapps.utils.Logger;
import com.p076mh.webappStart.util.sensor.SensorUtil;

/* renamed from: com.mh.webappStart.util.sensor.accelerometer.AccelerometerSensorManager */
public class AccelerometerSensorManager implements SensorEventListener {
    private static final AccelerometerSensorManager ourInstance = new AccelerometerSensorManager();
    private Sensor accelerometer_sensor;
    private AccelerometerSensorEventValueListener orientationSensorEventValueListener;
    private SensorManager sensorManager;

    /* renamed from: com.mh.webappStart.util.sensor.accelerometer.AccelerometerSensorManager$AccelerometerSensorEventValueListener */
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
        Sensor sensor = this.accelerometer_sensor;
        if (sensor == null) {
            Logger.m1712i("OrientationSensorManage", "当前手机不支持加速度传感器: ");
            return false;
        }
        this.sensorManager.registerListener(this, sensor, SensorUtil.getSensorDelayValue(str));
        return true;
    }

    public void stopListen() {
        Sensor sensor;
        SensorManager sensorManager2 = this.sensorManager;
        if (!(sensorManager2 == null || (sensor = this.accelerometer_sensor) == null)) {
            sensorManager2.unregisterListener(this, sensor);
        }
        this.orientationSensorEventValueListener = null;
    }

    public void onSensorChanged(SensorEvent sensorEvent) {
        AccelerometerSensorEventValueListener accelerometerSensorEventValueListener;
        if (sensorEvent.sensor.getType() == 1 && (accelerometerSensorEventValueListener = this.orientationSensorEventValueListener) != null) {
            accelerometerSensorEventValueListener.onSensorValueChanged(sensorEvent.values);
        }
    }
}
