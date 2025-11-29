package com.asha.vrlib.plugins;

import android.content.Context;
import android.graphics.PointF;
import android.opengl.GLES20;
import com.asha.vrlib.AbstractC3307c;
import com.asha.vrlib.C3285b;
import com.asha.vrlib.C3328d;
import com.asha.vrlib.common.C3323b;
import com.asha.vrlib.common.C3327f;
import com.asha.vrlib.p099b.AbstractC3300k;
import com.asha.vrlib.p099b.C3287a;
import com.asha.vrlib.p101c.AbstractC3312a;
import com.asha.vrlib.p101c.C3316e;
import com.asha.vrlib.p102d.p103a.C3332b;
import com.tencent.smtt.sdk.TbsListener;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.ShortBuffer;

/* renamed from: com.asha.vrlib.plugins.c */
/* loaded from: classes2.dex */
public class C3431c extends AbstractC3429a {

    /* renamed from: d */
    private boolean f10240d;

    /* renamed from: f */
    private C3287a f10242f;

    /* renamed from: g */
    private C3332b f10243g;

    /* renamed from: a */
    private C3328d f10237a = new C3328d(2);

    /* renamed from: c */
    private C3285b f10239c = new AbstractC3307c.C3311c().mo36971a(0);

    /* renamed from: b */
    private C3432a f10238b = new C3432a();

    /* renamed from: e */
    private C3433d f10241e = new C3433d();

    public C3431c(C3332b bVar) {
        this.f10243g = bVar;
        this.f10242f = bVar.m60835g();
    }

    @Override // com.asha.vrlib.plugins.AbstractC3429a
    /* renamed from: a */
    public void mo60468a(Context context) {
        this.f10237a.m60851a(context);
        C3316e.m60897a(context, this.f10238b);
    }

    @Override // com.asha.vrlib.plugins.AbstractC3429a
    /* renamed from: a */
    public void mo60469a(int i, int i2, int i3) {
        this.f10240d = this.f10243g.m60836f();
        if (this.f10240d) {
            this.f10241e.m60460a(i, i2);
            this.f10239c.m61104a(i, i2);
            this.f10238b.m60462d(i3);
            GLES20.glClear(16640);
            C3323b.m60876a("MDBarrelDistortionLinePipe glClear");
        }
    }

    @Override // com.asha.vrlib.plugins.AbstractC3429a
    /* renamed from: b */
    public void mo60466b(int i, int i2, int i3) {
        if (this.f10240d) {
            this.f10241e.m60459b();
            int i4 = i / i3;
            for (int i5 = 0; i5 < i3; i5++) {
                int i6 = i4 * i5;
                GLES20.glViewport(i6, 0, i4, i2);
                GLES20.glEnable(3089);
                GLES20.glScissor(i6, 0, i4, i2);
                m60470a(i5);
                GLES20.glDisable(3089);
            }
        }
    }

    /* renamed from: a */
    private void m60470a(int i) {
        this.f10237a.m60852a();
        C3323b.m60876a("MDBarrelDistortionLinePipe mProgram use");
        this.f10238b.mo60893a(this.f10237a, i);
        this.f10238b.mo60899b(this.f10237a, i);
        this.f10239c.m61099c();
        this.f10239c.m61103a(this.f10237a, AbstractC3300k.m60967a());
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, this.f10241e.m60461a());
        this.f10238b.m60902c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.asha.vrlib.plugins.c$a */
    /* loaded from: classes2.dex */
    public class C3432a extends AbstractC3312a {

        /* renamed from: b */
        private static final String f10244b = "MDBarrelDistortionMesh";

        /* renamed from: c */
        private int f10246c;

        /* renamed from: d */
        private FloatBuffer f10247d;

        public C3432a() {
        }

        @Override // com.asha.vrlib.p101c.AbstractC3312a
        /* renamed from: c */
        public FloatBuffer mo60463c(int i) {
            int i2 = this.f10246c;
            if (i2 == 1) {
                return this.f10247d;
            }
            if (i2 == 2) {
                return super.mo60463c(i);
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.asha.vrlib.p101c.AbstractC3312a
        /* renamed from: a */
        public void mo60455a(Context context) {
            m60464a(this);
        }

        /* renamed from: a */
        private void m60464a(AbstractC3312a aVar) {
            short s = 10;
            float f = 1.0f / 10;
            float[] fArr = new float[363];
            float[] fArr2 = new float[TbsListener.ErrorCode.TPATCH_ENABLE_EXCEPTION];
            float[] fArr3 = new float[TbsListener.ErrorCode.TPATCH_ENABLE_EXCEPTION];
            float[] fArr4 = new float[TbsListener.ErrorCode.TPATCH_ENABLE_EXCEPTION];
            short[] sArr = new short[726];
            short s2 = 0;
            int i = 0;
            int i2 = 0;
            while (true) {
                if (s2 >= 11) {
                    break;
                }
                int i3 = i2;
                int i4 = i;
                short s3 = 0;
                for (short s4 = 11; s3 < s4; s4 = 11) {
                    int i5 = i4 + 1;
                    i4 = i5 + 1;
                    float f2 = s3 * f;
                    fArr2[i4] = f2;
                    float f3 = s2 * f;
                    fArr2[i5] = f3;
                    float f4 = f2 * 0.5f;
                    fArr3[i4] = f4;
                    fArr3[i5] = f3;
                    fArr4[i4] = f4 + 0.5f;
                    fArr4[i5] = f3;
                    int i6 = i3 + 1;
                    fArr[i3] = (f2 * 2.0f) - 1.0f;
                    int i7 = i6 + 1;
                    fArr[i6] = (f3 * 2.0f) - 1.0f;
                    i3 = i7 + 1;
                    fArr[i7] = -8.0f;
                    s3 = (short) (s3 + 1);
                }
                s2 = (short) (s2 + 1);
                i = i4;
                i2 = i3;
            }
            m60465a(121, fArr);
            short s5 = 0;
            int i8 = 0;
            while (s5 < s) {
                int i9 = i8;
                short s6 = 0;
                while (s6 < s) {
                    int i10 = s5 * 11;
                    int i11 = s6 + 1;
                    short s7 = (short) (i10 + i11);
                    int i12 = (s5 + 1) * 11;
                    short s8 = (short) (i12 + s6);
                    short s9 = (short) (i10 + s6);
                    short s10 = (short) (i12 + i11);
                    int i13 = i9 + 1;
                    sArr[i9] = s7;
                    int i14 = i13 + 1;
                    sArr[i13] = s8;
                    int i15 = i14 + 1;
                    sArr[i14] = s9;
                    int i16 = i15 + 1;
                    sArr[i15] = s7;
                    int i17 = i16 + 1;
                    sArr[i16] = s10;
                    i9 = i17 + 1;
                    sArr[i17] = s8;
                    s6 = (short) i11;
                    s = 10;
                }
                s5 = (short) (s5 + 1);
                i8 = i9;
                s = 10;
            }
            ByteBuffer allocateDirect = ByteBuffer.allocateDirect(fArr.length * 4);
            allocateDirect.order(ByteOrder.nativeOrder());
            FloatBuffer asFloatBuffer = allocateDirect.asFloatBuffer();
            asFloatBuffer.put(fArr);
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
            ByteBuffer allocateDirect4 = ByteBuffer.allocateDirect(fArr4.length * 4);
            allocateDirect4.order(ByteOrder.nativeOrder());
            FloatBuffer asFloatBuffer4 = allocateDirect4.asFloatBuffer();
            asFloatBuffer4.put(fArr4);
            asFloatBuffer4.position(0);
            ByteBuffer allocateDirect5 = ByteBuffer.allocateDirect(sArr.length * 2);
            allocateDirect5.order(ByteOrder.nativeOrder());
            ShortBuffer asShortBuffer = allocateDirect5.asShortBuffer();
            asShortBuffer.put(sArr);
            asShortBuffer.position(0);
            aVar.m60906a(asShortBuffer);
            aVar.m60903b(0, asFloatBuffer3);
            aVar.m60903b(1, asFloatBuffer4);
            aVar.m60907a(0, asFloatBuffer);
            aVar.m60907a(1, asFloatBuffer);
            aVar.m60908a(sArr.length);
            this.f10247d = asFloatBuffer2;
        }

        /* renamed from: a */
        private void m60465a(int i, float[] fArr) {
            PointF pointF = new PointF();
            for (int i2 = 0; i2 < i; i2++) {
                int i3 = i2 * 3;
                int i4 = i3 + 1;
                pointF.set(fArr[i3], fArr[i4]);
                C3327f.m60869a(C3431c.this.f10242f.m61081a(), C3431c.this.f10242f.m61074b(), C3431c.this.f10242f.m61070c(), pointF);
                fArr[i3] = pointF.x * C3431c.this.f10242f.m61067d();
                fArr[i4] = pointF.y * C3431c.this.f10242f.m61067d();
            }
        }

        /* renamed from: d */
        public void m60462d(int i) {
            this.f10246c = i;
        }
    }
}
