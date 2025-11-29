package com;

import java.io.Writer;

/* compiled from: ۢۢۖۢۖۢۢۢۢۢۢۖۖۖۢۖۖۢۖۢۢۢۖۢۢۢۖۢۢۖ */
/* renamed from: com.rP */
/* loaded from: classes6.dex */
public class C11436rP extends Writer {

    /* renamed from: a */
    public final String f39157a;

    /* renamed from: b */
    public StringBuilder f39158b = new StringBuilder(128);

    public C11436rP(String str) {
        this.f39157a = str;
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        m33560j();
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
        m33560j();
    }

    /* renamed from: j */
    public final void m33560j() {
        if (this.f39158b.length() > 0) {
            this.f39158b.toString();
            StringBuilder sb = this.f39158b;
            sb.delete(0, sb.length());
        }
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i, int i2) {
        for (int i3 = 0; i3 < i2; i3++) {
            char c = cArr[i + i3];
            if (c == '\n') {
                m33560j();
            } else {
                this.f39158b.append(c);
            }
        }
    }
}
