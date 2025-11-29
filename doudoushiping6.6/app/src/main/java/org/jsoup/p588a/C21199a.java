package org.jsoup.p588a;

import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.SocketTimeoutException;
import java.nio.ByteBuffer;
import org.jsoup.helper.C21220c;

/* renamed from: org.jsoup.a.a */
/* loaded from: classes.dex */
public final class C21199a extends BufferedInputStream {

    /* renamed from: a */
    private static final int f65799a = 32768;

    /* renamed from: b */
    private final boolean f65800b;

    /* renamed from: c */
    private final int f65801c;

    /* renamed from: d */
    private long f65802d;

    /* renamed from: e */
    private long f65803e = 0;

    /* renamed from: f */
    private int f65804f;

    /* renamed from: g */
    private boolean f65805g;

    private C21199a(InputStream inputStream, int i, int i2) {
        super(inputStream, i);
        boolean z = true;
        C21220c.m2333a(i2 >= 0);
        this.f65801c = i2;
        this.f65804f = i2;
        this.f65800b = i2 == 0 ? false : z;
        this.f65802d = System.nanoTime();
    }

    /* renamed from: a */
    public static C21199a m2532a(InputStream inputStream, int i, int i2) {
        if (inputStream instanceof C21199a) {
            return (C21199a) inputStream;
        }
        return new C21199a(inputStream, i, i2);
    }

    @Override // java.io.BufferedInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        int i3;
        if (this.f65805g || (this.f65800b && this.f65804f <= 0)) {
            return -1;
        }
        if (Thread.interrupted()) {
            this.f65805g = true;
            return -1;
        } else if (!m2535a()) {
            if (this.f65800b && i2 > (i3 = this.f65804f)) {
                i2 = i3;
            }
            try {
                int read = super.read(bArr, i, i2);
                this.f65804f -= read;
                return read;
            } catch (SocketTimeoutException unused) {
                return 0;
            }
        } else {
            throw new SocketTimeoutException("Read timeout");
        }
    }

    /* renamed from: a */
    public ByteBuffer m2534a(int i) throws IOException {
        boolean z = true;
        C21220c.m2332a(i >= 0, "maxSize must be 0 (unlimited) or larger");
        if (i <= 0) {
            z = false;
        }
        int i2 = 32768;
        if (z && i < 32768) {
            i2 = i;
        }
        byte[] bArr = new byte[i2];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(i2);
        while (true) {
            int read = read(bArr);
            if (read == -1) {
                break;
            }
            if (z) {
                if (read >= i) {
                    byteArrayOutputStream.write(bArr, 0, i);
                    break;
                }
                i -= read;
            }
            byteArrayOutputStream.write(bArr, 0, read);
        }
        return ByteBuffer.wrap(byteArrayOutputStream.toByteArray());
    }

    @Override // java.io.BufferedInputStream, java.io.FilterInputStream, java.io.InputStream
    public void reset() throws IOException {
        super.reset();
        this.f65804f = this.f65801c - this.markpos;
    }

    /* renamed from: a */
    public C21199a m2533a(long j, long j2) {
        this.f65802d = j;
        this.f65803e = j2 * 1000000;
        return this;
    }

    /* renamed from: a */
    private boolean m2535a() {
        return this.f65803e != 0 && System.nanoTime() - this.f65802d > this.f65803e;
    }
}
