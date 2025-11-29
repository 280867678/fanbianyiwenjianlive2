package com.asha.vrlib.common;

import android.graphics.PointF;
import android.hardware.SensorEvent;
import android.hardware.SensorManager;
import android.opengl.Matrix;
import android.os.Looper;
import android.util.Log;
import com.asha.vrlib.p099b.C3290c;
import com.asha.vrlib.p099b.C3293f;
import com.asha.vrlib.p099b.C3304m;
import com.asha.vrlib.p099b.C3305n;
import com.google.p188a.p189a.p190a.p191a.C5916g;

/* renamed from: com.asha.vrlib.common.f */
/* loaded from: classes2.dex */
public class C3327f {

    /* renamed from: a */
    private static final String f9920a = "VRUtil";

    /* renamed from: b */
    private static float[] f9921b = new float[16];

    /* renamed from: c */
    private static float[] f9922c = new float[4];

    /* renamed from: d */
    private static boolean f9923d = false;

    /* renamed from: a */
    public static float m60868a(float f, float f2, float f3, float f4, float f5, float f6) {
        return (f * f4) + (f2 * f5) + (f3 * f6);
    }

    /* renamed from: a */
    public static void m60866a(SensorEvent sensorEvent, int i, float[] fArr) {
        if (!f9923d) {
            try {
                SensorManager.getRotationMatrixFromVector(f9921b, sensorEvent.values);
            } catch (Exception unused) {
                Log.e(f9920a, "maybe Samsung bug, will truncate vector");
                f9923d = true;
            }
        }
        if (f9923d) {
            System.arraycopy(sensorEvent.values, 0, f9922c, 0, 4);
            SensorManager.getRotationMatrixFromVector(f9921b, f9922c);
        }
        float[] fArr2 = sensorEvent.values;
        if (i == 0) {
            SensorManager.getRotationMatrixFromVector(fArr, fArr2);
        } else if (i == 1) {
            SensorManager.getRotationMatrixFromVector(f9921b, fArr2);
            SensorManager.remapCoordinateSystem(f9921b, 2, 129, fArr);
        } else if (i == 2) {
            SensorManager.getRotationMatrixFromVector(f9921b, fArr2);
            SensorManager.remapCoordinateSystem(f9921b, 129, 130, fArr);
        } else if (i == 3) {
            SensorManager.getRotationMatrixFromVector(f9921b, fArr2);
            SensorManager.remapCoordinateSystem(f9921b, 130, 1, fArr);
        }
        Matrix.rotateM(fArr, 0, 90.0f, 1.0f, 0.0f, 0.0f);
    }

    /* renamed from: a */
    public static void m60862a(Object obj, String str) {
        if (obj == null) {
            throw new RuntimeException(str);
        }
    }

    /* renamed from: a */
    public static void m60861a(String str) {
        if (Looper.getMainLooper() != Looper.myLooper()) {
            throw new RuntimeException(str);
        }
    }

    /* renamed from: b */
    public static void m60856b(String str) {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            throw new RuntimeException(str);
        }
    }

    /* renamed from: a */
    public static void m60859a(float[] fArr) {
        if (Float.isNaN(fArr[0]) || Float.isNaN(fArr[1])) {
            throw new RuntimeException("mat not a number");
        }
    }

    /* renamed from: a */
    public static void m60860a(double[] dArr) {
        if (Double.isNaN(dArr[0]) || Double.isNaN(dArr[1])) {
            throw new RuntimeException("mat not a number");
        }
    }

    /* renamed from: a */
    public static void m60863a(C5916g gVar) {
        if (Double.isNaN(gVar.f17079a) || Double.isNaN(gVar.f17080b) || Double.isNaN(gVar.f17081c)) {
            throw new RuntimeException("v3d not a number");
        }
    }

    /* renamed from: a */
    public static void m60869a(double d, double d2, double d3, PointF pointF) {
        double d4 = ((1.0d - d) - d2) - d3;
        if (pointF.x != 0.0d || pointF.y != 0.0d) {
            double d5 = pointF.x;
            Double.isNaN(d5);
            double d6 = 1.0f;
            Double.isNaN(d6);
            double d7 = (d5 - 0.0d) / d6;
            double d8 = pointF.y;
            Double.isNaN(d8);
            Double.isNaN(d6);
            double d9 = (d8 - 0.0d) / d6;
            double sqrt = Math.sqrt((d7 * d7) + (d9 * d9));
            double abs = Math.abs(sqrt / (((((((d * sqrt) * sqrt) * sqrt) + ((d2 * sqrt) * sqrt)) + (d3 * sqrt)) + d4) * sqrt));
            Double.isNaN(d6);
            Double.isNaN(d6);
            pointF.set((float) ((d7 * abs * d6) + 0.0d), (float) (0.0d + (d9 * abs * d6)));
        }
    }

    /* renamed from: a */
    public static C3305n m60864a(C3305n nVar, C3305n nVar2) {
        return new C3305n().m60927a(nVar.m60928a() - nVar2.m60928a()).m60923b(nVar.m60924b() - nVar2.m60924b()).m60921c(nVar.m60922c() - nVar2.m60922c());
    }

    /* renamed from: b */
    public static C3305n m60857b(C3305n nVar, C3305n nVar2) {
        return new C3305n().m60927a((nVar.m60924b() * nVar2.m60922c()) - (nVar2.m60924b() * nVar.m60922c())).m60923b((nVar.m60922c() * nVar2.m60928a()) - (nVar2.m60922c() * nVar.m60928a())).m60921c((nVar.m60928a() * nVar2.m60924b()) - (nVar2.m60928a() * nVar.m60924b()));
    }

    /* renamed from: c */
    public static float m60853c(C3305n nVar, C3305n nVar2) {
        return m60868a(nVar.m60928a(), nVar.m60924b(), nVar.m60922c(), nVar2.m60928a(), nVar2.m60924b(), nVar2.m60922c());
    }

    /* renamed from: a */
    public static boolean m60858a(float[] fArr, float[] fArr2) {
        if (fArr2 == fArr) {
            return false;
        }
        return Matrix.invertM(fArr, 0, fArr2, 0);
    }

    /* renamed from: a */
    public static C3304m m60867a(float f, float f2, C3290c cVar) {
        m60861a("point2Ray must called in main Thread");
        float[] a = cVar.m61035a();
        float[] fArr = f9921b;
        if (!m60858a(fArr, a)) {
            return null;
        }
        C3305n nVar = new C3305n();
        float[] b = cVar.m61033b();
        nVar.m60927a((-(((f * 2.0f) / cVar.m61032c()) - 1.0f)) / b[0]);
        nVar.m60923b((((f2 * 2.0f) / cVar.m61031d()) - 1.0f) / b[5]);
        nVar.m60921c(1.0f);
        C3305n nVar2 = new C3305n();
        C3305n nVar3 = new C3305n();
        nVar2.m60927a((nVar.m60928a() * fArr[0]) + (nVar.m60924b() * fArr[4]) + (nVar.m60922c() * fArr[8]));
        nVar2.m60923b((nVar.m60928a() * fArr[1]) + (nVar.m60924b() * fArr[5]) + (nVar.m60922c() * fArr[9]));
        nVar2.m60921c((nVar.m60928a() * fArr[2]) + (nVar.m60924b() * fArr[6]) + (nVar.m60922c() * fArr[10]));
        nVar3.m60927a(fArr[12]);
        nVar3.m60923b(fArr[13]);
        nVar3.m60921c(fArr[14]);
        return new C3304m(nVar3, nVar2);
    }

    /* renamed from: a */
    public static void m60865a(C3304m mVar, C3305n nVar, C3305n nVar2, C3305n nVar3, C3293f fVar) {
        C3305n nVar4;
        C3305n a = m60864a(nVar2, nVar);
        C3305n a2 = m60864a(nVar3, nVar);
        C3305n b = m60857b(mVar.m60930b(), a2);
        float c = m60853c(a, b);
        if (c > 0.0f) {
            nVar4 = m60864a(mVar.m60932a(), nVar);
        } else {
            nVar4 = m60864a(nVar, mVar.m60932a());
            c = -c;
        }
        if (c < 1.0E-4f) {
            fVar.m61014a();
            return;
        }
        float c2 = m60853c(nVar4, b);
        if (c2 < 0.0f || c2 > c) {
            fVar.m61014a();
            return;
        }
        C3305n b2 = m60857b(nVar4, a);
        float c3 = m60853c(mVar.m60930b(), b2);
        if (c3 < 0.0f || c2 + c3 > c) {
            fVar.m61014a();
            return;
        }
        float f = 1.0f / c;
        float c4 = m60853c(a2, b2) * f;
        float f2 = c2 * f;
        float f3 = c3 * f;
        if (c4 > 0.0f) {
            fVar.m61014a();
        } else {
            fVar.mo61009a(c4, f2, f3);
        }
    }

    /* renamed from: b */
    public static void m60854b(float[] fArr, float[] fArr2) {
        double d;
        float f;
        float asin = (float) Math.asin(fArr[6]);
        if (Math.abs(fArr[6]) < 0.9999999999d) {
            f = (float) Math.atan2(-fArr[2], fArr[10]);
            d = Math.atan2(-fArr[4], fArr[5]);
        } else {
            f = 0.0f;
            d = Math.atan2(fArr[1], fArr[0]);
        }
        fArr2[0] = -asin;
        fArr2[1] = -f;
        fArr2[2] = -((float) d);
        Log.e(f9920a, String.format("pitchAngle=%f, yawAngle=%f, rollAngle=%f", Float.valueOf((float) Math.toDegrees(fArr2[0])), Float.valueOf((float) Math.toDegrees(fArr2[1])), Float.valueOf((float) Math.toDegrees(fArr2[2]))));
    }

    /* renamed from: b */
    public static void m60855b(float[] fArr) {
        Log.d(f9920a, "printMatrix");
        Log.d(f9920a, String.format("%f, %f, %f, %f", Float.valueOf(fArr[0]), Float.valueOf(fArr[1]), Float.valueOf(fArr[2]), Float.valueOf(fArr[3])));
        Log.d(f9920a, String.format("%f, %f, %f, %f", Float.valueOf(fArr[4]), Float.valueOf(fArr[5]), Float.valueOf(fArr[6]), Float.valueOf(fArr[7])));
        Log.d(f9920a, String.format("%f, %f, %f, %f", Float.valueOf(fArr[8]), Float.valueOf(fArr[9]), Float.valueOf(fArr[10]), Float.valueOf(fArr[11])));
        Log.d(f9920a, String.format("%f, %f, %f, %f", Float.valueOf(fArr[12]), Float.valueOf(fArr[13]), Float.valueOf(fArr[14]), Float.valueOf(fArr[15])));
    }
}
