package p063c.p118i.p119a.p120a.p129i2.p132g0;

import com.google.android.exoplayer2.video.C4590j;
import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1849b0;
import p063c.p118i.p119a.p120a.p129i2.p132g0.AbstractC1874e;
import p063c.p118i.p119a.p120a.p165p2.C2419b0;
import p063c.p118i.p119a.p120a.p165p2.C2474z;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.i.a.a.i2.g0.f */
/* loaded from: classes.dex */
public final class C1876f extends AbstractC1874e {

    /* renamed from: b */
    private final C2419b0 f8108b = new C2419b0(C2474z.f10510a);

    /* renamed from: c */
    private final C2419b0 f8109c = new C2419b0(4);

    /* renamed from: d */
    private int f8110d;

    /* renamed from: e */
    private boolean f8111e;

    /* renamed from: f */
    private boolean f8112f;

    /* renamed from: g */
    private int f8113g;

    public C1876f(AbstractC1849b0 abstractC1849b0) {
        super(abstractC1849b0);
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p132g0.AbstractC1874e
    /* renamed from: b */
    protected boolean mo7656b(C2419b0 c2419b0) {
        int mo8853D = c2419b0.mo8853D();
        int i = (mo8853D >> 4) & 15;
        int i2 = mo8853D & 15;
        if (i2 == 7) {
            this.f8113g = i;
            return i != 5;
        }
        StringBuilder sb = new StringBuilder(39);
        sb.append("Video format not supported: ");
        sb.append(i2);
        throw new AbstractC1874e.C1875a(sb.toString());
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p132g0.AbstractC1874e
    /* renamed from: c */
    protected boolean mo7657c(C2419b0 c2419b0, long j) {
        int mo8853D = c2419b0.mo8853D();
        long mo8881o = j + (c2419b0.mo8881o() * 1000);
        if (mo8853D == 0 && !this.f8111e) {
            C2419b0 c2419b02 = new C2419b0(new byte[c2419b0.mo8867a()]);
            c2419b0.mo8876j(c2419b02.mo8870d(), 0, c2419b0.mo8867a());
            C4590j m19864b = C4590j.m19864b(c2419b02);
            this.f8110d = m19864b.f17680b;
            this.f8107a.mo7626e(new C2503v0.C2505b().mo9076e0("video/avc").mo9054I(m19864b.f17684f).mo9081j0(m19864b.f17681c).mo9062Q(m19864b.f17682d).mo9072a0(m19864b.f17683e).mo9065T(m19864b.f17679a).mo9050E());
            this.f8111e = true;
            return false;
        } else if (mo8853D != 1 || !this.f8111e) {
            return false;
        } else {
            int i = this.f8113g == 1 ? 1 : 0;
            if (!this.f8112f && i == 0) {
                return false;
            }
            byte[] mo8870d = this.f8109c.mo8870d();
            mo8870d[0] = 0;
            mo8870d[1] = 0;
            mo8870d[2] = 0;
            int i2 = 4 - this.f8110d;
            int i3 = 0;
            while (c2419b0.mo8867a() > 0) {
                c2419b0.mo8876j(this.f8109c.mo8870d(), i2, this.f8110d);
                this.f8109c.mo8865P(0);
                int mo8857H = this.f8109c.mo8857H();
                this.f8108b.mo8865P(0);
                this.f8107a.mo7624c(this.f8108b, 4);
                this.f8107a.mo7624c(c2419b0, mo8857H);
                i3 = i3 + 4 + mo8857H;
            }
            this.f8107a.mo7625d(mo8881o, i, i3, 0, null);
            this.f8112f = true;
            return true;
        }
    }
}
