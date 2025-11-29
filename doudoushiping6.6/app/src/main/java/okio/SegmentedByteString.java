package okio;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Arrays;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public final class SegmentedByteString extends ByteString {
    final transient int[] directory;
    final transient byte[][] segments;

    /* JADX INFO: Access modifiers changed from: package-private */
    public SegmentedByteString(C20173c cVar, int i) {
        super(null);
        C20208z.m7300a(cVar.f62393c, 0L, i);
        int i2 = 0;
        C20201t tVar = cVar.f62392b;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            if (tVar.f62464e != tVar.f62463d) {
                i3 += tVar.f62464e - tVar.f62463d;
                i4++;
                tVar = tVar.f62467h;
            } else {
                throw new AssertionError("s.limit == s.pos");
            }
        }
        this.segments = new byte[i4];
        this.directory = new int[i4 * 2];
        C20201t tVar2 = cVar.f62392b;
        int i5 = 0;
        while (i2 < i) {
            this.segments[i5] = tVar2.f62462c;
            i2 += tVar2.f62464e - tVar2.f62463d;
            if (i2 > i) {
                i2 = i;
            }
            int[] iArr = this.directory;
            iArr[i5] = i2;
            iArr[this.segments.length + i5] = tVar2.f62463d;
            tVar2.f62465f = true;
            i5++;
            tVar2 = tVar2.f62467h;
        }
    }

    @Override // okio.ByteString
    public String utf8() {
        return m7511a().utf8();
    }

    @Override // okio.ByteString
    public String string(Charset charset) {
        return m7511a().string(charset);
    }

    @Override // okio.ByteString
    public String base64() {
        return m7511a().base64();
    }

    @Override // okio.ByteString
    public String hex() {
        return m7511a().hex();
    }

    @Override // okio.ByteString
    public ByteString toAsciiLowercase() {
        return m7511a().toAsciiLowercase();
    }

    @Override // okio.ByteString
    public ByteString toAsciiUppercase() {
        return m7511a().toAsciiUppercase();
    }

    @Override // okio.ByteString
    public ByteString md5() {
        return m7511a().md5();
    }

    @Override // okio.ByteString
    public ByteString sha1() {
        return m7511a().sha1();
    }

    @Override // okio.ByteString
    public ByteString sha256() {
        return m7511a().sha256();
    }

    @Override // okio.ByteString
    public ByteString hmacSha1(ByteString byteString) {
        return m7511a().hmacSha1(byteString);
    }

    @Override // okio.ByteString
    public ByteString hmacSha256(ByteString byteString) {
        return m7511a().hmacSha256(byteString);
    }

    @Override // okio.ByteString
    public String base64Url() {
        return m7511a().base64Url();
    }

    @Override // okio.ByteString
    public ByteString substring(int i) {
        return m7511a().substring(i);
    }

    @Override // okio.ByteString
    public ByteString substring(int i, int i2) {
        return m7511a().substring(i, i2);
    }

    @Override // okio.ByteString
    public byte getByte(int i) {
        C20208z.m7300a(this.directory[this.segments.length - 1], i, 1L);
        int a = m7510a(i);
        int i2 = a == 0 ? 0 : this.directory[a - 1];
        int[] iArr = this.directory;
        byte[][] bArr = this.segments;
        return bArr[a][(i - i2) + iArr[bArr.length + a]];
    }

    /* renamed from: a */
    private int m7510a(int i) {
        int binarySearch = Arrays.binarySearch(this.directory, 0, this.segments.length, i + 1);
        return binarySearch >= 0 ? binarySearch : binarySearch ^ (-1);
    }

    @Override // okio.ByteString
    public int size() {
        return this.directory[this.segments.length - 1];
    }

    @Override // okio.ByteString
    public byte[] toByteArray() {
        int[] iArr = this.directory;
        byte[][] bArr = this.segments;
        byte[] bArr2 = new byte[iArr[bArr.length - 1]];
        int length = bArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int[] iArr2 = this.directory;
            int i3 = iArr2[length + i];
            int i4 = iArr2[i];
            System.arraycopy(this.segments[i], i3, bArr2, i2, i4 - i2);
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
            int length = this.segments.length;
            int i = 0;
            int i2 = 0;
            while (i < length) {
                int[] iArr = this.directory;
                int i3 = iArr[length + i];
                int i4 = iArr[i];
                outputStream.write(this.segments[i], i3, i4 - i2);
                i++;
                i2 = i4;
            }
            return;
        }
        throw new IllegalArgumentException("out == null");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // okio.ByteString
    public void write(C20173c cVar) {
        int length = this.segments.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int[] iArr = this.directory;
            int i3 = iArr[length + i];
            int i4 = iArr[i];
            C20201t tVar = new C20201t(this.segments[i], i3, (i3 + i4) - i2, true, false);
            if (cVar.f62392b == null) {
                tVar.f62468i = tVar;
                tVar.f62467h = tVar;
                cVar.f62392b = tVar;
            } else {
                cVar.f62392b.f62468i.m7321a(tVar);
            }
            i++;
            i2 = i4;
        }
        cVar.f62393c += i2;
    }

    @Override // okio.ByteString
    public boolean rangeEquals(int i, ByteString byteString, int i2, int i3) {
        if (i < 0 || i > size() - i3) {
            return false;
        }
        int a = m7510a(i);
        while (i3 > 0) {
            int i4 = a == 0 ? 0 : this.directory[a - 1];
            int min = Math.min(i3, ((this.directory[a] - i4) + i4) - i);
            int[] iArr = this.directory;
            byte[][] bArr = this.segments;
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
        int a = m7510a(i);
        while (i3 > 0) {
            int i4 = a == 0 ? 0 : this.directory[a - 1];
            int min = Math.min(i3, ((this.directory[a] - i4) + i4) - i);
            int[] iArr = this.directory;
            byte[][] bArr2 = this.segments;
            if (!C20208z.m7297a(bArr2[a], (i - i4) + iArr[bArr2.length + a], bArr, i2, min)) {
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
        return m7511a().indexOf(bArr, i);
    }

    @Override // okio.ByteString
    public int lastIndexOf(byte[] bArr, int i) {
        return m7511a().lastIndexOf(bArr, i);
    }

    /* renamed from: a */
    private ByteString m7511a() {
        return new ByteString(toByteArray());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // okio.ByteString
    public byte[] internalArray() {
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
        int i = this.hashCode;
        if (i != 0) {
            return i;
        }
        int length = this.segments.length;
        int i2 = 0;
        int i3 = 1;
        int i4 = 0;
        while (i2 < length) {
            byte[] bArr = this.segments[i2];
            int[] iArr = this.directory;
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
        this.hashCode = i3;
        return i3;
    }

    @Override // okio.ByteString
    public String toString() {
        return m7511a().toString();
    }

    private Object writeReplace() {
        return m7511a();
    }
}
