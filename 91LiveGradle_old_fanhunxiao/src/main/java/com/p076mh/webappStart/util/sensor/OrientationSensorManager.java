package com.p076mh.webappStart.util.sensor;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.gen.p060mh.webapp_extensions.WebApplication;
import com.gen.p060mh.webapps.utils.Logger;

/* renamed from: com.mh.webappStart.util.sensor.OrientationSensorManager */
public class OrientationSensorManager implements SensorEventListener {
    private static final OrientationSensorManager ourInstance = new OrientationSensorManager();
    private int curAccuracy = -1;
    private OrientationSensorEventValueListener orientationSensorEventValueListener;
    private Sensor orientation_sensor;
    private SensorManager sensorManager;

    /* renamed from: com.mh.webappStart.util.sensor.OrientationSensorManager$OrientationSensorEventValueListener */
    public interface OrientationSensorEventValueListener {
        void onSensorValueChanged(float[] fArr, int i);
    }

    public static OrientationSensorManager getInstance() {
        return ourInstance;
    }

    private OrientationSensorManager() {
    }

    public boolean startListen(OrientationSensorEventValueListener orientationSensorEventValueListener2, String str) {
        this.orientationSensorEventValueListener = orientationSensorEventValueListener2;
        this.sensorManager = (SensorManager) WebApplication.getInstance().getApplication().getSystemService("sensor");
        this.orientation_sensor = this.sensorManager.getDefaultSensor(3);
        Sensor sensor = this.orientation_sensor;
        if (sensor == null) {
            Logger.m1712i("OrientationSensorManage", "当前手机不支持方向传感器: ");
            return false;
        }
        this.sensorManager.registerListener(this, sensor, SensorUtil.getSensorDelayValue(str));
        return true;
    }

    public void stopListen() {
        Sensor sensor;
        SensorManager sensorManager2 = this.sensorManager;
        if (!(sensorManager2 == null || (sensor = this.orientation_sensor) == null)) {
            sensorManager2.unregisterListener(this, sensor);
        }
        this.orientationSensorEventValueListener = null;
    }

    public void onSensorChanged(SensorEvent sensorEvent) {
        OrientationSensorEventValueListener orientationSensorEventValueListener2;
        if (sensorEvent.sensor.getType() == 3 && (orientationSensorEventValueListener2 = this.orientationSensorEventValueListener) != null) {
            orientationSensorEventValueListener2.onSensorValueChanged(sensorEvent.values, this.curAccuracy);
        }
    }

    public void onAccuracyChanged(Sensor sensor, int i) {
        this.curAccuracy = i;
    }
}
