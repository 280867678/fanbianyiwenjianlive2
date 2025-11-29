package com.yanzhenjie.permission.i;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: SensorsTest.java */
/* loaded from: classes.dex */
class p implements m {

    /* renamed from: b  reason: collision with root package name */
    private static final SensorEventListener f6151b = new a();

    /* renamed from: a  reason: collision with root package name */
    private Context f6152a;

    /* compiled from: SensorsTest.java */
    /* loaded from: classes.dex */
    static class a implements SensorEventListener {
        a() {
        }

        /* renamed from: ٌٍٍََُِِّّّْٕٜٖٜٕٜٟٜٜٓٓٛٝٞٛٝٙٔٝٙٓٓٚ٘ٚٝٛٞ  reason: not valid java name and contains not printable characters */
        private static String m5458(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 46172));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 51773));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 8718));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٌٌٌٍٍََِِِِّْٕٖٟٖٜٔٗٗٛٞٗٗٛٗٚٞٞٓٝٙٔٔ٘ٓٓٚ  reason: not valid java name and contains not printable characters */
        private static int m5459(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1574863795;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i2) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public p(Context context) {
        this.f6152a = context;
    }

    /* renamed from: ًًٌٌٌٍَِِِِِِّّّْٟٜٜٕٕٟٚٔٚٗٗٛٝ٘ٝٙٓٓٛٗٞٞٔ  reason: not valid java name and contains not printable characters */
    private static int m5456(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1736709741);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٌٍَََُِِِِِْْْٟٜٜٜٕٟٟٖٖٛٞٓ٘ٙٛٞٞٛٓٙٔٔٛ  reason: not valid java name and contains not printable characters */
    private static String m5457(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 47132));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 47524));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 23999));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // com.yanzhenjie.permission.i.m
    public boolean test() throws Throwable {
        SensorManager sensorManager = (SensorManager) this.f6152a.getSystemService(m5457("롯링巑ﾌ롳맖").intern());
        try {
            Sensor defaultSensor = sensorManager.getDefaultSensor(21);
            sensorManager.registerListener(f6151b, defaultSensor, 3);
            sensorManager.unregisterListener(f6151b, defaultSensor);
            return true;
        } catch (Throwable unused) {
            return !this.f6152a.getPackageManager().hasSystemFeature(m5457("롽맊巛ﾍ롳맍巛\uffd1롴맅巍ﾛ롫맅巍ﾚ렲맗巚ﾑ롯맋巍\uffd1롴링州ﾍ롨맖州ﾋ롹").intern());
        }
    }
}
