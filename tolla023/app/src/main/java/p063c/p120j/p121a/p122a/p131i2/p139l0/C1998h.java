package p063c.p120j.p121a.p122a.p131i2.p139l0;

import java.util.Arrays;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;
import p063c.p120j.p121a.p122a.C2545v0;
import p063c.p120j.p121a.p122a.p124c2.C1717e0;
import p063c.p120j.p121a.p122a.p131i2.p139l0.AbstractC1999i;
import p063c.p120j.p121a.p122a.p167p2.C2461b0;
import p063c.p120j.p121a.p122a.p167p2.C2469f;

/* renamed from: c.j.a.a.i2.l0.h */
/* loaded from: classes.dex */
final class C1998h extends AbstractC1999i {

    /* renamed from: n */
    private static final byte[] f8582n = {79, 112, 117, 115, 72, 101, 97, 100};

    /* renamed from: o */
    private boolean f8583o;

    /* renamed from: n */
    private long m20170n(byte[] bArr) {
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
    public static boolean m20169o(C2461b0 c2461b0) {
        int m18614a = c2461b0.m18614a();
        byte[] bArr = f8582n;
        if (m18614a < bArr.length) {
            return false;
        }
        byte[] bArr2 = new byte[bArr.length];
        c2461b0.m18605j(bArr2, 0, bArr.length);
        return Arrays.equals(bArr2, bArr);
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.p139l0.AbstractC1999i
    /* renamed from: f */
    protected long mo20155f(C2461b0 c2461b0) {
        return m20166c(m20170n(c2461b0.m18611d()));
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.p139l0.AbstractC1999i
    @EnsuresNonNullIf(expression = {"#3.format"}, result = false)
    /* renamed from: i */
    protected boolean mo20154i(C2461b0 c2461b0, long j, AbstractC1999i.C2001b c2001b) {
        boolean z = true;
        if (this.f8583o) {
            C2469f.m18567e(c2001b.f8597a);
            if (c2461b0.m18601n() != 1332770163) {
                z = false;
            }
            c2461b0.m18616P(0);
            return z;
        }
        byte[] copyOf = Arrays.copyOf(c2461b0.m18611d(), c2461b0.m18609f());
        int m21162c = C1717e0.m21162c(copyOf);
        c2001b.f8597a = new C2545v0.C2547b().m18014e0("audio/opus").m18042H(m21162c).m18012f0(48000).m18030T(C1717e0.m21164a(copyOf)).m18045E();
        this.f8583o = true;
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p063c.p120j.p121a.p122a.p131i2.p139l0.AbstractC1999i
    /* renamed from: l */
    public void mo20153l(boolean z) {
        super.mo20153l(z);
        if (z) {
            this.f8583o = false;
        }
    }
}
