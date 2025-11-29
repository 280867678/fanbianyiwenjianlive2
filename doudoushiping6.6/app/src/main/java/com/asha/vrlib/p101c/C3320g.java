package com.asha.vrlib.p101c;

import android.content.Context;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.ShortBuffer;

/* renamed from: com.asha.vrlib.c.g */
/* loaded from: classes2.dex */
public class C3320g extends AbstractC3312a {

    /* renamed from: a */
    private static final String f9907a = "MDSphere3D";

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.asha.vrlib.p101c.AbstractC3312a
    /* renamed from: a */
    public void mo60455a(Context context) {
        m60886a(this);
    }

    /* renamed from: a */
    private static void m60886a(AbstractC3312a aVar) {
        m60887a(18.0f, 75, 150, aVar);
    }

    /* renamed from: a */
    private static void m60887a(float f, int i, int i2, AbstractC3312a aVar) {
        float f2;
        float f3 = 1.0f / i;
        float f4 = 1.0f / i2;
        int i3 = i + 1;
        int i4 = i2 + 1;
        int i5 = i3 * i4;
        float[] fArr = new float[i5 * 3];
        float[] fArr2 = new float[i5 * 2];
        short[] sArr = new short[i5 * 6];
        short s = 0;
        int i6 = 0;
        int i7 = 0;
        while (s < i3) {
            int i8 = i7;
            int i9 = i6;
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
                sArr = sArr;
                float[] fArr3 = fArr;
                int i10 = i9 + 1;
                fArr2[i9] = f5 * f4;
                i9 = i10 + 1;
                fArr2[i10] = 1.0f - (f6 * f3);
                int i11 = i8 + 1;
                fArr3[i8] = ((float) (Math.cos(d) * Math.sin(d2))) * f;
                int i12 = i11 + 1;
                fArr3[i11] = (-((float) Math.sin(f2 - 1.5707964f))) * f;
                i8 = i12 + 1;
                fArr3[i12] = ((float) (Math.sin(d) * Math.sin(d2))) * f;
                s2 = (short) (s3 + 1);
                fArr = fArr3;
            }
            i3 = i3;
            s = (short) (s + 1);
            i6 = i9;
            i7 = i8;
        }
        int i13 = i4;
        short[] sArr2 = sArr;
        float[] fArr4 = fArr;
        short s4 = 0;
        int i14 = 0;
        while (s4 < i) {
            int i15 = i14;
            short s5 = 0;
            while (s5 < i2) {
                int i16 = i15 + 1;
                int i17 = s4 * i13;
                sArr2[i15] = (short) (i17 + s5);
                int i18 = i16 + 1;
                int i19 = (s4 + 1) * i13;
                short s6 = (short) (i19 + s5);
                sArr2[i16] = s6;
                int i20 = i18 + 1;
                int i21 = s5 + 1;
                short s7 = (short) (i17 + i21);
                sArr2[i18] = s7;
                int i22 = i20 + 1;
                sArr2[i20] = s7;
                int i23 = i22 + 1;
                sArr2[i22] = s6;
                i15 = i23 + 1;
                sArr2[i23] = (short) (i19 + i21);
                s5 = (short) i21;
            }
            s4 = (short) (s4 + 1);
            i14 = i15;
        }
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(fArr4.length * 4);
        allocateDirect.order(ByteOrder.nativeOrder());
        FloatBuffer asFloatBuffer = allocateDirect.asFloatBuffer();
        asFloatBuffer.put(fArr4);
        asFloatBuffer.position(0);
        ByteBuffer allocateDirect2 = ByteBuffer.allocateDirect(fArr2.length * 4);
        allocateDirect2.order(ByteOrder.nativeOrder());
        FloatBuffer asFloatBuffer2 = allocateDirect2.asFloatBuffer();
        asFloatBuffer2.put(fArr2);
        asFloatBuffer2.position(0);
        ByteBuffer allocateDirect3 = ByteBuffer.allocateDirect(sArr2.length * 2);
        allocateDirect3.order(ByteOrder.nativeOrder());
        ShortBuffer asShortBuffer = allocateDirect3.asShortBuffer();
        asShortBuffer.put(sArr2);
        asShortBuffer.position(0);
        aVar.m60906a(asShortBuffer);
        aVar.m60903b(0, asFloatBuffer2);
        aVar.m60903b(1, asFloatBuffer2);
        aVar.m60907a(0, asFloatBuffer);
        aVar.m60907a(1, asFloatBuffer);
        aVar.m60908a(sArr2.length);
    }
}
