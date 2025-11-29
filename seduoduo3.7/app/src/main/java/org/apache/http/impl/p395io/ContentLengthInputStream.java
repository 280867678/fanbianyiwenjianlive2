package org.apache.http.impl.p395io;

import java.io.IOException;
import java.io.InputStream;
import org.apache.http.ConnectionClosedException;
import org.apache.http.p396io.BufferInfo;
import org.apache.http.p396io.SessionInputBuffer;
import org.apache.http.util.Args;

/* renamed from: org.apache.http.impl.io.ContentLengthInputStream */
/* loaded from: classes3.dex */
public class ContentLengthInputStream extends InputStream {

    /* renamed from: a */
    public final long f44003a;

    /* renamed from: b */
    public long f44004b = 0;

    /* renamed from: c */
    public boolean f44005c = false;

    /* renamed from: d */
    public SessionInputBuffer f44006d;

    public ContentLengthInputStream(SessionInputBuffer sessionInputBuffer, long j) {
        this.f44006d = null;
        Args.m475a(sessionInputBuffer, "Session input buffer");
        this.f44006d = sessionInputBuffer;
        Args.m477a(j, "Content length");
        this.f44003a = j;
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        SessionInputBuffer sessionInputBuffer = this.f44006d;
        if (sessionInputBuffer instanceof BufferInfo) {
            return Math.min(((BufferInfo) sessionInputBuffer).length(), (int) (this.f44003a - this.f44004b));
        }
        return 0;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (!this.f44005c) {
            try {
                if (this.f44004b < this.f44003a) {
                    do {
                    } while (read(new byte[2048]) >= 0);
                }
            } finally {
                this.f44005c = true;
            }
        }
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (this.f44005c) {
            throw new IOException("Attempted read from closed stream.");
        } else if (this.f44004b >= this.f44003a) {
            return -1;
        } else {
            int read = this.f44006d.read();
            if (read == -1) {
                long j = this.f44004b;
                long j2 = this.f44003a;
                if (j < j2) {
                    throw new ConnectionClosedException("Premature end of Content-Length delimited message body (expected: %,d; received: %,d)", Long.valueOf(j2), Long.valueOf(this.f44004b));
                }
            } else {
                this.f44004b++;
            }
            return read;
        }
    }

    @Override // java.io.InputStream
    public long skip(long j) throws IOException {
        int read;
        if (j <= 0) {
            return 0L;
        }
        byte[] bArr = new byte[2048];
        long min = Math.min(j, this.f44003a - this.f44004b);
        long j2 = 0;
        while (min > 0 && (read = read(bArr, 0, (int) Math.min(2048L, min))) != -1) {
            long j3 = read;
            j2 += j3;
            min -= j3;
        }
        return j2;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        if (!this.f44005c) {
            long j = this.f44004b;
            long j2 = this.f44003a;
            if (j >= j2) {
                return -1;
            }
            if (i2 + j > j2) {
                i2 = (int) (j2 - j);
            }
            int read = this.f44006d.read(bArr, i, i2);
            if (read == -1) {
                long j3 = this.f44004b;
                long j4 = this.f44003a;
                if (j3 < j4) {
                    throw new ConnectionClosedException("Premature end of Content-Length delimited message body (expected: %,d; received: %,d)", Long.valueOf(j4), Long.valueOf(this.f44004b));
                }
            }
            if (read > 0) {
                this.f44004b += read;
            }
            return read;
        }
        throw new IOException("Attempted read from closed stream.");
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }
}
