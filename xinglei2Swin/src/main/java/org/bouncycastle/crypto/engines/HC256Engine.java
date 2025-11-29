package org.bouncycastle.crypto.engines;

import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.StreamCipher;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.params.ParametersWithIV;

public class HC256Engine implements StreamCipher {
    private byte[] buf = new byte[4];
    private int cnt = 0;
    private int idx = 0;
    private boolean initialised;
    private byte[] iv;
    private byte[] key;
    private int[] p = new int[1024];
    private int[] q = new int[1024];

    private byte getByte() {
        if (this.idx == 0) {
            int step = step();
            byte[] bArr = this.buf;
            bArr[0] = (byte) (step & 255);
            step >>= 8;
            bArr[1] = (byte) (step & 255);
            step >>= 8;
            bArr[2] = (byte) (step & 255);
            bArr[3] = (byte) ((step >> 8) & 255);
        }
        byte[] bArr2 = this.buf;
        int i = this.idx;
        byte b = bArr2[i];
        this.idx = 3 & (i + 1);
        return b;
    }

    private void init() {
        byte[] bArr = this.key;
        int i = 16;
        if (bArr.length != 32) {
            if (bArr.length != 16) {
                throw new IllegalArgumentException("The key must be 128/256 bits long");
            }
        }
        if (this.iv.length >= 16) {
            Object obj;
            int i2;
            int i3;
            Object obj2 = this.key;
            if (obj2.length != 32) {
                obj = new byte[32];
                System.arraycopy(obj2, 0, obj, 0, obj2.length);
                obj2 = this.key;
                System.arraycopy(obj2, 0, obj, 16, obj2.length);
                this.key = obj;
            }
            obj2 = this.iv;
            if (obj2.length < 32) {
                obj = new byte[32];
                System.arraycopy(obj2, 0, obj, 0, obj2.length);
                obj2 = this.iv;
                System.arraycopy(obj2, 0, obj, obj2.length, obj.length - obj2.length);
                this.iv = obj;
            }
            this.idx = 0;
            this.cnt = 0;
            obj = new int[2560];
            for (i2 = 0; i2 < 32; i2++) {
                i3 = i2 >> 2;
                obj[i3] = obj[i3] | ((this.key[i2] & 255) << ((i2 & 3) * 8));
            }
            for (i2 = 0; i2 < 32; i2++) {
                i3 = (i2 >> 2) + 8;
                obj[i3] = obj[i3] | ((this.iv[i2] & 255) << ((i2 & 3) * 8));
            }
            while (i < 2560) {
                int i4 = obj[i - 2];
                i2 = obj[i - 15];
                obj[i] = (((((i4 >>> 10) ^ (rotateRight(i4, 17) ^ rotateRight(i4, 19))) + obj[i - 7]) + ((i2 >>> 3) ^ (rotateRight(i2, 7) ^ rotateRight(i2, 18)))) + obj[i - 16]) + i;
                i++;
            }
            System.arraycopy(obj, 512, this.p, 0, 1024);
            System.arraycopy(obj, 1536, this.q, 0, 1024);
            for (int i5 = 0; i5 < 4096; i5++) {
                step();
            }
            this.cnt = 0;
            return;
        }
        throw new IllegalArgumentException("The IV must be at least 128 bits long");
    }

    private static int rotateRight(int i, int i2) {
        return (i << (-i2)) | (i >>> i2);
    }

    private int step() {
        int i;
        int i2 = this.cnt;
        int i3 = i2 & 1023;
        int[] iArr;
        int i4;
        int i5;
        int rotateRight;
        int[] iArr2;
        int i6;
        if (i2 < 1024) {
            iArr = this.p;
            i = iArr[(i3 - 3) & 1023];
            i4 = iArr[(i3 - 1023) & 1023];
            i5 = iArr[i3];
            rotateRight = iArr[(i3 - 10) & 1023] + (rotateRight(i4, 23) ^ rotateRight(i, 10));
            iArr2 = this.q;
            iArr[i3] = i5 + (rotateRight + iArr2[(i ^ i4) & 1023]);
            iArr = this.p;
            i6 = iArr[(i3 - 12) & 1023];
            i = ((iArr2[i6 & 255] + iArr2[((i6 >> 8) & 255) + 256]) + iArr2[((i6 >> 16) & 255) + 512]) + iArr2[((i6 >> 24) & 255) + 768];
            i2 = iArr[i3];
        } else {
            iArr = this.q;
            i = iArr[(i3 - 3) & 1023];
            i4 = iArr[(i3 - 1023) & 1023];
            i5 = iArr[i3];
            rotateRight = iArr[(i3 - 10) & 1023] + (rotateRight(i4, 23) ^ rotateRight(i, 10));
            iArr2 = this.p;
            iArr[i3] = i5 + (rotateRight + iArr2[(i ^ i4) & 1023]);
            iArr = this.q;
            i6 = iArr[(i3 - 12) & 1023];
            i = ((iArr2[i6 & 255] + iArr2[((i6 >> 8) & 255) + 256]) + iArr2[((i6 >> 16) & 255) + 512]) + iArr2[((i6 >> 24) & 255) + 768];
            i2 = iArr[i3];
        }
        i2 ^= i;
        this.cnt = (this.cnt + 1) & 2047;
        return i2;
    }

    public String getAlgorithmName() {
        return "HC-256";
    }

    public void init(boolean z, CipherParameters cipherParameters) throws IllegalArgumentException {
        CipherParameters parameters;
        if (cipherParameters instanceof ParametersWithIV) {
            ParametersWithIV parametersWithIV = (ParametersWithIV) cipherParameters;
            this.iv = parametersWithIV.getIV();
            parameters = parametersWithIV.getParameters();
        } else {
            this.iv = new byte[0];
            parameters = cipherParameters;
        }
        if (parameters instanceof KeyParameter) {
            this.key = ((KeyParameter) parameters).getKey();
            init();
            this.initialised = true;
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Invalid parameter passed to HC256 init - ");
        stringBuilder.append(cipherParameters.getClass().getName());
        throw new IllegalArgumentException(stringBuilder.toString());
    }

    public int processBytes(byte[] bArr, int i, int i2, byte[] bArr2, int i3) throws DataLengthException {
        if (!this.initialised) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(getAlgorithmName());
            stringBuilder.append(" not initialised");
            throw new IllegalStateException(stringBuilder.toString());
        } else if (i + i2 > bArr.length) {
            throw new DataLengthException("input buffer too short");
        } else if (i3 + i2 <= bArr2.length) {
            for (int i4 = 0; i4 < i2; i4++) {
                bArr2[i3 + i4] = (byte) (bArr[i + i4] ^ getByte());
            }
            return i2;
        } else {
            throw new OutputLengthException("output buffer too short");
        }
    }

    public void reset() {
        init();
    }

    public byte returnByte(byte b) {
        return (byte) (b ^ getByte());
    }
}
