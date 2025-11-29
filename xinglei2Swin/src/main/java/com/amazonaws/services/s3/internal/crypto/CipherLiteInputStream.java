package com.amazonaws.services.s3.internal.crypto;

import com.amazonaws.internal.SdkFilterInputStream;
import java.io.IOException;
import java.io.InputStream;

@Deprecated
public class CipherLiteInputStream extends SdkFilterInputStream {
    private static final int BYTE_MASK = 255;
    private static final int DEFAULT_IN_BUFFER_SIZE = 512;
    private static final int MAX_RETRY = 1000;
    private final byte[] bufin;
    private byte[] bufout;
    private CipherLite cipherLite;
    private int currPos;
    private boolean eof;
    private final boolean lastMultiPart;
    private int maxPos;
    private final boolean multipart;

    public CipherLiteInputStream(InputStream inputStream, CipherLite cipherLite) {
        this(inputStream, cipherLite, 512, false, false);
    }

    public CipherLiteInputStream(InputStream inputStream, CipherLite cipherLite, int i) {
        this(inputStream, cipherLite, i, false, false);
    }

    public CipherLiteInputStream(InputStream inputStream, CipherLite cipherLite, int i, boolean z, boolean z2) {
        super(inputStream);
        this.eof = false;
        this.currPos = 0;
        this.maxPos = 0;
        if (z2) {
            if (!z) {
                throw new IllegalArgumentException("lastMultiPart can only be true if multipart is true");
            }
        }
        this.multipart = z;
        this.lastMultiPart = z2;
        this.cipherLite = cipherLite;
        if (i <= 0 || i % 512 != null) {
            cipherLite = new StringBuilder();
            cipherLite.append("buffsize (");
            cipherLite.append(i);
            cipherLite.append(") must be a positive multiple of ");
            cipherLite.append(512);
            throw new IllegalArgumentException(cipherLite.toString());
        }
        this.bufin = new byte[i];
    }

    protected CipherLiteInputStream(InputStream inputStream) {
        this(inputStream, CipherLite.NULL, 512, false, false);
    }

    public int read() throws IOException {
        if (this.currPos >= this.maxPos) {
            if (this.eof) {
                return -1;
            }
            int i = 0;
            while (i <= 1000) {
                int nextChunk = nextChunk();
                i++;
                if (nextChunk != 0) {
                    if (nextChunk == -1) {
                        return -1;
                    }
                }
            }
            throw new IOException("exceeded maximum number of attempts to read next chunk of data");
        }
        byte[] bArr = this.bufout;
        int i2 = this.currPos;
        this.currPos = i2 + 1;
        return bArr[i2] & 255;
    }

    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    public int read(byte[] bArr, int i, int i2) throws IOException {
        int i3;
        if (this.currPos >= this.maxPos) {
            if (this.eof) {
                return -1;
            }
            i3 = 0;
            while (i3 <= 1000) {
                int nextChunk = nextChunk();
                i3++;
                if (nextChunk != 0) {
                    if (nextChunk == -1) {
                        return -1;
                    }
                }
            }
            throw new IOException("exceeded maximum number of attempts to read next chunk of data");
        }
        if (i2 <= 0) {
            return 0;
        }
        i3 = this.maxPos - this.currPos;
        if (i2 >= i3) {
            i2 = i3;
        }
        System.arraycopy(this.bufout, this.currPos, bArr, i, i2);
        this.currPos += i2;
        return i2;
    }

    public long skip(long j) throws IOException {
        abortIfNeeded();
        long j2 = (long) (this.maxPos - this.currPos);
        if (j > j2) {
            j = j2;
        }
        if (j < 0) {
            return 0;
        }
        this.currPos = (int) (((long) this.currPos) + j);
        return j;
    }

    public int available() {
        abortIfNeeded();
        return this.maxPos - this.currPos;
    }

    public void close() throws java.io.IOException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r1 = this;
        r0 = r1.in;
        r0.close();
        r0 = r1.multipart;
        if (r0 != 0) goto L_0x001a;
    L_0x0009:
        r0 = r1.cipherLite;
        r0 = r0.getCipherAlgorithm();
        r0 = com.amazonaws.services.s3.internal.crypto.S3CryptoScheme.isAesGcm(r0);
        if (r0 != 0) goto L_0x001a;
    L_0x0015:
        r0 = r1.cipherLite;	 Catch:{ BadPaddingException -> 0x001a, BadPaddingException -> 0x001a }
        r0.doFinal();	 Catch:{ BadPaddingException -> 0x001a, BadPaddingException -> 0x001a }
    L_0x001a:
        r0 = 0;
        r1.currPos = r0;
        r1.maxPos = r0;
        r1.abortIfNeeded();
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amazonaws.services.s3.internal.crypto.CipherLiteInputStream.close():void");
    }

    public boolean markSupported() {
        abortIfNeeded();
        return this.in.markSupported() && this.cipherLite.markSupported();
    }

    public void mark(int i) {
        abortIfNeeded();
        this.in.mark(i);
        this.cipherLite.mark();
    }

    public void reset() throws IOException {
        abortIfNeeded();
        this.in.reset();
        this.cipherLite.reset();
        resetInternal();
    }

    final void resetInternal() {
        if (markSupported()) {
            this.currPos = 0;
            this.maxPos = 0;
            this.eof = false;
        }
    }

    private int nextChunk() throws java.io.IOException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r4 = this;
        r4.abortIfNeeded();
        r0 = r4.eof;
        r1 = -1;
        if (r0 == 0) goto L_0x0009;
    L_0x0008:
        return r1;
    L_0x0009:
        r0 = 0;
        r4.bufout = r0;
        r0 = r4.in;
        r2 = r4.bufin;
        r0 = r0.read(r2);
        r2 = 0;
        if (r0 != r1) goto L_0x004e;
    L_0x0017:
        r0 = 1;
        r4.eof = r0;
        r0 = r4.multipart;
        if (r0 == 0) goto L_0x0022;
    L_0x001e:
        r0 = r4.lastMultiPart;
        if (r0 == 0) goto L_0x004d;
    L_0x0022:
        r0 = r4.cipherLite;	 Catch:{ IllegalBlockSizeException -> 0x004d, BadPaddingException -> 0x0039 }
        r0 = r0.doFinal();	 Catch:{ IllegalBlockSizeException -> 0x004d, BadPaddingException -> 0x0039 }
        r4.bufout = r0;	 Catch:{ IllegalBlockSizeException -> 0x004d, BadPaddingException -> 0x0039 }
        r0 = r4.bufout;	 Catch:{ IllegalBlockSizeException -> 0x004d, BadPaddingException -> 0x0039 }
        if (r0 != 0) goto L_0x002f;	 Catch:{ IllegalBlockSizeException -> 0x004d, BadPaddingException -> 0x0039 }
    L_0x002e:
        return r1;	 Catch:{ IllegalBlockSizeException -> 0x004d, BadPaddingException -> 0x0039 }
    L_0x002f:
        r4.currPos = r2;	 Catch:{ IllegalBlockSizeException -> 0x004d, BadPaddingException -> 0x0039 }
        r0 = r4.bufout;	 Catch:{ IllegalBlockSizeException -> 0x004d, BadPaddingException -> 0x0039 }
        r0 = r0.length;	 Catch:{ IllegalBlockSizeException -> 0x004d, BadPaddingException -> 0x0039 }
        r4.maxPos = r0;	 Catch:{ IllegalBlockSizeException -> 0x004d, BadPaddingException -> 0x0039 }
        r0 = r4.maxPos;	 Catch:{ IllegalBlockSizeException -> 0x004d, BadPaddingException -> 0x0039 }
        return r0;
    L_0x0039:
        r0 = move-exception;
        r2 = r4.cipherLite;
        r2 = r2.getCipherAlgorithm();
        r2 = com.amazonaws.services.s3.internal.crypto.S3CryptoScheme.isAesGcm(r2);
        if (r2 != 0) goto L_0x0047;
    L_0x0046:
        goto L_0x004d;
    L_0x0047:
        r1 = new java.lang.SecurityException;
        r1.<init>(r0);
        throw r1;
    L_0x004d:
        return r1;
    L_0x004e:
        r1 = r4.cipherLite;
        r3 = r4.bufin;
        r0 = r1.update(r3, r2, r0);
        r4.bufout = r0;
        r4.currPos = r2;
        r0 = r4.bufout;
        if (r0 != 0) goto L_0x005f;
    L_0x005e:
        goto L_0x0060;
    L_0x005f:
        r2 = r0.length;
    L_0x0060:
        r4.maxPos = r2;
        r0 = r4.maxPos;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amazonaws.services.s3.internal.crypto.CipherLiteInputStream.nextChunk():int");
    }

    void renewCipherLite() {
        this.cipherLite = this.cipherLite.recreate();
    }
}
