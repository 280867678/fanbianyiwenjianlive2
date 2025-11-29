package tencent.p704vt;

import java.util.Arrays;

/* renamed from: tencent.vt.w */
/* loaded from: classes.dex */
public final class SegmentedByteString extends ByteString {

    /* renamed from: e */
    public final transient byte[][] f22832e;

    /* renamed from: f */
    public final transient int[] f22833f;

    public SegmentedByteString(C5969f fVar, int i) {
        super(null);
        C5965a0.m2142b(fVar.f22791b, 0L, i);
        Segment uVar = fVar.f22790a;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            int i5 = uVar.f22825c;
            int i6 = uVar.f22824b;
            if (i5 != i6) {
                i3 += i5 - i6;
                i4++;
                uVar = uVar.f22828f;
            } else {
                throw new AssertionError("s.limit == s.pos");
            }
        }
        this.f22832e = new byte[i4];
        this.f22833f = new int[i4 * 2];
        Segment uVar2 = fVar.f22790a;
        int i7 = 0;
        while (i2 < i) {
            byte[][] bArr = this.f22832e;
            bArr[i7] = uVar2.f22823a;
            int i8 = uVar2.f22825c;
            int i9 = uVar2.f22824b;
            int i10 = (i8 - i9) + i2;
            i2 = i10 > i ? i : i10;
            int[] iArr = this.f22833f;
            iArr[i7] = i2;
            iArr[bArr.length + i7] = i9;
            uVar2.f22826d = true;
            i7++;
            uVar2 = uVar2.f22828f;
        }
    }

    private Object writeReplace() {
        return m2044v();
    }

    @Override // tencent.p704vt.ByteString
    /* renamed from: a */
    public String mo2056a() {
        return m2044v().mo2056a();
    }

    @Override // tencent.p704vt.ByteString
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ByteString) {
            ByteString iVar = (ByteString) obj;
            if (iVar.mo2051o() == mo2051o() && mo2053m(0, iVar, 0, mo2051o())) {
                return true;
            }
        }
        return false;
    }

    @Override // tencent.p704vt.ByteString
    public int hashCode() {
        int i = this.f22794a;
        if (i != 0) {
            return i;
        }
        int length = this.f22832e.length;
        int i2 = 0;
        int i3 = 1;
        int i4 = 0;
        while (i2 < length) {
            byte[] bArr = this.f22832e[i2];
            int[] iArr = this.f22833f;
            int i5 = iArr[length + i2];
            int i6 = iArr[i2];
            int i7 = (i6 - i4) + i5;
            while (i5 < i7) {
                i3 = (i3 * 31) + bArr[i5];
                i5++;
            }
            i2++;
            i4 = i6;
        }
        this.f22794a = i3;
        return i3;
    }

    @Override // tencent.p704vt.ByteString
    /* renamed from: j */
    public byte mo2055j(int i) {
        C5965a0.m2142b(this.f22833f[this.f22832e.length - 1], i, 1L);
        int u = m2045u(i);
        int i2 = u == 0 ? 0 : this.f22833f[u - 1];
        int[] iArr = this.f22833f;
        byte[][] bArr = this.f22832e;
        return bArr[u][(i - i2) + iArr[bArr.length + u]];
    }

    @Override // tencent.p704vt.ByteString
    /* renamed from: k */
    public String mo2054k() {
        return m2044v().mo2054k();
    }

    @Override // tencent.p704vt.ByteString
    /* renamed from: m */
    public boolean mo2053m(int i, ByteString iVar, int i2, int i3) {
        int i4;
        if (i < 0 || i > mo2051o() - i3) {
            return false;
        }
        int u = m2045u(i);
        while (i3 > 0) {
            if (u == 0) {
                i4 = 0;
            } else {
                i4 = this.f22833f[u - 1];
            }
            int min = Math.min(i3, ((this.f22833f[u] - i4) + i4) - i);
            int[] iArr = this.f22833f;
            byte[][] bArr = this.f22832e;
            if (!iVar.mo2052n(i2, bArr[u], (i - i4) + iArr[bArr.length + u], min)) {
                return false;
            }
            i += min;
            i2 += min;
            i3 -= min;
            u++;
        }
        return true;
    }

    @Override // tencent.p704vt.ByteString
    /* renamed from: n */
    public boolean mo2052n(int i, byte[] bArr, int i2, int i3) {
        int i4;
        if (i < 0 || i > mo2051o() - i3 || i2 < 0 || i2 > bArr.length - i3) {
            return false;
        }
        int u = m2045u(i);
        while (i3 > 0) {
            if (u == 0) {
                i4 = 0;
            } else {
                i4 = this.f22833f[u - 1];
            }
            int min = Math.min(i3, ((this.f22833f[u] - i4) + i4) - i);
            int[] iArr = this.f22833f;
            byte[][] bArr2 = this.f22832e;
            if (!C5965a0.m2143a(bArr2[u], (i - i4) + iArr[bArr2.length + u], bArr, i2, min)) {
                return false;
            }
            i += min;
            i2 += min;
            i3 -= min;
            u++;
        }
        return true;
    }

    @Override // tencent.p704vt.ByteString
    /* renamed from: o */
    public int mo2051o() {
        return this.f22833f[this.f22832e.length - 1];
    }

    @Override // tencent.p704vt.ByteString
    /* renamed from: p */
    public ByteString mo2050p(int i, int i2) {
        return m2044v().mo2050p(i, i2);
    }

    @Override // tencent.p704vt.ByteString
    /* renamed from: q */
    public ByteString mo2049q() {
        return m2044v().mo2049q();
    }

    @Override // tencent.p704vt.ByteString
    /* renamed from: r */
    public byte[] mo2048r() {
        int[] iArr = this.f22833f;
        byte[][] bArr = this.f22832e;
        byte[] bArr2 = new byte[iArr[bArr.length - 1]];
        int length = bArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int[] iArr2 = this.f22833f;
            int i3 = iArr2[length + i];
            int i4 = iArr2[i];
            System.arraycopy(this.f22832e[i], i3, bArr2, i2, i4 - i2);
            i++;
            i2 = i4;
        }
        return bArr2;
    }

    @Override // tencent.p704vt.ByteString
    /* renamed from: s */
    public String mo2047s() {
        return m2044v().mo2047s();
    }

    @Override // tencent.p704vt.ByteString
    /* renamed from: t */
    public void mo2046t(C5969f fVar) {
        int length = this.f22832e.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int[] iArr = this.f22833f;
            int i3 = iArr[length + i];
            int i4 = iArr[i];
            Segment uVar = new Segment(this.f22832e[i], i3, (i3 + i4) - i2, true, false);
            Segment uVar2 = fVar.f22790a;
            if (uVar2 == null) {
                uVar.f22829g = uVar;
                uVar.f22828f = uVar;
                fVar.f22790a = uVar;
            } else {
                uVar2.f22829g.m2061b(uVar);
            }
            i++;
            i2 = i4;
        }
        fVar.f22791b += i2;
    }

    @Override // tencent.p704vt.ByteString
    public String toString() {
        return m2044v().toString();
    }

    /* renamed from: u */
    public final int m2045u(int i) {
        int binarySearch = Arrays.binarySearch(this.f22833f, 0, this.f22832e.length, i + 1);
        return binarySearch >= 0 ? binarySearch : ~binarySearch;
    }

    /* renamed from: v */
    public final ByteString m2044v() {
        return new ByteString(mo2048r());
    }
}
