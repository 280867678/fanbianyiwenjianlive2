package p067e.p170j.p222b.p235s.p236b0.p237g.p238e;

import com.google.zxing.NotFoundException;
import p067e.p170j.p222b.p226o.BitArray;

/* renamed from: e.j.b.s.b0.g.e.e */
/* loaded from: classes.dex */
public final class AI013x0x1xDecoder extends AI01weightDecoder {

    /* renamed from: c */
    public final String f16833c;

    /* renamed from: d */
    public final String f16834d;

    public AI013x0x1xDecoder(BitArray aVar, String str, String str2) {
        super(aVar);
        this.f16833c = str2;
        this.f16834d = str;
    }

    @Override // p067e.p170j.p222b.p235s.p236b0.p237g.p238e.AI01weightDecoder
    /* renamed from: a */
    public int mo5552a(int i) {
        return i % 100000;
    }

    @Override // p067e.p170j.p222b.p235s.p236b0.p237g.p238e.AbstractExpandedDecoder
    /* renamed from: c */
    public String mo5546c() throws NotFoundException {
        if (m5547b().m5830c() == 84) {
            StringBuilder sb = new StringBuilder();
            m5555a(sb, 8);
            m5551b(sb, 48, 20);
            m5556d(sb, 68);
            return sb.toString();
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* renamed from: d */
    public final void m5556d(StringBuilder sb, int i) {
        int a = m5549a().m5528a(i, 16);
        if (a != 38400) {
            sb.append('(');
            sb.append(this.f16833c);
            sb.append(')');
            int i2 = a % 32;
            int i3 = a / 32;
            int i4 = (i3 % 12) + 1;
            int i5 = i3 / 12;
            if (i5 / 10 == 0) {
                sb.append('0');
            }
            sb.append(i5);
            if (i4 / 10 == 0) {
                sb.append('0');
            }
            sb.append(i4);
            if (i2 / 10 == 0) {
                sb.append('0');
            }
            sb.append(i2);
        }
    }

    @Override // p067e.p170j.p222b.p235s.p236b0.p237g.p238e.AI01weightDecoder
    /* renamed from: c */
    public void mo5550c(StringBuilder sb, int i) {
        sb.append('(');
        sb.append(this.f16834d);
        sb.append(i / 100000);
        sb.append(')');
    }
}
