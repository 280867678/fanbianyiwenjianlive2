package org.bouncycastle.crypto.prng;

import java.security.SecureRandom;

public class FixedSecureRandom extends SecureRandom {
    private byte[] _data;
    private int _index;
    private int _intPad;

    public FixedSecureRandom(boolean z, byte[] bArr) {
        this(z, new byte[][]{bArr});
    }

    public FixedSecureRandom(boolean r4, byte[][] r5) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r3 = this;
        r3.<init>();
        r0 = new java.io.ByteArrayOutputStream;
        r0.<init>();
        r1 = 0;
    L_0x0009:
        r2 = r5.length;
        if (r1 == r2) goto L_0x001c;
    L_0x000c:
        r2 = r5[r1];	 Catch:{ IOException -> 0x0014 }
        r0.write(r2);	 Catch:{ IOException -> 0x0014 }
        r1 = r1 + 1;
        goto L_0x0009;
    L_0x0014:
        r4 = new java.lang.IllegalArgumentException;
        r5 = "can't save value array.";
        r4.<init>(r5);
        throw r4;
    L_0x001c:
        r5 = r0.toByteArray();
        r3._data = r5;
        if (r4 == 0) goto L_0x002b;
    L_0x0024:
        r4 = r3._data;
        r4 = r4.length;
        r4 = r4 % 4;
        r3._intPad = r4;
    L_0x002b:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.crypto.prng.FixedSecureRandom.<init>(boolean, byte[][]):void");
    }

    public FixedSecureRandom(byte[] bArr) {
        this(false, new byte[][]{bArr});
    }

    public FixedSecureRandom(byte[][] bArr) {
        this(false, bArr);
    }

    private int nextValue() {
        byte[] bArr = this._data;
        int i = this._index;
        this._index = i + 1;
        return bArr[i] & 255;
    }

    public byte[] generateSeed(int i) {
        byte[] bArr = new byte[i];
        nextBytes(bArr);
        return bArr;
    }

    public boolean isExhausted() {
        return this._index == this._data.length;
    }

    public void nextBytes(byte[] bArr) {
        System.arraycopy(this._data, this._index, bArr, 0, bArr.length);
        this._index += bArr.length;
    }

    public int nextInt() {
        int nextValue = ((nextValue() << 24) | 0) | (nextValue() << 16);
        int i = this._intPad;
        if (i == 2) {
            this._intPad = i - 1;
        } else {
            nextValue |= nextValue() << 8;
        }
        i = this._intPad;
        if (i != 1) {
            return nextValue | nextValue();
        }
        this._intPad = i - 1;
        return nextValue;
    }

    public long nextLong() {
        return ((((((((((long) nextValue()) << 56) | 0) | (((long) nextValue()) << 48)) | (((long) nextValue()) << 40)) | (((long) nextValue()) << 32)) | (((long) nextValue()) << 24)) | (((long) nextValue()) << 16)) | (((long) nextValue()) << 8)) | ((long) nextValue());
    }
}
