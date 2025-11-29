package org.apache.http.impl.p395io;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CoderResult;
import java.nio.charset.CodingErrorAction;
import org.apache.http.Consts;
import org.apache.http.p396io.BufferInfo;
import org.apache.http.p396io.HttpTransportMetrics;
import org.apache.http.p396io.SessionInputBuffer;
import org.apache.http.params.HttpParams;
import org.apache.http.util.Args;
import org.apache.http.util.ByteArrayBuffer;
import org.apache.http.util.CharArrayBuffer;

@Deprecated
/* renamed from: org.apache.http.impl.io.AbstractSessionInputBuffer */
/* loaded from: classes3.dex */
public abstract class AbstractSessionInputBuffer implements SessionInputBuffer, BufferInfo {

    /* renamed from: a */
    public InputStream f43964a;

    /* renamed from: b */
    public byte[] f43965b;

    /* renamed from: c */
    public ByteArrayBuffer f43966c;

    /* renamed from: d */
    public Charset f43967d;

    /* renamed from: e */
    public boolean f43968e;

    /* renamed from: f */
    public int f43969f;

    /* renamed from: g */
    public int f43970g;

    /* renamed from: h */
    public HttpTransportMetricsImpl f43971h;

    /* renamed from: i */
    public CodingErrorAction f43972i;

    /* renamed from: j */
    public CodingErrorAction f43973j;

    /* renamed from: k */
    public int f43974k;

    /* renamed from: l */
    public int f43975l;

    /* renamed from: m */
    public CharsetDecoder f43976m;

    /* renamed from: n */
    public CharBuffer f43977n;

    /* renamed from: a */
    public void m802a(InputStream inputStream, int i, HttpParams httpParams) {
        Args.m475a(inputStream, "Input stream");
        Args.m478a(i, "Buffer size");
        Args.m475a(httpParams, "HTTP parameters");
        this.f43964a = inputStream;
        this.f43965b = new byte[i];
        this.f43974k = 0;
        this.f43975l = 0;
        this.f43966c = new ByteArrayBuffer(i);
        String str = (String) httpParams.getParameter("http.protocol.element-charset");
        this.f43967d = str != null ? Charset.forName(str) : Consts.f42555b;
        this.f43968e = this.f43967d.equals(Consts.f42555b);
        this.f43976m = null;
        this.f43969f = httpParams.mo614b("http.connection.max-line-length", -1);
        this.f43970g = httpParams.mo614b("http.connection.min-chunk-limit", 512);
        this.f43971h = m797c();
        CodingErrorAction codingErrorAction = (CodingErrorAction) httpParams.getParameter("http.malformed.input.action");
        if (codingErrorAction == null) {
            codingErrorAction = CodingErrorAction.REPORT;
        }
        this.f43972i = codingErrorAction;
        CodingErrorAction codingErrorAction2 = (CodingErrorAction) httpParams.getParameter("http.unmappable.input.action");
        if (codingErrorAction2 == null) {
            codingErrorAction2 = CodingErrorAction.REPORT;
        }
        this.f43973j = codingErrorAction2;
    }

    /* renamed from: b */
    public final int m798b(CharArrayBuffer charArrayBuffer) throws IOException {
        int length = this.f43966c.length();
        if (length > 0) {
            if (this.f43966c.m460b(length - 1) == 10) {
                length--;
            }
            if (length > 0 && this.f43966c.m460b(length - 1) == 13) {
                length--;
            }
        }
        if (this.f43968e) {
            charArrayBuffer.m449a(this.f43966c, 0, length);
        } else {
            length = m799a(charArrayBuffer, ByteBuffer.wrap(this.f43966c.m461b(), 0, length));
        }
        this.f43966c.m457d();
        return length;
    }

    /* renamed from: c */
    public HttpTransportMetricsImpl m797c() {
        return new HttpTransportMetricsImpl();
    }

    /* renamed from: d */
    public int mo756d() throws IOException {
        int i = this.f43974k;
        if (i > 0) {
            int i2 = this.f43975l - i;
            if (i2 > 0) {
                byte[] bArr = this.f43965b;
                System.arraycopy(bArr, i, bArr, 0, i2);
            }
            this.f43974k = 0;
            this.f43975l = i2;
        }
        int i3 = this.f43975l;
        byte[] bArr2 = this.f43965b;
        int read = this.f43964a.read(bArr2, i3, bArr2.length - i3);
        if (read == -1) {
            return -1;
        }
        this.f43975l = i3 + read;
        this.f43971h.m775a(read);
        return read;
    }

    /* renamed from: e */
    public boolean m796e() {
        return this.f43974k < this.f43975l;
    }

    /* renamed from: f */
    public final int m795f() {
        for (int i = this.f43974k; i < this.f43975l; i++) {
            if (this.f43965b[i] == 10) {
                return i;
            }
        }
        return -1;
    }

    @Override // org.apache.http.p396io.BufferInfo
    public int length() {
        return this.f43975l - this.f43974k;
    }

    @Override // org.apache.http.p396io.SessionInputBuffer
    public int read() throws IOException {
        while (!m796e()) {
            if (mo756d() == -1) {
                return -1;
            }
        }
        byte[] bArr = this.f43965b;
        int i = this.f43974k;
        this.f43974k = i + 1;
        return bArr[i] & 255;
    }

    @Override // org.apache.http.p396io.SessionInputBuffer
    public int read(byte[] bArr, int i, int i2) throws IOException {
        if (bArr == null) {
            return 0;
        }
        if (m796e()) {
            int min = Math.min(i2, this.f43975l - this.f43974k);
            System.arraycopy(this.f43965b, this.f43974k, bArr, i, min);
            this.f43974k += min;
            return min;
        } else if (i2 > this.f43970g) {
            int read = this.f43964a.read(bArr, i, i2);
            if (read > 0) {
                this.f43971h.m775a(read);
            }
            return read;
        } else {
            while (!m796e()) {
                if (mo756d() == -1) {
                    return -1;
                }
            }
            int min2 = Math.min(i2, this.f43975l - this.f43974k);
            System.arraycopy(this.f43965b, this.f43974k, bArr, i, min2);
            this.f43974k += min2;
            return min2;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0049, code lost:
        if (r2 == (-1)) goto L12;
     */
    @Override // org.apache.http.p396io.SessionInputBuffer
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int mo744a(org.apache.http.util.CharArrayBuffer r8) throws java.io.IOException {
        /*
            r7 = this;
            java.lang.String r0 = "Char array buffer"
            org.apache.http.util.Args.m475a(r8, r0)
            r0 = 1
            r1 = 0
            r2 = 0
        L8:
            r3 = -1
            if (r0 == 0) goto L63
            int r4 = r7.m795f()
            if (r4 == r3) goto L2f
            org.apache.http.util.ByteArrayBuffer r0 = r7.f43966c
            boolean r0 = r0.m456e()
            if (r0 == 0) goto L1e
            int r8 = r7.m800a(r8, r4)
            return r8
        L1e:
            int r4 = r4 + 1
            int r0 = r7.f43974k
            int r3 = r4 - r0
            org.apache.http.util.ByteArrayBuffer r5 = r7.f43966c
            byte[] r6 = r7.f43965b
            r5.m463a(r6, r0, r3)
            r7.f43974k = r4
        L2d:
            r0 = 0
            goto L4c
        L2f:
            boolean r2 = r7.m796e()
            if (r2 == 0) goto L45
            int r2 = r7.f43975l
            int r4 = r7.f43974k
            int r2 = r2 - r4
            org.apache.http.util.ByteArrayBuffer r5 = r7.f43966c
            byte[] r6 = r7.f43965b
            r5.m463a(r6, r4, r2)
            int r2 = r7.f43975l
            r7.f43974k = r2
        L45:
            int r2 = r7.mo756d()
            if (r2 != r3) goto L4c
            goto L2d
        L4c:
            int r3 = r7.f43969f
            if (r3 <= 0) goto L8
            org.apache.http.util.ByteArrayBuffer r3 = r7.f43966c
            int r3 = r3.length()
            int r4 = r7.f43969f
            if (r3 >= r4) goto L5b
            goto L8
        L5b:
            java.io.IOException r8 = new java.io.IOException
            java.lang.String r0 = "Maximum line length limit exceeded"
            r8.<init>(r0)
            throw r8
        L63:
            if (r2 != r3) goto L6e
            org.apache.http.util.ByteArrayBuffer r0 = r7.f43966c
            boolean r0 = r0.m456e()
            if (r0 == 0) goto L6e
            return r3
        L6e:
            int r8 = r7.m798b(r8)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.http.impl.p395io.AbstractSessionInputBuffer.mo744a(org.apache.http.util.CharArrayBuffer):int");
    }

    /* renamed from: a */
    public final int m800a(CharArrayBuffer charArrayBuffer, int i) throws IOException {
        int i2 = this.f43974k;
        this.f43974k = i + 1;
        if (i > i2 && this.f43965b[i - 1] == 13) {
            i--;
        }
        int i3 = i - i2;
        if (!this.f43968e) {
            return m799a(charArrayBuffer, ByteBuffer.wrap(this.f43965b, i2, i3));
        }
        charArrayBuffer.m447a(this.f43965b, i2, i3);
        return i3;
    }

    /* renamed from: a */
    public final int m799a(CharArrayBuffer charArrayBuffer, ByteBuffer byteBuffer) throws IOException {
        int i = 0;
        if (!byteBuffer.hasRemaining()) {
            return 0;
        }
        if (this.f43976m == null) {
            this.f43976m = this.f43967d.newDecoder();
            this.f43976m.onMalformedInput(this.f43972i);
            this.f43976m.onUnmappableCharacter(this.f43973j);
        }
        if (this.f43977n == null) {
            this.f43977n = CharBuffer.allocate(1024);
        }
        this.f43976m.reset();
        while (byteBuffer.hasRemaining()) {
            i += m801a(this.f43976m.decode(byteBuffer, this.f43977n, true), charArrayBuffer, byteBuffer);
        }
        int a = i + m801a(this.f43976m.flush(this.f43977n), charArrayBuffer, byteBuffer);
        this.f43977n.clear();
        return a;
    }

    /* renamed from: a */
    public final int m801a(CoderResult coderResult, CharArrayBuffer charArrayBuffer, ByteBuffer byteBuffer) throws IOException {
        if (coderResult.isError()) {
            coderResult.throwException();
        }
        this.f43977n.flip();
        int remaining = this.f43977n.remaining();
        while (this.f43977n.hasRemaining()) {
            charArrayBuffer.append(this.f43977n.get());
        }
        this.f43977n.compact();
        return remaining;
    }

    @Override // org.apache.http.p396io.SessionInputBuffer
    /* renamed from: a */
    public HttpTransportMetrics mo746a() {
        return this.f43971h;
    }
}
