package p063c.p118i.p119a.p120a.p129i2.p139n0;

import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.p122c2.C1711m;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1867b0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1962l;
import p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC2005i0;
import p063c.p118i.p119a.p120a.p165p2.C2435a0;
import p063c.p118i.p119a.p120a.p165p2.C2437b0;
import p063c.p118i.p119a.p120a.p165p2.C2445f;

/* renamed from: c.i.a.a.i2.n0.i */
/* loaded from: classes.dex */
public final class C2004i implements AbstractC2017o {

    /* renamed from: a */
    private final C2435a0 f8690a;

    /* renamed from: b */
    private final C2437b0 f8691b;

    /* renamed from: c */
    private final String f8692c;

    /* renamed from: d */
    private String f8693d;

    /* renamed from: e */
    private AbstractC1867b0 f8694e;

    /* renamed from: f */
    private int f8695f;

    /* renamed from: g */
    private int f8696g;

    /* renamed from: h */
    private boolean f8697h;

    /* renamed from: i */
    private boolean f8698i;

    /* renamed from: j */
    private long f8699j;

    /* renamed from: k */
    private C2521v0 f8700k;

    /* renamed from: l */
    private int f8701l;

    /* renamed from: m */
    private long f8702m;

    public C2004i() {
        this(null);
    }

    public C2004i(String str) {
        C2435a0 c2435a0 = new C2435a0(new byte[16]);
        this.f8690a = c2435a0;
        this.f8691b = new C2437b0(c2435a0.f10397a);
        this.f8695f = 0;
        this.f8696g = 0;
        this.f8697h = false;
        this.f8698i = false;
        this.f8692c = str;
    }

    /* renamed from: a */
    private boolean m19076a(C2437b0 c2437b0, byte[] bArr, int i) {
        int min = Math.min(c2437b0.m17607a(), i - this.f8696g);
        c2437b0.m17598j(bArr, this.f8696g, min);
        int i2 = this.f8696g + min;
        this.f8696g = i2;
        return i2 == i;
    }

    @RequiresNonNull({"output"})
    /* renamed from: g */
    private void m19075g() {
        this.f8690a.m17628p(0);
        C1711m.C1713b m20091d = C1711m.m20091d(this.f8690a);
        C2521v0 c2521v0 = this.f8700k;
        if (c2521v0 == null || m20091d.f7506c != c2521v0.f10681y || m20091d.f7505b != c2521v0.f10682z || !"audio/ac4".equals(c2521v0.f10668l)) {
            C2521v0 m17038E = new C2521v0.C2523b().m17024S(this.f8693d).m17007e0("audio/ac4").m17035H(m20091d.f7506c).m17005f0(m20091d.f7505b).m17021V(this.f8692c).m17038E();
            this.f8700k = m17038E;
            this.f8694e.mo11880e(m17038E);
        }
        this.f8701l = m20091d.f7507d;
        this.f8699j = (m20091d.f7508e * 1000000) / this.f8700k.f10682z;
    }

    /* renamed from: h */
    private boolean m19074h(C2437b0 c2437b0) {
        boolean z;
        int m17621D;
        while (true) {
            z = false;
            if (c2437b0.m17607a() <= 0) {
                return false;
            }
            if (!this.f8697h) {
                if (c2437b0.m17621D() == 172) {
                    z = true;
                }
                this.f8697h = z;
            } else {
                m17621D = c2437b0.m17621D();
                this.f8697h = m17621D == 172;
                if (m17621D == 64 || m17621D == 65) {
                    break;
                }
            }
        }
        if (m17621D == 65) {
            z = true;
        }
        this.f8698i = z;
        return true;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC2017o
    /* renamed from: b */
    public void mo18977b(C2437b0 c2437b0) {
        C2445f.m17557h(this.f8694e);
        while (c2437b0.m17607a() > 0) {
            int i = this.f8695f;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        int min = Math.min(c2437b0.m17607a(), this.f8701l - this.f8696g);
                        this.f8694e.mo11881c(c2437b0, min);
                        int i2 = this.f8696g + min;
                        this.f8696g = i2;
                        int i3 = this.f8701l;
                        if (i2 == i3) {
                            this.f8694e.mo11875d(this.f8702m, 1, i3, 0, null);
                            this.f8702m += this.f8699j;
                            this.f8695f = 0;
                        }
                    }
                } else if (m19076a(c2437b0, this.f8691b.m17604d(), 16)) {
                    m19075g();
                    this.f8691b.m17609P(0);
                    this.f8694e.mo11881c(this.f8691b, 16);
                    this.f8695f = 2;
                }
            } else if (m19074h(c2437b0)) {
                this.f8695f = 1;
                this.f8691b.m17604d()[0] = -84;
                this.f8691b.m17604d()[1] = (byte) (this.f8698i ? 65 : 64);
                this.f8696g = 2;
            }
        }
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC2017o
    /* renamed from: c */
    public void mo18976c() {
        this.f8695f = 0;
        this.f8696g = 0;
        this.f8697h = false;
        this.f8698i = false;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC2017o
    /* renamed from: d */
    public void mo18975d() {
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC2017o
    /* renamed from: e */
    public void mo18974e(AbstractC1962l abstractC1962l, AbstractC2005i0.C2009d c2009d) {
        c2009d.m19073a();
        this.f8693d = c2009d.m19072b();
        this.f8694e = abstractC1962l.mo11906f(c2009d.m19071c(), 1);
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC2017o
    /* renamed from: f */
    public void mo18973f(long j, int i) {
        this.f8702m = j;
    }
}
