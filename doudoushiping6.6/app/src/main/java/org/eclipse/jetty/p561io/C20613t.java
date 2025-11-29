package org.eclipse.jetty.p561io;

import org.eclipse.jetty.p561io.AbstractC20592e;

/* renamed from: org.eclipse.jetty.io.t */
/* loaded from: classes.dex */
public class C20613t extends AbstractC20562a {

    /* renamed from: u */
    AbstractC20592e f64017u;

    @Override // org.eclipse.jetty.p561io.AbstractC20562a, org.eclipse.jetty.p561io.AbstractC20592e
    /* renamed from: h */
    public void mo5354h() {
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20562a, org.eclipse.jetty.p561io.AbstractC20592e
    /* renamed from: n */
    public boolean mo5351n() {
        return true;
    }

    public C20613t(AbstractC20592e eVar, int i, int i2, int i3, int i4) {
        super(2, !eVar.mo5442l());
        this.f64017u = eVar.mo5356f();
        mo5447f(i3);
        mo5450d(i2);
        mo5448e(i);
        this.f63832e = i4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20613t(AbstractC20592e eVar) {
        super(2, !eVar.mo5442l());
        int i = 1;
        this.f64017u = eVar.mo5356f();
        mo5447f(eVar.mo5437s());
        mo5450d(eVar.mo5444j());
        mo5448e(eVar.mo5439q());
        this.f63832e = !eVar.mo5352m() ? 2 : i;
    }

    public C20613t() {
        super(2, true);
    }

    /* renamed from: c */
    public void m5357c(AbstractC20592e eVar) {
        int i = 2;
        this.f63832e = 2;
        this.f64017u = eVar.mo5356f();
        mo5450d(0);
        mo5447f(eVar.mo5437s());
        mo5450d(eVar.mo5444j());
        mo5448e(eVar.mo5439q());
        if (eVar.mo5352m()) {
            i = 1;
        }
        this.f63832e = i;
    }

    /* renamed from: b */
    public void m5359b(int i, int i2) {
        int i3 = this.f63832e;
        this.f63832e = 2;
        mo5450d(0);
        mo5447f(i2);
        mo5450d(i);
        mo5448e(-1);
        this.f63832e = i3;
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20592e
    /* renamed from: A */
    public byte[] mo5365A() {
        return this.f64017u.mo5365A();
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20562a, org.eclipse.jetty.p561io.AbstractC20592e
    /* renamed from: f */
    public AbstractC20592e mo5356f() {
        return this.f64017u.mo5356f();
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20592e
    /* renamed from: B */
    public int mo5364B() {
        return this.f64017u.mo5364B();
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20562a, org.eclipse.jetty.p561io.AbstractC20592e
    /* renamed from: g */
    public void mo5355g() {
        mo5448e(-1);
        mo5450d(0);
        mo5447f(this.f64017u.mo5444j());
        mo5450d(this.f64017u.mo5444j());
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20562a
    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof AbstractC20592e) && obj.equals(this)) || super.equals(obj);
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20562a, org.eclipse.jetty.p561io.AbstractC20592e
    /* renamed from: m */
    public boolean mo5352m() {
        return this.f64017u.mo5352m();
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20592e
    /* renamed from: i */
    public byte mo5353i(int i) {
        return this.f64017u.mo5353i(i);
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20592e
    /* renamed from: b */
    public int mo5358b(int i, byte[] bArr, int i2, int i3) {
        return this.f64017u.mo5358b(i, bArr, i2, i3);
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20562a, org.eclipse.jetty.p561io.AbstractC20592e
    /* renamed from: a */
    public AbstractC20592e mo5362a(int i, int i2) {
        return this.f64017u.mo5362a(i, i2);
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20562a, org.eclipse.jetty.p561io.AbstractC20592e
    /* renamed from: a */
    public int mo5361a(int i, AbstractC20592e eVar) {
        return this.f64017u.mo5361a(i, eVar);
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20592e
    /* renamed from: a */
    public void mo5363a(int i, byte b) {
        this.f64017u.mo5363a(i, b);
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20562a, org.eclipse.jetty.p561io.AbstractC20592e
    /* renamed from: a */
    public int mo5360a(int i, byte[] bArr, int i2, int i3) {
        return this.f64017u.mo5360a(i, bArr, i2, i3);
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20562a
    public String toString() {
        return this.f64017u == null ? "INVALID" : super.toString();
    }

    /* renamed from: org.eclipse.jetty.io.t$a */
    /* loaded from: classes.dex */
    public static class C20614a extends C20613t implements AbstractC20592e.AbstractC20593a {
        public C20614a() {
        }

        public C20614a(AbstractC20592e eVar, int i, int i2, int i3, int i4) {
            super(eVar, i, i2, i3, i4);
        }

        public C20614a(AbstractC20592e eVar) {
            super(eVar);
        }

        @Override // org.eclipse.jetty.p561io.C20613t, org.eclipse.jetty.p561io.AbstractC20562a
        public boolean equals(Object obj) {
            return this == obj || ((obj instanceof AbstractC20592e) && ((AbstractC20592e) obj).mo5405a(this)) || C20613t.super.equals(obj);
        }
    }
}
