package org.apache.http.impl.p395io;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CoderResult;
import java.nio.charset.CodingErrorAction;
import org.apache.http.Consts;
import org.apache.http.p396io.BufferInfo;
import org.apache.http.p396io.HttpTransportMetrics;
import org.apache.http.p396io.SessionOutputBuffer;
import org.apache.http.params.HttpParams;
import org.apache.http.util.Args;
import org.apache.http.util.ByteArrayBuffer;
import org.apache.http.util.CharArrayBuffer;

@Deprecated
/* renamed from: org.apache.http.impl.io.AbstractSessionOutputBuffer */
/* loaded from: classes3.dex */
public abstract class AbstractSessionOutputBuffer implements SessionOutputBuffer, BufferInfo {

    /* renamed from: a */
    public static final byte[] f43978a = {13, 10};

    /* renamed from: b */
    public OutputStream f43979b;

    /* renamed from: c */
    public ByteArrayBuffer f43980c;

    /* renamed from: d */
    public Charset f43981d;

    /* renamed from: e */
    public boolean f43982e;

    /* renamed from: f */
    public int f43983f;

    /* renamed from: g */
    public HttpTransportMetricsImpl f43984g;

    /* renamed from: h */
    public CodingErrorAction f43985h;

    /* renamed from: i */
    public CodingErrorAction f43986i;

    /* renamed from: j */
    public CharsetEncoder f43987j;

    /* renamed from: k */
    public ByteBuffer f43988k;

    /* renamed from: a */
    public void m794a(OutputStream outputStream, int i, HttpParams httpParams) {
        Args.m475a(outputStream, "Input stream");
        Args.m478a(i, "Buffer size");
        Args.m475a(httpParams, "HTTP parameters");
        this.f43979b = outputStream;
        this.f43980c = new ByteArrayBuffer(i);
        String str = (String) httpParams.getParameter("http.protocol.element-charset");
        this.f43981d = str != null ? Charset.forName(str) : Consts.f42555b;
        this.f43982e = this.f43981d.equals(Consts.f42555b);
        this.f43987j = null;
        this.f43983f = httpParams.mo614b("http.connection.min-chunk-limit", 512);
        this.f43984g = m790b();
        CodingErrorAction codingErrorAction = (CodingErrorAction) httpParams.getParameter("http.malformed.input.action");
        if (codingErrorAction == null) {
            codingErrorAction = CodingErrorAction.REPORT;
        }
        this.f43985h = codingErrorAction;
        CodingErrorAction codingErrorAction2 = (CodingErrorAction) httpParams.getParameter("http.unmappable.input.action");
        if (codingErrorAction2 == null) {
            codingErrorAction2 = CodingErrorAction.REPORT;
        }
        this.f43986i = codingErrorAction2;
    }

    /* renamed from: b */
    public HttpTransportMetricsImpl m790b() {
        return new HttpTransportMetricsImpl();
    }

    /* renamed from: c */
    public void m789c() throws IOException {
        int length = this.f43980c.length();
        if (length > 0) {
            this.f43979b.write(this.f43980c.m461b(), 0, length);
            this.f43980c.m457d();
            this.f43984g.m775a(length);
        }
    }

    @Override // org.apache.http.p396io.SessionOutputBuffer
    public void flush() throws IOException {
        m789c();
        this.f43979b.flush();
    }

    @Override // org.apache.http.p396io.BufferInfo
    public int length() {
        return this.f43980c.length();
    }

    @Override // org.apache.http.p396io.SessionOutputBuffer
    public void write(byte[] bArr, int i, int i2) throws IOException {
        if (bArr != null) {
            if (i2 > this.f43983f || i2 > this.f43980c.m459c()) {
                m789c();
                this.f43979b.write(bArr, i, i2);
                this.f43984g.m775a(i2);
                return;
            }
            if (i2 > this.f43980c.m459c() - this.f43980c.length()) {
                m789c();
            }
            this.f43980c.m463a(bArr, i, i2);
        }
    }

    @Override // org.apache.http.p396io.SessionOutputBuffer
    public void write(int i) throws IOException {
        if (this.f43980c.m455f()) {
            m789c();
        }
        this.f43980c.m465a(i);
    }

    /* renamed from: a */
    public void m791a(byte[] bArr) throws IOException {
        if (bArr != null) {
            write(bArr, 0, bArr.length);
        }
    }

    @Override // org.apache.http.p396io.SessionOutputBuffer
    /* renamed from: a */
    public void mo742a(String str) throws IOException {
        if (str != null) {
            if (str.length() > 0) {
                if (this.f43982e) {
                    for (int i = 0; i < str.length(); i++) {
                        write(str.charAt(i));
                    }
                } else {
                    m793a(CharBuffer.wrap(str));
                }
            }
            m791a(f43978a);
        }
    }

    @Override // org.apache.http.p396io.SessionOutputBuffer
    /* renamed from: a */
    public void mo741a(CharArrayBuffer charArrayBuffer) throws IOException {
        if (charArrayBuffer != null) {
            int i = 0;
            if (this.f43982e) {
                int length = charArrayBuffer.length();
                while (length > 0) {
                    int min = Math.min(this.f43980c.m459c() - this.f43980c.length(), length);
                    if (min > 0) {
                        this.f43980c.m464a(charArrayBuffer, i, min);
                    }
                    if (this.f43980c.m455f()) {
                        m789c();
                    }
                    i += min;
                    length -= min;
                }
            } else {
                m793a(CharBuffer.wrap(charArrayBuffer.m445b(), 0, charArrayBuffer.length()));
            }
            m791a(f43978a);
        }
    }

    /* renamed from: a */
    public final void m793a(CharBuffer charBuffer) throws IOException {
        if (charBuffer.hasRemaining()) {
            if (this.f43987j == null) {
                this.f43987j = this.f43981d.newEncoder();
                this.f43987j.onMalformedInput(this.f43985h);
                this.f43987j.onUnmappableCharacter(this.f43986i);
            }
            if (this.f43988k == null) {
                this.f43988k = ByteBuffer.allocate(1024);
            }
            this.f43987j.reset();
            while (charBuffer.hasRemaining()) {
                m792a(this.f43987j.encode(charBuffer, this.f43988k, true));
            }
            m792a(this.f43987j.flush(this.f43988k));
            this.f43988k.clear();
        }
    }

    /* renamed from: a */
    public final void m792a(CoderResult coderResult) throws IOException {
        if (coderResult.isError()) {
            coderResult.throwException();
        }
        this.f43988k.flip();
        while (this.f43988k.hasRemaining()) {
            write(this.f43988k.get());
        }
        this.f43988k.compact();
    }

    @Override // org.apache.http.p396io.SessionOutputBuffer
    /* renamed from: a */
    public HttpTransportMetrics mo743a() {
        return this.f43984g;
    }
}
