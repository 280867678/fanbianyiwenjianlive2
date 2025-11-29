package com.p076mh.webappStart.util.sensor.compass;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.gen.p060mh.webapp_extensions.WebApplication;
import com.gen.p060mh.webapps.utils.Logger;
import com.p076mh.webappStart.util.sensor.SensorUtil;

/* renamed from: com.mh.webappStart.util.sensor.compass.CompassManager */
public class CompassManager {
    private static final CompassManager ourInstance = new CompassManager();
    private Sensor aSensor;
    private float[] accelerometerValues = new float[3];
    private CompassEventValueListener compassEventValueListener;
    private int curAccuracy = -1;
    private Sensor mSensor;
    private float[] magneticFieldValues = new float[3];
    final SensorEventListener myListener = new SensorEventListener() {
        /* class com.p076mh.webappStart.util.sensor.compass.CompassManager.C23201 */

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

    /* renamed from: com.mh.webappStart.util.sensor.compass.CompassManager$CompassEventValueListener */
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

    public boolean startListen(CompassEventValueListener compassEventValueListener2, String str) {
        this.compassEventValueListener = compassEventValueListener2;
        this.sensorManager = (SensorManager) WebApplication.getInstance().getApplication().getSystemService("sensor");
        this.aSensor = this.sensorManager.getDefaultSensor(1);
        this.mSensor = this.sensorManager.getDefaultSensor(2);
        Sensor sensor = this.aSensor;
        if (sensor == null || this.mSensor == null) {
            Logger.m1712i("OrientationSensorManage", "当前手机不支持罗盘: ");
            return false;
        }
        this.sensorManager.registerListener(this.myListener, sensor, SensorUtil.getSensorDelayValue(str));
        this.sensorManager.registerListener(this.myListener, this.mSensor, SensorUtil.getSensorDelayValue(str));
        return true;
    }

    public void stopListen() {
        SensorEventListener sensorEventListener;
        Sensor sensor;
        SensorManager sensorManager2 = this.sensorManager;
        if (!(sensorManager2 == null || (sensorEventListener = this.myListener) == null || (sensor = this.aSensor) == null || this.mSensor == null)) {
            sensorManager2.unregisterListener(sensorEventListener, sensor);
            this.sensorManager.unregisterListener(this.myListener, this.mSensor);
        }
        this.compassEventValueListener = null;
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void calculateOrientation() {
        float[] fArr = new float[3];
        float[] fArr2 = new float[9];
        SensorManager.getRotationMatrix(fArr2, null, this.accelerometerValues, this.magneticFieldValues);
        SensorManager.getOrientation(fArr2, fArr);
        fArr[0] = (float) Math.toDegrees((double) fArr[0]);
        Logger.m1712i("OrientationSensorManage", "罗盘方向:" + calRealValue(fArr[0]) + "");
        CompassEventValueListener compassEventValueListener2 = this.compassEventValueListener;
        if (compassEventValueListener2 != null) {
            compassEventValueListener2.onSensorValueChanged(calRealValue(fArr[0]), this.curAccuracy);
        }
    }
}
