package okio;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Arrays;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: okio.v */
/* loaded from: classes2.dex */
public final class SegmentedByteString extends ByteString {

    /* renamed from: d */
    final transient byte[][] f34005d;

    /* renamed from: e */
    final transient int[] f34006e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public SegmentedByteString(C6525c cVar, int i) {
        super(null);
        C6523aa.m811a(cVar.f33925c, 0L, i);
        int i2 = 0;
        C6538t tVar = cVar.f33924b;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            if (tVar.f33997e != tVar.f33996d) {
                i3 += tVar.f33997e - tVar.f33996d;
                i4++;
                tVar = tVar.f34000h;
            } else {
                throw new AssertionError("s.limit == s.pos");
            }
        }
        this.f34005d = new byte[i4];
        this.f34006e = new int[i4 * 2];
        C6538t tVar2 = cVar.f33924b;
        int i5 = 0;
        while (i2 < i) {
            this.f34005d[i5] = tVar2.f33995c;
            i2 += tVar2.f33997e - tVar2.f33996d;
            if (i2 > i) {
                i2 = i;
            }
            int[] iArr = this.f34006e;
            iArr[i5] = i2;
            iArr[this.f34005d.length + i5] = tVar2.f33996d;
            tVar2.f33998f = true;
            i5++;
            tVar2 = tVar2.f34000h;
        }
    }

    @Override // okio.ByteString
    public String utf8() {
        return m617b().utf8();
    }

    @Override // okio.ByteString
    public String string(Charset charset) {
        return m617b().string(charset);
    }

    @Override // okio.ByteString
    public String base64() {
        return m617b().base64();
    }

    @Override // okio.ByteString
    public String hex() {
        return m617b().hex();
    }

    @Override // okio.ByteString
    public ByteString toAsciiLowercase() {
        return m617b().toAsciiLowercase();
    }

    @Override // okio.ByteString
    public ByteString toAsciiUppercase() {
        return m617b().toAsciiUppercase();
    }

    @Override // okio.ByteString
    public ByteString md5() {
        return m617b().md5();
    }

    @Override // okio.ByteString
    public ByteString sha1() {
        return m617b().sha1();
    }

    @Override // okio.ByteString
    public ByteString sha256() {
        return m617b().sha256();
    }

    @Override // okio.ByteString
    public ByteString hmacSha1(ByteString byteString) {
        return m617b().hmacSha1(byteString);
    }

    @Override // okio.ByteString
    public ByteString hmacSha256(ByteString byteString) {
        return m617b().hmacSha256(byteString);
    }

    @Override // okio.ByteString
    public String base64Url() {
        return m617b().base64Url();
    }

    @Override // okio.ByteString
    public ByteString substring(int i) {
        return m617b().substring(i);
    }

    @Override // okio.ByteString
    public ByteString substring(int i, int i2) {
        return m617b().substring(i, i2);
    }

    @Override // okio.ByteString
    public byte getByte(int i) {
        C6523aa.m811a(this.f34006e[this.f34005d.length - 1], i, 1L);
        int a = m619a(i);
        int i2 = a == 0 ? 0 : this.f34006e[a - 1];
        int[] iArr = this.f34006e;
        byte[][] bArr = this.f34005d;
        return bArr[a][(i - i2) + iArr[bArr.length + a]];
    }

    /* renamed from: a */
    private int m619a(int i) {
        int binarySearch = Arrays.binarySearch(this.f34006e, 0, this.f34005d.length, i + 1);
        return binarySearch >= 0 ? binarySearch : ~binarySearch;
    }

    @Override // okio.ByteString
    public int size() {
        return this.f34006e[this.f34005d.length - 1];
    }

    @Override // okio.ByteString
    public byte[] toByteArray() {
        int[] iArr = this.f34006e;
        byte[][] bArr = this.f34005d;
        byte[] bArr2 = new byte[iArr[bArr.length - 1]];
        int length = bArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int[] iArr2 = this.f34006e;
            int i3 = iArr2[length + i];
            int i4 = iArr2[i];
            System.arraycopy(this.f34005d[i], i3, bArr2, i2, i4 - i2);
            i++;
            i2 = i4;
        }
        return bArr2;
    }

    @Override // okio.ByteString
    public ByteBuffer asByteBuffer() {
        return ByteBuffer.wrap(toByteArray()).asReadOnlyBuffer();
    }

    @Override // okio.ByteString
    public void write(OutputStream outputStream) throws IOException {
        if (outputStream != null) {
            int length = this.f34005d.length;
            int i = 0;
            int i2 = 0;
            while (i < length) {
                int[] iArr = this.f34006e;
                int i3 = iArr[length + i];
                int i4 = iArr[i];
                outputStream.write(this.f34005d[i], i3, i4 - i2);
                i++;
                i2 = i4;
            }
            return;
        }
        throw new IllegalArgumentException("out == null");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // okio.ByteString
    /* renamed from: a */
    public void mo618a(C6525c cVar) {
        int length = this.f34005d.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int[] iArr = this.f34006e;
            int i3 = iArr[length + i];
            int i4 = iArr[i];
            C6538t tVar = new C6538t(this.f34005d[i], i3, (i3 + i4) - i2, true, false);
            if (cVar.f33924b == null) {
                tVar.f34001i = tVar;
                tVar.f34000h = tVar;
                cVar.f33924b = tVar;
            } else {
                cVar.f33924b.f34001i.m627a(tVar);
            }
            i++;
            i2 = i4;
        }
        cVar.f33925c += i2;
    }

    @Override // okio.ByteString
    public boolean rangeEquals(int i, ByteString byteString, int i2, int i3) {
        if (i < 0 || i > size() - i3) {
            return false;
        }
        int a = m619a(i);
        while (i3 > 0) {
            int i4 = a == 0 ? 0 : this.f34006e[a - 1];
            int min = Math.min(i3, ((this.f34006e[a] - i4) + i4) - i);
            int[] iArr = this.f34006e;
            byte[][] bArr = this.f34005d;
            if (!byteString.rangeEquals(i2, bArr[a], (i - i4) + iArr[bArr.length + a], min)) {
                return false;
            }
            i += min;
            i2 += min;
            i3 -= min;
            a++;
        }
        return true;
    }

    @Override // okio.ByteString
    public boolean rangeEquals(int i, byte[] bArr, int i2, int i3) {
        if (i < 0 || i > size() - i3 || i2 < 0 || i2 > bArr.length - i3) {
            return false;
        }
        int a = m619a(i);
        while (i3 > 0) {
            int i4 = a == 0 ? 0 : this.f34006e[a - 1];
            int min = Math.min(i3, ((this.f34006e[a] - i4) + i4) - i);
            int[] iArr = this.f34006e;
            byte[][] bArr2 = this.f34005d;
            if (!C6523aa.m808a(bArr2[a], (i - i4) + iArr[bArr2.length + a], bArr, i2, min)) {
                return false;
            }
            i += min;
            i2 += min;
            i3 -= min;
            a++;
        }
        return true;
    }

    @Override // okio.ByteString
    public int indexOf(byte[] bArr, int i) {
        return m617b().indexOf(bArr, i);
    }

    @Override // okio.ByteString
    public int lastIndexOf(byte[] bArr, int i) {
        return m617b().lastIndexOf(bArr, i);
    }

    /* renamed from: b */
    private ByteString m617b() {
        return new ByteString(toByteArray());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // okio.ByteString
    /* renamed from: a */
    public byte[] mo620a() {
        return toByteArray();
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
    public int hashCode() {
        int i = this.f33906b;
        if (i != 0) {
            return i;
        }
        int length = this.f34005d.length;
        int i2 = 0;
        int i3 = 1;
        int i4 = 0;
        while (i2 < length) {
            byte[] bArr = this.f34005d[i2];
            int[] iArr = this.f34006e;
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
        this.f33906b = i3;
        return i3;
    }

    @Override // okio.ByteString
    public String toString() {
        return m617b().toString();
    }

    private Object writeReplace() {
        return m617b();
    }
}
