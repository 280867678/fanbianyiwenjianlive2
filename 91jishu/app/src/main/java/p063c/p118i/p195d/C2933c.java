package p063c.p118i.p195d;

import p063c.p118i.p195d.p199u.C2957a;
import p063c.p118i.p195d.p199u.C2958b;

/* renamed from: c.i.d.c */
/* loaded from: classes.dex */
public final class C2933c {

    /* renamed from: a */
    private final AbstractC2932b f12458a;

    /* renamed from: b */
    private C2958b f12459b;

    public C2933c(AbstractC2932b abstractC2932b) {
        if (abstractC2932b != null) {
            this.f12458a = abstractC2932b;
            return;
        }
        throw new IllegalArgumentException("Binarizer must be non-null.");
    }

    /* renamed from: a */
    public C2958b m15765a() {
        if (this.f12459b == null) {
            this.f12459b = this.f12458a.mo15636b();
        }
        return this.f12459b;
    }

    /* renamed from: b */
    public C2957a m15764b(int i, C2957a c2957a) {
        return this.f12458a.mo15644c(i, c2957a);
    }

    /* renamed from: c */
    public int m15763c() {
        return this.f12458a.m15768d();
    }

    /* renamed from: d */
    public int m15762d() {
        return this.f12458a.m15766f();
    }

    /* renamed from: e */
    public boolean m15761e() {
        return this.f12458a.m15767e().m15754e();
    }

    /* renamed from: f */
    public C2933c m15760f() {
        return new C2933c(this.f12458a.mo15637a(this.f12458a.m15767e().m15753f()));
    }

    public String toString() {
        try {
            return m15765a().toString();
        } catch (C2940j unused) {
            return "";
        }
    }
}
