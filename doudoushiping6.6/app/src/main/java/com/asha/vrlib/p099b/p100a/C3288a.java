package com.asha.vrlib.p099b.p100a;

import android.opengl.Matrix;
import com.asha.vrlib.common.C3327f;
import com.asha.vrlib.p099b.AbstractC3300k;

/* renamed from: com.asha.vrlib.b.a.a */
/* loaded from: classes2.dex */
public class C3288a extends AbstractC3300k {

    /* renamed from: a */
    private float[] f9827a = null;

    /* renamed from: b */
    private float[] f9828b = null;

    /* renamed from: c */
    private final float[] f9829c = new float[16];

    /* renamed from: f */
    private float f9832f = 0.0f;

    /* renamed from: e */
    private float f9831e = 0.0f;

    /* renamed from: d */
    private float f9830d = 0.0f;

    /* renamed from: i */
    private float f9835i = 0.0f;

    /* renamed from: h */
    private float f9834h = 0.0f;

    /* renamed from: g */
    private float f9833g = 0.0f;

    /* renamed from: l */
    private float f9838l = 0.0f;

    /* renamed from: k */
    private float f9837k = 0.0f;

    /* renamed from: j */
    private float f9836j = 0.0f;

    /* renamed from: m */
    private boolean f9839m = true;

    private C3288a() {
    }

    /* renamed from: d */
    public float m61056d() {
        return this.f9836j;
    }

    /* renamed from: a */
    public C3288a m61059a(float f) {
        this.f9839m |= this.f9836j != f;
        this.f9836j = f;
        return this;
    }

    /* renamed from: e */
    public float m61054e() {
        return this.f9837k;
    }

    /* renamed from: b */
    public C3288a m61058b(float f) {
        this.f9839m |= this.f9837k != f;
        this.f9837k = f;
        return this;
    }

    /* renamed from: f */
    public float m61052f() {
        return this.f9838l;
    }

    /* renamed from: c */
    public C3288a m61057c(float f) {
        this.f9839m |= this.f9838l != f;
        this.f9838l = f;
        return this;
    }

    /* renamed from: g */
    public float m61050g() {
        return this.f9830d;
    }

    /* renamed from: d */
    public C3288a m61055d(float f) {
        this.f9839m |= this.f9830d != f;
        this.f9830d = f;
        return this;
    }

    /* renamed from: h */
    public float m61048h() {
        return this.f9831e;
    }

    /* renamed from: e */
    public C3288a m61053e(float f) {
        this.f9839m |= this.f9831e != f;
        this.f9831e = f;
        return this;
    }

    /* renamed from: i */
    public float m61046i() {
        return this.f9832f;
    }

    /* renamed from: f */
    public C3288a m61051f(float f) {
        this.f9839m |= this.f9832f != f;
        this.f9832f = f;
        return this;
    }

    /* renamed from: j */
    public float m61044j() {
        return this.f9833g;
    }

    /* renamed from: g */
    public C3288a m61049g(float f) {
        this.f9839m |= this.f9833g != f;
        this.f9833g = f;
        return this;
    }

    /* renamed from: k */
    public float m61043k() {
        return this.f9834h;
    }

    /* renamed from: h */
    public C3288a m61047h(float f) {
        this.f9839m |= this.f9834h != f;
        this.f9834h = f;
        return this;
    }

    /* renamed from: l */
    public float m61042l() {
        return this.f9835i;
    }

    /* renamed from: i */
    public C3288a m61045i(float f) {
        this.f9839m |= this.f9833g != f;
        this.f9835i = f;
        return this;
    }

    /* renamed from: m */
    public static C3288a m61041m() {
        return new C3288a();
    }

    public String toString() {
        return "MDPosition{mX=" + this.f9830d + ", mY=" + this.f9831e + ", mZ=" + this.f9832f + ", mAngleX=" + this.f9833g + ", mAngleY=" + this.f9834h + ", mAngleZ=" + this.f9835i + ", mPitch=" + this.f9836j + ", mYaw=" + this.f9837k + ", mRoll=" + this.f9838l + '}';
    }

    /* renamed from: n */
    private void m61040n() {
        if (this.f9827a == null) {
            this.f9827a = new float[16];
            Matrix.setIdentityM(this.f9827a, 0);
        }
        if (this.f9839m) {
            Matrix.setIdentityM(this.f9827a, 0);
            Matrix.rotateM(this.f9827a, 0, m61044j(), 1.0f, 0.0f, 0.0f);
            Matrix.rotateM(this.f9827a, 0, m61043k(), 0.0f, 1.0f, 0.0f);
            Matrix.rotateM(this.f9827a, 0, m61042l(), 0.0f, 0.0f, 1.0f);
            Matrix.translateM(this.f9827a, 0, m61050g(), m61048h(), m61046i());
            Matrix.rotateM(this.f9827a, 0, m61054e(), 1.0f, 0.0f, 0.0f);
            Matrix.rotateM(this.f9827a, 0, m61056d(), 0.0f, 1.0f, 0.0f);
            Matrix.rotateM(this.f9827a, 0, m61052f(), 0.0f, 0.0f, 1.0f);
            float[] fArr = this.f9828b;
            if (fArr != null) {
                Matrix.multiplyMM(this.f9829c, 0, fArr, 0, this.f9827a, 0);
                System.arraycopy(this.f9829c, 0, this.f9827a, 0, 16);
            }
            this.f9839m = false;
        }
    }

    @Override // com.asha.vrlib.p099b.AbstractC3300k
    /* renamed from: a */
    public void mo60965a(float[] fArr) {
        C3327f.m60862a(fArr, "rotationMatrix can't be null!");
        C3327f.m60856b("setRotationMatrix must called in gl thread!");
        if (this.f9828b == null) {
            this.f9828b = new float[16];
        }
        System.arraycopy(fArr, 0, this.f9828b, 0, 16);
        this.f9839m = true;
    }

    @Override // com.asha.vrlib.p099b.AbstractC3300k
    /* renamed from: c */
    public float[] mo60964c() {
        m61040n();
        return this.f9827a;
    }
}
