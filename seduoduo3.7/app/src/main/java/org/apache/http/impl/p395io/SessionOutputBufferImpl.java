package org.apache.http.impl.p395io;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CoderResult;
import org.apache.http.p396io.BufferInfo;
import org.apache.http.p396io.HttpTransportMetrics;
import org.apache.http.p396io.SessionOutputBuffer;
import org.apache.http.util.Args;
import org.apache.http.util.Asserts;
import org.apache.http.util.ByteArrayBuffer;
import org.apache.http.util.CharArrayBuffer;

/* renamed from: org.apache.http.impl.io.SessionOutputBufferImpl */
/* loaded from: classes3.dex */
public class SessionOutputBufferImpl implements SessionOutputBuffer, BufferInfo {

    /* renamed from: a */
    public static final byte[] f44045a = {13, 10};

    /* renamed from: b */
    public final HttpTransportMetricsImpl f44046b;

    /* renamed from: c */
    public final ByteArrayBuffer f44047c;

    /* renamed from: d */
    public final int f44048d;

    /* renamed from: e */
    public final CharsetEncoder f44049e;

    /* renamed from: f */
    public OutputStream f44050f;

    /* renamed from: g */
    public ByteBuffer f44051g;

    public SessionOutputBufferImpl(HttpTransportMetricsImpl httpTransportMetricsImpl, int i, int i2, CharsetEncoder charsetEncoder) {
        Args.m471b(i, "Buffer size");
        Args.m475a(httpTransportMetricsImpl, "HTTP transport metrcis");
        this.f44046b = httpTransportMetricsImpl;
        this.f44047c = new ByteArrayBuffer(i);
        this.f44048d = i2 < 0 ? 0 : i2;
        this.f44049e = charsetEncoder;
    }

    /* renamed from: a */
    public void m764a(OutputStream outputStream) {
        this.f44050f = outputStream;
    }

    /* renamed from: b */
    public final void m759b() throws IOException {
        int length = this.f44047c.length();
        if (length > 0) {
            m760a(this.f44047c.m461b(), 0, length);
            this.f44047c.m457d();
            this.f44046b.m775a(length);
        }
    }

    /* renamed from: c */
    public final void m758c() throws IOException {
        OutputStream outputStream = this.f44050f;
        if (outputStream != null) {
            outputStream.flush();
        }
    }

    /* renamed from: d */
    public boolean m757d() {
        return this.f44050f != null;
    }

    @Override // org.apache.http.p396io.SessionOutputBuffer
    public void flush() throws IOException {
        m759b();
        m758c();
    }

    @Override // org.apache.http.p396io.BufferInfo
    public int length() {
        return this.f44047c.length();
    }

    @Override // org.apache.http.p396io.SessionOutputBuffer
    public void write(byte[] bArr, int i, int i2) throws IOException {
        if (bArr != null) {
            if (i2 > this.f44048d || i2 > this.f44047c.m459c()) {
                m759b();
                m760a(bArr, i, i2);
                this.f44046b.m775a(i2);
                return;
            }
            if (i2 > this.f44047c.m459c() - this.f44047c.length()) {
                m759b();
            }
            this.f44047c.m463a(bArr, i, i2);
        }
    }

    /* renamed from: a */
    public final void m760a(byte[] bArr, int i, int i2) throws IOException {
        Asserts.m468a(this.f44050f, "Output stream");
        this.f44050f.write(bArr, i, i2);
    }

    /* renamed from: a */
    public void m761a(byte[] bArr) throws IOException {
        if (bArr != null) {
            write(bArr, 0, bArr.length);
        }
    }

    @Override // org.apache.http.p396io.SessionOutputBuffer
    /* renamed from: a */
    public void mo742a(String str) throws IOException {
        if (str != null) {
            if (str.length() > 0) {
                if (this.f44049e == null) {
                    for (int i = 0; i < str.length(); i++) {
                        write(str.charAt(i));
                    }
                } else {
                    m763a(CharBuffer.wrap(str));
                }
            }
            m761a(f44045a);
        }
    }

    @Override // org.apache.http.p396io.SessionOutputBuffer
    public void write(int i) throws IOException {
        if (this.f44048d > 0) {
            if (this.f44047c.m455f()) {
                m759b();
            }
            this.f44047c.m465a(i);
            return;
        }
        m759b();
        this.f44050f.write(i);
    }

    @Override // org.apache.http.p396io.SessionOutputBuffer
    /* renamed from: a */
    public void mo741a(CharArrayBuffer charArrayBuffer) throws IOException {
        if (charArrayBuffer != null) {
            int i = 0;
            if (this.f44049e == null) {
                int length = charArrayBuffer.length();
                while (length > 0) {
                    int min = Math.min(this.f44047c.m459c() - this.f44047c.length(), length);
                    if (min > 0) {
                        this.f44047c.m464a(charArrayBuffer, i, min);
                    }
                    if (this.f44047c.m455f()) {
                        m759b();
                    }
                    i += min;
                    length -= min;
                }
            } else {
                m763a(CharBuffer.wrap(charArrayBuffer.m445b(), 0, charArrayBuffer.length()));
            }
            m761a(f44045a);
        }
    }

    /* renamed from: a */
    public final void m763a(CharBuffer charBuffer) throws IOException {
        if (charBuffer.hasRemaining()) {
            if (this.f44051g == null) {
                this.f44051g = ByteBuffer.allocate(1024);
            }
            this.f44049e.reset();
            while (charBuffer.hasRemaining()) {
                m762a(this.f44049e.encode(charBuffer, this.f44051g, true));
            }
            m762a(this.f44049e.flush(this.f44051g));
            this.f44051g.clear();
        }
    }

    /* renamed from: a */
    public final void m762a(CoderResult coderResult) throws IOException {
        if (coderResult.isError()) {
            coderResult.throwException();
        }
        this.f44051g.flip();
        while (this.f44051g.hasRemaining()) {
            write(this.f44051g.get());
        }
        this.f44051g.compact();
    }

    @Override // org.apache.http.p396io.SessionOutputBuffer
    /* renamed from: a */
    public HttpTransportMetrics mo743a() {
        return this.f44046b;
    }
}
