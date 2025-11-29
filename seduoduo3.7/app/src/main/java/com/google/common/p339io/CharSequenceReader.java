package com.google.common.p339io;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Preconditions;
import java.io.IOException;
import java.io.Reader;
import java.nio.CharBuffer;

@GwtIncompatible
/* renamed from: com.google.common.io.CharSequenceReader */
/* loaded from: classes2.dex */
public final class CharSequenceReader extends Reader {

    /* renamed from: a */
    public CharSequence f25991a;

    /* renamed from: b */
    public int f25992b;

    /* renamed from: c */
    public int f25993c;

    public CharSequenceReader(CharSequence charSequence) {
        Preconditions.m19035a(charSequence);
        this.f25991a = charSequence;
    }

    /* renamed from: a */
    public final void m17278a() throws IOException {
        if (this.f25991a == null) {
            throw new IOException("reader closed");
        }
    }

    /* renamed from: b */
    public final boolean m17277b() {
        return m17276c() > 0;
    }

    /* renamed from: c */
    public final int m17276c() {
        return this.f25991a.length() - this.f25992b;
    }

    @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        this.f25991a = null;
    }

    @Override // java.io.Reader
    public synchronized void mark(int i) throws IOException {
        Preconditions.m19029a(i >= 0, "readAheadLimit (%s) may not be negative", i);
        m17278a();
        this.f25993c = this.f25992b;
    }

    @Override // java.io.Reader
    public boolean markSupported() {
        return true;
    }

    @Override // java.io.Reader, java.lang.Readable
    public synchronized int read(CharBuffer charBuffer) throws IOException {
        Preconditions.m19035a(charBuffer);
        m17278a();
        if (!m17277b()) {
            return -1;
        }
        int min = Math.min(charBuffer.remaining(), m17276c());
        for (int i = 0; i < min; i++) {
            CharSequence charSequence = this.f25991a;
            int i2 = this.f25992b;
            this.f25992b = i2 + 1;
            charBuffer.put(charSequence.charAt(i2));
        }
        return min;
    }

    @Override // java.io.Reader
    public synchronized boolean ready() throws IOException {
        m17278a();
        return true;
    }

    @Override // java.io.Reader
    public synchronized void reset() throws IOException {
        m17278a();
        this.f25992b = this.f25993c;
    }

    @Override // java.io.Reader
    public synchronized long skip(long j) throws IOException {
        int min;
        Preconditions.m19027a(j >= 0, "n (%s) may not be negative", j);
        m17278a();
        min = (int) Math.min(m17276c(), j);
        this.f25992b += min;
        return min;
    }

    @Override // java.io.Reader
    public synchronized int read() throws IOException {
        char c;
        m17278a();
        if (m17277b()) {
            CharSequence charSequence = this.f25991a;
            int i = this.f25992b;
            this.f25992b = i + 1;
            c = charSequence.charAt(i);
        } else {
            c = 65535;
        }
        return c;
    }

    @Override // java.io.Reader
    public synchronized int read(char[] cArr, int i, int i2) throws IOException {
        Preconditions.m19021b(i, i + i2, cArr.length);
        m17278a();
        if (!m17277b()) {
            return -1;
        }
        int min = Math.min(i2, m17276c());
        for (int i3 = 0; i3 < min; i3++) {
            CharSequence charSequence = this.f25991a;
            int i4 = this.f25992b;
            this.f25992b = i4 + 1;
            cArr[i + i3] = charSequence.charAt(i4);
        }
        return min;
    }
}
