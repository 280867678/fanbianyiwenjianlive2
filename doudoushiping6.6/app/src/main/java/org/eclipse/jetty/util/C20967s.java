package org.eclipse.jetty.util;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: org.eclipse.jetty.util.s */
/* loaded from: classes.dex */
public class C20967s extends BufferedInputStream {

    /* renamed from: a */
    boolean f65351a;

    /* renamed from: b */
    boolean f65352b;

    public C20967s(InputStream inputStream) {
        super(inputStream);
    }

    public C20967s(InputStream inputStream, int i) {
        super(inputStream, i);
    }

    /* renamed from: a */
    public String m3006a() throws IOException {
        mark(this.buf.length);
        while (true) {
            int read = super.read();
            if (read == -1) {
                int i = this.markpos;
                this.markpos = -1;
                if (this.pos > i) {
                    return new String(this.buf, i, this.pos - i, C20975u.f65399h);
                }
                return null;
            } else if (read == 13) {
                int i2 = this.pos;
                if (!this.f65351a || this.pos >= this.count) {
                    this.f65352b = true;
                } else if (this.buf[this.pos] == 10) {
                    this.pos++;
                }
                int i3 = this.markpos;
                this.markpos = -1;
                return new String(this.buf, i3, (i2 - i3) - 1, C20975u.f65399h);
            } else if (read == 10) {
                if (this.f65352b) {
                    this.f65352b = false;
                    this.f65351a = true;
                    this.markpos++;
                } else {
                    int i4 = this.markpos;
                    this.markpos = -1;
                    return new String(this.buf, i4, (this.pos - i4) - 1, C20975u.f65399h);
                }
            }
        }
    }

    @Override // java.io.BufferedInputStream, java.io.FilterInputStream, java.io.InputStream
    public synchronized int read() throws IOException {
        int read;
        read = super.read();
        if (this.f65352b) {
            this.f65352b = false;
            if (this.f65351a && read == 10) {
                read = super.read();
            }
        }
        return read;
    }

    @Override // java.io.BufferedInputStream, java.io.FilterInputStream, java.io.InputStream
    public synchronized int read(byte[] bArr, int i, int i2) throws IOException {
        if (this.f65352b && i2 > 0) {
            this.f65352b = false;
            if (this.f65351a) {
                int read = super.read();
                if (read == -1) {
                    return -1;
                }
                if (read != 10) {
                    bArr[i] = (byte) (read & 255);
                    return super.read(bArr, i + 1, i2 - 1) + 1;
                }
            }
        }
        return super.read(bArr, i, i2);
    }
}
