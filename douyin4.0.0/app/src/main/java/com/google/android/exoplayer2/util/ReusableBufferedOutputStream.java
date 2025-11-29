package com.google.android.exoplayer2.util;

import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* renamed from: com.google.android.exoplayer2.util.t */
/* loaded from: classes.dex */
public final class ReusableBufferedOutputStream extends BufferedOutputStream {

    /* renamed from: a */
    private boolean f20515a;

    public ReusableBufferedOutputStream(OutputStream outputStream) {
        super(outputStream);
    }

    public ReusableBufferedOutputStream(OutputStream outputStream, int i) {
        super(outputStream, i);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        Throwable th;
        this.f20515a = true;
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
            C2855ab.m22949a(th);
        }
    }

    /* renamed from: a */
    public void m22735a(OutputStream outputStream) {
        Assertions.m22985b(this.f20515a);
        this.out = outputStream;
        this.count = 0;
        this.f20515a = false;
    }
}
