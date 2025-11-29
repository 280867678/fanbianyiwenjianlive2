package p063c.p118i.p119a.p120a.p129i2.p137l0;

import java.util.Arrays;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;
import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.p122c2.C1693e0;
import p063c.p118i.p119a.p120a.p129i2.p137l0.AbstractC1975i;
import p063c.p118i.p119a.p120a.p165p2.C2437b0;
import p063c.p118i.p119a.p120a.p165p2.C2445f;

/* renamed from: c.i.a.a.i2.l0.h */
/* loaded from: classes.dex */
final class C1974h extends AbstractC1975i {

    /* renamed from: n */
    private static final byte[] f8554n = {79, 112, 117, 115, 72, 101, 97, 100};

    /* renamed from: o */
    private boolean f8555o;

    /* renamed from: n */
    private long m19163n(byte[] bArr) {
        int i = bArr[0] & 255;
        int i2 = i & 3;
        int i3 = 2;
        if (i2 == 0) {
            i3 = 1;
        } else if (i2 != 1 && i2 != 2) {
            i3 = bArr[1] & 63;
        }
        int i4 = i >> 3;
        int i5 = i4 & 3;
        return i3 * (i4 >= 16 ? 2500 << i5 : i4 >= 12 ? 10000 << (i5 & 1) : i5 == 3 ? 60000 : 10000 << i5);
    }

    /* renamed from: o */
    public static boolean m19162o(C2437b0 c2437b0) {
        int m17607a = c2437b0.m17607a();
        byte[] bArr = f8554n;
        if (m17607a < bArr.length) {
            return false;
        }
        byte[] bArr2 = new byte[bArr.length];
        c2437b0.m17598j(bArr2, 0, bArr.length);
        return Arrays.equals(bArr2, bArr);
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p137l0.AbstractC1975i
    /* renamed from: f */
    protected long mo19148f(C2437b0 c2437b0) {
        return m19159c(m19163n(c2437b0.m17604d()));
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p137l0.AbstractC1975i
    @EnsuresNonNullIf(expression = {"#3.format"}, result = false)
    /* renamed from: i */
    protected boolean mo19147i(C2437b0 c2437b0, long j, AbstractC1975i.C1977b c1977b) {
        boolean z = true;
        if (this.f8555o) {
            C2445f.m17560e(c1977b.f8569a);
            if (c2437b0.m17594n() != 1332770163) {
                z = false;
            }
            c2437b0.m17609P(0);
            return z;
        }
        byte[] copyOf = Arrays.copyOf(c2437b0.m17604d(), c2437b0.m17602f());
        int m20155c = C1693e0.m20155c(copyOf);
        c1977b.f8569a = new C2521v0.C2523b().m17007e0("audio/opus").m17035H(m20155c).m17005f0(48000).m17023T(C1693e0.m20157a(copyOf)).m17038E();
        this.f8555o = true;
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p063c.p118i.p119a.p120a.p129i2.p137l0.AbstractC1975i
    /* renamed from: l */
    public void mo19146l(boolean z) {
        super.mo19146l(z);
        if (z) {
            this.f8555o = false;
        }
    }
}
