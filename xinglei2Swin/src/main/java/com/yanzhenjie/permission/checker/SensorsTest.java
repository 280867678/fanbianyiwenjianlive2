package com.yanzhenjie.permission.checker;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;

class SensorsTest implements PermissionTest {
    private static final SensorEventListener SENSOR_EVENT_LISTENER = new SensorEventListener() {
        public void onAccuracyChanged(Sensor sensor, int i) {
        }

        public void onSensorChanged(SensorEvent sensorEvent) {
        }
    };
    private Context mContext;

    SensorsTest(Context context) {
        this.mContext = context;
    }

    public boolean test() throws java.lang.Throwable {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r5 = this;
        r0 = r5.mContext;
        r1 = "sensor";
        r0 = r0.getSystemService(r1);
        r0 = (android.hardware.SensorManager) r0;
        r1 = 21;
        r2 = 1;
        r1 = r0.getDefaultSensor(r1);	 Catch:{ all -> 0x001d }
        r3 = SENSOR_EVENT_LISTENER;	 Catch:{ all -> 0x001d }
        r4 = 3;	 Catch:{ all -> 0x001d }
        r0.registerListener(r3, r1, r4);	 Catch:{ all -> 0x001d }
        r3 = SENSOR_EVENT_LISTENER;	 Catch:{ all -> 0x001d }
        r0.unregisterListener(r3, r1);	 Catch:{ all -> 0x001d }
        return r2;
    L_0x001d:
        r0 = r5.mContext;
        r0 = r0.getPackageManager();
        r1 = "android.hardware.sensor.heartrate";
        r0 = r0.hasSystemFeature(r1);
        r0 = r0 ^ r2;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yanzhenjie.permission.checker.SensorsTest.test():boolean");
    }
}
