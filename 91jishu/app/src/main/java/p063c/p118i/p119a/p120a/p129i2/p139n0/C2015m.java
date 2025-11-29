package p063c.p118i.p119a.p120a.p129i2.p139n0;

import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.p122c2.C1682a0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1867b0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1962l;
import p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC2005i0;
import p063c.p118i.p119a.p120a.p165p2.C2437b0;
import p063c.p118i.p119a.p120a.p165p2.C2445f;

/* renamed from: c.i.a.a.i2.n0.m */
/* loaded from: classes.dex */
public final class C2015m implements AbstractC2017o {

    /* renamed from: b */
    private final String f8755b;

    /* renamed from: c */
    private String f8756c;

    /* renamed from: d */
    private AbstractC1867b0 f8757d;

    /* renamed from: f */
    private int f8759f;

    /* renamed from: g */
    private int f8760g;

    /* renamed from: h */
    private long f8761h;

    /* renamed from: i */
    private C2521v0 f8762i;

    /* renamed from: j */
    private int f8763j;

    /* renamed from: k */
    private long f8764k;

    /* renamed from: a */
    private final C2437b0 f8754a = new C2437b0(new byte[18]);

    /* renamed from: e */
    private int f8758e = 0;

    public C2015m(String str) {
        this.f8755b = str;
    }

    /* renamed from: a */
    private boolean m19034a(C2437b0 c2437b0, byte[] bArr, int i) {
        int min = Math.min(c2437b0.m17607a(), i - this.f8759f);
        c2437b0.m17598j(bArr, this.f8759f, min);
        int i2 = this.f8759f + min;
        this.f8759f = i2;
        return i2 == i;
    }

    @RequiresNonNull({"output"})
    /* renamed from: g */
    private void m19033g() {
        byte[] m17604d = this.f8754a.m17604d();
        if (this.f8762i == null) {
            C2521v0 m20182g = C1682a0.m20182g(m17604d, this.f8756c, this.f8755b, null);
            this.f8762i = m20182g;
            this.f8757d.mo11880e(m20182g);
        }
        this.f8763j = C1682a0.m20188a(m17604d);
        this.f8761h = (int) ((C1682a0.m20183f(m17604d) * 1000000) / this.f8762i.f10682z);
    }

    /* renamed from: h */
    private boolean m19032h(C2437b0 c2437b0) {
        while (c2437b0.m17607a() > 0) {
            int i = this.f8760g << 8;
            this.f8760g = i;
            int m17621D = i | c2437b0.m17621D();
            this.f8760g = m17621D;
            if (C1682a0.m20185d(m17621D)) {
                byte[] m17604d = this.f8754a.m17604d();
                int i2 = this.f8760g;
                m17604d[0] = (byte) ((i2 >> 24) & 255);
                m17604d[1] = (byte) ((i2 >> 16) & 255);
                m17604d[2] = (byte) ((i2 >> 8) & 255);
                m17604d[3] = (byte) (i2 & 255);
                this.f8759f = 4;
                this.f8760g = 0;
                return true;
            }
        }
        return false;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC2017o
    /* renamed from: b */
    public void mo18977b(C2437b0 c2437b0) {
        C2445f.m17557h(this.f8757d);
        while (c2437b0.m17607a() > 0) {
            int i = this.f8758e;
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException();
                    }
                    int min = Math.min(c2437b0.m17607a(), this.f8763j - this.f8759f);
                    this.f8757d.mo11881c(c2437b0, min);
                    int i2 = this.f8759f + min;
                    this.f8759f = i2;
                    int i3 = this.f8763j;
                    if (i2 == i3) {
                        this.f8757d.mo11875d(this.f8764k, 1, i3, 0, null);
                        this.f8764k += this.f8761h;
                        this.f8758e = 0;
                    }
                } else if (m19034a(c2437b0, this.f8754a.m17604d(), 18)) {
                    m19033g();
                    this.f8754a.m17609P(0);
                    this.f8757d.mo11881c(this.f8754a, 18);
                    this.f8758e = 2;
                }
            } else if (m19032h(c2437b0)) {
                this.f8758e = 1;
            }
        }
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC2017o
    /* renamed from: c */
    public void mo18976c() {
        this.f8758e = 0;
        this.f8759f = 0;
        this.f8760g = 0;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC2017o
    /* renamed from: d */
    public void mo18975d() {
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC2017o
    /* renamed from: e */
    public void mo18974e(AbstractC1962l abstractC1962l, AbstractC2005i0.C2009d c2009d) {
        c2009d.m19073a();
        this.f8756c = c2009d.m19072b();
        this.f8757d = abstractC1962l.mo11906f(c2009d.m19071c(), 1);
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC2017o
    /* renamed from: f */
    public void mo18973f(long j, int i) {
        this.f8764k = j;
    }
}
