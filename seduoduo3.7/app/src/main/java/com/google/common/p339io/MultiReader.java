package com.google.common.p339io;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Preconditions;
import java.io.IOException;
import java.io.Reader;
import java.util.Iterator;

@GwtIncompatible
/* renamed from: com.google.common.io.MultiReader */
/* loaded from: classes2.dex */
public class MultiReader extends Reader {

    /* renamed from: a */
    public final Iterator<? extends CharSource> f26032a;

    /* renamed from: b */
    public Reader f26033b;

    public MultiReader(Iterator<? extends CharSource> it) throws IOException {
        this.f26032a = it;
        m17252a();
    }

    /* renamed from: a */
    public final void m17252a() throws IOException {
        close();
        if (this.f26032a.hasNext()) {
            this.f26033b = this.f26032a.next().mo17274a();
        }
    }

    @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        Reader reader = this.f26033b;
        if (reader != null) {
            try {
                reader.close();
            } finally {
                this.f26033b = null;
            }
        }
    }

    @Override // java.io.Reader
    public int read(char[] cArr, int i, int i2) throws IOException {
        Reader reader = this.f26033b;
        if (reader == null) {
            return -1;
        }
        int read = reader.read(cArr, i, i2);
        if (read != -1) {
            return read;
        }
        m17252a();
        return read(cArr, i, i2);
    }

    @Override // java.io.Reader
    public boolean ready() throws IOException {
        Reader reader = this.f26033b;
        return reader != null && reader.ready();
    }

    @Override // java.io.Reader
    public long skip(long j) throws IOException {
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        Preconditions.m19031a(i >= 0, "n is negative");
        if (i > 0) {
            while (true) {
                Reader reader = this.f26033b;
                if (reader == null) {
                    break;
                }
                long skip = reader.skip(j);
                if (skip > 0) {
                    return skip;
                }
                m17252a();
            }
        }
        return 0L;
    }
}
