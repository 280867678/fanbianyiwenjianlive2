package com.google.android.exoplayer2.util;

import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* renamed from: com.google.android.exoplayer2.util.v */
/* loaded from: classes4.dex */
public final class C6841v extends BufferedOutputStream {

    /* renamed from: a */
    private boolean f22643a;

    public C6841v(OutputStream outputStream) {
        super(outputStream);
    }

    public C6841v(OutputStream outputStream, int i) {
        super(outputStream, i);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        Throwable th;
        this.f22643a = true;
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
            C6812ad.m47772a(th);
        }
    }

    /* renamed from: a */
    public void m47554a(OutputStream outputStream) {
        C6808a.m47822b(this.f22643a);
        this.out = outputStream;
        this.count = 0;
        this.f22643a = false;
    }
}
