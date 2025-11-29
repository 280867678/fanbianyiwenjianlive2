package com;

import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;

/* compiled from: ۖۖۢۖۖۖۢۢۢۢۢۖۢۢۢۢۢۢۖۖۖۖۢۢۖۖۢۢۖۖ */
/* renamed from: com.rI */
/* loaded from: classes6.dex */
public class C11429rI implements Closeable {

    /* renamed from: a */
    public final InputStream f39131a;

    /* renamed from: b */
    public final Charset f39132b;

    /* renamed from: c */
    public byte[] f39133c;

    /* renamed from: d */
    public int f39134d;

    /* renamed from: e */
    public int f39135e;

    public C11429rI(InputStream inputStream, Charset charset) {
        if (inputStream == null || charset == null) {
            throw null;
        } else if (charset.equals(C11488sO.f39323a)) {
            this.f39131a = inputStream;
            this.f39132b = charset;
            this.f39133c = new byte[8192];
        } else {
            throw new IllegalArgumentException("Unsupported encoding");
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this.f39131a) {
            if (this.f39133c != null) {
                this.f39133c = null;
                this.f39131a.close();
            }
        }
    }

    /* renamed from: j */
    public final void m33578j() {
        InputStream inputStream = this.f39131a;
        byte[] bArr = this.f39133c;
        int read = inputStream.read(bArr, 0, bArr.length);
        if (read != -1) {
            this.f39134d = 0;
            this.f39135e = read;
            return;
        }
        throw new EOFException();
    }

    /* renamed from: k */
    public String m33577k() {
        int i;
        int i2;
        synchronized (this.f39131a) {
            if (this.f39133c != null) {
                if (this.f39134d >= this.f39135e) {
                    m33578j();
                }
                for (int i3 = this.f39134d; i3 != this.f39135e; i3++) {
                    if (this.f39133c[i3] == 10) {
                        if (i3 != this.f39134d) {
                            i2 = i3 - 1;
                            if (this.f39133c[i2] == 13) {
                                String str = new String(this.f39133c, this.f39134d, i2 - this.f39134d, this.f39132b.name());
                                this.f39134d = i3 + 1;
                                return str;
                            }
                        }
                        i2 = i3;
                        String str2 = new String(this.f39133c, this.f39134d, i2 - this.f39134d, this.f39132b.name());
                        this.f39134d = i3 + 1;
                        return str2;
                    }
                }
                C11428rH rHVar = new C11428rH(this, (this.f39135e - this.f39134d) + 80);
                loop1: while (true) {
                    rHVar.write(this.f39133c, this.f39134d, this.f39135e - this.f39134d);
                    this.f39135e = -1;
                    m33578j();
                    i = this.f39134d;
                    while (i != this.f39135e) {
                        if (this.f39133c[i] == 10) {
                            break loop1;
                        }
                        i++;
                    }
                }
                if (i != this.f39134d) {
                    rHVar.write(this.f39133c, this.f39134d, i - this.f39134d);
                }
                this.f39134d = i + 1;
                return rHVar.toString();
            }
            throw new IOException("LineReader is closed");
        }
    }
}
