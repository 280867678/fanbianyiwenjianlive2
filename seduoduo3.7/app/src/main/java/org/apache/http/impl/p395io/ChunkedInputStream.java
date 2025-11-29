package org.apache.http.impl.p395io;

import java.io.IOException;
import java.io.InputStream;
import org.apache.http.ConnectionClosedException;
import org.apache.http.Header;
import org.apache.http.HttpException;
import org.apache.http.MalformedChunkCodingException;
import org.apache.http.TruncatedChunkException;
import org.apache.http.config.MessageConstraints;
import org.apache.http.p396io.BufferInfo;
import org.apache.http.p396io.SessionInputBuffer;
import org.apache.http.util.Args;
import org.apache.http.util.CharArrayBuffer;

/* renamed from: org.apache.http.impl.io.ChunkedInputStream */
/* loaded from: classes3.dex */
public class ChunkedInputStream extends InputStream {

    /* renamed from: a */
    public final SessionInputBuffer f43989a;

    /* renamed from: b */
    public final CharArrayBuffer f43990b;

    /* renamed from: c */
    public final MessageConstraints f43991c;

    /* renamed from: d */
    public int f43992d;

    /* renamed from: e */
    public long f43993e;

    /* renamed from: f */
    public long f43994f;

    /* renamed from: g */
    public boolean f43995g;

    /* renamed from: h */
    public boolean f43996h;

    /* renamed from: i */
    public Header[] f43997i;

    public ChunkedInputStream(SessionInputBuffer sessionInputBuffer, MessageConstraints messageConstraints) {
        this.f43995g = false;
        this.f43996h = false;
        this.f43997i = new Header[0];
        Args.m475a(sessionInputBuffer, "Session input buffer");
        this.f43989a = sessionInputBuffer;
        this.f43994f = 0L;
        this.f43990b = new CharArrayBuffer(16);
        this.f43991c = messageConstraints == null ? MessageConstraints.f42800a : messageConstraints;
        this.f43992d = 1;
    }

    /* renamed from: a */
    public final long m788a() throws IOException {
        int i = this.f43992d;
        if (i != 1) {
            if (i == 3) {
                this.f43990b.clear();
                if (this.f43989a.mo744a(this.f43990b) == -1) {
                    throw new MalformedChunkCodingException("CRLF expected at end of chunk");
                } else if (this.f43990b.m442c()) {
                    this.f43992d = 1;
                } else {
                    throw new MalformedChunkCodingException("Unexpected content at the end of chunk");
                }
            } else {
                throw new IllegalStateException("Inconsistent codec state");
            }
        }
        this.f43990b.clear();
        if (this.f43989a.mo744a(this.f43990b) != -1) {
            int c = this.f43990b.m441c(59);
            if (c < 0) {
                c = this.f43990b.length();
            }
            String b = this.f43990b.m443b(0, c);
            try {
                return Long.parseLong(b, 16);
            } catch (NumberFormatException unused) {
                throw new MalformedChunkCodingException("Bad chunk header: " + b);
            }
        } else {
            throw new ConnectionClosedException("Premature end of chunk coded message body: closing chunk expected");
        }
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        SessionInputBuffer sessionInputBuffer = this.f43989a;
        if (sessionInputBuffer instanceof BufferInfo) {
            return (int) Math.min(((BufferInfo) sessionInputBuffer).length(), this.f43993e - this.f43994f);
        }
        return 0;
    }

    /* renamed from: b */
    public final void m787b() throws IOException {
        if (this.f43992d != Integer.MAX_VALUE) {
            try {
                this.f43993e = m788a();
                if (this.f43993e >= 0) {
                    this.f43992d = 2;
                    this.f43994f = 0L;
                    if (this.f43993e == 0) {
                        this.f43995g = true;
                        m786c();
                        return;
                    }
                    return;
                }
                throw new MalformedChunkCodingException("Negative chunk size");
            } catch (MalformedChunkCodingException e) {
                this.f43992d = Integer.MAX_VALUE;
                throw e;
            }
        } else {
            throw new MalformedChunkCodingException("Corrupt data stream");
        }
    }

    /* renamed from: c */
    public final void m786c() throws IOException {
        try {
            this.f43997i = AbstractMessageParser.m804a(this.f43989a, this.f43991c.m1880c(), this.f43991c.m1879d(), null);
        } catch (HttpException e) {
            MalformedChunkCodingException malformedChunkCodingException = new MalformedChunkCodingException("Invalid footer: " + e.getMessage());
            malformedChunkCodingException.initCause(e);
            throw malformedChunkCodingException;
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (!this.f43996h) {
            try {
                if (!this.f43995g && this.f43992d != Integer.MAX_VALUE) {
                    do {
                    } while (read(new byte[2048]) >= 0);
                }
            } finally {
                this.f43995g = true;
                this.f43996h = true;
            }
        }
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (this.f43996h) {
            throw new IOException("Attempted read from closed stream.");
        } else if (this.f43995g) {
            return -1;
        } else {
            if (this.f43992d != 2) {
                m787b();
                if (this.f43995g) {
                    return -1;
                }
            }
            int read = this.f43989a.read();
            if (read != -1) {
                this.f43994f++;
                if (this.f43994f >= this.f43993e) {
                    this.f43992d = 3;
                }
            }
            return read;
        }
    }

    public ChunkedInputStream(SessionInputBuffer sessionInputBuffer) {
        this(sessionInputBuffer, null);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        if (this.f43996h) {
            throw new IOException("Attempted read from closed stream.");
        } else if (this.f43995g) {
            return -1;
        } else {
            if (this.f43992d != 2) {
                m787b();
                if (this.f43995g) {
                    return -1;
                }
            }
            int read = this.f43989a.read(bArr, i, (int) Math.min(i2, this.f43993e - this.f43994f));
            if (read != -1) {
                this.f43994f += read;
                if (this.f43994f >= this.f43993e) {
                    this.f43992d = 3;
                }
                return read;
            }
            this.f43995g = true;
            throw new TruncatedChunkException("Truncated chunk (expected size: %,d; actual size: %,d)", Long.valueOf(this.f43993e), Long.valueOf(this.f43994f));
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }
}
