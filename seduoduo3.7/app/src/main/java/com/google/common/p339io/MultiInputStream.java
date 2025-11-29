package com.google.common.p339io;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Preconditions;
import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;

@GwtIncompatible
/* renamed from: com.google.common.io.MultiInputStream */
/* loaded from: classes2.dex */
public final class MultiInputStream extends InputStream {

    /* renamed from: a */
    public Iterator<? extends ByteSource> f26030a;

    /* renamed from: b */
    public InputStream f26031b;

    public MultiInputStream(Iterator<? extends ByteSource> it) throws IOException {
        Preconditions.m19035a(it);
        this.f26030a = it;
        m17253a();
    }

    /* renamed from: a */
    public final void m17253a() throws IOException {
        close();
        if (this.f26030a.hasNext()) {
            this.f26031b = this.f26030a.next().mo17246a();
        }
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        InputStream inputStream = this.f26031b;
        if (inputStream == null) {
            return 0;
        }
        return inputStream.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        InputStream inputStream = this.f26031b;
        if (inputStream != null) {
            try {
                inputStream.close();
            } finally {
                this.f26031b = null;
            }
        }
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return false;
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        while (true) {
            InputStream inputStream = this.f26031b;
            if (inputStream == null) {
                return -1;
            }
            int read = inputStream.read();
            if (read != -1) {
                return read;
            }
            m17253a();
        }
    }

    @Override // java.io.InputStream
    public long skip(long j) throws IOException {
        InputStream inputStream = this.f26031b;
        if (inputStream == null || j <= 0) {
            return 0L;
        }
        long skip = inputStream.skip(j);
        if (skip != 0) {
            return skip;
        }
        if (read() == -1) {
            return 0L;
        }
        return this.f26031b.skip(j - 1) + 1;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        while (true) {
            InputStream inputStream = this.f26031b;
            if (inputStream == null) {
                return -1;
            }
            int read = inputStream.read(bArr, i, i2);
            if (read != -1) {
                return read;
            }
            m17253a();
        }
    }
}
