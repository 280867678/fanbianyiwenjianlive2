package org.jsoup.internal;

import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import org.jsoup.helper.Validate;

public final class ConstrainableInputStream extends BufferedInputStream {
    private static final int DefaultSize = 32768;
    private final boolean capped;
    private boolean interrupted;
    private final int maxSize;
    private int remaining;
    private long startTime;
    private long timeout = null;

    private ConstrainableInputStream(InputStream inputStream, int i, int i2) {
        super(inputStream, i);
        inputStream = true;
        Validate.isTrue(i2 >= 0);
        this.maxSize = i2;
        this.remaining = i2;
        if (i2 == 0) {
            inputStream = null;
        }
        this.capped = inputStream;
        this.startTime = System.nanoTime();
    }

    public static ConstrainableInputStream wrap(InputStream inputStream, int i, int i2) {
        if (inputStream instanceof ConstrainableInputStream) {
            return (ConstrainableInputStream) inputStream;
        }
        return new ConstrainableInputStream(inputStream, i, i2);
    }

    public int read(byte[] r3, int r4, int r5) throws java.io.IOException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r2 = this;
        r0 = r2.interrupted;
        r1 = -1;
        if (r0 != 0) goto L_0x003b;
    L_0x0005:
        r0 = r2.capped;
        if (r0 == 0) goto L_0x000e;
    L_0x0009:
        r0 = r2.remaining;
        if (r0 > 0) goto L_0x000e;
    L_0x000d:
        goto L_0x003b;
    L_0x000e:
        r0 = java.lang.Thread.interrupted();
        if (r0 == 0) goto L_0x0018;
    L_0x0014:
        r3 = 1;
        r2.interrupted = r3;
        return r1;
    L_0x0018:
        r0 = r2.expired();
        if (r0 != 0) goto L_0x0033;
    L_0x001e:
        r0 = r2.capped;
        if (r0 == 0) goto L_0x0027;
    L_0x0022:
        r0 = r2.remaining;
        if (r5 <= r0) goto L_0x0027;
    L_0x0026:
        r5 = r0;
    L_0x0027:
        r3 = super.read(r3, r4, r5);	 Catch:{ SocketTimeoutException -> 0x0031 }
        r4 = r2.remaining;	 Catch:{ SocketTimeoutException -> 0x0031 }
        r4 = r4 - r3;	 Catch:{ SocketTimeoutException -> 0x0031 }
        r2.remaining = r4;	 Catch:{ SocketTimeoutException -> 0x0031 }
        return r3;
    L_0x0031:
        r3 = 0;
        return r3;
    L_0x0033:
        r3 = new java.net.SocketTimeoutException;
        r4 = "Read timeout";
        r3.<init>(r4);
        throw r3;
    L_0x003b:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.jsoup.internal.ConstrainableInputStream.read(byte[], int, int):int");
    }

    public ByteBuffer readToByteBuffer(int i) throws IOException {
        Object obj = 1;
        Validate.isTrue(i >= 0, "maxSize must be 0 (unlimited) or larger");
        if (i <= 0) {
            obj = null;
        }
        int i2 = 32768;
        if (obj != null && i < 32768) {
            i2 = i;
        }
        byte[] bArr = new byte[i2];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(i2);
        while (true) {
            i2 = read(bArr);
            if (i2 == -1) {
                break;
            }
            if (obj != null) {
                if (i2 >= i) {
                    break;
                }
                i -= i2;
            }
            byteArrayOutputStream.write(bArr, 0, i2);
            return ByteBuffer.wrap(byteArrayOutputStream.toByteArray());
        }
        byteArrayOutputStream.write(bArr, 0, i);
        return ByteBuffer.wrap(byteArrayOutputStream.toByteArray());
    }

    public void reset() throws IOException {
        super.reset();
        this.remaining = this.maxSize - this.markpos;
    }

    public ConstrainableInputStream timeout(long j, long j2) {
        this.startTime = j;
        this.timeout = j2 * 1000000;
        return this;
    }

    private boolean expired() {
        boolean z = false;
        if (this.timeout == 0) {
            return false;
        }
        if (System.nanoTime() - this.startTime > this.timeout) {
            z = true;
        }
        return z;
    }
}
