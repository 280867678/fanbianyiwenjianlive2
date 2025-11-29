package com.asha.vrlib.p102d.p105c;

import android.content.Context;
import android.graphics.RectF;
import android.opengl.Matrix;
import com.asha.vrlib.AbstractC3307c;
import com.asha.vrlib.C3285b;
import com.asha.vrlib.p099b.AbstractC3300k;
import com.asha.vrlib.p099b.C3297h;
import com.asha.vrlib.p101c.AbstractC3312a;
import com.asha.vrlib.p101c.C3316e;
import com.asha.vrlib.p101c.C3319f;
import com.asha.vrlib.plugins.AbstractC3430b;
import com.asha.vrlib.plugins.C3437g;

/* renamed from: com.asha.vrlib.d.c.g */
/* loaded from: classes2.dex */
public class C3361g extends AbstractC3355a {

    /* renamed from: c */
    private static final AbstractC3300k f10002c = AbstractC3300k.m60966b().m61051f(-2.0f);

    /* renamed from: a */
    private C3319f f10003a;

    /* renamed from: b */
    private C3365c f10004b;

    @Override // com.asha.vrlib.p102d.AbstractC3330a
    /* renamed from: b */
    public void mo60769b(Context context) {
    }

    @Override // com.asha.vrlib.p102d.AbstractC3330a
    /* renamed from: c */
    public boolean mo60768c(Context context) {
        return true;
    }

    private C3361g(C3365c cVar) {
        this.f10004b = cVar;
    }

    @Override // com.asha.vrlib.p102d.AbstractC3330a
    /* renamed from: a */
    public void mo60772a(Context context) {
        this.f10003a = new C3319f(this.f10004b);
        C3316e.m60897a(context, this.f10003a);
    }

    @Override // com.asha.vrlib.p102d.p105c.AbstractC3359e
    /* renamed from: b */
    public AbstractC3312a mo60770b() {
        return this.f10003a;
    }

    @Override // com.asha.vrlib.p102d.p105c.AbstractC3359e
    /* renamed from: l_ */
    public AbstractC3300k mo60767l_() {
        return f10002c;
    }

    @Override // com.asha.vrlib.p102d.p105c.AbstractC3355a
    /* renamed from: a */
    public AbstractC3430b mo60771a(C3297h hVar) {
        return new C3437g(hVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.asha.vrlib.p102d.p105c.AbstractC3355a
    /* renamed from: a */
    public AbstractC3307c mo60773a() {
        return new C3364b();
    }

    /* renamed from: a */
    public static C3361g m60797a(int i, RectF rectF) {
        return new C3361g(new C3365c(i, rectF));
    }

    /* renamed from: com.asha.vrlib.d.c.g$c */
    /* loaded from: classes2.dex */
    public static class C3365c {

        /* renamed from: a */
        private static final float f10008a = 1.0f;

        /* renamed from: b */
        private RectF f10009b;

        /* renamed from: c */
        private float f10010c;

        /* renamed from: d */
        private int f10011d;

        /* renamed from: e */
        private float f10012e = 1.0f;

        /* renamed from: f */
        private float f10013f = 1.0f;

        /* renamed from: g */
        private float f10014g = 1.0f;

        /* renamed from: h */
        private float f10015h = 1.0f;

        public C3365c(int i, RectF rectF) {
            this.f10011d = i;
            this.f10009b = rectF;
        }

        /* renamed from: a */
        public float m60791a() {
            return this.f10009b.width() / this.f10009b.height();
        }

        /* renamed from: a */
        public void m60790a(float f) {
            this.f10010c = f;
        }

        /* renamed from: b */
        public void m60789b() {
            float f = this.f10010c;
            float a = m60791a();
            int i = this.f10011d;
            if (i != 208) {
                if (i == 209) {
                    this.f10015h = 1.0f;
                    this.f10014g = 1.0f;
                    this.f10013f = 1.0f;
                    this.f10012e = 1.0f;
                } else if (f > a) {
                    this.f10012e = f * 1.0f;
                    this.f10013f = 1.0f;
                    this.f10014g = a * 1.0f;
                    this.f10015h = 1.0f;
                } else {
                    this.f10012e = 1.0f;
                    this.f10013f = 1.0f / f;
                    this.f10014g = 1.0f;
                    this.f10015h = 1.0f / a;
                }
            } else if (a > f) {
                this.f10012e = f * 1.0f;
                this.f10013f = 1.0f;
                this.f10014g = a * 1.0f;
                this.f10015h = 1.0f;
            } else {
                this.f10012e = 1.0f;
                this.f10013f = 1.0f / f;
                this.f10014g = 1.0f;
                this.f10015h = 1.0f / a;
            }
        }

        /* renamed from: c */
        public float m60788c() {
            return this.f10012e;
        }

        /* renamed from: d */
        public float m60787d() {
            return this.f10013f;
        }

        /* renamed from: e */
        public float m60786e() {
            return this.f10014g;
        }

        /* renamed from: f */
        public float m60785f() {
            return this.f10015h;
        }
    }

    /* renamed from: com.asha.vrlib.d.c.g$b */
    /* loaded from: classes2.dex */
    private class C3364b extends AbstractC3307c {
        private C3364b() {
        }

        @Override // com.asha.vrlib.AbstractC3307c
        /* renamed from: a */
        public C3285b mo36971a(int i) {
            return new C3363a(new C3285b.C3286a());
        }
    }

    /* renamed from: com.asha.vrlib.d.c.g$a */
    /* loaded from: classes2.dex */
    private class C3363a extends C3285b {

        /* renamed from: b */
        private final float f10006b;

        @Override // com.asha.vrlib.C3285b
        /* renamed from: a */
        public void mo60795a(float f) {
        }

        @Override // com.asha.vrlib.C3285b
        /* renamed from: a */
        public void mo60794a(float[] fArr) {
        }

        @Override // com.asha.vrlib.C3285b
        /* renamed from: b */
        public void mo60793b(float f) {
        }

        private C3363a(C3285b.C3286a aVar) {
            super(aVar);
            this.f10006b = m61097e();
        }

        @Override // com.asha.vrlib.C3285b
        /* renamed from: d */
        protected void mo60792d() {
            C3361g.this.f10004b.m60790a(m61096f());
            C3361g.this.f10004b.m60789b();
            float e = this.f10006b / m61097e();
            Matrix.orthoM(m61095g(), 0, ((-C3361g.this.f10004b.m60788c()) / 2.0f) * e, (C3361g.this.f10004b.m60788c() / 2.0f) * e, ((-C3361g.this.f10004b.m60787d()) / 2.0f) * e, (C3361g.this.f10004b.m60787d() / 2.0f) * e, 1.0f, 500.0f);
        }
    }
}
