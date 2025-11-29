package org.apache.http.impl.p395io;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CoderResult;
import org.apache.http.MessageConstraintException;
import org.apache.http.config.MessageConstraints;
import org.apache.http.p396io.BufferInfo;
import org.apache.http.p396io.HttpTransportMetrics;
import org.apache.http.p396io.SessionInputBuffer;
import org.apache.http.util.Args;
import org.apache.http.util.Asserts;
import org.apache.http.util.ByteArrayBuffer;
import org.apache.http.util.CharArrayBuffer;

/* renamed from: org.apache.http.impl.io.SessionInputBufferImpl */
/* loaded from: classes3.dex */
public class SessionInputBufferImpl implements SessionInputBuffer, BufferInfo {

    /* renamed from: a */
    public final HttpTransportMetricsImpl f44035a;

    /* renamed from: b */
    public final byte[] f44036b;

    /* renamed from: c */
    public final ByteArrayBuffer f44037c;

    /* renamed from: d */
    public final int f44038d;

    /* renamed from: e */
    public final MessageConstraints f44039e;

    /* renamed from: f */
    public final CharsetDecoder f44040f;

    /* renamed from: g */
    public InputStream f44041g;

    /* renamed from: h */
    public int f44042h = 0;

    /* renamed from: i */
    public int f44043i = 0;

    /* renamed from: j */
    public CharBuffer f44044j;

    public SessionInputBufferImpl(HttpTransportMetricsImpl httpTransportMetricsImpl, int i, int i2, MessageConstraints messageConstraints, CharsetDecoder charsetDecoder) {
        Args.m475a(httpTransportMetricsImpl, "HTTP transport metrcis");
        Args.m471b(i, "Buffer size");
        this.f44035a = httpTransportMetricsImpl;
        this.f44036b = new byte[i];
        this.f44038d = i2 < 0 ? 512 : i2;
        this.f44039e = messageConstraints == null ? MessageConstraints.f42800a : messageConstraints;
        this.f44037c = new ByteArrayBuffer(i);
        this.f44040f = charsetDecoder;
    }

    /* renamed from: a */
    public void m774a(InputStream inputStream) {
        this.f44041g = inputStream;
    }

    /* renamed from: b */
    public void m769b() {
        this.f44042h = 0;
        this.f44043i = 0;
    }

    /* renamed from: c */
    public int m767c() throws IOException {
        int i = this.f44042h;
        if (i > 0) {
            int i2 = this.f44043i - i;
            if (i2 > 0) {
                byte[] bArr = this.f44036b;
                System.arraycopy(bArr, i, bArr, 0, i2);
            }
            this.f44042h = 0;
            this.f44043i = i2;
        }
        int i3 = this.f44043i;
        byte[] bArr2 = this.f44036b;
        int a = m770a(bArr2, i3, bArr2.length - i3);
        if (a == -1) {
            return -1;
        }
        this.f44043i = i3 + a;
        this.f44035a.m775a(a);
        return a;
    }

    /* renamed from: d */
    public boolean m766d() {
        return this.f44042h < this.f44043i;
    }

    /* renamed from: e */
    public boolean m765e() {
        return this.f44041g != null;
    }

    @Override // org.apache.http.p396io.BufferInfo
    public int length() {
        return this.f44043i - this.f44042h;
    }

    @Override // org.apache.http.p396io.SessionInputBuffer
    public int read() throws IOException {
        while (!m766d()) {
            if (m767c() == -1) {
                return -1;
            }
        }
        byte[] bArr = this.f44036b;
        int i = this.f44042h;
        this.f44042h = i + 1;
        return bArr[i] & 255;
    }

    /* renamed from: a */
    public final int m770a(byte[] bArr, int i, int i2) throws IOException {
        Asserts.m468a(this.f44041g, "Input stream");
        return this.f44041g.read(bArr, i, i2);
    }

    /* renamed from: b */
    public final int m768b(CharArrayBuffer charArrayBuffer) throws IOException {
        int length = this.f44037c.length();
        if (length > 0) {
            if (this.f44037c.m460b(length - 1) == 10) {
                length--;
            }
            if (length > 0 && this.f44037c.m460b(length - 1) == 13) {
                length--;
            }
        }
        if (this.f44040f == null) {
            charArrayBuffer.m449a(this.f44037c, 0, length);
        } else {
            length = m771a(charArrayBuffer, ByteBuffer.wrap(this.f44037c.m461b(), 0, length));
        }
        this.f44037c.m457d();
        return length;
    }

    @Override // org.apache.http.p396io.SessionInputBuffer
    /* renamed from: a */
    public int mo744a(CharArrayBuffer charArrayBuffer) throws IOException {
        Args.m475a(charArrayBuffer, "Char array buffer");
        int d = this.f44039e.m1879d();
        boolean z = true;
        int i = 0;
        while (z) {
            int i2 = this.f44042h;
            while (true) {
                if (i2 >= this.f44043i) {
                    i2 = -1;
                    break;
                } else if (this.f44036b[i2] == 10) {
                    break;
                } else {
                    i2++;
                }
            }
            if (d > 0) {
                if ((this.f44037c.length() + (i2 >= 0 ? i2 : this.f44043i)) - this.f44042h >= d) {
                    throw new MessageConstraintException("Maximum line length limit exceeded");
                }
            }
            if (i2 == -1) {
                if (m766d()) {
                    int i3 = this.f44043i;
                    int i4 = this.f44042h;
                    this.f44037c.m463a(this.f44036b, i4, i3 - i4);
                    this.f44042h = this.f44043i;
                }
                i = m767c();
                if (i == -1) {
                }
            } else if (this.f44037c.m456e()) {
                return m772a(charArrayBuffer, i2);
            } else {
                int i5 = i2 + 1;
                int i6 = this.f44042h;
                this.f44037c.m463a(this.f44036b, i6, i5 - i6);
                this.f44042h = i5;
            }
            z = false;
        }
        if (i != -1 || !this.f44037c.m456e()) {
            return m768b(charArrayBuffer);
        }
        return -1;
    }

    @Override // org.apache.http.p396io.SessionInputBuffer
    public int read(byte[] bArr, int i, int i2) throws IOException {
        if (bArr == null) {
            return 0;
        }
        if (m766d()) {
            int min = Math.min(i2, this.f44043i - this.f44042h);
            System.arraycopy(this.f44036b, this.f44042h, bArr, i, min);
            this.f44042h += min;
            return min;
        } else if (i2 > this.f44038d) {
            int a = m770a(bArr, i, i2);
            if (a > 0) {
                this.f44035a.m775a(a);
            }
            return a;
        } else {
            while (!m766d()) {
                if (m767c() == -1) {
                    return -1;
                }
            }
            int min2 = Math.min(i2, this.f44043i - this.f44042h);
            System.arraycopy(this.f44036b, this.f44042h, bArr, i, min2);
            this.f44042h += min2;
            return min2;
        }
    }

    /* renamed from: a */
    public final int m772a(CharArrayBuffer charArrayBuffer, int i) throws IOException {
        int i2 = this.f44042h;
        this.f44042h = i + 1;
        if (i > i2 && this.f44036b[i - 1] == 13) {
            i--;
        }
        int i3 = i - i2;
        if (this.f44040f != null) {
            return m771a(charArrayBuffer, ByteBuffer.wrap(this.f44036b, i2, i3));
        }
        charArrayBuffer.m447a(this.f44036b, i2, i3);
        return i3;
    }

    /* renamed from: a */
    public final int m771a(CharArrayBuffer charArrayBuffer, ByteBuffer byteBuffer) throws IOException {
        int i = 0;
        if (!byteBuffer.hasRemaining()) {
            return 0;
        }
        if (this.f44044j == null) {
            this.f44044j = CharBuffer.allocate(1024);
        }
        this.f44040f.reset();
        while (byteBuffer.hasRemaining()) {
            i += m773a(this.f44040f.decode(byteBuffer, this.f44044j, true), charArrayBuffer, byteBuffer);
        }
        int a = i + m773a(this.f44040f.flush(this.f44044j), charArrayBuffer, byteBuffer);
        this.f44044j.clear();
        return a;
    }

    /* renamed from: a */
    public final int m773a(CoderResult coderResult, CharArrayBuffer charArrayBuffer, ByteBuffer byteBuffer) throws IOException {
        if (coderResult.isError()) {
            coderResult.throwException();
        }
        this.f44044j.flip();
        int remaining = this.f44044j.remaining();
        while (this.f44044j.hasRemaining()) {
            charArrayBuffer.append(this.f44044j.get());
        }
        this.f44044j.compact();
        return remaining;
    }

    @Override // org.apache.http.p396io.SessionInputBuffer
    /* renamed from: a */
    public boolean mo745a(int i) throws IOException {
        return m766d();
    }

    @Override // org.apache.http.p396io.SessionInputBuffer
    /* renamed from: a */
    public HttpTransportMetrics mo746a() {
        return this.f44035a;
    }
}
