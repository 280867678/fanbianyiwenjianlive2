package p063c.p120j.p121a.p122a.p131i2;

import java.util.Arrays;
import p063c.p120j.p121a.p122a.p131i2.AbstractC2084y;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: c.j.a.a.i2.e */
/* loaded from: classes.dex */
public final class C1901e implements AbstractC2084y {

    /* renamed from: a */
    public final int f8055a;

    /* renamed from: b */
    public final int[] f8056b;

    /* renamed from: c */
    public final long[] f8057c;

    /* renamed from: d */
    public final long[] f8058d;

    /* renamed from: e */
    public final long[] f8059e;

    /* renamed from: f */
    private final long f8060f;

    public C1901e(int[] iArr, long[] jArr, long[] jArr2, long[] jArr3) {
        this.f8056b = iArr;
        this.f8057c = jArr;
        this.f8058d = jArr2;
        this.f8059e = jArr3;
        int length = iArr.length;
        this.f8055a = length;
        if (length > 0) {
            this.f8060f = jArr2[length - 1] + jArr3[length - 1];
        } else {
            this.f8060f = 0L;
        }
    }

    /* renamed from: b */
    public int m20532b(long j) {
        return C2500p0.m18396h(this.f8059e, j, true, true);
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC2084y
    /* renamed from: f */
    public boolean mo19890f() {
        return true;
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC2084y
    /* renamed from: h */
    public AbstractC2084y.C2085a mo19889h(long j) {
        int m20532b = m20532b(j);
        C2087z c2087z = new C2087z(this.f8059e[m20532b], this.f8057c[m20532b]);
        if (c2087z.f9061b >= j || m20532b == this.f8055a - 1) {
            return new AbstractC2084y.C2085a(c2087z);
        }
        int i = m20532b + 1;
        return new AbstractC2084y.C2085a(c2087z, new C2087z(this.f8059e[i], this.f8057c[i]));
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC2084y
    /* renamed from: i */
    public long mo19888i() {
        return this.f8060f;
    }

    public String toString() {
        int i = this.f8055a;
        String arrays = Arrays.toString(this.f8056b);
        String arrays2 = Arrays.toString(this.f8057c);
        String arrays3 = Arrays.toString(this.f8059e);
        String arrays4 = Arrays.toString(this.f8058d);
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
