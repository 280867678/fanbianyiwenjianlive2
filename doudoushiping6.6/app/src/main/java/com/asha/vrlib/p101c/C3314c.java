package com.asha.vrlib.p101c;

import android.content.Context;
import android.graphics.RectF;
import com.asha.vrlib.C3328d;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.ShortBuffer;

/* renamed from: com.asha.vrlib.c.c */
/* loaded from: classes2.dex */
public class C3314c extends AbstractC3312a {

    /* renamed from: a */
    float f9894a;

    /* renamed from: b */
    boolean f9895b;

    /* renamed from: c */
    RectF f9896c;

    /* renamed from: d */
    float f9897d = 1.0f;

    /* renamed from: e */
    float[] f9898e;

    public C3314c(RectF rectF, float f, boolean z) {
        this.f9896c = rectF;
        this.f9894a = f;
        this.f9895b = z;
    }

    @Override // com.asha.vrlib.p101c.AbstractC3312a
    /* renamed from: b */
    public void mo60899b(C3328d dVar, int i) {
        if (super.mo60463c(i) != null) {
            if (i == 0) {
                float width = this.f9896c.width() / this.f9896c.height();
                if (width != this.f9897d) {
                    int length = this.f9898e.length;
                    float[] fArr = new float[length];
                    for (int i2 = 0; i2 < length; i2 += 2) {
                        float[] fArr2 = this.f9898e;
                        fArr[i2] = ((fArr2[i2] - 0.5f) / width) + 0.5f;
                        int i3 = i2 + 1;
                        fArr[i3] = fArr2[i3];
                    }
                    ByteBuffer allocateDirect = ByteBuffer.allocateDirect(fArr.length * 4);
                    allocateDirect.order(ByteOrder.nativeOrder());
                    FloatBuffer asFloatBuffer = allocateDirect.asFloatBuffer();
                    asFloatBuffer.put(fArr);
                    asFloatBuffer.position(0);
                    m60903b(0, asFloatBuffer);
                    m60903b(1, asFloatBuffer);
                    this.f9897d = width;
                }
            }
            super.mo60899b(dVar, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.asha.vrlib.p101c.AbstractC3312a
    /* renamed from: a */
    public void mo60455a(Context context) {
        m60900a(this.f9894a, this.f9895b, this);
    }

    /* renamed from: a */
    private static void m60900a(float f, boolean z, C3314c cVar) {
        m60901a(18.0f, 150, f, z, cVar);
    }

    /* renamed from: a */
    public static void m60901a(float f, int i, float f2, boolean z, C3314c cVar) {
        float f3;
        float f4 = f2 / 360.0f;
        float f5 = i >> 1;
        float f6 = 1.0f / f5;
        float f7 = 1.0f / i;
        int i2 = ((int) (f5 * f4)) + 1;
        int i3 = i + 1;
        int i4 = i2 * i3;
        float[] fArr = new float[i4 * 3];
        float[] fArr2 = new float[i4 * 2];
        short[] sArr = new short[i4 * 6];
        int i5 = z ? 1 : -1;
        short s = 0;
        int i6 = 0;
        int i7 = 0;
        while (s < i2) {
            int i8 = i7;
            int i9 = i6;
            short s2 = 0;
            while (s2 < i3) {
                sArr = sArr;
                double d = s2 * 6.2831855f * f7;
                f7 = f7;
                i3 = i3;
                double d2 = s * 3.1415927f * f6;
                float[] fArr3 = fArr;
                float[] fArr4 = fArr2;
                i2 = i2;
                float sin = ((float) Math.sin(f3 - 1.5707964f)) * (-i5);
                double sin2 = Math.sin(d);
                double cos = Math.cos(d);
                i5 = i5;
                double d3 = s;
                Double.isNaN(d3);
                s = s;
                double d4 = f6;
                Double.isNaN(d4);
                f6 = f6;
                double d5 = f4;
                Double.isNaN(d5);
                f4 = f4;
                double sin3 = Math.sin(d);
                Double.isNaN(d3);
                Double.isNaN(d4);
                Double.isNaN(d5);
                int i10 = i9 + 1;
                fArr4[i9] = (((float) (((sin3 * d3) * d4) / d5)) / 2.0f) + 0.5f;
                i9 = i10 + 1;
                fArr4[i10] = (((float) (((cos * d3) * d4) / d5)) / 2.0f) + 0.5f;
                int i11 = i8 + 1;
                fArr3[i8] = ((float) (Math.cos(d) * Math.sin(d2))) * i5 * f;
                int i12 = i11 + 1;
                fArr3[i11] = sin * f;
                i8 = i12 + 1;
                fArr3[i12] = ((float) (Math.sin(d2) * sin2)) * f;
                s2 = (short) (s2 + 1);
                fArr = fArr3;
                fArr2 = fArr4;
            }
            fArr2 = fArr2;
            s = (short) (s + 1);
            i6 = i9;
            i7 = i8;
        }
        int i13 = i3;
        short[] sArr2 = sArr;
        float[] fArr5 = fArr;
        float[] fArr6 = fArr2;
        int i14 = i2;
        short s3 = 0;
        int i15 = 0;
        while (s3 < i14 - 1) {
            int i16 = i15;
            short s4 = 0;
            while (s4 < i13 - 1) {
                int i17 = i16 + 1;
                int i18 = s3 * i13;
                sArr2[i16] = (short) (i18 + s4);
                int i19 = i17 + 1;
                int i20 = (s3 + 1) * i13;
                short s5 = (short) (i20 + s4);
                sArr2[i17] = s5;
                int i21 = i19 + 1;
                int i22 = s4 + 1;
                short s6 = (short) (i18 + i22);
                sArr2[i19] = s6;
                int i23 = i21 + 1;
                sArr2[i21] = s6;
                int i24 = i23 + 1;
                sArr2[i23] = s5;
                i16 = i24 + 1;
                sArr2[i24] = (short) (i20 + i22);
                s4 = (short) i22;
            }
            s3 = (short) (s3 + 1);
            i15 = i16;
        }
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(fArr5.length * 4);
        allocateDirect.order(ByteOrder.nativeOrder());
        FloatBuffer asFloatBuffer = allocateDirect.asFloatBuffer();
        asFloatBuffer.put(fArr5);
        asFloatBuffer.position(0);
        ByteBuffer allocateDirect2 = ByteBuffer.allocateDirect(fArr6.length * 4);
        allocateDirect2.order(ByteOrder.nativeOrder());
        FloatBuffer asFloatBuffer2 = allocateDirect2.asFloatBuffer();
        asFloatBuffer2.put(fArr6);
        asFloatBuffer2.position(0);
        ByteBuffer allocateDirect3 = ByteBuffer.allocateDirect(sArr2.length * 2);
        allocateDirect3.order(ByteOrder.nativeOrder());
        ShortBuffer asShortBuffer = allocateDirect3.asShortBuffer();
        asShortBuffer.put(sArr2);
        asShortBuffer.position(0);
        cVar.m60906a(asShortBuffer);
        cVar.m60903b(0, asFloatBuffer2);
        cVar.m60903b(1, asFloatBuffer2);
        cVar.m60907a(0, asFloatBuffer);
        cVar.m60907a(1, asFloatBuffer);
        cVar.m60908a(sArr2.length);
        cVar.f9898e = fArr6;
    }
}
