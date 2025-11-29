package com.asha.vrlib.p101c;

import android.content.Context;
import com.asha.vrlib.common.MDDirection;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.ShortBuffer;

/* renamed from: com.asha.vrlib.c.h */
/* loaded from: classes2.dex */
public class C3321h extends AbstractC3312a {

    /* renamed from: a */
    private MDDirection f9908a;

    public C3321h(MDDirection mDDirection) {
        this.f9908a = MDDirection.HORIZONTAL;
        this.f9908a = mDDirection;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.asha.vrlib.p101c.AbstractC3312a
    /* renamed from: a */
    public void mo60455a(Context context) {
        m60884a(this, this.f9908a);
    }

    /* renamed from: a */
    private static void m60884a(AbstractC3312a aVar, MDDirection mDDirection) {
        m60885a(18.0f, 75, 150, aVar, mDDirection);
    }

    /* renamed from: a */
    private static void m60885a(float f, int i, int i2, AbstractC3312a aVar, MDDirection mDDirection) {
        float f2;
        float f3 = 1.0f / i;
        float f4 = 1.0f / i2;
        int i3 = i + 1;
        int i4 = i2 + 1;
        int i5 = i3 * i4;
        float[] fArr = new float[i5 * 3];
        int i6 = i5 * 2;
        float[] fArr2 = new float[i6];
        float[] fArr3 = new float[i6];
        short[] sArr = new short[i5 * 6];
        short s = 0;
        int i7 = 0;
        int i8 = 0;
        while (s < i3) {
            int i9 = i8;
            int i10 = i7;
            short s2 = 0;
            while (s2 < i4) {
                float f5 = s2;
                i3 = i3;
                i4 = i4;
                double d = 6.2831855f * f5 * f4;
                float f6 = s;
                double d2 = 3.1415927f * f6 * f3;
                s = s;
                short s3 = s2;
                float cos = (float) (Math.cos(d) * Math.sin(d2));
                sArr = sArr;
                float[] fArr4 = fArr;
                float f7 = -((float) Math.sin(f2 - 1.5707964f));
                float sin = (float) (Math.sin(d) * Math.sin(d2));
                if (MDDirection.VERTICAL == mDDirection) {
                    float f8 = f5 * f4;
                    fArr2[i10] = f8;
                    fArr3[i10] = f8;
                    int i11 = i10 + 1;
                    float f9 = (f6 * f3) / 2.0f;
                    fArr2[i11] = 1.0f - f9;
                    fArr3[i11] = 0.5f - f9;
                    i10 = i11 + 1;
                } else {
                    float f10 = (f5 * f4) / 2.0f;
                    fArr2[i10] = f10;
                    fArr3[i10] = f10 + 0.5f;
                    int i12 = i10 + 1;
                    float f11 = 1.0f - (f6 * f3);
                    fArr2[i12] = f11;
                    fArr3[i12] = f11;
                    i10 = i12 + 1;
                }
                int i13 = i9 + 1;
                fArr4[i9] = cos * f;
                int i14 = i13 + 1;
                fArr4[i13] = f7 * f;
                i9 = i14 + 1;
                fArr4[i14] = sin * f;
                s2 = (short) (s3 + 1);
                fArr = fArr4;
            }
            sArr = sArr;
            s = (short) (s + 1);
            i7 = i10;
            i8 = i9;
        }
        int i15 = i4;
        short[] sArr2 = sArr;
        float[] fArr5 = fArr;
        short s4 = 0;
        int i16 = 0;
        while (s4 < i) {
            int i17 = i16;
            short s5 = 0;
            while (s5 < i2) {
                int i18 = i17 + 1;
                int i19 = s4 * i15;
                sArr2[i17] = (short) (i19 + s5);
                int i20 = i18 + 1;
                int i21 = (s4 + 1) * i15;
                short s6 = (short) (i21 + s5);
                sArr2[i18] = s6;
                int i22 = i20 + 1;
                int i23 = s5 + 1;
                short s7 = (short) (i19 + i23);
                sArr2[i20] = s7;
                int i24 = i22 + 1;
                sArr2[i22] = s7;
                int i25 = i24 + 1;
                sArr2[i24] = s6;
                i17 = i25 + 1;
                sArr2[i25] = (short) (i21 + i23);
                s5 = (short) i23;
            }
            s4 = (short) (s4 + 1);
            i16 = i17;
        }
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(fArr5.length * 4);
        allocateDirect.order(ByteOrder.nativeOrder());
        FloatBuffer asFloatBuffer = allocateDirect.asFloatBuffer();
        asFloatBuffer.put(fArr5);
        asFloatBuffer.position(0);
        ByteBuffer allocateDirect2 = ByteBuffer.allocateDirect(fArr2.length * 4);
        allocateDirect2.order(ByteOrder.nativeOrder());
        FloatBuffer asFloatBuffer2 = allocateDirect2.asFloatBuffer();
        asFloatBuffer2.put(fArr2);
        asFloatBuffer2.position(0);
        ByteBuffer allocateDirect3 = ByteBuffer.allocateDirect(fArr2.length * 4);
        allocateDirect3.order(ByteOrder.nativeOrder());
        FloatBuffer asFloatBuffer3 = allocateDirect3.asFloatBuffer();
        asFloatBuffer3.put(fArr3);
        asFloatBuffer3.position(0);
        ByteBuffer allocateDirect4 = ByteBuffer.allocateDirect(sArr2.length * 2);
        allocateDirect4.order(ByteOrder.nativeOrder());
        ShortBuffer asShortBuffer = allocateDirect4.asShortBuffer();
        asShortBuffer.put(sArr2);
        asShortBuffer.position(0);
        aVar.m60906a(asShortBuffer);
        aVar.m60903b(0, asFloatBuffer2);
        aVar.m60903b(1, asFloatBuffer3);
        aVar.m60907a(0, asFloatBuffer);
        aVar.m60907a(1, asFloatBuffer);
        aVar.m60908a(sArr2.length);
    }
}
