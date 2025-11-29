package tencent.p465o7;

import java.nio.charset.Charset;

/* compiled from: com.google.android.gms:play-services-measurement-base@@20.1.2 */
/* renamed from: tencent.o7.d7 */
/* loaded from: classes.dex */
public final class C3719d7 implements AbstractC3857ma {

    /* renamed from: a */
    public final AbstractC3704c7 f15602a;

    public C3719d7(AbstractC3704c7 c7Var) {
        Charset charset = C3675a8.f15512a;
        this.f15602a = c7Var;
        c7Var.f15584a = this;
    }

    /* renamed from: a */
    public final void m6305a(int i, int i2) {
        this.f15602a.mo5470n(i, (i2 >> 31) ^ (i2 + i2));
    }

    /* renamed from: b */
    public final void m6304b(int i, long j) {
        this.f15602a.mo5468p(i, (j >> 63) ^ (j + j));
    }

    /* renamed from: c */
    public final void m6303c(int i, double d) {
        this.f15602a.mo5476h(i, Double.doubleToRawLongBits(d));
    }

    /* renamed from: d */
    public final void m6302d(int i, float f) {
        this.f15602a.mo5478f(i, Float.floatToRawIntBits(f));
    }

    /* renamed from: e */
    public final void m6301e(int i, Object obj, AbstractC3766g9 g9Var) {
        AbstractC3704c7 c7Var = this.f15602a;
        c7Var.mo5471m(i, 3);
        g9Var.mo5455f((AbstractC4005w8) obj, c7Var.f15584a);
        c7Var.mo5471m(i, 4);
    }

    /* renamed from: f */
    public final void m6300f(int i, Object obj, AbstractC3766g9 g9Var) {
        Object obj2 = (AbstractC4005w8) obj;
        C4046z6 z6Var = (C4046z6) this.f15602a;
        z6Var.mo5469o((i << 3) | 2);
        AbstractC3838l6 l6Var = (AbstractC3838l6) obj2;
        int f = l6Var.mo5670f();
        if (f == -1) {
            f = g9Var.mo5458c(l6Var);
            l6Var.mo5669h(f);
        }
        z6Var.mo5469o(f);
        g9Var.mo5455f(obj2, z6Var.f15584a);
    }
}
