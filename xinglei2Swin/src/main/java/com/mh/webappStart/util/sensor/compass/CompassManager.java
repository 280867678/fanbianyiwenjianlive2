package com.mh.webappStart.util.sensor.compass;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.gen.mh.webapp_extensions.WebApplication;
import com.gen.mh.webapps.utils.Logger;
import com.mh.webappStart.util.sensor.SensorUtil;

public class CompassManager {
    private static final CompassManager ourInstance = new CompassManager();
    private Sensor aSensor;
    private float[] accelerometerValues = new float[3];
    private CompassEventValueListener compassEventValueListener;
    private int curAccuracy = -1;
    private Sensor mSensor;
    private float[] magneticFieldValues = new float[3];
    final SensorEventListener myListener = new SensorEventListener() {
        public void onSensorChanged(SensorEvent sensorEvent) {
            if (sensorEvent.sensor.getType() == 2) {
                CompassManager.this.magneticFieldValues = sensorEvent.values;
            }
            if (sensorEvent.sensor.getType() == 1) {
                CompassManager.this.accelerometerValues = sensorEvent.values;
            }
            CompassManager.this.calculateOrientation();
        }

        public void onAccuracyChanged(Sensor sensor, int i) {
            CompassManager.this.curAccuracy = i;
        }
    };
    private SensorManager sensorManager;

    public interface CompassEventValueListener {
        void onSensorValueChanged(float f, int i);
    }

    private float calRealValue(float f) {
        return f >= 0.0f ? f : f + 360.0f;
    }

    public static CompassManager getInstance() {
        return ourInstance;
    }

    private CompassManager() {
    }

    public boolean startListen(CompassEventValueListener compassEventValueListener, String str) {
        this.compassEventValueListener = compassEventValueListener;
        this.sensorManager = (SensorManager) WebApplication.getInstance().getApplication().getSystemService("sensor");
        this.aSensor = this.sensorManager.getDefaultSensor(1);
        this.mSensor = this.sensorManager.getDefaultSensor(2);
        compassEventValueListener = this.aSensor;
        if (compassEventValueListener != null) {
            if (this.mSensor != null) {
                this.sensorManager.registerListener(this.myListener, compassEventValueListener, SensorUtil.getSensorDelayValue(str));
                this.sensorManager.registerListener(this.myListener, this.mSensor, SensorUtil.getSensorDelayValue(str));
                return true;
            }
        }
        Logger.i("OrientationSensorManage", "当前手机不支持罗盘: ");
        return null;
    }

    public void stopListen() {
        SensorManager sensorManager = this.sensorManager;
        if (sensorManager != null) {
            SensorEventListener sensorEventListener = this.myListener;
            if (sensorEventListener != null) {
                Sensor sensor = this.aSensor;
                if (!(sensor == null || this.mSensor == null)) {
                    sensorManager.unregisterListener(sensorEventListener, sensor);
                    this.sensorManager.unregisterListener(this.myListener, this.mSensor);
                }
            }
        }
        this.compassEventValueListener = null;
    }

    private void calculateOrientation() {
        float[] fArr = new float[3];
        float[] fArr2 = new float[9];
        SensorManager.getRotationMatrix(fArr2, null, this.accelerometerValues, this.magneticFieldValues);
        SensorManager.getOrientation(fArr2, fArr);
        fArr[0] = (float) Math.toDegrees((double) fArr[0]);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("罗盘方向:");
        stringBuilder.append(calRealValue(fArr[0]));
        stringBuilder.append("");
        Logger.i("OrientationSensorManage", stringBuilder.toString());
        CompassEventValueListener compassEventValueListener = this.compassEventValueListener;
        if (compassEventValueListener != null) {
            compassEventValueListener.onSensorValueChanged(calRealValue(fArr[0]), this.curAccuracy);
        }
    }
}
