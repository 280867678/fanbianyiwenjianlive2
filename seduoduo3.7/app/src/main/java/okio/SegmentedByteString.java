package okio;

import java.util.Arrays;

/* loaded from: classes3.dex */
public final class SegmentedByteString extends ByteString {

    /* renamed from: f */
    public final transient byte[][] f42252f;

    /* renamed from: g */
    public final transient int[] f42253g;

    public SegmentedByteString(Buffer buffer, int i) {
        super(null);
        Util.m2416a(buffer.f42175c, 0L, i);
        int i2 = 0;
        Segment segment = buffer.f42174b;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            int i5 = segment.f42245c;
            int i6 = segment.f42244b;
            if (i5 != i6) {
                i3 += i5 - i6;
                i4++;
                segment = segment.f42248f;
            } else {
                throw new AssertionError("s.limit == s.pos");
            }
        }
        this.f42252f = new byte[i4];
        this.f42253g = new int[i4 * 2];
        Segment segment2 = buffer.f42174b;
        int i7 = 0;
        while (i2 < i) {
            this.f42252f[i7] = segment2.f42243a;
            i2 += segment2.f42245c - segment2.f42244b;
            if (i2 > i) {
                i2 = i;
            }
            int[] iArr = this.f42253g;
            iArr[i7] = i2;
            iArr[this.f42252f.length + i7] = segment2.f42244b;
            segment2.f42246d = true;
            i7++;
            segment2 = segment2.f42248f;
        }
    }

    @Override // okio.ByteString
    /* renamed from: a */
    public ByteString mo2445a(int i, int i2) {
        return m2431q().mo2445a(i, i2);
    }

    /* renamed from: b */
    public final int m2441b(int i) {
        int binarySearch = Arrays.binarySearch(this.f42253g, 0, this.f42252f.length, i + 1);
        return binarySearch >= 0 ? binarySearch : ~binarySearch;
    }

    @Override // okio.ByteString
    /* renamed from: c */
    public String mo2440c() {
        return m2431q().mo2440c();
    }

    @Override // okio.ByteString
    /* renamed from: d */
    public String mo2439d() {
        return m2431q().mo2439d();
    }

    @Override // okio.ByteString
    /* renamed from: e */
    public ByteString mo2438e() {
        return m2431q().mo2438e();
    }

    @Override // okio.ByteString
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ByteString) {
            ByteString byteString = (ByteString) obj;
            if (byteString.mo2435h() == mo2435h() && mo2444a(0, byteString, 0, mo2435h())) {
                return true;
            }
        }
        return false;
    }

    @Override // okio.ByteString
    /* renamed from: f */
    public ByteString mo2437f() {
        return m2431q().mo2437f();
    }

    @Override // okio.ByteString
    /* renamed from: g */
    public ByteString mo2436g() {
        return m2431q().mo2436g();
    }

    @Override // okio.ByteString
    /* renamed from: h */
    public int mo2435h() {
        return this.f42253g[this.f42252f.length - 1];
    }

    @Override // okio.ByteString
    public int hashCode() {
        int i = this.f42186d;
        if (i != 0) {
            return i;
        }
        int length = this.f42252f.length;
        int i2 = 0;
        int i3 = 1;
        int i4 = 0;
        while (i2 < length) {
            byte[] bArr = this.f42252f[i2];
            int[] iArr = this.f42253g;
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
        this.f42186d = i3;
        return i3;
    }

    @Override // okio.ByteString
    /* renamed from: i */
    public ByteString mo2434i() {
        return m2431q().mo2434i();
    }

    @Override // okio.ByteString
    /* renamed from: j */
    public byte[] mo2433j() {
        int[] iArr = this.f42253g;
        byte[][] bArr = this.f42252f;
        byte[] bArr2 = new byte[iArr[bArr.length - 1]];
        int length = bArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int[] iArr2 = this.f42253g;
            int i3 = iArr2[length + i];
            int i4 = iArr2[i];
            System.arraycopy(this.f42252f[i], i3, bArr2, i2, i4 - i2);
            i++;
            i2 = i4;
        }
        return bArr2;
    }

    @Override // okio.ByteString
    /* renamed from: p */
    public String mo2432p() {
        return m2431q().mo2432p();
    }

    /* renamed from: q */
    public final ByteString m2431q() {
        return new ByteString(mo2433j());
    }

    @Override // okio.ByteString
    public String toString() {
        return m2431q().toString();
    }

    @Override // okio.ByteString
    /* renamed from: a */
    public byte mo2446a(int i) {
        Util.m2416a(this.f42253g[this.f42252f.length - 1], i, 1L);
        int b = m2441b(i);
        int i2 = b == 0 ? 0 : this.f42253g[b - 1];
        int[] iArr = this.f42253g;
        byte[][] bArr = this.f42252f;
        return bArr[b][(i - i2) + iArr[bArr.length + b]];
    }

    @Override // okio.ByteString
    /* renamed from: a */
    public void mo2442a(Buffer buffer) {
        int length = this.f42252f.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int[] iArr = this.f42253g;
            int i3 = iArr[length + i];
            int i4 = iArr[i];
            Segment segment = new Segment(this.f42252f[i], i3, (i3 + i4) - i2, true, false);
            Segment segment2 = buffer.f42174b;
            if (segment2 == null) {
                segment.f42249g = segment;
                segment.f42248f = segment;
                buffer.f42174b = segment;
            } else {
                segment2.f42249g.m2453a(segment);
            }
            i++;
            i2 = i4;
        }
        buffer.f42175c += i2;
    }

    @Override // okio.ByteString
    /* renamed from: a */
    public boolean mo2444a(int i, ByteString byteString, int i2, int i3) {
        if (i < 0 || i > mo2435h() - i3) {
            return false;
        }
        int b = m2441b(i);
        while (i3 > 0) {
            int i4 = b == 0 ? 0 : this.f42253g[b - 1];
            int min = Math.min(i3, ((this.f42253g[b] - i4) + i4) - i);
            int[] iArr = this.f42253g;
            byte[][] bArr = this.f42252f;
            if (!byteString.mo2443a(i2, bArr[b], (i - i4) + iArr[bArr.length + b], min)) {
                return false;
            }
            i += min;
            i2 += min;
            i3 -= min;
            b++;
        }
        return true;
    }

    @Override // okio.ByteString
    /* renamed from: a */
    public boolean mo2443a(int i, byte[] bArr, int i2, int i3) {
        if (i < 0 || i > mo2435h() - i3 || i2 < 0 || i2 > bArr.length - i3) {
            return false;
        }
        int b = m2441b(i);
        while (i3 > 0) {
            int i4 = b == 0 ? 0 : this.f42253g[b - 1];
            int min = Math.min(i3, ((this.f42253g[b] - i4) + i4) - i);
            int[] iArr = this.f42253g;
            byte[][] bArr2 = this.f42252f;
            if (!Util.m2413a(bArr2[b], (i - i4) + iArr[bArr2.length + b], bArr, i2, min)) {
                return false;
            }
            i += min;
            i2 += min;
            i3 -= min;
            b++;
        }
        return true;
    }
}
