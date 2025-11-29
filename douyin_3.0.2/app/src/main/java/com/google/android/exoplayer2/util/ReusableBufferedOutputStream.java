package com.google.android.exoplayer2.util;

import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* renamed from: com.google.android.exoplayer2.util.t */
/* loaded from: classes.dex */
public final class ReusableBufferedOutputStream extends BufferedOutputStream {

    /* renamed from: a */
    private boolean f18489a;

    public ReusableBufferedOutputStream(OutputStream outputStream) {
        super(outputStream);
    }

    public ReusableBufferedOutputStream(OutputStream outputStream, int i) {
        super(outputStream, i);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        Throwable th;
        this.f18489a = true;
        try {
            flush();
            th = null;
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            this.out.close();
        } catch (Throwable th3) {
            th = th3;
            if (th == null) {
            }
        }
        if (th != null) {
            C2493ab.m20364a(th);
        }
    }

    /* renamed from: a */
    public void m20150a(OutputStream outputStream) {
        Assertions.m20400b(this.f18489a);
        this.out = outputStream;
        this.count = 0;
        this.f18489a = false;
    }
}
