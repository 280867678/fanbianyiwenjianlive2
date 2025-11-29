package org.apache.http.impl.p395io;

import java.io.IOException;
import java.io.OutputStream;
import org.apache.http.p396io.SessionOutputBuffer;
import org.apache.http.util.Args;

/* renamed from: org.apache.http.impl.io.IdentityOutputStream */
/* loaded from: classes3.dex */
public class IdentityOutputStream extends OutputStream {

    /* renamed from: a */
    public final SessionOutputBuffer f44033a;

    /* renamed from: b */
    public boolean f44034b = false;

    public IdentityOutputStream(SessionOutputBuffer sessionOutputBuffer) {
        Args.m475a(sessionOutputBuffer, "Session output buffer");
        this.f44033a = sessionOutputBuffer;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (!this.f44034b) {
            this.f44034b = true;
            this.f44033a.flush();
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        this.f44033a.flush();
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws IOException {
        if (!this.f44034b) {
            this.f44033a.write(bArr, i, i2);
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
        if (!this.f44034b) {
            this.f44033a.write(i);
            return;
        }
        throw new IOException("Attempted write to closed stream.");
    }
}
