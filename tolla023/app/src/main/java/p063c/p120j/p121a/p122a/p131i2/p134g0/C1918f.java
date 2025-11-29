package p063c.p120j.p121a.p122a.p131i2.p134g0;

import com.google.android.exoplayer2.video.C4685j;
import p063c.p120j.p121a.p122a.C2545v0;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1891b0;
import p063c.p120j.p121a.p122a.p131i2.p134g0.AbstractC1916e;
import p063c.p120j.p121a.p122a.p167p2.C2461b0;
import p063c.p120j.p121a.p122a.p167p2.C2516z;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.j.a.a.i2.g0.f */
/* loaded from: classes.dex */
public final class C1918f extends AbstractC1916e {

    /* renamed from: b */
    private final C2461b0 f8142b = new C2461b0(C2516z.f10544a);

    /* renamed from: c */
    private final C2461b0 f8143c = new C2461b0(4);

    /* renamed from: d */
    private int f8144d;

    /* renamed from: e */
    private boolean f8145e;

    /* renamed from: f */
    private boolean f8146f;

    /* renamed from: g */
    private int f8147g;

    public C1918f(AbstractC1891b0 abstractC1891b0) {
        super(abstractC1891b0);
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.p134g0.AbstractC1916e
    /* renamed from: b */
    protected boolean mo20474b(C2461b0 c2461b0) {
        int m18628D = c2461b0.m18628D();
        int i = (m18628D >> 4) & 15;
        int i2 = m18628D & 15;
        if (i2 == 7) {
            this.f8147g = i;
            return i != 5;
        }
        StringBuilder sb = new StringBuilder(39);
        sb.append("Video format not supported: ");
        sb.append(i2);
        throw new AbstractC1916e.C1917a(sb.toString());
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.p134g0.AbstractC1916e
    /* renamed from: c */
    protected boolean mo20473c(C2461b0 c2461b0, long j) {
        int m18628D = c2461b0.m18628D();
        long m18600o = j + (c2461b0.m18600o() * 1000);
        if (m18628D == 0 && !this.f8145e) {
            C2461b0 c2461b02 = new C2461b0(new byte[c2461b0.m18614a()]);
            c2461b0.m18605j(c2461b02.m18611d(), 0, c2461b0.m18614a());
            C4685j m11828b = C4685j.m11828b(c2461b02);
            this.f8144d = m11828b.f17866b;
            this.f8141a.mo12790e(new C2545v0.C2547b().m18014e0("video/avc").m18041I(m11828b.f17870f).m18004j0(m11828b.f17867c).m18033Q(m11828b.f17868d).m18022a0(m11828b.f17869e).m18030T(m11828b.f17865a).m18045E());
            this.f8145e = true;
            return false;
        } else if (m18628D != 1 || !this.f8145e) {
            return false;
        } else {
            int i = this.f8147g == 1 ? 1 : 0;
            if (!this.f8146f && i == 0) {
                return false;
            }
            byte[] m18611d = this.f8143c.m18611d();
            m18611d[0] = 0;
            m18611d[1] = 0;
            m18611d[2] = 0;
            int i2 = 4 - this.f8144d;
            int i3 = 0;
            while (c2461b0.m18614a() > 0) {
                c2461b0.m18605j(this.f8143c.m18611d(), i2, this.f8144d);
                this.f8143c.m18616P(0);
                int m18624H = this.f8143c.m18624H();
                this.f8142b.m18616P(0);
                this.f8141a.mo12791c(this.f8142b, 4);
                this.f8141a.mo12791c(c2461b0, m18624H);
                i3 = i3 + 4 + m18624H;
            }
            this.f8141a.mo12785d(m18600o, i, i3, 0, null);
            this.f8146f = true;
            return true;
        }
    }
}
