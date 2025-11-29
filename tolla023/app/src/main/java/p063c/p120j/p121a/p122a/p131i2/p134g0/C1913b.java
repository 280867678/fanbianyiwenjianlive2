package p063c.p120j.p121a.p122a.p131i2.p134g0;

import com.just.agentweb.WebIndicator;
import java.util.Collections;
import p063c.p120j.p121a.p122a.C2545v0;
import p063c.p120j.p121a.p122a.p124c2.C1728k;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1891b0;
import p063c.p120j.p121a.p122a.p131i2.p134g0.AbstractC1916e;
import p063c.p120j.p121a.p122a.p167p2.C2461b0;

/* renamed from: c.j.a.a.i2.g0.b */
/* loaded from: classes.dex */
final class C1913b extends AbstractC1916e {

    /* renamed from: b */
    private static final int[] f8117b = {5512, 11025, 22050, 44100};

    /* renamed from: c */
    private boolean f8118c;

    /* renamed from: d */
    private boolean f8119d;

    /* renamed from: e */
    private int f8120e;

    public C1913b(AbstractC1891b0 abstractC1891b0) {
        super(abstractC1891b0);
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.p134g0.AbstractC1916e
    /* renamed from: b */
    protected boolean mo20474b(C2461b0 c2461b0) {
        C2545v0.C2547b m18012f0;
        if (!this.f8118c) {
            int m18628D = c2461b0.m18628D();
            int i = (m18628D >> 4) & 15;
            this.f8120e = i;
            if (i == 2) {
                m18012f0 = new C2545v0.C2547b().m18014e0("audio/mpeg").m18042H(1).m18012f0(f8117b[(m18628D >> 2) & 3]);
            } else if (i == 7 || i == 8) {
                m18012f0 = new C2545v0.C2547b().m18014e0(i == 7 ? "audio/g711-alaw" : "audio/g711-mlaw").m18042H(1).m18012f0(WebIndicator.MAX_UNIFORM_SPEED_DURATION);
            } else {
                if (i != 10) {
                    int i2 = this.f8120e;
                    StringBuilder sb = new StringBuilder(39);
                    sb.append("Audio format not supported: ");
                    sb.append(i2);
                    throw new AbstractC1916e.C1917a(sb.toString());
                }
                this.f8118c = true;
            }
            this.f8141a.mo12790e(m18012f0.m18045E());
            this.f8119d = true;
            this.f8118c = true;
        } else {
            c2461b0.m18615Q(1);
        }
        return true;
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.p134g0.AbstractC1916e
    /* renamed from: c */
    protected boolean mo20473c(C2461b0 c2461b0, long j) {
        if (this.f8120e == 2) {
            int m18614a = c2461b0.m18614a();
            this.f8141a.mo12791c(c2461b0, m18614a);
            this.f8141a.mo12785d(j, 1, m18614a, 0, null);
            return true;
        }
        int m18628D = c2461b0.m18628D();
        if (m18628D != 0 || this.f8119d) {
            if (this.f8120e == 10 && m18628D != 1) {
                return false;
            }
            int m18614a2 = c2461b0.m18614a();
            this.f8141a.mo12791c(c2461b0, m18614a2);
            this.f8141a.mo12785d(j, 1, m18614a2, 0, null);
            return true;
        }
        int m18614a3 = c2461b0.m18614a();
        byte[] bArr = new byte[m18614a3];
        c2461b0.m18605j(bArr, 0, m18614a3);
        C1728k.C1730b m21113g = C1728k.m21113g(bArr);
        this.f8141a.mo12790e(new C2545v0.C2547b().m18014e0("audio/mp4a-latm").m18041I(m21113g.f7518c).m18042H(m21113g.f7517b).m18012f0(m21113g.f7516a).m18030T(Collections.singletonList(bArr)).m18045E());
        this.f8119d = true;
        return false;
    }
}
