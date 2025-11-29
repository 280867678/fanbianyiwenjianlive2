package in.srain.cube.views.ptr.indicator;

import android.graphics.PointF;

/* loaded from: classes2.dex */
public class PtrIndicator {

    /* renamed from: c */
    public float f35484c;

    /* renamed from: d */
    public float f35485d;

    /* renamed from: g */
    public int f35488g;

    /* renamed from: a */
    public int f35482a = 0;

    /* renamed from: b */
    public PointF f35483b = new PointF();

    /* renamed from: e */
    public int f35486e = 0;

    /* renamed from: f */
    public int f35487f = 0;

    /* renamed from: h */
    public int f35489h = 0;

    /* renamed from: i */
    public float f35490i = 1.2f;

    /* renamed from: j */
    public float f35491j = 1.7f;

    /* renamed from: k */
    public boolean f35492k = false;

    /* renamed from: l */
    public int f35493l = -1;

    /* renamed from: m */
    public int f35494m = 0;

    /* renamed from: a */
    public void mo5774a(float f, float f2, float f3, float f4) {
        m5794c(f3, f4 / this.f35491j);
    }

    /* renamed from: a */
    public void m5800a(int i, int i2) {
    }

    /* renamed from: b */
    public void m5797b(float f) {
        this.f35491j = f;
    }

    /* renamed from: c */
    public void m5794c(float f, float f2) {
        this.f35484c = f;
        this.f35485d = f2;
    }

    /* renamed from: d */
    public int m5793d() {
        return this.f35487f;
    }

    /* renamed from: e */
    public void m5791e(int i) {
        this.f35490i = (this.f35488g * 1.0f) / i;
        this.f35482a = i;
    }

    /* renamed from: f */
    public int mo5770f() {
        return this.f35482a;
    }

    /* renamed from: f */
    public boolean m5790f(int i) {
        return i < 0;
    }

    /* renamed from: g */
    public float m5789g() {
        return this.f35484c;
    }

    /* renamed from: h */
    public float m5788h() {
        return this.f35485d;
    }

    /* renamed from: i */
    public float m5787i() {
        return this.f35490i;
    }

    /* renamed from: j */
    public float m5786j() {
        return this.f35491j;
    }

    /* renamed from: k */
    public boolean m5785k() {
        return this.f35486e >= this.f35494m;
    }

    /* renamed from: l */
    public boolean m5784l() {
        return this.f35487f != 0 && m5779q();
    }

    /* renamed from: m */
    public boolean m5783m() {
        return this.f35487f == 0 && m5781o();
    }

    /* renamed from: n */
    public boolean m5782n() {
        int i = this.f35487f;
        int i2 = this.f35488g;
        return i < i2 && this.f35486e >= i2;
    }

    /* renamed from: o */
    public boolean m5781o() {
        return this.f35486e > 0;
    }

    /* renamed from: p */
    public boolean m5780p() {
        return this.f35486e != this.f35489h;
    }

    /* renamed from: q */
    public boolean m5779q() {
        return this.f35486e == 0;
    }

    /* renamed from: r */
    public boolean m5778r() {
        return this.f35486e > mo5771e();
    }

    /* renamed from: s */
    public boolean m5777s() {
        return this.f35486e >= mo5770f();
    }

    /* renamed from: t */
    public boolean m5776t() {
        return this.f35492k;
    }

    /* renamed from: u */
    public void mo5769u() {
        this.f35492k = false;
    }

    /* renamed from: v */
    public void mo5768v() {
        this.f35494m = this.f35486e;
    }

    /* renamed from: w */
    public void m5775w() {
        this.f35482a = (int) (this.f35490i * this.f35488g);
    }

    /* renamed from: a */
    public void m5803a(float f) {
        this.f35490i = f;
        this.f35482a = (int) (this.f35488g * f);
    }

    /* renamed from: b */
    public void mo5773b(float f, float f2) {
        this.f35492k = true;
        this.f35489h = this.f35486e;
        this.f35483b.set(f, f2);
    }

    /* renamed from: d */
    public void m5792d(int i) {
        this.f35493l = i;
    }

    /* renamed from: c */
    public int m5795c() {
        return this.f35486e;
    }

    /* renamed from: e */
    public int mo5771e() {
        int i = this.f35493l;
        return i >= 0 ? i : this.f35488g;
    }

    /* renamed from: a */
    public final void m5802a(float f, float f2) {
        PointF pointF = this.f35483b;
        mo5774a(f, f2, f - pointF.x, f2 - pointF.y);
        this.f35483b.set(f, f2);
    }

    /* renamed from: c */
    public void mo5772c(int i) {
        this.f35488g = i;
        m5775w();
    }

    /* renamed from: b */
    public final void m5796b(int i) {
        this.f35487f = this.f35486e;
        this.f35486e = i;
        m5800a(i, this.f35487f);
    }

    /* renamed from: a */
    public void m5799a(PtrIndicator ptrIndicator) {
        this.f35486e = ptrIndicator.f35486e;
        this.f35487f = ptrIndicator.f35487f;
        this.f35488g = ptrIndicator.f35488g;
    }

    /* renamed from: b */
    public float m5798b() {
        int i = this.f35488g;
        if (i == 0) {
            return 0.0f;
        }
        return (this.f35486e * 1.0f) / i;
    }

    /* renamed from: a */
    public boolean m5804a() {
        return this.f35487f < mo5770f() && this.f35486e >= mo5770f();
    }

    /* renamed from: a */
    public boolean m5801a(int i) {
        return this.f35486e == i;
    }
}
