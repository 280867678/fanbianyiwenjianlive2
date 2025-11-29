package p063c.p118i.p119a.p120a.p129i2;

import java.util.Arrays;
import p063c.p118i.p119a.p120a.p129i2.AbstractC2060y;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: c.i.a.a.i2.e */
/* loaded from: classes.dex */
public final class C1877e implements AbstractC2060y {

    /* renamed from: a */
    public final int f8027a;

    /* renamed from: b */
    public final int[] f8028b;

    /* renamed from: c */
    public final long[] f8029c;

    /* renamed from: d */
    public final long[] f8030d;

    /* renamed from: e */
    public final long[] f8031e;

    /* renamed from: f */
    private final long f8032f;

    public C1877e(int[] iArr, long[] jArr, long[] jArr2, long[] jArr3) {
        this.f8028b = iArr;
        this.f8029c = jArr;
        this.f8030d = jArr2;
        this.f8031e = jArr3;
        int length = iArr.length;
        this.f8027a = length;
        if (length > 0) {
            this.f8032f = jArr2[length - 1] + jArr3[length - 1];
        } else {
            this.f8032f = 0L;
        }
    }

    /* renamed from: b */
    public int m19525b(long j) {
        return C2476p0.m17389h(this.f8031e, j, true, true);
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC2060y
    /* renamed from: f */
    public boolean mo18883f() {
        return true;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC2060y
    /* renamed from: h */
    public AbstractC2060y.C2061a mo18882h(long j) {
        int m19525b = m19525b(j);
        C2063z c2063z = new C2063z(this.f8031e[m19525b], this.f8029c[m19525b]);
        if (c2063z.f9033b >= j || m19525b == this.f8027a - 1) {
            return new AbstractC2060y.C2061a(c2063z);
        }
        int i = m19525b + 1;
        return new AbstractC2060y.C2061a(c2063z, new C2063z(this.f8031e[i], this.f8029c[i]));
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC2060y
    /* renamed from: i */
    public long mo18881i() {
        return this.f8032f;
    }

    public String toString() {
        int i = this.f8027a;
        String arrays = Arrays.toString(this.f8028b);
        String arrays2 = Arrays.toString(this.f8029c);
        String arrays3 = Arrays.toString(this.f8031e);
        String arrays4 = Arrays.toString(this.f8030d);
        StringBuilder sb = new StringBuilder(String.valueOf(arrays).length() + 71 + String.valueOf(arrays2).length() + String.valueOf(arrays3).length() + String.valueOf(arrays4).length());
        sb.append("ChunkIndex(length=");
        sb.append(i);
        sb.append(", sizes=");
        sb.append(arrays);
        sb.append(", offsets=");
        sb.append(arrays2);
        sb.append(", timeUs=");
        sb.append(arrays3);
        sb.append(", durationsUs=");
        sb.append(arrays4);
        sb.append(")");
        return sb.toString();
    }
}
