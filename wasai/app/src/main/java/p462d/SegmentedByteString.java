package p462d;

import java.util.Arrays;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: d.q */
/* loaded from: classes2.dex */
public final class SegmentedByteString extends ByteString {

    /* renamed from: f */
    final transient byte[][] f26267f;

    /* renamed from: g */
    final transient int[] f26268g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public SegmentedByteString(Buffer cVar, int i) {
        super(null);
        C6835u.m173a(cVar.f26227b, 0L, i);
        int i2 = 0;
        Segment oVar = cVar.f26226a;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            if (oVar.f26260c != oVar.f26259b) {
                i3 += oVar.f26260c - oVar.f26259b;
                i4++;
                oVar = oVar.f26263f;
            } else {
                throw new AssertionError("s.limit == s.pos");
            }
        }
        this.f26267f = new byte[i4];
        this.f26268g = new int[i4 * 2];
        Segment oVar2 = cVar.f26226a;
        int i5 = 0;
        while (i2 < i) {
            this.f26267f[i5] = oVar2.f26258a;
            i2 += oVar2.f26260c - oVar2.f26259b;
            if (i2 > i) {
                i2 = i;
            }
            int[] iArr = this.f26268g;
            iArr[i5] = i2;
            iArr[this.f26267f.length + i5] = oVar2.f26259b;
            oVar2.f26261d = true;
            i5++;
            oVar2 = oVar2.f26263f;
        }
    }

    @Override // p462d.ByteString
    /* renamed from: a */
    public String mo199a() {
        return m185i().mo199a();
    }

    @Override // p462d.ByteString
    /* renamed from: b */
    public String mo193b() {
        return m185i().mo193b();
    }

    @Override // p462d.ByteString
    /* renamed from: e */
    public String mo189e() {
        return m185i().mo189e();
    }

    @Override // p462d.ByteString
    /* renamed from: f */
    public ByteString mo188f() {
        return m185i().mo188f();
    }

    @Override // p462d.ByteString
    /* renamed from: c */
    public ByteString mo191c() {
        return m185i().mo191c();
    }

    @Override // p462d.ByteString
    /* renamed from: d */
    public ByteString mo190d() {
        return m185i().mo190d();
    }

    @Override // p462d.ByteString
    /* renamed from: a */
    public ByteString mo197a(int i, int i2) {
        return m185i().mo197a(i, i2);
    }

    @Override // p462d.ByteString
    /* renamed from: a */
    public byte mo198a(int i) {
        C6835u.m173a(this.f26268g[this.f26267f.length - 1], i, 1L);
        int b = m192b(i);
        int i2 = b == 0 ? 0 : this.f26268g[b - 1];
        int[] iArr = this.f26268g;
        byte[][] bArr = this.f26267f;
        return bArr[b][(i - i2) + iArr[bArr.length + b]];
    }

    /* renamed from: b */
    private int m192b(int i) {
        int binarySearch = Arrays.binarySearch(this.f26268g, 0, this.f26267f.length, i + 1);
        return binarySearch >= 0 ? binarySearch : ~binarySearch;
    }

    @Override // p462d.ByteString
    /* renamed from: g */
    public int mo187g() {
        return this.f26268g[this.f26267f.length - 1];
    }

    @Override // p462d.ByteString
    /* renamed from: h */
    public byte[] mo186h() {
        int[] iArr = this.f26268g;
        byte[][] bArr = this.f26267f;
        byte[] bArr2 = new byte[iArr[bArr.length - 1]];
        int length = bArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int[] iArr2 = this.f26268g;
            int i3 = iArr2[length + i];
            int i4 = iArr2[i];
            System.arraycopy(this.f26267f[i], i3, bArr2, i2, i4 - i2);
            i++;
            i2 = i4;
        }
        return bArr2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // p462d.ByteString
    /* renamed from: a */
    public void mo194a(Buffer cVar) {
        int length = this.f26267f.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int[] iArr = this.f26268g;
            int i3 = iArr[length + i];
            int i4 = iArr[i];
            Segment oVar = new Segment(this.f26267f[i], i3, (i3 + i4) - i2);
            if (cVar.f26226a == null) {
                oVar.f26264g = oVar;
                oVar.f26263f = oVar;
                cVar.f26226a = oVar;
            } else {
                cVar.f26226a.f26264g.m204a(oVar);
            }
            i++;
            i2 = i4;
        }
        cVar.f26227b += i2;
    }

    @Override // p462d.ByteString
    /* renamed from: a */
    public boolean mo196a(int i, ByteString fVar, int i2, int i3) {
        if (i < 0 || i > mo187g() - i3) {
            return false;
        }
        int b = m192b(i);
        while (i3 > 0) {
            int i4 = b == 0 ? 0 : this.f26268g[b - 1];
            int min = Math.min(i3, ((this.f26268g[b] - i4) + i4) - i);
            int[] iArr = this.f26268g;
            byte[][] bArr = this.f26267f;
            if (!fVar.mo195a(i2, bArr[b], (i - i4) + iArr[bArr.length + b], min)) {
                return false;
            }
            i += min;
            i2 += min;
            i3 -= min;
            b++;
        }
        return true;
    }

    @Override // p462d.ByteString
    /* renamed from: a */
    public boolean mo195a(int i, byte[] bArr, int i2, int i3) {
        if (i < 0 || i > mo187g() - i3 || i2 < 0 || i2 > bArr.length - i3) {
            return false;
        }
        int b = m192b(i);
        while (i3 > 0) {
            int i4 = b == 0 ? 0 : this.f26268g[b - 1];
            int min = Math.min(i3, ((this.f26268g[b] - i4) + i4) - i);
            int[] iArr = this.f26268g;
            byte[][] bArr2 = this.f26267f;
            if (!C6835u.m170a(bArr2[b], (i - i4) + iArr[bArr2.length + b], bArr, i2, min)) {
                return false;
            }
            i += min;
            i2 += min;
            i3 -= min;
            b++;
        }
        return true;
    }

    /* renamed from: i */
    private ByteString m185i() {
        return new ByteString(mo186h());
    }

    @Override // p462d.ByteString
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ByteString) {
            ByteString fVar = (ByteString) obj;
            if (fVar.mo187g() == mo187g() && mo196a(0, fVar, 0, mo187g())) {
                return true;
            }
        }
        return false;
    }

    @Override // p462d.ByteString
    public int hashCode() {
        int i = this.f26232d;
        if (i != 0) {
            return i;
        }
        int length = this.f26267f.length;
        int i2 = 0;
        int i3 = 1;
        int i4 = 0;
        while (i2 < length) {
            byte[] bArr = this.f26267f[i2];
            int[] iArr = this.f26268g;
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
        this.f26232d = i3;
        return i3;
    }

    @Override // p462d.ByteString
    public String toString() {
        return m185i().toString();
    }
}
