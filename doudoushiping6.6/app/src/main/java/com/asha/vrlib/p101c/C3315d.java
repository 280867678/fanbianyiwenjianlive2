package com.asha.vrlib.p101c;

import android.content.Context;
import android.util.Log;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.ShortBuffer;

/* renamed from: com.asha.vrlib.c.d */
/* loaded from: classes2.dex */
public class C3315d extends AbstractC3312a {

    /* renamed from: a */
    private static final String f9899a = "MDMultiFisheye3D";

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.asha.vrlib.p101c.AbstractC3312a
    /* renamed from: a */
    public void mo60455a(Context context) {
        m60898a(18.0f, 29, 30, this);
    }

    /* renamed from: a */
    private static void m60898a(float f, int i, int i2, AbstractC3312a aVar) {
        float f2;
        float[] fArr;
        int i3;
        short[] sArr;
        float f3 = 1.0f / i;
        float f4 = 1.0f / i2;
        int i4 = i + 1;
        int i5 = i2 + 1;
        int i6 = i4 * i5;
        float[] fArr2 = new float[i6 * 3];
        float[] fArr3 = new float[i6 * 2];
        short[] sArr2 = new short[i6 * 6];
        short s = 0;
        int i7 = 0;
        int i8 = 0;
        while (s < i4) {
            int i9 = i7;
            short s2 = 0;
            while (s2 < i5) {
                float f5 = s2 * 6.2831855f * f4;
                f4 = f4;
                double d = f5;
                i4 = i4;
                float f6 = s;
                double d2 = 3.1415927f * f6 * f3;
                i5 = i5;
                short[] sArr3 = sArr2;
                double sin = Math.sin(d);
                int i10 = i8 + 1;
                fArr2[i8] = ((float) (Math.cos(d) * Math.sin(d2))) * f;
                int i11 = i10 + 1;
                fArr2[i10] = (-((float) Math.sin(f2 - 1.5707964f))) * f;
                i8 = i11 + 1;
                fArr2[i11] = ((float) (Math.sin(d2) * sin)) * f;
                int i12 = i9 * 2;
                if (i12 < i6) {
                    double sin2 = Math.sin(d);
                    double d3 = s;
                    Double.isNaN(d3);
                    sArr = sArr3;
                    double d4 = f3;
                    Double.isNaN(d4);
                    i3 = i6;
                    fArr = fArr2;
                    double cos = Math.cos(d);
                    Double.isNaN(d3);
                    Double.isNaN(d4);
                    fArr3[i12] = (((float) (sin2 * d3 * d4 * 2.0d * 0.6499999761581421d)) * 0.5f) + 0.5f;
                    fArr3[i12 + 1] = ((((float) (cos * d3 * d4 * 2.0d * 0.6499999761581421d)) * 0.5f) + 0.5f) * 0.5f;
                } else {
                    sArr = sArr3;
                    i3 = i6;
                    fArr = fArr2;
                    double sin3 = Math.sin(d);
                    double d5 = 1.0f - (f6 * f3);
                    Double.isNaN(d5);
                    double cos2 = Math.cos(d);
                    Double.isNaN(d5);
                    fArr3[i12] = 1.0f - ((((float) (((sin3 * d5) * 2.0d) * 0.6499999761581421d)) * 0.5f) + 0.5f);
                    fArr3[i12 + 1] = (((((float) (cos2 * d5 * 2.0d * 0.6499999761581421d)) * 0.5f) + 0.5f) * 0.5f) + 0.5f;
                }
                i9++;
                s2 = (short) (s2 + 1);
                sArr2 = sArr;
                i6 = i3;
                fArr2 = fArr;
            }
            f4 = f4;
            s = (short) (s + 1);
            i7 = i9;
        }
        int i13 = i5;
        int i14 = i6;
        float[] fArr4 = fArr2;
        short[] sArr4 = sArr2;
        int i15 = 0;
        while (true) {
            int i16 = i14;
            if (i15 >= i16) {
                break;
            }
            Log.e(f9899a, String.format("p %d,", Integer.valueOf(i15)));
            int i17 = i15 * 3;
            Log.e(f9899a, String.format("v %d, x=%f y=%f z=%f", Integer.valueOf(i15), Float.valueOf(fArr4[i17]), Float.valueOf(fArr4[i17 + 1]), Float.valueOf(fArr4[i17 + 2])));
            int i18 = i15 * 2;
            Log.e(f9899a, String.format("t %d, x=%f y=%f", Integer.valueOf(i15), Float.valueOf(fArr3[i18]), Float.valueOf(fArr3[i18 + 1])));
            i15++;
            i14 = i16;
        }
        short s3 = 0;
        int i19 = 0;
        while (s3 < i) {
            int i20 = i19;
            short s4 = 0;
            while (s4 < i2) {
                int i21 = i20 + 1;
                int i22 = s3 * i13;
                sArr4[i20] = (short) (i22 + s4);
                int i23 = i21 + 1;
                int i24 = (s3 + 1) * i13;
                short s5 = (short) (i24 + s4);
                sArr4[i21] = s5;
                int i25 = i23 + 1;
                int i26 = s4 + 1;
                short s6 = (short) (i22 + i26);
                sArr4[i23] = s6;
                int i27 = i25 + 1;
                sArr4[i25] = s6;
                int i28 = i27 + 1;
                sArr4[i27] = s5;
                i20 = i28 + 1;
                sArr4[i28] = (short) (i24 + i26);
                s4 = (short) i26;
            }
            s3 = (short) (s3 + 1);
            i19 = i20;
        }
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(fArr4.length * 4);
        allocateDirect.order(ByteOrder.nativeOrder());
        FloatBuffer asFloatBuffer = allocateDirect.asFloatBuffer();
        asFloatBuffer.put(fArr4);
        asFloatBuffer.position(0);
        ByteBuffer allocateDirect2 = ByteBuffer.allocateDirect(fArr3.length * 4);
        allocateDirect2.order(ByteOrder.nativeOrder());
        FloatBuffer asFloatBuffer2 = allocateDirect2.asFloatBuffer();
        asFloatBuffer2.put(fArr3);
        asFloatBuffer2.position(0);
        ByteBuffer allocateDirect3 = ByteBuffer.allocateDirect(sArr4.length * 2);
        allocateDirect3.order(ByteOrder.nativeOrder());
        ShortBuffer asShortBuffer = allocateDirect3.asShortBuffer();
        asShortBuffer.put(sArr4);
        asShortBuffer.position(0);
        aVar.m60906a(asShortBuffer);
        aVar.m60903b(0, asFloatBuffer2);
        aVar.m60903b(1, asFloatBuffer2);
        aVar.m60907a(0, asFloatBuffer);
        aVar.m60907a(1, asFloatBuffer);
        aVar.m60908a(sArr4.length);
    }
}
