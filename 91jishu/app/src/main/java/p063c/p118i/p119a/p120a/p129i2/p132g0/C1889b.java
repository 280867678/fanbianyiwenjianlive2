package p063c.p118i.p119a.p120a.p129i2.p132g0;

import com.just.agentweb.WebIndicator;
import java.util.Collections;
import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.p122c2.C1704k;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1867b0;
import p063c.p118i.p119a.p120a.p129i2.p132g0.AbstractC1892e;
import p063c.p118i.p119a.p120a.p165p2.C2437b0;

/* renamed from: c.i.a.a.i2.g0.b */
/* loaded from: classes.dex */
final class C1889b extends AbstractC1892e {

    /* renamed from: b */
    private static final int[] f8089b = {5512, 11025, 22050, 44100};

    /* renamed from: c */
    private boolean f8090c;

    /* renamed from: d */
    private boolean f8091d;

    /* renamed from: e */
    private int f8092e;

    public C1889b(AbstractC1867b0 abstractC1867b0) {
        super(abstractC1867b0);
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p132g0.AbstractC1892e
    /* renamed from: b */
    protected boolean mo19467b(C2437b0 c2437b0) {
        C2521v0.C2523b m17005f0;
        if (!this.f8090c) {
            int m17621D = c2437b0.m17621D();
            int i = (m17621D >> 4) & 15;
            this.f8092e = i;
            if (i == 2) {
                m17005f0 = new C2521v0.C2523b().m17007e0("audio/mpeg").m17035H(1).m17005f0(f8089b[(m17621D >> 2) & 3]);
            } else if (i == 7 || i == 8) {
                m17005f0 = new C2521v0.C2523b().m17007e0(i == 7 ? "audio/g711-alaw" : "audio/g711-mlaw").m17035H(1).m17005f0(WebIndicator.MAX_UNIFORM_SPEED_DURATION);
            } else {
                if (i != 10) {
                    int i2 = this.f8092e;
                    StringBuilder sb = new StringBuilder(39);
                    sb.append("Audio format not supported: ");
                    sb.append(i2);
                    throw new AbstractC1892e.C1893a(sb.toString());
                }
                this.f8090c = true;
            }
            this.f8113a.mo11880e(m17005f0.m17038E());
            this.f8091d = true;
            this.f8090c = true;
        } else {
            c2437b0.m17608Q(1);
        }
        return true;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p132g0.AbstractC1892e
    /* renamed from: c */
    protected boolean mo19466c(C2437b0 c2437b0, long j) {
        if (this.f8092e == 2) {
            int m17607a = c2437b0.m17607a();
            this.f8113a.mo11881c(c2437b0, m17607a);
            this.f8113a.mo11875d(j, 1, m17607a, 0, null);
            return true;
        }
        int m17621D = c2437b0.m17621D();
        if (m17621D != 0 || this.f8091d) {
            if (this.f8092e == 10 && m17621D != 1) {
                return false;
            }
            int m17607a2 = c2437b0.m17607a();
            this.f8113a.mo11881c(c2437b0, m17607a2);
            this.f8113a.mo11875d(j, 1, m17607a2, 0, null);
            return true;
        }
        int m17607a3 = c2437b0.m17607a();
        byte[] bArr = new byte[m17607a3];
        c2437b0.m17598j(bArr, 0, m17607a3);
        C1704k.C1706b m20106g = C1704k.m20106g(bArr);
        this.f8113a.mo11880e(new C2521v0.C2523b().m17007e0("audio/mp4a-latm").m17034I(m20106g.f7490c).m17035H(m20106g.f7489b).m17005f0(m20106g.f7488a).m17023T(Collections.singletonList(bArr)).m17038E());
        this.f8091d = true;
        return false;
    }
}
