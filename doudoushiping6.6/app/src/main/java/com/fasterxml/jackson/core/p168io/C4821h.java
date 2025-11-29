package com.fasterxml.jackson.core.p168io;

import com.fasterxml.jackson.core.util.C4830a;
import com.fasterxml.jackson.core.util.C4837h;
import java.io.Writer;

/* renamed from: com.fasterxml.jackson.core.io.h */
/* loaded from: classes3.dex */
public final class C4821h extends Writer {

    /* renamed from: a */
    private final C4837h f14408a;

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
    }

    public C4821h(C4830a aVar) {
        this.f14408a = new C4837h(aVar);
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(char c) {
        write(c);
        return this;
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(CharSequence charSequence) {
        String charSequence2 = charSequence.toString();
        this.f14408a.m53919b(charSequence2, 0, charSequence2.length());
        return this;
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(CharSequence charSequence, int i, int i2) {
        String charSequence2 = charSequence.subSequence(i, i2).toString();
        this.f14408a.m53919b(charSequence2, 0, charSequence2.length());
        return this;
    }

    @Override // java.io.Writer
    public void write(char[] cArr) {
        this.f14408a.m53914c(cArr, 0, cArr.length);
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i, int i2) {
        this.f14408a.m53914c(cArr, i, i2);
    }

    @Override // java.io.Writer
    public void write(int i) {
        this.f14408a.m53921b((char) i);
    }

    @Override // java.io.Writer
    public void write(String str) {
        this.f14408a.m53919b(str, 0, str.length());
    }

    @Override // java.io.Writer
    public void write(String str, int i, int i2) {
        this.f14408a.m53919b(str, i, i2);
    }

    /* renamed from: a */
    public String m54046a() {
        String h = this.f14408a.m53905h();
        this.f14408a.m53930a();
        return h;
    }
}
