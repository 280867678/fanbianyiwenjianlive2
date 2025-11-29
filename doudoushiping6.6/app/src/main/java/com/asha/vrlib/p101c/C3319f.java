package com.asha.vrlib.p101c;

import android.content.Context;
import android.graphics.RectF;
import com.asha.vrlib.C3328d;
import com.asha.vrlib.p102d.p105c.C3361g;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.ShortBuffer;

/* renamed from: com.asha.vrlib.c.f */
/* loaded from: classes2.dex */
public class C3319f extends AbstractC3312a {

    /* renamed from: a */
    private static final String f9903a = "MDPlane";

    /* renamed from: b */
    private float f9904b;

    /* renamed from: c */
    private RectF f9905c;

    /* renamed from: d */
    private C3361g.C3365c f9906d;

    /* renamed from: g */
    private int m60889g() {
        return 1;
    }

    /* renamed from: h */
    private int m60888h() {
        return 1;
    }

    private C3319f(C3361g.C3365c cVar, RectF rectF) {
        this.f9906d = cVar;
        this.f9905c = rectF;
    }

    public C3319f(C3361g.C3365c cVar) {
        this(cVar, new RectF(0.0f, 0.0f, 1.0f, 1.0f));
    }

    public C3319f(RectF rectF) {
        this(new C3361g.C3365c(209, new RectF(0.0f, 0.0f, 100.0f, 100.0f)), rectF);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.asha.vrlib.p101c.AbstractC3312a
    /* renamed from: a */
    public void mo60455a(Context context) {
        m60894a(this);
    }

    @Override // com.asha.vrlib.p101c.AbstractC3312a
    /* renamed from: a */
    public void mo60893a(C3328d dVar, int i) {
        if (super.m60904b(i) != null) {
            if (i == 0) {
                float a = this.f9906d.m60791a();
                if (a != this.f9904b) {
                    float[] d = m60892d();
                    ByteBuffer allocateDirect = ByteBuffer.allocateDirect(d.length * 4);
                    allocateDirect.order(ByteOrder.nativeOrder());
                    FloatBuffer asFloatBuffer = allocateDirect.asFloatBuffer();
                    asFloatBuffer.put(d);
                    asFloatBuffer.position(0);
                    m60907a(0, asFloatBuffer);
                    m60907a(1, asFloatBuffer);
                    this.f9904b = a;
                }
            }
            super.mo60893a(dVar, i);
        }
    }

    /* renamed from: d */
    private float[] m60892d() {
        this.f9906d.m60789b();
        this.f9904b = this.f9906d.m60791a();
        float e = this.f9906d.m60786e() * this.f9905c.width();
        float f = this.f9906d.m60785f() * this.f9905c.height();
        float[] fArr = new float[m60890f() * 3];
        int g = m60889g();
        int h = m60888h();
        float f2 = 1.0f / g;
        float f3 = 1.0f / h;
        short s = 0;
        int i = 0;
        while (s < g + 1) {
            int i2 = i;
            for (short s2 = 0; s2 < h + 1; s2 = (short) (s2 + 1)) {
                int i3 = i2 + 1;
                fArr[i2] = ((s2 * f3) - 0.5f) * e;
                int i4 = i3 + 1;
                fArr[i3] = ((s * f2) - 0.5f) * f;
                i2 = i4 + 1;
                fArr[i4] = 0;
            }
            s = (short) (s + 1);
            i = i2;
        }
        return fArr;
    }

    /* renamed from: e */
    private float[] m60891e() {
        float[] fArr = new float[m60890f() * 2];
        int g = m60889g();
        int h = m60888h();
        float f = 1.0f / g;
        float f2 = 1.0f / h;
        short s = 0;
        int i = 0;
        while (s < g + 1) {
            int i2 = i;
            for (short s2 = 0; s2 < h + 1; s2 = (short) (s2 + 1)) {
                int i3 = i2 + 1;
                fArr[i2] = s2 * f2;
                i2 = i3 + 1;
                fArr[i3] = s * f;
            }
            s = (short) (s + 1);
            i = i2;
        }
        return fArr;
    }

    /* renamed from: a */
    private void m60894a(AbstractC3312a aVar) {
        int g = m60889g();
        int h = m60888h();
        float[] d = m60892d();
        float[] e = m60891e();
        short[] sArr = new short[m60890f() * 6];
        int i = h + 1;
        short s = 0;
        int i2 = 0;
        while (s < g) {
            int i3 = i2;
            short s2 = 0;
            while (s2 < h) {
                int i4 = s * i;
                int i5 = s2 + 1;
                short s3 = (short) (i4 + i5);
                int i6 = (s + 1) * i;
                short s4 = (short) (i6 + s2);
                short s5 = (short) (i4 + s2);
                short s6 = (short) (i6 + i5);
                int i7 = i3 + 1;
                sArr[i3] = s3;
                int i8 = i7 + 1;
                sArr[i7] = s4;
                int i9 = i8 + 1;
                sArr[i8] = s5;
                int i10 = i9 + 1;
                sArr[i9] = s3;
                int i11 = i10 + 1;
                sArr[i10] = s6;
                i3 = i11 + 1;
                sArr[i11] = s4;
                s2 = (short) i5;
            }
            s = (short) (s + 1);
            i2 = i3;
        }
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(d.length * 4);
        allocateDirect.order(ByteOrder.nativeOrder());
        FloatBuffer asFloatBuffer = allocateDirect.asFloatBuffer();
        asFloatBuffer.put(d);
        asFloatBuffer.position(0);
        ByteBuffer allocateDirect2 = ByteBuffer.allocateDirect(e.length * 4);
        allocateDirect2.order(ByteOrder.nativeOrder());
        FloatBuffer asFloatBuffer2 = allocateDirect2.asFloatBuffer();
        asFloatBuffer2.put(e);
        asFloatBuffer2.position(0);
        ByteBuffer allocateDirect3 = ByteBuffer.allocateDirect(sArr.length * 2);
        allocateDirect3.order(ByteOrder.nativeOrder());
        ShortBuffer asShortBuffer = allocateDirect3.asShortBuffer();
        asShortBuffer.put(sArr);
        asShortBuffer.position(0);
        aVar.m60906a(asShortBuffer);
        aVar.m60903b(0, asFloatBuffer2);
        aVar.m60903b(1, asFloatBuffer2);
        aVar.m60907a(0, asFloatBuffer);
        aVar.m60907a(1, asFloatBuffer);
        aVar.m60908a(sArr.length);
    }

    /* renamed from: f */
    private int m60890f() {
        return (m60889g() + 1) * (m60888h() + 1);
    }
}
