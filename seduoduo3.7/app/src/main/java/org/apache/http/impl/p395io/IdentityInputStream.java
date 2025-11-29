package org.apache.http.impl.p395io;

import java.io.IOException;
import java.io.InputStream;
import org.apache.http.p396io.BufferInfo;
import org.apache.http.p396io.SessionInputBuffer;
import org.apache.http.util.Args;

/* renamed from: org.apache.http.impl.io.IdentityInputStream */
/* loaded from: classes3.dex */
public class IdentityInputStream extends InputStream {

    /* renamed from: a */
    public final SessionInputBuffer f44031a;

    /* renamed from: b */
    public boolean f44032b = false;

    public IdentityInputStream(SessionInputBuffer sessionInputBuffer) {
        Args.m475a(sessionInputBuffer, "Session input buffer");
        this.f44031a = sessionInputBuffer;
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        SessionInputBuffer sessionInputBuffer = this.f44031a;
        if (sessionInputBuffer instanceof BufferInfo) {
            return ((BufferInfo) sessionInputBuffer).length();
        }
        return 0;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f44032b = true;
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (this.f44032b) {
            return -1;
        }
        return this.f44031a.read();
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        if (this.f44032b) {
            return -1;
        }
        return this.f44031a.read(bArr, i, i2);
    }
}
