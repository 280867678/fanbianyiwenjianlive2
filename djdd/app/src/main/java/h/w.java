package h;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Arrays;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: SegmentedByteString.java */
/* loaded from: classes.dex */
public final class w extends f {

    /* renamed from: f  reason: collision with root package name */
    final transient byte[][] f12551f;

    /* renamed from: g  reason: collision with root package name */
    final transient int[] f12552g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public w(c cVar, int i2) {
        super(null);
        b0.a(cVar.f12468b, 0L, i2);
        int i3 = 0;
        u uVar = cVar.f12467a;
        int i4 = 0;
        int i5 = 0;
        while (i4 < i2) {
            int i6 = uVar.f12543c;
            int i7 = uVar.f12542b;
            if (i6 != i7) {
                i4 += i6 - i7;
                i5++;
                uVar = uVar.f12546f;
            } else {
                throw new AssertionError("s.limit == s.pos");
            }
        }
        this.f12551f = new byte[i5];
        this.f12552g = new int[i5 * 2];
        u uVar2 = cVar.f12467a;
        int i8 = 0;
        while (i3 < i2) {
            this.f12551f[i8] = uVar2.f12541a;
            i3 += uVar2.f12543c - uVar2.f12542b;
            if (i3 > i2) {
                i3 = i2;
            }
            int[] iArr = this.f12552g;
            iArr[i8] = i3;
            iArr[this.f12551f.length + i8] = uVar2.f12542b;
            uVar2.f12544d = true;
            i8++;
            uVar2 = uVar2.f12546f;
        }
    }

    private f o() {
        return new f(m());
    }

    private Object p() {
        return o();
    }

    @Override // h.f
    public String a(Charset charset) {
        return o().a(charset);
    }

    @Override // h.f
    public String b() {
        return o().b();
    }

    @Override // h.f
    public f c(f fVar) {
        return o().c(fVar);
    }

    @Override // h.f
    public String d() {
        return o().d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // h.f
    public byte[] e() {
        return m();
    }

    @Override // h.f
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (fVar.j() == j() && a(0, fVar, 0, j())) {
                return true;
            }
        }
        return false;
    }

    @Override // h.f
    public f f() {
        return o().f();
    }

    @Override // h.f
    public f g() {
        return o().g();
    }

    @Override // h.f
    public f h() {
        return o().h();
    }

    @Override // h.f
    public int hashCode() {
        int i2 = this.f12481b;
        if (i2 != 0) {
            return i2;
        }
        int length = this.f12551f.length;
        int i3 = 0;
        int i4 = 1;
        int i5 = 0;
        while (i3 < length) {
            byte[] bArr = this.f12551f[i3];
            int[] iArr = this.f12552g;
            int i6 = iArr[length + i3];
            int i7 = iArr[i3];
            int i8 = (i7 - i5) + i6;
            while (i6 < i8) {
                i4 = (i4 * 31) + bArr[i6];
                i6++;
            }
            i3++;
            i5 = i7;
        }
        this.f12481b = i4;
        return i4;
    }

    @Override // h.f
    public int j() {
        return this.f12552g[this.f12551f.length - 1];
    }

    @Override // h.f
    public f k() {
        return o().k();
    }

    @Override // h.f
    public f l() {
        return o().l();
    }

    @Override // h.f
    public byte[] m() {
        int[] iArr = this.f12552g;
        byte[][] bArr = this.f12551f;
        byte[] bArr2 = new byte[iArr[bArr.length - 1]];
        int length = bArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            int[] iArr2 = this.f12552g;
            int i4 = iArr2[length + i2];
            int i5 = iArr2[i2];
            System.arraycopy(this.f12551f[i2], i4, bArr2, i3, i5 - i3);
            i2++;
            i3 = i5;
        }
        return bArr2;
    }

    @Override // h.f
    public String n() {
        return o().n();
    }

    @Override // h.f
    public String toString() {
        return o().toString();
    }

    @Override // h.f
    public f a(int i2, int i3) {
        return o().a(i2, i3);
    }

    @Override // h.f
    public f b(int i2) {
        return o().b(i2);
    }

    @Override // h.f
    public String c() {
        return o().c();
    }

    @Override // h.f
    public f d(f fVar) {
        return o().d(fVar);
    }

    private int c(int i2) {
        int binarySearch = Arrays.binarySearch(this.f12552g, 0, this.f12551f.length, i2 + 1);
        return binarySearch >= 0 ? binarySearch : binarySearch ^ (-1);
    }

    @Override // h.f
    public byte a(int i2) {
        b0.a(this.f12552g[this.f12551f.length - 1], i2, 1L);
        int c2 = c(i2);
        int i3 = c2 == 0 ? 0 : this.f12552g[c2 - 1];
        int[] iArr = this.f12552g;
        byte[][] bArr = this.f12551f;
        return bArr[c2][(i2 - i3) + iArr[bArr.length + c2]];
    }

    @Override // h.f
    public int b(byte[] bArr, int i2) {
        return o().b(bArr, i2);
    }

    @Override // h.f
    public ByteBuffer a() {
        return ByteBuffer.wrap(m()).asReadOnlyBuffer();
    }

    @Override // h.f
    public void a(OutputStream outputStream) throws IOException {
        if (outputStream != null) {
            int length = this.f12551f.length;
            int i2 = 0;
            int i3 = 0;
            while (i2 < length) {
                int[] iArr = this.f12552g;
                int i4 = iArr[length + i2];
                int i5 = iArr[i2];
                outputStream.write(this.f12551f[i2], i4, i5 - i3);
                i2++;
                i3 = i5;
            }
            return;
        }
        throw new IllegalArgumentException("out == null");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // h.f
    public void a(c cVar) {
        int length = this.f12551f.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            int[] iArr = this.f12552g;
            int i4 = iArr[length + i2];
            int i5 = iArr[i2];
            u uVar = new u(this.f12551f[i2], i4, (i4 + i5) - i3, true, false);
            u uVar2 = cVar.f12467a;
            if (uVar2 == null) {
                uVar.f12547g = uVar;
                uVar.f12546f = uVar;
                cVar.f12467a = uVar;
            } else {
                uVar2.f12547g.a(uVar);
            }
            i2++;
            i3 = i5;
        }
        cVar.f12468b += i3;
    }

    @Override // h.f
    public boolean a(int i2, f fVar, int i3, int i4) {
        if (i2 < 0 || i2 > j() - i4) {
            return false;
        }
        int c2 = c(i2);
        while (i4 > 0) {
            int i5 = c2 == 0 ? 0 : this.f12552g[c2 - 1];
            int min = Math.min(i4, ((this.f12552g[c2] - i5) + i5) - i2);
            int[] iArr = this.f12552g;
            byte[][] bArr = this.f12551f;
            if (!fVar.a(i3, bArr[c2], (i2 - i5) + iArr[bArr.length + c2], min)) {
                return false;
            }
            i2 += min;
            i3 += min;
            i4 -= min;
            c2++;
        }
        return true;
    }

    @Override // h.f
    public boolean a(int i2, byte[] bArr, int i3, int i4) {
        if (i2 < 0 || i2 > j() - i4 || i3 < 0 || i3 > bArr.length - i4) {
            return false;
        }
        int c2 = c(i2);
        while (i4 > 0) {
            int i5 = c2 == 0 ? 0 : this.f12552g[c2 - 1];
            int min = Math.min(i4, ((this.f12552g[c2] - i5) + i5) - i2);
            int[] iArr = this.f12552g;
            byte[][] bArr2 = this.f12551f;
            if (!b0.a(bArr2[c2], (i2 - i5) + iArr[bArr2.length + c2], bArr, i3, min)) {
                return false;
            }
            i2 += min;
            i3 += min;
            i4 -= min;
            c2++;
        }
        return true;
    }

    @Override // h.f
    public int a(byte[] bArr, int i2) {
        return o().a(bArr, i2);
    }
}
