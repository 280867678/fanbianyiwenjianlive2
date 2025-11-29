package p063c.p118i.p119a.p120a.p129i2.p137l0;

import java.util.Arrays;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;
import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.p122c2.C1675e0;
import p063c.p118i.p119a.p120a.p129i2.p137l0.AbstractC1957i;
import p063c.p118i.p119a.p120a.p165p2.C2419b0;
import p063c.p118i.p119a.p120a.p165p2.C2427f;

/* renamed from: c.i.a.a.i2.l0.h */
/* loaded from: classes.dex */
final class C1956h extends AbstractC1957i {

    /* renamed from: n */
    private static final byte[] f8548n = {79, 112, 117, 115, 72, 101, 97, 100};

    /* renamed from: o */
    private boolean f8549o;

    /* renamed from: n */
    private long m9441n(byte[] bArr) {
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
    public static boolean m9442o(C2419b0 c2419b0) {
        int mo8867a = c2419b0.mo8867a();
        byte[] bArr = f8548n;
        if (mo8867a < bArr.length) {
            return false;
        }
        byte[] bArr2 = new byte[bArr.length];
        c2419b0.mo8876j(bArr2, 0, bArr.length);
        return Arrays.equals(bArr2, bArr);
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p137l0.AbstractC1957i
    /* renamed from: f */
    protected long mo7745f(C2419b0 c2419b0) {
        return mo7759c(m9441n(c2419b0.mo8870d()));
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p137l0.AbstractC1957i
    @EnsuresNonNullIf(expression = {"#3.format"}, result = false)
    /* renamed from: i */
    protected boolean mo7746i(C2419b0 c2419b0, long j, AbstractC1957i.C1959b c1959b) {
        boolean z = true;
        if (this.f8549o) {
            C2427f.m11766e(c1959b.f8563a);
            if (c2419b0.mo8880n() != 1332770163) {
                z = false;
            }
            c2419b0.mo8865P(0);
            return z;
        }
        byte[] copyOf = Arrays.copyOf(c2419b0.mo8870d(), c2419b0.mo8872f());
        int m8058c = C1675e0.m8058c(copyOf);
        c1959b.f8563a = new C2503v0.C2505b().mo9076e0("audio/opus").mo9053H(m8058c).mo9077f0(48000).mo9065T(C1675e0.m8056a(copyOf)).mo9050E();
        this.f8549o = true;
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p063c.p118i.p119a.p120a.p129i2.p137l0.AbstractC1957i
    /* renamed from: l */
    public void mo7747l(boolean z) {
        super.mo7747l(z);
        if (z) {
            this.f8549o = false;
        }
    }
}
