package com.google.common.p339io;

import com.google.common.annotations.GwtIncompatible;
import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;

@GwtIncompatible
/* renamed from: com.google.common.io.AppendableWriter */
/* loaded from: classes2.dex */
public class AppendableWriter extends Writer {

    /* renamed from: a */
    public final Appendable f25938a;

    /* renamed from: b */
    public boolean f25939b;

    /* renamed from: a */
    public final void m17300a() throws IOException {
        if (this.f25939b) {
            throw new IOException("Cannot write to a closed writer.");
        }
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f25939b = true;
        Appendable appendable = this.f25938a;
        if (appendable instanceof Closeable) {
            ((Closeable) appendable).close();
        }
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() throws IOException {
        m17300a();
        Appendable appendable = this.f25938a;
        if (appendable instanceof Flushable) {
            ((Flushable) appendable).flush();
        }
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i, int i2) throws IOException {
        m17300a();
        this.f25938a.append(new String(cArr, i, i2));
    }

    @Override // java.io.Writer
    public void write(int i) throws IOException {
        m17300a();
        this.f25938a.append((char) i);
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(char c) throws IOException {
        m17300a();
        this.f25938a.append(c);
        return this;
    }

    @Override // java.io.Writer
    public void write(String str) throws IOException {
        m17300a();
        this.f25938a.append(str);
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(CharSequence charSequence) throws IOException {
        m17300a();
        this.f25938a.append(charSequence);
        return this;
    }

    @Override // java.io.Writer
    public void write(String str, int i, int i2) throws IOException {
        m17300a();
        this.f25938a.append(str, i, i2 + i);
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(CharSequence charSequence, int i, int i2) throws IOException {
        m17300a();
        this.f25938a.append(charSequence, i, i2);
        return this;
    }
}
