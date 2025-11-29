package okio;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Arrays;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: SegmentedByteString.java */
/* loaded from: classes2.dex */
public final class v extends ByteString {
    final transient byte[][] r0;
    final transient int[] s0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public v(c cVar, int i) {
        super(null);
        a0.a(cVar.p0, 0L, i);
        int i2 = 0;
        t tVar = cVar.o0;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            int i5 = tVar.f10585c;
            int i6 = tVar.f10584b;
            if (i5 != i6) {
                i3 += i5 - i6;
                i4++;
                tVar = tVar.f;
            } else {
                throw new AssertionError("s.limit == s.pos");
            }
        }
        this.r0 = new byte[i4];
        this.s0 = new int[i4 * 2];
        t tVar2 = cVar.o0;
        int i7 = 0;
        while (i2 < i) {
            this.r0[i7] = tVar2.f10583a;
            i2 += tVar2.f10585c - tVar2.f10584b;
            if (i2 > i) {
                i2 = i;
            }
            int[] iArr = this.s0;
            iArr[i7] = i2;
            iArr[this.r0.length + i7] = tVar2.f10584b;
            tVar2.f10586d = true;
            i7++;
            tVar2 = tVar2.f;
        }
    }

    private int a(int i) {
        int binarySearch = Arrays.binarySearch(this.s0, 0, this.r0.length, i + 1);
        return binarySearch >= 0 ? binarySearch : ~binarySearch;
    }

    private ByteString b() {
        return new ByteString(toByteArray());
    }

    private Object writeReplace() {
        return b();
    }

    @Override // okio.ByteString
    public ByteBuffer asByteBuffer() {
        return ByteBuffer.wrap(toByteArray()).asReadOnlyBuffer();
    }

    @Override // okio.ByteString
    public String base64() {
        return b().base64();
    }

    @Override // okio.ByteString
    public String base64Url() {
        return b().base64Url();
    }

    @Override // okio.ByteString
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ByteString) {
            ByteString byteString = (ByteString) obj;
            if (byteString.size() == size() && rangeEquals(0, byteString, 0, size())) {
                return true;
            }
        }
        return false;
    }

    @Override // okio.ByteString
    public byte getByte(int i) {
        a0.a(this.s0[this.r0.length - 1], i, 1L);
        int a2 = a(i);
        int i2 = a2 == 0 ? 0 : this.s0[a2 - 1];
        int[] iArr = this.s0;
        byte[][] bArr = this.r0;
        return bArr[a2][(i - i2) + iArr[bArr.length + a2]];
    }

    @Override // okio.ByteString
    public int hashCode() {
        int i = this.o0;
        if (i != 0) {
            return i;
        }
        int length = this.r0.length;
        int i2 = 0;
        int i3 = 1;
        int i4 = 0;
        while (i2 < length) {
            byte[] bArr = this.r0[i2];
            int[] iArr = this.s0;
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
        this.o0 = i3;
        return i3;
    }

    @Override // okio.ByteString
    public String hex() {
        return b().hex();
    }

    @Override // okio.ByteString
    public ByteString hmacSha1(ByteString byteString) {
        return b().hmacSha1(byteString);
    }

    @Override // okio.ByteString
    public ByteString hmacSha256(ByteString byteString) {
        return b().hmacSha256(byteString);
    }

    @Override // okio.ByteString
    public int indexOf(byte[] bArr, int i) {
        return b().indexOf(bArr, i);
    }

    @Override // okio.ByteString
    public int lastIndexOf(byte[] bArr, int i) {
        return b().lastIndexOf(bArr, i);
    }

    @Override // okio.ByteString
    public ByteString md5() {
        return b().md5();
    }

    @Override // okio.ByteString
    public boolean rangeEquals(int i, ByteString byteString, int i2, int i3) {
        if (i < 0 || i > size() - i3) {
            return false;
        }
        int a2 = a(i);
        while (i3 > 0) {
            int i4 = a2 == 0 ? 0 : this.s0[a2 - 1];
            int min = Math.min(i3, ((this.s0[a2] - i4) + i4) - i);
            int[] iArr = this.s0;
            byte[][] bArr = this.r0;
            if (!byteString.rangeEquals(i2, bArr[a2], (i - i4) + iArr[bArr.length + a2], min)) {
                return false;
            }
            i += min;
            i2 += min;
            i3 -= min;
            a2++;
        }
        return true;
    }

    @Override // okio.ByteString
    public ByteString sha1() {
        return b().sha1();
    }

    @Override // okio.ByteString
    public ByteString sha256() {
        return b().sha256();
    }

    @Override // okio.ByteString
    public int size() {
        return this.s0[this.r0.length - 1];
    }

    @Override // okio.ByteString
    public String string(Charset charset) {
        return b().string(charset);
    }

    @Override // okio.ByteString
    public ByteString substring(int i) {
        return b().substring(i);
    }

    @Override // okio.ByteString
    public ByteString toAsciiLowercase() {
        return b().toAsciiLowercase();
    }

    @Override // okio.ByteString
    public ByteString toAsciiUppercase() {
        return b().toAsciiUppercase();
    }

    @Override // okio.ByteString
    public byte[] toByteArray() {
        int[] iArr = this.s0;
        byte[][] bArr = this.r0;
        byte[] bArr2 = new byte[iArr[bArr.length - 1]];
        int length = bArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int[] iArr2 = this.s0;
            int i3 = iArr2[length + i];
            int i4 = iArr2[i];
            System.arraycopy(this.r0[i], i3, bArr2, i2, i4 - i2);
            i++;
            i2 = i4;
        }
        return bArr2;
    }

    @Override // okio.ByteString
    public String toString() {
        return b().toString();
    }

    @Override // okio.ByteString
    public String utf8() {
        return b().utf8();
    }

    @Override // okio.ByteString
    public void write(OutputStream outputStream) throws IOException {
        if (outputStream != null) {
            int length = this.r0.length;
            int i = 0;
            int i2 = 0;
            while (i < length) {
                int[] iArr = this.s0;
                int i3 = iArr[length + i];
                int i4 = iArr[i];
                outputStream.write(this.r0[i], i3, i4 - i2);
                i++;
                i2 = i4;
            }
            return;
        }
        throw new IllegalArgumentException("out == null");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // okio.ByteString
    public void a(c cVar) {
        int length = this.r0.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int[] iArr = this.s0;
            int i3 = iArr[length + i];
            int i4 = iArr[i];
            t tVar = new t(this.r0[i], i3, (i3 + i4) - i2, true, false);
            t tVar2 = cVar.o0;
            if (tVar2 == null) {
                tVar.g = tVar;
                tVar.f = tVar;
                cVar.o0 = tVar;
            } else {
                tVar2.g.a(tVar);
            }
            i++;
            i2 = i4;
        }
        cVar.p0 += i2;
    }

    @Override // okio.ByteString
    public ByteString substring(int i, int i2) {
        return b().substring(i, i2);
    }

    @Override // okio.ByteString
    public boolean rangeEquals(int i, byte[] bArr, int i2, int i3) {
        if (i < 0 || i > size() - i3 || i2 < 0 || i2 > bArr.length - i3) {
            return false;
        }
        int a2 = a(i);
        while (i3 > 0) {
            int i4 = a2 == 0 ? 0 : this.s0[a2 - 1];
            int min = Math.min(i3, ((this.s0[a2] - i4) + i4) - i);
            int[] iArr = this.s0;
            byte[][] bArr2 = this.r0;
            if (!a0.a(bArr2[a2], (i - i4) + iArr[bArr2.length + a2], bArr, i2, min)) {
                return false;
            }
            i += min;
            i2 += min;
            i3 -= min;
            a2++;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // okio.ByteString
    public byte[] a() {
        return toByteArray();
    }
}
