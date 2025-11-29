package com.asha.vrlib.plugins;

import android.content.Context;
import android.opengl.GLES20;
import com.asha.vrlib.AbstractC3307c;
import com.asha.vrlib.C3285b;
import com.asha.vrlib.C3328d;
import com.asha.vrlib.common.C3323b;
import com.asha.vrlib.common.MDDirection;
import com.asha.vrlib.p099b.AbstractC3300k;
import com.asha.vrlib.p099b.C3297h;
import com.asha.vrlib.p101c.AbstractC3312a;
import com.asha.vrlib.p101c.C3316e;
import com.asha.vrlib.p102d.p105c.C3366h;
import com.asha.vrlib.p106e.AbstractC3386c;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.ShortBuffer;

/* renamed from: com.asha.vrlib.plugins.f */
/* loaded from: classes2.dex */
public class C3435f extends AbstractC3430b {

    /* renamed from: a */
    private C3328d f10253a;

    /* renamed from: c */
    private AbstractC3386c f10255c;

    /* renamed from: d */
    private C3366h f10256d;

    /* renamed from: e */
    private C3436a f10257e;

    /* renamed from: b */
    private C3328d f10254b = new C3328d(2);

    /* renamed from: f */
    private C3285b f10258f = new AbstractC3307c.C3311c().mo36971a(0);

    /* renamed from: g */
    private C3433d f10259g = new C3433d();

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.asha.vrlib.plugins.AbstractC3430b
    /* renamed from: c */
    public boolean mo60440c() {
        return false;
    }

    public C3435f(C3297h hVar, float f, MDDirection mDDirection) {
        this.f10255c = hVar.m60990a();
        this.f10253a = new C3328d(hVar.m60984b());
        this.f10256d = hVar.m60983c();
        this.f10257e = new C3436a(f, mDDirection);
    }

    @Override // com.asha.vrlib.plugins.AbstractC3430b
    /* renamed from: b */
    public void mo60431b(Context context) {
        this.f10253a.m60851a(context);
        this.f10254b.m60851a(context);
        this.f10255c.mo60726f();
        C3316e.m60897a(context, this.f10257e);
    }

    @Override // com.asha.vrlib.plugins.AbstractC3430b
    /* renamed from: a */
    public void mo60446a(int i, int i2) {
        this.f10258f.m61104a(i, i2);
        this.f10259g.m60460a(i, i2);
        m60456b(i, i2);
        this.f10259g.m60459b();
    }

    @Override // com.asha.vrlib.plugins.AbstractC3430b
    /* renamed from: a */
    public void mo60433a(int i, int i2, int i3, C3285b bVar) {
        AbstractC3312a b = this.f10256d.mo60770b();
        if (b != null) {
            bVar.m61104a(i2, i3);
            this.f10254b.m60852a();
            C3323b.m60876a("MDPanoramaPlugin mProgram use");
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, this.f10259g.m60461a());
            b.mo60893a(this.f10254b, i);
            b.mo60899b(this.f10254b, i);
            bVar.m61099c();
            bVar.m61103a(this.f10254b, mo60453b());
            b.m60902c();
        }
    }

    @Override // com.asha.vrlib.plugins.AbstractC3430b
    /* renamed from: a */
    public void mo60447a() {
        this.f10255c = null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.asha.vrlib.plugins.AbstractC3430b
    /* renamed from: b */
    public AbstractC3300k mo60453b() {
        return this.f10256d.mo60767l_();
    }

    /* renamed from: b */
    private void m60456b(int i, int i2) {
        GLES20.glClear(16640);
        C3323b.m60876a("MDMultiFisheyeConvertLinePipe glClear");
        int i3 = i / 2;
        for (int i4 = 0; i4 < 2; i4++) {
            int i5 = i3 * i4;
            GLES20.glViewport(i5, 0, i3, i2);
            GLES20.glEnable(3089);
            GLES20.glScissor(i5, 0, i3, i2);
            this.f10253a.m60852a();
            this.f10255c.mo60732a(this.f10253a);
            this.f10258f.m61104a(i3, i2);
            this.f10257e.mo60893a(this.f10253a, i4);
            this.f10257e.mo60899b(this.f10253a, i4);
            this.f10258f.m61099c();
            this.f10258f.m61103a(this.f10253a, AbstractC3300k.m60967a());
            this.f10257e.m60902c();
            GLES20.glDisable(3089);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.asha.vrlib.plugins.f$a */
    /* loaded from: classes2.dex */
    public class C3436a extends AbstractC3312a {

        /* renamed from: b */
        private static final String f10260b = "MDMesh";

        /* renamed from: c */
        private final MDDirection f10262c;

        /* renamed from: d */
        private final float f10263d;

        public C3436a(float f, MDDirection mDDirection) {
            this.f10263d = f;
            this.f10262c = mDDirection;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.asha.vrlib.p101c.AbstractC3312a
        /* renamed from: a */
        public void mo60455a(Context context) {
            m60454a(this);
        }

        /* renamed from: a */
        private void m60454a(AbstractC3312a aVar) {
            float f = 1.0f;
            float f2 = 1.0f / 16;
            float[] fArr = new float[867];
            float[] fArr2 = new float[578];
            float[] fArr3 = new float[578];
            short[] sArr = new short[1734];
            short s = 0;
            int i = 0;
            int i2 = 0;
            while (true) {
                if (s >= 17) {
                    break;
                }
                int i3 = i;
                short s2 = 0;
                for (short s3 = 17; s2 < s3; s3 = 17) {
                    int i4 = i2 + 1;
                    float f3 = s2 * f2;
                    fArr[i2] = (f3 * 2.0f) - f;
                    int i5 = i4 + 1;
                    float f4 = s * f2;
                    fArr[i4] = (2.0f * f4) - f;
                    i2 = i5 + 1;
                    fArr[i5] = -8.0f;
                    fArr = fArr;
                    double d = (f4 - 0.5f) * 3.1415927f;
                    f2 = f2;
                    double d2 = (f3 - 0.5f) * 3.1415927f;
                    int i6 = i3;
                    float cos = (float) (Math.cos(d) * Math.sin(d2));
                    double cos2 = Math.cos(d);
                    float sin = (float) Math.sin(d);
                    double d3 = 0.5f;
                    double atan2 = (this.f10263d * ((float) Math.atan2(Math.sqrt((cos * cos) + (sin * sin)), (float) (Math.cos(d2) * cos2)))) / 3.1415927f;
                    double atan22 = (float) Math.atan2(sin, cos);
                    double cos3 = Math.cos(atan22);
                    Double.isNaN(atan2);
                    Double.isNaN(d3);
                    s = s;
                    short s4 = s2;
                    float f5 = (float) (d3 + (cos3 * atan2));
                    double sin2 = Math.sin(atan22);
                    Double.isNaN(atan2);
                    Double.isNaN(d3);
                    float f6 = (float) (d3 + (atan2 * sin2));
                    if (this.f10262c == MDDirection.HORIZONTAL) {
                        int i7 = i6 * 2;
                        float f7 = f5 * 0.5f;
                        fArr2[i7] = f7;
                        int i8 = i7 + 1;
                        fArr2[i8] = f6;
                        fArr3[i7] = f7 + 0.5f;
                        fArr3[i8] = f6;
                    } else {
                        int i9 = i6 * 2;
                        fArr2[i9] = f5;
                        int i10 = i9 + 1;
                        float f8 = f6 * 0.5f;
                        fArr2[i10] = f8;
                        fArr3[i9] = f5;
                        fArr3[i10] = f8 + 0.5f;
                    }
                    i3 = i6 + 1;
                    s2 = (short) (s4 + 1);
                    f = 1.0f;
                }
                i = i3;
                s = (short) (s + 1);
                f = 1.0f;
            }
            float[] fArr4 = fArr;
            short s5 = 0;
            int i11 = 0;
            while (s5 < 16) {
                int i12 = i11;
                short s6 = 0;
                while (s6 < 16) {
                    int i13 = s5 * 17;
                    int i14 = s6 + 1;
                    short s7 = (short) (i13 + i14);
                    int i15 = (s5 + 1) * 17;
                    short s8 = (short) (i15 + s6);
                    short s9 = (short) (i13 + s6);
                    short s10 = (short) (i15 + i14);
                    int i16 = i12 + 1;
                    sArr[i12] = s7;
                    int i17 = i16 + 1;
                    sArr[i16] = s8;
                    int i18 = i17 + 1;
                    sArr[i17] = s9;
                    int i19 = i18 + 1;
                    sArr[i18] = s7;
                    int i20 = i19 + 1;
                    sArr[i19] = s10;
                    i12 = i20 + 1;
                    sArr[i20] = s8;
                    s6 = (short) i14;
                }
                s5 = (short) (s5 + 1);
                i11 = i12;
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
            ByteBuffer allocateDirect3 = ByteBuffer.allocateDirect(fArr3.length * 4);
            allocateDirect3.order(ByteOrder.nativeOrder());
            FloatBuffer asFloatBuffer3 = allocateDirect3.asFloatBuffer();
            asFloatBuffer3.put(fArr3);
            asFloatBuffer3.position(0);
            ByteBuffer allocateDirect4 = ByteBuffer.allocateDirect(sArr.length * 2);
            allocateDirect4.order(ByteOrder.nativeOrder());
            ShortBuffer asShortBuffer = allocateDirect4.asShortBuffer();
            asShortBuffer.put(sArr);
            asShortBuffer.position(0);
            aVar.m60906a(asShortBuffer);
            aVar.m60903b(0, asFloatBuffer2);
            aVar.m60903b(1, asFloatBuffer3);
            aVar.m60907a(0, asFloatBuffer);
            aVar.m60907a(1, asFloatBuffer);
            aVar.m60908a(sArr.length);
        }
    }
}
