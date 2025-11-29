package com.bumptech.glide.k;

import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: StrictLineReader.java */
/* loaded from: classes.dex */
public class b implements Closeable {
    private static final byte t0 = 13;
    private static final byte u0 = 10;
    private final InputStream o0;
    private final Charset p0;
    private byte[] q0;
    private int r0;
    private int s0;

    /* compiled from: StrictLineReader.java */
    /* loaded from: classes.dex */
    class a extends ByteArrayOutputStream {
        a(int i) {
            super(i);
        }

        @Override // java.io.ByteArrayOutputStream
        public String toString() {
            int i = ((ByteArrayOutputStream) this).count;
            try {
                return new String(((ByteArrayOutputStream) this).buf, 0, (i <= 0 || ((ByteArrayOutputStream) this).buf[i + (-1)] != 13) ? ((ByteArrayOutputStream) this).count : i - 1, b.this.p0.name());
            } catch (UnsupportedEncodingException e) {
                throw new AssertionError(e);
            }
        }
    }

    public b(InputStream inputStream, Charset charset) {
        this(inputStream, 8192, charset);
    }

    private void S() throws IOException {
        InputStream inputStream = this.o0;
        byte[] bArr = this.q0;
        int read = inputStream.read(bArr, 0, bArr.length);
        if (read != -1) {
            this.r0 = 0;
            this.s0 = read;
            return;
        }
        throw new EOFException();
    }

    public boolean Q() {
        return this.s0 == -1;
    }

    public String R() throws IOException {
        int i;
        int i2;
        synchronized (this.o0) {
            if (this.q0 != null) {
                if (this.r0 >= this.s0) {
                    S();
                }
                for (int i3 = this.r0; i3 != this.s0; i3++) {
                    if (this.q0[i3] == 10) {
                        if (i3 != this.r0) {
                            i2 = i3 - 1;
                            if (this.q0[i2] == 13) {
                                String str = new String(this.q0, this.r0, i2 - this.r0, this.p0.name());
                                this.r0 = i3 + 1;
                                return str;
                            }
                        }
                        i2 = i3;
                        String str2 = new String(this.q0, this.r0, i2 - this.r0, this.p0.name());
                        this.r0 = i3 + 1;
                        return str2;
                    }
                }
                a aVar = new a((this.s0 - this.r0) + 80);
                loop1: while (true) {
                    aVar.write(this.q0, this.r0, this.s0 - this.r0);
                    this.s0 = -1;
                    S();
                    i = this.r0;
                    while (i != this.s0) {
                        if (this.q0[i] == 10) {
                            break loop1;
                        }
                        i++;
                    }
                }
                if (i != this.r0) {
                    aVar.write(this.q0, this.r0, i - this.r0);
                }
                this.r0 = i + 1;
                return aVar.toString();
            }
            throw new IOException("LineReader is closed");
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        synchronized (this.o0) {
            if (this.q0 != null) {
                this.q0 = null;
                this.o0.close();
            }
        }
    }

    public b(InputStream inputStream, int i, Charset charset) {
        if (inputStream == null || charset == null) {
            throw new NullPointerException();
        } else if (i < 0) {
            throw new IllegalArgumentException("capacity <= 0");
        } else if (charset.equals(c.f3711a)) {
            this.o0 = inputStream;
            this.p0 = charset;
            this.q0 = new byte[i];
        } else {
            throw new IllegalArgumentException("Unsupported encoding");
        }
    }
}
