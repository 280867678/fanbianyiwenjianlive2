package org.eclipse.jetty.util;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;

public class ReadLineInputStream extends BufferedInputStream {
    boolean _seenCRLF;
    boolean _skipLF;

    public ReadLineInputStream(InputStream inputStream) {
        super(inputStream);
    }

    public ReadLineInputStream(InputStream inputStream, int i) {
        super(inputStream, i);
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String readLine() throws java.io.IOException {
        /*
        r6 = this;
        r0 = r6.buf;
        r0 = r0.length;
        r6.mark(r0);
    L_0x0006:
        r0 = super.read();
        r1 = -1;
        if (r0 != r1) goto L_0x0024;
    L_0x000d:
        r0 = r6.markpos;
        r6.markpos = r1;
        r1 = r6.pos;
        if (r1 <= r0) goto L_0x0022;
    L_0x0015:
        r1 = new java.lang.String;
        r2 = r6.buf;
        r3 = r6.pos;
        r3 = r3 - r0;
        r4 = org.eclipse.jetty.util.StringUtil.__UTF8_CHARSET;
        r1.<init>(r2, r0, r3, r4);
        return r1;
    L_0x0022:
        r0 = 0;
        return r0;
    L_0x0024:
        r2 = 13;
        r3 = 10;
        r4 = 1;
        if (r0 != r2) goto L_0x0053;
    L_0x002b:
        r0 = r6.pos;
        r2 = r6._seenCRLF;
        if (r2 == 0) goto L_0x0041;
    L_0x0031:
        r2 = r6.count;
        if (r0 >= r2) goto L_0x0041;
    L_0x0035:
        r2 = r6.buf;
        r5 = r6.pos;
        r2 = r2[r5];
        if (r2 != r3) goto L_0x0043;
    L_0x003d:
        r5 = r5 + r4;
        r6.pos = r5;
        goto L_0x0043;
    L_0x0041:
        r6._skipLF = r4;
    L_0x0043:
        r2 = r6.markpos;
        r6.markpos = r1;
        r1 = new java.lang.String;
        r3 = r6.buf;
        r0 = r0 - r2;
        r0 = r0 - r4;
        r4 = org.eclipse.jetty.util.StringUtil.__UTF8_CHARSET;
        r1.<init>(r3, r2, r0, r4);
        return r1;
    L_0x0053:
        if (r0 != r3) goto L_0x0006;
    L_0x0055:
        r0 = r6._skipLF;
        if (r0 == 0) goto L_0x0064;
    L_0x0059:
        r0 = 0;
        r6._skipLF = r0;
        r6._seenCRLF = r4;
        r0 = r6.markpos;
        r0 = r0 + r4;
        r6.markpos = r0;
        goto L_0x0006;
    L_0x0064:
        r0 = r6.markpos;
        r6.markpos = r1;
        r1 = new java.lang.String;
        r2 = r6.buf;
        r3 = r6.pos;
        r3 = r3 - r0;
        r3 = r3 - r4;
        r4 = org.eclipse.jetty.util.StringUtil.__UTF8_CHARSET;
        r1.<init>(r2, r0, r3, r4);
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.util.ReadLineInputStream.readLine():java.lang.String");
    }

    public synchronized int read() throws IOException {
        int read;
        read = super.read();
        if (this._skipLF) {
            this._skipLF = false;
            if (this._seenCRLF && read == 10) {
                read = super.read();
            }
        }
        return read;
    }

    public synchronized int read(byte[] bArr, int i, int i2) throws IOException {
        if (this._skipLF && i2 > 0) {
            this._skipLF = false;
            if (this._seenCRLF) {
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
