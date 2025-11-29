package org.apache.http.impl.p395io;

import java.io.IOException;
import java.io.OutputStream;
import org.apache.http.p396io.SessionOutputBuffer;
import org.apache.http.util.Args;

/* renamed from: org.apache.http.impl.io.ContentLengthOutputStream */
/* loaded from: classes3.dex */
public class ContentLengthOutputStream extends OutputStream {

    /* renamed from: a */
    public final SessionOutputBuffer f44007a;

    /* renamed from: b */
    public final long f44008b;

    /* renamed from: c */
    public long f44009c;

    /* renamed from: d */
    public boolean f44010d;

    public ContentLengthOutputStream(SessionOutputBuffer sessionOutputBuffer, long j) {
        Args.m475a(sessionOutputBuffer, "Session output buffer");
        this.f44007a = sessionOutputBuffer;
        Args.m477a(j, "Content length");
        this.f44008b = j;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (!this.f44010d) {
            this.f44010d = true;
            this.f44007a.flush();
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        this.f44007a.flush();
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws IOException {
        if (!this.f44010d) {
            long j = this.f44009c;
            long j2 = this.f44008b;
            if (j < j2) {
                long j3 = j2 - j;
                if (i2 > j3) {
                    i2 = (int) j3;
                }
                this.f44007a.write(bArr, i, i2);
                this.f44009c += i2;
                return;
            }
            return;
        }
        throw new IOException("Attempted write to closed stream.");
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public void write(int i) throws IOException {
        if (this.f44010d) {
            throw new IOException("Attempted write to closed stream.");
        } else if (this.f44009c < this.f44008b) {
            this.f44007a.write(i);
            this.f44009c++;
        }
    }
}
