package com.bumptech.glide.disklrucache;

import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;

/* loaded from: classes.dex */
public class StrictLineReader implements Closeable {

    /* renamed from: a */
    public final InputStream f11315a;

    /* renamed from: b */
    public final Charset f11316b;

    /* renamed from: c */
    public byte[] f11317c;

    /* renamed from: d */
    public int f11318d;

    /* renamed from: e */
    public int f11319e;

    public StrictLineReader(InputStream inputStream, Charset charset) {
        this(inputStream, 8192, charset);
    }

    /* renamed from: b */
    public boolean m33081b() {
        return this.f11319e == -1;
    }

    /* renamed from: c */
    public String m33080c() throws IOException {
        int i;
        int i2;
        synchronized (this.f11315a) {
            if (this.f11317c != null) {
                if (this.f11318d >= this.f11319e) {
                    m33083a();
                }
                for (int i3 = this.f11318d; i3 != this.f11319e; i3++) {
                    if (this.f11317c[i3] == 10) {
                        if (i3 != this.f11318d) {
                            i2 = i3 - 1;
                            if (this.f11317c[i2] == 13) {
                                String str = new String(this.f11317c, this.f11318d, i2 - this.f11318d, this.f11316b.name());
                                this.f11318d = i3 + 1;
                                return str;
                            }
                        }
                        i2 = i3;
                        String str2 = new String(this.f11317c, this.f11318d, i2 - this.f11318d, this.f11316b.name());
                        this.f11318d = i3 + 1;
                        return str2;
                    }
                }
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream((this.f11319e - this.f11318d) + 80) { // from class: com.bumptech.glide.disklrucache.StrictLineReader.1
                    @Override // java.io.ByteArrayOutputStream
                    public String toString() {
                        int i4 = ((ByteArrayOutputStream) this).count;
                        try {
                            return new String(((ByteArrayOutputStream) this).buf, 0, (i4 <= 0 || ((ByteArrayOutputStream) this).buf[i4 + (-1)] != 13) ? ((ByteArrayOutputStream) this).count : i4 - 1, StrictLineReader.this.f11316b.name());
                        } catch (UnsupportedEncodingException e) {
                            throw new AssertionError(e);
                        }
                    }
                };
                loop1: while (true) {
                    byteArrayOutputStream.write(this.f11317c, this.f11318d, this.f11319e - this.f11318d);
                    this.f11319e = -1;
                    m33083a();
                    i = this.f11318d;
                    while (i != this.f11319e) {
                        if (this.f11317c[i] == 10) {
                            break loop1;
                        }
                        i++;
                    }
                }
                if (i != this.f11318d) {
                    byteArrayOutputStream.write(this.f11317c, this.f11318d, i - this.f11318d);
                }
                this.f11318d = i + 1;
                return byteArrayOutputStream.toString();
            }
            throw new IOException("LineReader is closed");
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        synchronized (this.f11315a) {
            if (this.f11317c != null) {
                this.f11317c = null;
                this.f11315a.close();
            }
        }
    }

    public StrictLineReader(InputStream inputStream, int i, Charset charset) {
        if (inputStream == null || charset == null) {
            throw new NullPointerException();
        } else if (i < 0) {
            throw new IllegalArgumentException("capacity <= 0");
        } else if (charset.equals(Util.f11320a)) {
            this.f11315a = inputStream;
            this.f11316b = charset;
            this.f11317c = new byte[i];
        } else {
            throw new IllegalArgumentException("Unsupported encoding");
        }
    }

    /* renamed from: a */
    public final void m33083a() throws IOException {
        InputStream inputStream = this.f11315a;
        byte[] bArr = this.f11317c;
        int read = inputStream.read(bArr, 0, bArr.length);
        if (read != -1) {
            this.f11318d = 0;
            this.f11319e = read;
            return;
        }
        throw new EOFException();
    }
}
