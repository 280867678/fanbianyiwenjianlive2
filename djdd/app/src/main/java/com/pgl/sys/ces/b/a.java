package com.pgl.sys.ces.b;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.pgl.sys.ces.out.ISdkLite;
import com.stub.StubApp;
import java.text.DecimalFormat;

/* loaded from: classes.dex */
public final class a implements SensorEventListener {

    /* renamed from: f  reason: collision with root package name */
    private static a f5552f;

    /* renamed from: a  reason: collision with root package name */
    private SensorManager f5553a;

    /* renamed from: b  reason: collision with root package name */
    private int f5554b;

    /* renamed from: c  reason: collision with root package name */
    private int f5555c = 0;

    /* renamed from: d  reason: collision with root package name */
    private float[] f5556d = new float[3];

    /* renamed from: e  reason: collision with root package name */
    private DecimalFormat f5557e = new DecimalFormat(m4608("\uf4e0똢㍁").intern());

    private a(Context context) {
        this.f5553a = null;
        Context origApplicationContext = StubApp.getOrigApplicationContext(context.getApplicationContext());
        if (origApplicationContext != null) {
            this.f5553a = (SensorManager) origApplicationContext.getSystemService(m4608("\uf4a3뙩㌟ﾌ\uf4bf뙾").intern());
        }
    }

    public static a a(Context context) {
        if (f5552f == null) {
            synchronized (a.class) {
                if (f5552f == null) {
                    f5552f = new a(context);
                }
            }
        }
        return f5552f;
    }

    private synchronized void b() {
        try {
            if (this.f5553a != null) {
                if (this.f5554b == 0) {
                    if (!this.f5553a.registerListener(this, this.f5553a.getDefaultSensor(1), 3)) {
                        return;
                    }
                }
                this.f5554b++;
            }
        } catch (Exception unused) {
        }
    }

    private synchronized void c() {
        try {
            if (this.f5553a != null) {
                this.f5554b--;
                if (this.f5554b == 0) {
                    this.f5553a.unregisterListener(this);
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: ًًًٌٌٌٌَُُُُِِّّْْْٟٜٓ٘٘ٛٙٚٔٙٙ٘ٚ٘٘ٝٗٓٙٞٗ  reason: not valid java name and contains not printable characters */
    private static int m4607(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1660272965;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًًًٌٌٌُُُُُُِِّْْٜٖٟٟٕٕ٘ٝٞٗ٘ٞٔٔٝٚٔٛٓٔٝ  reason: not valid java name and contains not printable characters */
    private static String m4608(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 62672));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 46604));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 13169));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public String a() {
        StringBuilder sb;
        DecimalFormat decimalFormat;
        float f2;
        b();
        try {
            try {
                synchronized (this) {
                    int i2 = 0;
                    while (this.f5555c == 0 && i2 < 10) {
                        i2++;
                        wait(100L);
                    }
                }
                sb = new StringBuilder();
                sb.append(this.f5557e.format(this.f5556d[0]));
                sb.append(m4608("\uf4fc똬").intern());
                sb.append(this.f5557e.format(this.f5556d[1]));
                sb.append(m4608("\uf4fc똬").intern());
                decimalFormat = this.f5557e;
                f2 = this.f5556d[2];
            } catch (Exception e2) {
                e2.printStackTrace();
                sb = new StringBuilder();
                sb.append(this.f5557e.format(this.f5556d[0]));
                sb.append(m4608("\uf4fc똬").intern());
                sb.append(this.f5557e.format(this.f5556d[1]));
                sb.append(m4608("\uf4fc똬").intern());
                decimalFormat = this.f5557e;
                f2 = this.f5556d[2];
            }
            sb.append(decimalFormat.format(f2));
            String sb2 = sb.toString();
            c();
            this.f5555c = 0;
            return sb2;
        } catch (Throwable th) {
            String str = this.f5557e.format(this.f5556d[0]) + m4608("\uf4fc똬").intern() + this.f5557e.format(this.f5556d[1]) + m4608("\uf4fc똬").intern() + this.f5557e.format(this.f5556d[2]);
            c();
            this.f5555c = 0;
            throw th;
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i2) {
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        this.f5556d = sensorEvent.values;
        this.f5555c = 1;
    }
}
