package com.asha.vrlib;

import android.opengl.GLES20;
import android.opengl.Matrix;
import com.asha.vrlib.common.C3327f;
import com.asha.vrlib.p099b.AbstractC3300k;
import com.asha.vrlib.p099b.C3303l;
import com.asha.vrlib.p099b.p100a.C3288a;

/* renamed from: com.asha.vrlib.b */
/* loaded from: classes2.dex */
public class C3285b {

    /* renamed from: a */
    private static final String f9801a = "MD360Director";

    /* renamed from: b */
    private static final float f9802b = 0.7f;

    /* renamed from: m */
    private final C3389g f9813m;

    /* renamed from: q */
    private C3390h f9817q;

    /* renamed from: r */
    private float f9818r;

    /* renamed from: s */
    private float f9819s;

    /* renamed from: c */
    private float[] f9803c = new float[16];

    /* renamed from: d */
    private float[] f9804d = new float[16];

    /* renamed from: e */
    private float[] f9805e = new float[16];

    /* renamed from: f */
    private float[] f9806f = new float[16];

    /* renamed from: g */
    private float[] f9807g = new float[16];

    /* renamed from: h */
    private float[] f9808h = new float[16];

    /* renamed from: i */
    private float[] f9809i = new float[16];

    /* renamed from: j */
    private float[] f9810j = new float[16];

    /* renamed from: k */
    private float[] f9811k = new float[16];

    /* renamed from: l */
    private float[] f9812l = new float[16];

    /* renamed from: n */
    private final C3388f f9814n = new C3388f();

    /* renamed from: o */
    private final C3288a f9815o = C3288a.m61041m();

    /* renamed from: p */
    private final C3303l f9816p = new C3303l();

    /* renamed from: t */
    private boolean f9820t = true;

    /* JADX INFO: Access modifiers changed from: protected */
    public C3285b(C3286a aVar) {
        this.f9813m = aVar.f9821a;
        m61087o();
    }

    /* renamed from: a */
    public float m61105a() {
        return this.f9819s;
    }

    /* renamed from: a */
    public void mo60795a(float f) {
        this.f9819s = f;
        this.f9820t = true;
    }

    /* renamed from: b */
    public float m61100b() {
        return this.f9818r;
    }

    /* renamed from: b */
    public void mo60793b(float f) {
        this.f9818r = f;
        this.f9820t = true;
    }

    /* renamed from: o */
    private void m61087o() {
        Matrix.setIdentityM(this.f9803c, 0);
        Matrix.setIdentityM(this.f9810j, 0);
        this.f9816p.m60946c(this.f9803c);
    }

    /* renamed from: c */
    public void m61099c() {
        m61084r();
        m61086p();
    }

    /* renamed from: a */
    public void m61103a(C3328d dVar, AbstractC3300k kVar) {
        Matrix.multiplyMM(this.f9805e, 0, this.f9803c, 0, kVar.mo60964c(), 0);
        Matrix.multiplyMM(this.f9806f, 0, this.f9804d, 0, this.f9805e, 0);
        GLES20.glUniformMatrix4fv(dVar.m60848c(), 1, false, this.f9805e, 0);
        GLES20.glUniformMatrix4fv(dVar.m60850b(), 1, false, this.f9806f, 0);
    }

    /* renamed from: p */
    private void m61086p() {
        boolean z = true;
        boolean z2 = this.f9813m.m60674n() || this.f9814n.m60705k();
        if (!this.f9820t && !this.f9813m.m60675m() && !this.f9814n.m60706j()) {
            z = false;
        }
        if (z2) {
            m61083s();
            this.f9813m.m60672p();
            this.f9814n.m60703m();
        }
        if (z) {
            this.f9815o.m61059a(this.f9813m.m60684g() + this.f9814n.m60712g());
            this.f9815o.m61057c(this.f9813m.m60680i() + this.f9814n.m60708i());
            this.f9815o.m61058b(this.f9813m.m60682h() + this.f9814n.m60710h());
            m61082t();
            this.f9820t = false;
            this.f9813m.m60670r();
            this.f9814n.m60701o();
        }
        if (z2 || z) {
            Matrix.multiplyMM(this.f9803c, 0, this.f9812l, 0, this.f9807g, 0);
            m61085q();
        }
    }

    /* renamed from: q */
    private void m61085q() {
        if (this.f9817q != null) {
            this.f9816p.m60946c(this.f9803c);
            float h = this.f9816p.m60936h();
            float j = this.f9816p.m60934j();
            float f = this.f9816p.m60938f();
            float a = this.f9817q.mo60483a(h);
            float b = this.f9817q.mo60482b(j);
            float c = this.f9817q.mo60481c(f);
            if (h != a || j != b || f != c) {
                this.f9816p.m60962a(a, b, c);
                this.f9816p.m60951b(this.f9803c);
            }
        }
    }

    /* renamed from: a */
    public void m61104a(int i, int i2) {
        this.f9813m.m60695a(i, i2);
    }

    /* renamed from: c */
    public void m61098c(float f) {
        this.f9813m.m60685f(f);
    }

    /* renamed from: r */
    private void m61084r() {
        if (this.f9813m.m60673o() || this.f9814n.m60704l()) {
            mo60792d();
            this.f9813m.m60671q();
            this.f9814n.m60702n();
        }
    }

    /* renamed from: d */
    protected void mo60792d() {
        Matrix.frustumM(m61095g(), 0, (-this.f9813m.m60678j()) / 2.0f, this.f9813m.m60678j() / 2.0f, -0.5f, 0.5f, m61097e(), 500.0f);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: e */
    public float m61097e() {
        return (this.f9813m.m60686f() + this.f9814n.m60714f()) * f9802b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: f */
    public float m61096f() {
        return this.f9813m.m60678j();
    }

    /* renamed from: g */
    public float[] m61095g() {
        return this.f9804d;
    }

    /* renamed from: h */
    public int m61094h() {
        return this.f9813m.m60677k();
    }

    /* renamed from: i */
    public int m61093i() {
        return this.f9813m.m60676l();
    }

    /* renamed from: j */
    public float[] m61092j() {
        return this.f9803c;
    }

    /* renamed from: k */
    public C3303l m61091k() {
        return this.f9816p;
    }

    /* renamed from: s */
    private void m61083s() {
        float a = this.f9813m.m60697a() + this.f9814n.m60725a();
        float b = this.f9813m.m60694b() + this.f9814n.m60722b();
        float c = this.f9813m.m60692c() + this.f9814n.m60720c();
        float d = this.f9813m.m60690d() + this.f9814n.m60718d();
        float e = this.f9813m.m60688e() + this.f9814n.m60716e();
        Matrix.setIdentityM(this.f9812l, 0);
        Matrix.setLookAtM(this.f9812l, 0, a, b, c, d, e, -1.0f, 0.0f, 1.0f, 0.0f);
    }

    /* renamed from: t */
    private void m61082t() {
        Matrix.setIdentityM(this.f9807g, 0);
        Matrix.rotateM(this.f9807g, 0, -this.f9819s, 1.0f, 0.0f, 0.0f);
        Matrix.setIdentityM(this.f9809i, 0);
        Matrix.rotateM(this.f9809i, 0, -this.f9818r, 0.0f, 1.0f, 0.0f);
        Matrix.setIdentityM(this.f9811k, 0);
        Matrix.multiplyMM(this.f9811k, 0, this.f9809i, 0, this.f9815o.mo60964c(), 0);
        Matrix.multiplyMM(this.f9809i, 0, this.f9810j, 0, this.f9811k, 0);
        Matrix.multiplyMM(this.f9811k, 0, this.f9807g, 0, this.f9809i, 0);
        System.arraycopy(this.f9811k, 0, this.f9807g, 0, 16);
        if (!C3327f.m60858a(this.f9808h, this.f9807g)) {
            Matrix.setIdentityM(this.f9808h, 0);
        }
    }

    /* renamed from: a */
    public void mo60794a(float[] fArr) {
        if (fArr != null && fArr.length == 16 && !Float.isNaN(fArr[0]) && !Float.isNaN(fArr[1])) {
            System.arraycopy(fArr, 0, this.f9810j, 0, 16);
            this.f9820t = true;
        }
    }

    /* renamed from: l */
    public void m61090l() {
        this.f9819s = 0.0f;
        this.f9818r = 0.0f;
        Matrix.setIdentityM(this.f9810j, 0);
        this.f9820t = true;
    }

    /* renamed from: m */
    public static C3286a m61089m() {
        return new C3286a();
    }

    /* renamed from: n */
    public float[] m61088n() {
        return this.f9808h;
    }

    /* renamed from: a */
    public void m61102a(C3388f fVar) {
        this.f9814n.m60723a(fVar);
    }

    /* renamed from: a */
    public void m61101a(C3390h hVar) {
        this.f9817q = hVar;
    }

    /* renamed from: com.asha.vrlib.b$a */
    /* loaded from: classes2.dex */
    public static class C3286a {

        /* renamed from: a */
        private C3389g f9821a = new C3389g();

        /* renamed from: b */
        private C3389g m61073b() {
            return this.f9821a;
        }

        /* renamed from: a */
        public C3286a m61078a(float f) {
            m61073b().m60696a(f);
            return this;
        }

        /* renamed from: b */
        public C3286a m61071b(float f) {
            m61073b().m60693b(f);
            return this;
        }

        /* renamed from: c */
        public C3286a m61068c(float f) {
            m61073b().m60691c(f);
            return this;
        }

        /* renamed from: d */
        public C3286a m61066d(float f) {
            m61073b().m60689d(f);
            return this;
        }

        /* renamed from: e */
        public C3286a m61064e(float f) {
            m61073b().m60687e(f);
            return this;
        }

        /* renamed from: f */
        public C3286a m61063f(float f) {
            m61073b().m60685f(f);
            return this;
        }

        /* renamed from: g */
        public C3286a m61062g(float f) {
            m61073b().m60683g(f);
            return this;
        }

        /* renamed from: h */
        public C3286a m61061h(float f) {
            m61073b().m60681h(f);
            return this;
        }

        /* renamed from: i */
        public C3286a m61060i(float f) {
            m61073b().m60679i(f);
            return this;
        }

        /* renamed from: a */
        public C3285b m61080a() {
            return new C3285b(this);
        }
    }
}
