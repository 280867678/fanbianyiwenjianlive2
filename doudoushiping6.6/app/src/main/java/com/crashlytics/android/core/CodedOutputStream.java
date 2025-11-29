package com.crashlytics.android.core;

import com.tencent.tinker.loader.shareutil.ShareElfFile;
import java.io.Flushable;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class CodedOutputStream implements Flushable {

    /* renamed from: a */
    public static final int f12233a = 4096;

    /* renamed from: b */
    public static final int f12234b = 4;

    /* renamed from: c */
    public static final int f12235c = 8;

    /* renamed from: d */
    private final byte[] f12236d;

    /* renamed from: e */
    private final int f12237e;

    /* renamed from: f */
    private int f12238f;

    /* renamed from: g */
    private final OutputStream f12239g;

    /* renamed from: a */
    static int m56686a(int i) {
        if (i > 4096) {
            return 4096;
        }
        return i;
    }

    /* renamed from: b */
    public static int m56668b(double d) {
        return 8;
    }

    /* renamed from: b */
    public static int m56667b(float f) {
        return 4;
    }

    /* renamed from: b */
    public static int m56655b(boolean z) {
        return 1;
    }

    /* renamed from: h */
    public static int m56625h(long j) {
        return 8;
    }

    /* renamed from: i */
    public static int m56624i(int i) {
        return 4;
    }

    /* renamed from: i */
    public static int m56621i(long j) {
        return 8;
    }

    /* renamed from: l */
    public static int m56613l(int i) {
        return 4;
    }

    /* renamed from: l */
    public static int m56611l(long j) {
        if (((-128) & j) == 0) {
            return 1;
        }
        if (((-16384) & j) == 0) {
            return 2;
        }
        if (((-2097152) & j) == 0) {
            return 3;
        }
        if (((-268435456) & j) == 0) {
            return 4;
        }
        if (((-34359738368L) & j) == 0) {
            return 5;
        }
        if (((-4398046511104L) & j) == 0) {
            return 6;
        }
        if (((-562949953421312L) & j) == 0) {
            return 7;
        }
        if (((-72057594037927936L) & j) == 0) {
            return 8;
        }
        return (j & Long.MIN_VALUE) == 0 ? 9 : 10;
    }

    /* renamed from: n */
    public static long m56606n(long j) {
        return (j >> 63) ^ (j << 1);
    }

    /* renamed from: q */
    public static int m56603q(int i) {
        if ((i & (-128)) == 0) {
            return 1;
        }
        if ((i & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i) == 0) {
            return 3;
        }
        return (i & ShareElfFile.SectionHeader.SHF_MASKPROC) == 0 ? 4 : 5;
    }

    /* renamed from: s */
    public static int m56601s(int i) {
        return (i >> 31) ^ (i << 1);
    }

    private CodedOutputStream(byte[] bArr, int i, int i2) {
        this.f12239g = null;
        this.f12236d = bArr;
        this.f12238f = i;
        this.f12237e = i + i2;
    }

    private CodedOutputStream(OutputStream outputStream, byte[] bArr) {
        this.f12239g = outputStream;
        this.f12236d = bArr;
        this.f12238f = 0;
        this.f12237e = bArr.length;
    }

    /* renamed from: a */
    public static CodedOutputStream m56675a(OutputStream outputStream) {
        return m56674a(outputStream, 4096);
    }

    /* renamed from: a */
    public static CodedOutputStream m56674a(OutputStream outputStream, int i) {
        return new CodedOutputStream(outputStream, new byte[i]);
    }

    /* renamed from: a */
    public static CodedOutputStream m56671a(byte[] bArr) {
        return m56670a(bArr, 0, bArr.length);
    }

    /* renamed from: a */
    public static CodedOutputStream m56670a(byte[] bArr, int i, int i2) {
        return new CodedOutputStream(bArr, i, i2);
    }

    /* renamed from: a */
    public void m56685a(int i, double d) throws IOException {
        m56609m(i, 1);
        m56688a(d);
    }

    /* renamed from: a */
    public void m56684a(int i, float f) throws IOException {
        m56609m(i, 5);
        m56687a(f);
    }

    /* renamed from: a */
    public void m56682a(int i, long j) throws IOException {
        m56609m(i, 0);
        m56678a(j);
    }

    /* renamed from: b */
    public void m56662b(int i, long j) throws IOException {
        m56609m(i, 0);
        m56658b(j);
    }

    /* renamed from: a */
    public void m56683a(int i, int i2) throws IOException {
        m56609m(i, 0);
        m56666b(i2);
    }

    /* renamed from: c */
    public void m56649c(int i, long j) throws IOException {
        m56609m(i, 1);
        m56647c(j);
    }

    /* renamed from: b */
    public void m56663b(int i, int i2) throws IOException {
        m56609m(i, 5);
        m56651c(i2);
    }

    /* renamed from: a */
    public void m56679a(int i, boolean z) throws IOException {
        m56609m(i, 0);
        m56672a(z);
    }

    /* renamed from: a */
    public void m56680a(int i, String str) throws IOException {
        m56609m(i, 2);
        m56673a(str);
    }

    /* renamed from: a */
    public void m56681a(int i, C4227e eVar) throws IOException {
        m56609m(i, 2);
        m56677a(eVar);
    }

    /* renamed from: c */
    public void m56650c(int i, int i2) throws IOException {
        m56609m(i, 0);
        m56645d(i2);
    }

    /* renamed from: d */
    public void m56644d(int i, int i2) throws IOException {
        m56609m(i, 0);
        m56640e(i2);
    }

    /* renamed from: e */
    public void m56639e(int i, int i2) throws IOException {
        m56609m(i, 5);
        m56636f(i2);
    }

    /* renamed from: d */
    public void m56643d(int i, long j) throws IOException {
        m56609m(i, 1);
        m56641d(j);
    }

    /* renamed from: f */
    public void m56635f(int i, int i2) throws IOException {
        m56609m(i, 0);
        m56632g(i2);
    }

    /* renamed from: e */
    public void m56638e(int i, long j) throws IOException {
        m56609m(i, 0);
        m56637e(j);
    }

    /* renamed from: b */
    public void m56661b(int i, C4227e eVar) throws IOException {
        m56609m(1, 3);
        m56650c(2, i);
        m56681a(3, eVar);
        m56609m(1, 4);
    }

    /* renamed from: a */
    public void m56688a(double d) throws IOException {
        m56608m(Double.doubleToRawLongBits(d));
    }

    /* renamed from: a */
    public void m56687a(float f) throws IOException {
        m56602r(Float.floatToRawIntBits(f));
    }

    /* renamed from: a */
    public void m56678a(long j) throws IOException {
        m56614k(j);
    }

    /* renamed from: b */
    public void m56658b(long j) throws IOException {
        m56614k(j);
    }

    /* renamed from: b */
    public void m56666b(int i) throws IOException {
        if (i >= 0) {
            m56604p(i);
        } else {
            m56614k(i);
        }
    }

    /* renamed from: c */
    public void m56647c(long j) throws IOException {
        m56608m(j);
    }

    /* renamed from: c */
    public void m56651c(int i) throws IOException {
        m56602r(i);
    }

    /* renamed from: a */
    public void m56672a(boolean z) throws IOException {
        m56607n(z ? 1 : 0);
    }

    /* renamed from: a */
    public void m56673a(String str) throws IOException {
        byte[] bytes = str.getBytes("UTF-8");
        m56604p(bytes.length);
        m56654b(bytes);
    }

    /* renamed from: a */
    public void m56677a(C4227e eVar) throws IOException {
        m56604p(eVar.m56488a());
        m56646c(eVar);
    }

    /* renamed from: d */
    public void m56645d(int i) throws IOException {
        m56604p(i);
    }

    /* renamed from: e */
    public void m56640e(int i) throws IOException {
        m56666b(i);
    }

    /* renamed from: f */
    public void m56636f(int i) throws IOException {
        m56602r(i);
    }

    /* renamed from: d */
    public void m56641d(long j) throws IOException {
        m56608m(j);
    }

    /* renamed from: g */
    public void m56632g(int i) throws IOException {
        m56604p(m56601s(i));
    }

    /* renamed from: e */
    public void m56637e(long j) throws IOException {
        m56614k(m56606n(j));
    }

    /* renamed from: b */
    public static int m56665b(int i, double d) {
        return m56605o(i) + m56668b(d);
    }

    /* renamed from: b */
    public static int m56664b(int i, float f) {
        return m56605o(i) + m56667b(f);
    }

    /* renamed from: f */
    public static int m56634f(int i, long j) {
        return m56605o(i) + m56633f(j);
    }

    /* renamed from: g */
    public static int m56630g(int i, long j) {
        return m56605o(i) + m56629g(j);
    }

    /* renamed from: g */
    public static int m56631g(int i, int i2) {
        return m56605o(i) + m56628h(i2);
    }

    /* renamed from: h */
    public static int m56626h(int i, long j) {
        return m56605o(i) + m56625h(j);
    }

    /* renamed from: h */
    public static int m56627h(int i, int i2) {
        return m56605o(i) + m56624i(i2);
    }

    /* renamed from: b */
    public static int m56659b(int i, boolean z) {
        return m56605o(i) + m56655b(z);
    }

    /* renamed from: b */
    public static int m56660b(int i, String str) {
        return m56605o(i) + m56656b(str);
    }

    /* renamed from: c */
    public static int m56648c(int i, C4227e eVar) {
        return m56605o(i) + m56657b(eVar);
    }

    /* renamed from: i */
    public static int m56623i(int i, int i2) {
        return m56605o(i) + m56620j(i2);
    }

    /* renamed from: j */
    public static int m56619j(int i, int i2) {
        return m56605o(i) + m56616k(i2);
    }

    /* renamed from: k */
    public static int m56615k(int i, int i2) {
        return m56605o(i) + m56613l(i2);
    }

    /* renamed from: i */
    public static int m56622i(int i, long j) {
        return m56605o(i) + m56621i(j);
    }

    /* renamed from: l */
    public static int m56612l(int i, int i2) {
        return m56605o(i) + m56610m(i2);
    }

    /* renamed from: j */
    public static int m56618j(int i, long j) {
        return m56605o(i) + m56617j(j);
    }

    /* renamed from: d */
    public static int m56642d(int i, C4227e eVar) {
        return (m56605o(1) * 2) + m56623i(2, i) + m56648c(3, eVar);
    }

    /* renamed from: f */
    public static int m56633f(long j) {
        return m56611l(j);
    }

    /* renamed from: g */
    public static int m56629g(long j) {
        return m56611l(j);
    }

    /* renamed from: h */
    public static int m56628h(int i) {
        if (i >= 0) {
            return m56603q(i);
        }
        return 10;
    }

    /* renamed from: b */
    public static int m56656b(String str) {
        try {
            byte[] bytes = str.getBytes("UTF-8");
            return m56603q(bytes.length) + bytes.length;
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException("UTF-8 not supported.", e);
        }
    }

    /* renamed from: b */
    public static int m56657b(C4227e eVar) {
        return m56603q(eVar.m56488a()) + eVar.m56488a();
    }

    /* renamed from: j */
    public static int m56620j(int i) {
        return m56603q(i);
    }

    /* renamed from: k */
    public static int m56616k(int i) {
        return m56628h(i);
    }

    /* renamed from: m */
    public static int m56610m(int i) {
        return m56603q(m56601s(i));
    }

    /* renamed from: j */
    public static int m56617j(long j) {
        return m56611l(m56606n(j));
    }

    /* renamed from: c */
    private void m56652c() throws IOException {
        OutputStream outputStream = this.f12239g;
        if (outputStream != null) {
            outputStream.write(this.f12236d, 0, this.f12238f);
            this.f12238f = 0;
            return;
        }
        throw new OutOfSpaceException();
    }

    @Override // java.io.Flushable
    public void flush() throws IOException {
        if (this.f12239g != null) {
            m56652c();
        }
    }

    /* renamed from: a */
    public int m56690a() {
        if (this.f12239g == null) {
            return this.f12237e - this.f12238f;
        }
        throw new UnsupportedOperationException("spaceLeft() can only be called on CodedOutputStreams that are writing to a flat array.");
    }

    /* renamed from: b */
    public void m56669b() {
        if (m56690a() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static class OutOfSpaceException extends IOException {
        private static final long serialVersionUID = -6947486886997889499L;

        OutOfSpaceException() {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.");
        }
    }

    /* renamed from: a */
    public void m56689a(byte b) throws IOException {
        if (this.f12238f == this.f12237e) {
            m56652c();
        }
        byte[] bArr = this.f12236d;
        int i = this.f12238f;
        this.f12238f = i + 1;
        bArr[i] = b;
    }

    /* renamed from: n */
    public void m56607n(int i) throws IOException {
        m56689a((byte) i);
    }

    /* renamed from: c */
    public void m56646c(C4227e eVar) throws IOException {
        m56676a(eVar, 0, eVar.m56488a());
    }

    /* renamed from: b */
    public void m56654b(byte[] bArr) throws IOException {
        m56653b(bArr, 0, bArr.length);
    }

    /* renamed from: b */
    public void m56653b(byte[] bArr, int i, int i2) throws IOException {
        int i3 = this.f12237e;
        int i4 = this.f12238f;
        if (i3 - i4 >= i2) {
            System.arraycopy(bArr, i, this.f12236d, i4, i2);
            this.f12238f += i2;
            return;
        }
        int i5 = i3 - i4;
        System.arraycopy(bArr, i, this.f12236d, i4, i5);
        int i6 = i + i5;
        int i7 = i2 - i5;
        this.f12238f = this.f12237e;
        m56652c();
        if (i7 <= this.f12237e) {
            System.arraycopy(bArr, i6, this.f12236d, 0, i7);
            this.f12238f = i7;
            return;
        }
        this.f12239g.write(bArr, i6, i7);
    }

    /* renamed from: a */
    public void m56676a(C4227e eVar, int i, int i2) throws IOException {
        int i3 = this.f12237e;
        int i4 = this.f12238f;
        if (i3 - i4 >= i2) {
            eVar.m56478a(this.f12236d, i, i4, i2);
            this.f12238f += i2;
            return;
        }
        int i5 = i3 - i4;
        eVar.m56478a(this.f12236d, i, i4, i5);
        int i6 = i + i5;
        int i7 = i2 - i5;
        this.f12238f = this.f12237e;
        m56652c();
        if (i7 <= this.f12237e) {
            eVar.m56478a(this.f12236d, i6, 0, i7);
            this.f12238f = i7;
            return;
        }
        InputStream f = eVar.m56469f();
        long j = i6;
        if (j == f.skip(j)) {
            while (i7 > 0) {
                int min = Math.min(i7, this.f12237e);
                int read = f.read(this.f12236d, 0, min);
                if (read == min) {
                    this.f12239g.write(this.f12236d, 0, read);
                    i7 -= read;
                } else {
                    throw new IllegalStateException("Read failed.");
                }
            }
            return;
        }
        throw new IllegalStateException("Skip failed.");
    }

    /* renamed from: m */
    public void m56609m(int i, int i2) throws IOException {
        m56604p(WireFormat.m56599a(i, i2));
    }

    /* renamed from: o */
    public static int m56605o(int i) {
        return m56603q(WireFormat.m56599a(i, 0));
    }

    /* renamed from: p */
    public void m56604p(int i) throws IOException {
        while ((i & (-128)) != 0) {
            m56607n((i & 127) | 128);
            i >>>= 7;
        }
        m56607n(i);
    }

    /* renamed from: k */
    public void m56614k(long j) throws IOException {
        while (((-128) & j) != 0) {
            m56607n((((int) j) & 127) | 128);
            j >>>= 7;
        }
        m56607n((int) j);
    }

    /* renamed from: r */
    public void m56602r(int i) throws IOException {
        m56607n(i & 255);
        m56607n((i >> 8) & 255);
        m56607n((i >> 16) & 255);
        m56607n((i >> 24) & 255);
    }

    /* renamed from: m */
    public void m56608m(long j) throws IOException {
        m56607n(((int) j) & 255);
        m56607n(((int) (j >> 8)) & 255);
        m56607n(((int) (j >> 16)) & 255);
        m56607n(((int) (j >> 24)) & 255);
        m56607n(((int) (j >> 32)) & 255);
        m56607n(((int) (j >> 40)) & 255);
        m56607n(((int) (j >> 48)) & 255);
        m56607n(((int) (j >> 56)) & 255);
    }
}
