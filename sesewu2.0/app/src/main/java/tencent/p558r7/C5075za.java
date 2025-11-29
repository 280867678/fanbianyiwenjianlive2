package tencent.p558r7;

import java.math.BigDecimal;
import tencent.p465o7.C3685b3;
import tencent.p465o7.C3933rb;
import tencent.p465o7.C3984v2;
import tencent.p465o7.C3986v4;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.r7.za */
/* loaded from: classes.dex */
public final class C5075za extends AbstractC5063ya {

    /* renamed from: g */
    public final C3685b3 f19607g;

    /* renamed from: h */
    public final /* synthetic */ C4775ab f19608h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5075za(C4775ab abVar, String str, int i, C3685b3 b3Var) {
        super(str, i);
        this.f19608h = abVar;
        this.f19607g = b3Var;
    }

    @Override // tencent.p558r7.AbstractC5063ya
    /* renamed from: a */
    public final int mo3883a() {
        return this.f19607g.m6393s();
    }

    @Override // tencent.p558r7.AbstractC5063ya
    /* renamed from: b */
    public final boolean mo3882b() {
        return false;
    }

    @Override // tencent.p558r7.AbstractC5063ya
    /* renamed from: c */
    public final boolean mo3881c() {
        return true;
    }

    /* renamed from: i */
    public final boolean m3880i(Long l, Long l2, C3986v4 v4Var, boolean z) {
        C3933rb.m5729b();
        boolean v = this.f19608h.f18755a.f18955g.m4241v(this.f19565a, C4924n3.f19154W);
        boolean y = this.f19607g.m6387y();
        boolean z2 = this.f19607g.m6386z();
        boolean A = this.f19607g.m6396A();
        Object[] objArr = (y || z2 || A) ? 1 : null;
        Boolean bool = null;
        Boolean bool2 = null;
        Integer num = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        if (!z || objArr != null) {
            C3984v2 t = this.f19607g.m6392t();
            boolean y2 = t.m5643y();
            if (v4Var.m5632I()) {
                if (!t.m5652A()) {
                    this.f19608h.f18755a.mo4174d().f19581i.m3908b("No number filter for long property. property", this.f19608h.f18755a.f18961m.m3921f(v4Var.m5624x()));
                } else {
                    bool = AbstractC5063ya.m3898h(AbstractC5063ya.m3900f(v4Var.m5628t(), t.m5647u()), y2);
                }
            } else if (v4Var.m5633H()) {
                if (!t.m5652A()) {
                    this.f19608h.f18755a.mo4174d().f19581i.m3908b("No number filter for double property. property", this.f19608h.f18755a.f18961m.m3921f(v4Var.m5624x()));
                } else {
                    double s = v4Var.m5629s();
                    try {
                        bool2 = AbstractC5063ya.m3902d(new BigDecimal(s), t.m5647u(), Math.ulp(s));
                    } catch (NumberFormatException unused) {
                    }
                    bool = AbstractC5063ya.m3898h(bool2, y2);
                }
            } else if (!v4Var.m5630K()) {
                this.f19608h.f18755a.mo4174d().f19581i.m3908b("User property has no value, property", this.f19608h.f18755a.f18961m.m3921f(v4Var.m5624x()));
            } else if (t.m5650C()) {
                bool = AbstractC5063ya.m3898h(AbstractC5063ya.m3901e(v4Var.m5623y(), t.m5646v(), this.f19608h.f18755a.mo4174d()), y2);
            } else if (!t.m5652A()) {
                this.f19608h.f18755a.mo4174d().f19581i.m3908b("No string or number filter defined. property", this.f19608h.f18755a.f18961m.m3921f(v4Var.m5624x()));
            } else if (C4883ja.m4137L(v4Var.m5623y())) {
                bool = AbstractC5063ya.m3898h(AbstractC5063ya.m3899g(v4Var.m5623y(), t.m5647u()), y2);
            } else {
                this.f19608h.f18755a.mo4174d().f19581i.m3907c("Invalid user property value for Numeric number filter. property, value", this.f19608h.f18755a.f18961m.m3921f(v4Var.m5624x()), v4Var.m5623y());
            }
            this.f19608h.f18755a.mo4174d().f19586n.m3908b("Property filter result", bool == null ? "null" : bool);
            if (bool == null) {
                return false;
            }
            this.f19567c = Boolean.TRUE;
            if (A && !bool.booleanValue()) {
                return true;
            }
            if (!z || this.f19607g.m6387y()) {
                this.f19568d = bool;
            }
            if (bool.booleanValue() && objArr != null && v4Var.m5631J()) {
                long u = v4Var.m5627u();
                if (l != null) {
                    u = l.longValue();
                }
                if (v && this.f19607g.m6387y() && !this.f19607g.m6386z() && l2 != null) {
                    u = l2.longValue();
                }
                if (this.f19607g.m6386z()) {
                    this.f19570f = Long.valueOf(u);
                } else {
                    this.f19569e = Long.valueOf(u);
                }
            }
            return true;
        }
        C5044x3 x3Var = this.f19608h.f18755a.mo4174d().f19586n;
        Integer valueOf = Integer.valueOf(this.f19566b);
        if (this.f19607g.m6395B()) {
            num = Integer.valueOf(this.f19607g.m6393s());
        }
        x3Var.m3907c("Property filter already evaluated true and it is not associated with an enhanced audience. audience ID, filter ID", valueOf, num);
        return true;
    }
}
