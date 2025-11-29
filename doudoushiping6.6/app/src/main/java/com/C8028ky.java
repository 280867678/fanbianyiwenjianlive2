package com;

import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Arrays;

/* compiled from: ۢۖۢۖۖۢۢۢۖۢۢۢۖۢۖۖۢۢۖۢۢۢۖۖۖۢۖۖۢۢ */
/* renamed from: com.ky */
/* loaded from: classes6.dex */
public final class C8028ky extends C3492bg {
    public final transient int[] directory;
    public final transient byte[][] segments;

    public C8028ky(C13445tf tfVar, int i) {
        super(null);
        C8514nA.m42203a(tfVar.f47023b, 0L, i);
        C7957jg jgVar = tfVar.f47022a;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            int i5 = jgVar.f26008c;
            int i6 = jgVar.f26007b;
            if (i5 != i6) {
                i3 += i5 - i6;
                i4++;
                jgVar = jgVar.f26011f;
            } else {
                throw new AssertionError("s.limit == s.pos");
            }
        }
        this.segments = new byte[i4];
        this.directory = new int[i4 * 2];
        C7957jg jgVar2 = tfVar.f47022a;
        int i7 = 0;
        while (i2 < i) {
            this.segments[i7] = jgVar2.f26006a;
            int i8 = (jgVar2.f26008c - jgVar2.f26007b) + i2;
            i2 = i8 > i ? i : i8;
            int[] iArr = this.directory;
            iArr[i7] = i2;
            iArr[this.segments.length + i7] = jgVar2.f26007b;
            jgVar2.f26009d = true;
            i7++;
            jgVar2 = jgVar2.f26011f;
        }
    }

    private Object writeReplace() {
        return m43580a();
    }

    /* renamed from: a */
    public final int m43579a(int i) {
        int binarySearch = Arrays.binarySearch(this.directory, 0, this.segments.length, i + 1);
        return binarySearch >= 0 ? binarySearch : binarySearch ^ (-1);
    }

    /* renamed from: a */
    public final C3492bg m43580a() {
        return new C3492bg(toByteArray());
    }

    @Override // com.C3492bg
    public ByteBuffer asByteBuffer() {
        return ByteBuffer.wrap(toByteArray()).asReadOnlyBuffer();
    }

    @Override // com.C3492bg
    public String base64() {
        return m43580a().base64();
    }

    @Override // com.C3492bg
    public String base64Url() {
        return m43580a().base64Url();
    }

    @Override // com.C3492bg
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C3492bg) {
            C3492bg bgVar = (C3492bg) obj;
            if (bgVar.size() == size() && rangeEquals(0, bgVar, 0, size())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.C3492bg
    public byte getByte(int i) {
        C8514nA.m42203a(this.directory[this.segments.length - 1], i, 1L);
        int a = m43579a(i);
        int i2 = a == 0 ? 0 : this.directory[a - 1];
        int[] iArr = this.directory;
        byte[][] bArr = this.segments;
        return bArr[a][(i - i2) + iArr[bArr.length + a]];
    }

    @Override // com.C3492bg
    public int hashCode() {
        int i = this.hashCode;
        if (i != 0) {
            return i;
        }
        int length = this.segments.length;
        int i2 = 0;
        int i3 = 0;
        int i4 = 1;
        while (i2 < length) {
            byte[] bArr = this.segments[i2];
            int[] iArr = this.directory;
            int i5 = iArr[length + i2];
            int i6 = iArr[i2];
            int i7 = (i6 - i3) + i5;
            while (i5 < i7) {
                i4 = (i4 * 31) + bArr[i5];
                i5++;
            }
            i2++;
            i3 = i6;
        }
        this.hashCode = i4;
        return i4;
    }

    @Override // com.C3492bg
    public String hex() {
        return m43580a().hex();
    }

    @Override // com.C3492bg
    public C3492bg hmacSha1(C3492bg bgVar) {
        return m43580a().hmacSha1(bgVar);
    }

    @Override // com.C3492bg
    public C3492bg hmacSha256(C3492bg bgVar) {
        return m43580a().hmacSha256(bgVar);
    }

    @Override // com.C3492bg
    public int indexOf(byte[] bArr, int i) {
        return m43580a().indexOf(bArr, i);
    }

    @Override // com.C3492bg
    public byte[] internalArray() {
        return toByteArray();
    }

    @Override // com.C3492bg
    public int lastIndexOf(byte[] bArr, int i) {
        return m43580a().lastIndexOf(bArr, i);
    }

    @Override // com.C3492bg
    public C3492bg md5() {
        return m43580a().md5();
    }

    @Override // com.C3492bg
    public boolean rangeEquals(int i, C3492bg bgVar, int i2, int i3) {
        if (i < 0 || i > size() - i3) {
            return false;
        }
        int a = m43579a(i);
        while (i3 > 0) {
            int i4 = a == 0 ? 0 : this.directory[a - 1];
            int min = Math.min(i3, ((this.directory[a] - i4) + i4) - i);
            int[] iArr = this.directory;
            byte[][] bArr = this.segments;
            if (!bgVar.rangeEquals(i2, bArr[a], (i - i4) + iArr[bArr.length + a], min)) {
                return false;
            }
            i += min;
            i2 += min;
            i3 -= min;
            a++;
        }
        return true;
    }

    @Override // com.C3492bg
    public boolean rangeEquals(int i, byte[] bArr, int i2, int i3) {
        if (i < 0 || i > size() - i3 || i2 < 0 || i2 > bArr.length - i3) {
            return false;
        }
        int a = m43579a(i);
        while (i3 > 0) {
            int i4 = a == 0 ? 0 : this.directory[a - 1];
            int min = Math.min(i3, ((this.directory[a] - i4) + i4) - i);
            int[] iArr = this.directory;
            byte[][] bArr2 = this.segments;
            if (!C8514nA.m42200a(bArr2[a], (i - i4) + iArr[bArr2.length + a], bArr, i2, min)) {
                return false;
            }
            i += min;
            i2 += min;
            i3 -= min;
            a++;
        }
        return true;
    }

    @Override // com.C3492bg
    public C3492bg sha1() {
        return m43580a().sha1();
    }

    @Override // com.C3492bg
    public C3492bg sha256() {
        return m43580a().sha256();
    }

    @Override // com.C3492bg
    public int size() {
        return this.directory[this.segments.length - 1];
    }

    @Override // com.C3492bg
    public String string(Charset charset) {
        return m43580a().string(charset);
    }

    @Override // com.C3492bg
    public C3492bg substring(int i) {
        return m43580a().substring(i);
    }

    @Override // com.C3492bg
    public C3492bg substring(int i, int i2) {
        return m43580a().substring(i, i2);
    }

    @Override // com.C3492bg
    public C3492bg toAsciiLowercase() {
        return m43580a().toAsciiLowercase();
    }

    @Override // com.C3492bg
    public C3492bg toAsciiUppercase() {
        return m43580a().toAsciiUppercase();
    }

    @Override // com.C3492bg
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

    @Override // com.C3492bg
    public String toString() {
        return m43580a().toString();
    }

    @Override // com.C3492bg
    public String utf8() {
        return m43580a().utf8();
    }

    @Override // com.C3492bg
    public void write(C13445tf tfVar) {
        int length = this.segments.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int[] iArr = this.directory;
            int i3 = iArr[length + i];
            int i4 = iArr[i];
            C7957jg jgVar = new C7957jg(this.segments[i], i3, (i3 + i4) - i2);
            C7957jg jgVar2 = tfVar.f47022a;
            if (jgVar2 == null) {
                jgVar.f26012g = jgVar;
                jgVar.f26011f = jgVar;
                tfVar.f47022a = jgVar;
            } else {
                jgVar2.f26012g.m43706a(jgVar);
            }
            i++;
            i2 = i4;
        }
        tfVar.f47023b += i2;
    }

    @Override // com.C3492bg
    public void write(OutputStream outputStream) {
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
}
