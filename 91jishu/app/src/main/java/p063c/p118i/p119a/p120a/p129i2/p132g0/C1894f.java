package p063c.p118i.p119a.p120a.p129i2.p132g0;

import com.google.android.exoplayer2.video.C4612j;
import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1867b0;
import p063c.p118i.p119a.p120a.p129i2.p132g0.AbstractC1892e;
import p063c.p118i.p119a.p120a.p165p2.C2437b0;
import p063c.p118i.p119a.p120a.p165p2.C2492z;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.i.a.a.i2.g0.f */
/* loaded from: classes.dex */
public final class C1894f extends AbstractC1892e {

    /* renamed from: b */
    private final C2437b0 f8114b = new C2437b0(C2492z.f10516a);

    /* renamed from: c */
    private final C2437b0 f8115c = new C2437b0(4);

    /* renamed from: d */
    private int f8116d;

    /* renamed from: e */
    private boolean f8117e;

    /* renamed from: f */
    private boolean f8118f;

    /* renamed from: g */
    private int f8119g;

    public C1894f(AbstractC1867b0 abstractC1867b0) {
        super(abstractC1867b0);
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p132g0.AbstractC1892e
    /* renamed from: b */
    protected boolean mo19467b(C2437b0 c2437b0) {
        int m17621D = c2437b0.m17621D();
        int i = (m17621D >> 4) & 15;
        int i2 = m17621D & 15;
        if (i2 == 7) {
            this.f8119g = i;
            return i != 5;
        }
        StringBuilder sb = new StringBuilder(39);
        sb.append("Video format not supported: ");
        sb.append(i2);
        throw new AbstractC1892e.C1893a(sb.toString());
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p132g0.AbstractC1892e
    /* renamed from: c */
    protected boolean mo19466c(C2437b0 c2437b0, long j) {
        int m17621D = c2437b0.m17621D();
        long m17593o = j + (c2437b0.m17593o() * 1000);
        if (m17621D == 0 && !this.f8117e) {
            C2437b0 c2437b02 = new C2437b0(new byte[c2437b0.m17607a()]);
            c2437b0.m17598j(c2437b02.m17604d(), 0, c2437b0.m17607a());
            C4612j m10918b = C4612j.m10918b(c2437b02);
            this.f8116d = m10918b.f17693b;
            this.f8113a.mo11880e(new C2521v0.C2523b().m17007e0("video/avc").m17034I(m10918b.f17697f).m16997j0(m10918b.f17694c).m17026Q(m10918b.f17695d).m17015a0(m10918b.f17696e).m17023T(m10918b.f17692a).m17038E());
            this.f8117e = true;
            return false;
        } else if (m17621D != 1 || !this.f8117e) {
            return false;
        } else {
            int i = this.f8119g == 1 ? 1 : 0;
            if (!this.f8118f && i == 0) {
                return false;
            }
            byte[] m17604d = this.f8115c.m17604d();
            m17604d[0] = 0;
            m17604d[1] = 0;
            m17604d[2] = 0;
            int i2 = 4 - this.f8116d;
            int i3 = 0;
            while (c2437b0.m17607a() > 0) {
                c2437b0.m17598j(this.f8115c.m17604d(), i2, this.f8116d);
                this.f8115c.m17609P(0);
                int m17617H = this.f8115c.m17617H();
                this.f8114b.m17609P(0);
                this.f8113a.mo11881c(this.f8114b, 4);
                this.f8113a.mo11881c(c2437b0, m17617H);
                i3 = i3 + 4 + m17617H;
            }
            this.f8113a.mo11875d(m17593o, i, i3, 0, null);
            this.f8118f = true;
            return true;
        }
    }
}
