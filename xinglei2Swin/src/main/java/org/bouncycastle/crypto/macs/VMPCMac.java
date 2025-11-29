package org.bouncycastle.crypto.macs;

import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.Mac;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.params.ParametersWithIV;

public class VMPCMac implements Mac {
    private byte[] P = null;
    private byte[] T;
    private byte g;
    private byte n = (byte) 0;
    private byte s = (byte) 0;
    private byte[] workingIV;
    private byte[] workingKey;
    private byte x1;
    private byte x2;
    private byte x3;
    private byte x4;

    private void initKey(byte[] bArr, byte[] bArr2) {
        this.s = (byte) 0;
        this.P = new byte[256];
        for (int i = 0; i < 256; i++) {
            this.P[i] = (byte) i;
        }
        for (int i2 = 0; i2 < 768; i2++) {
            byte[] bArr3 = this.P;
            int i3 = i2 & 255;
            this.s = bArr3[((this.s + bArr3[i3]) + bArr[i2 % bArr.length]) & 255];
            byte b = bArr3[i3];
            byte b2 = this.s;
            bArr3[i3] = bArr3[b2 & 255];
            bArr3[b2 & 255] = b;
        }
        for (int i4 = 0; i4 < 768; i4++) {
            byte[] bArr4 = this.P;
            i3 = i4 & 255;
            this.s = bArr4[((this.s + bArr4[i3]) + bArr2[i4 % bArr2.length]) & 255];
            b = bArr4[i3];
            b2 = this.s;
            bArr4[i3] = bArr4[b2 & 255];
            bArr4[b2 & 255] = b;
        }
        this.n = (byte) 0;
    }

    public int doFinal(byte[] bArr, int i) throws DataLengthException, IllegalStateException {
        for (int i2 = 1; i2 < 25; i2++) {
            byte[] bArr2 = this.P;
            byte b = this.s;
            byte b2 = this.n;
            this.s = bArr2[(b + bArr2[b2 & 255]) & 255];
            b = this.x4;
            byte b3 = this.x3;
            this.x4 = bArr2[((b + b3) + i2) & 255];
            b = this.x2;
            this.x3 = bArr2[((b3 + b) + i2) & 255];
            b3 = this.x1;
            this.x2 = bArr2[((b + b3) + i2) & 255];
            b = this.s;
            this.x1 = bArr2[((b3 + b) + i2) & 255];
            byte[] bArr3 = this.T;
            byte b4 = this.g;
            bArr3[b4 & 31] = (byte) (bArr3[b4 & 31] ^ this.x1);
            bArr3[(b4 + 1) & 31] = (byte) (bArr3[(b4 + 1) & 31] ^ this.x2);
            bArr3[(b4 + 2) & 31] = (byte) (bArr3[(b4 + 2) & 31] ^ this.x3);
            bArr3[(b4 + 3) & 31] = (byte) (bArr3[(b4 + 3) & 31] ^ this.x4);
            this.g = (byte) ((b4 + 4) & 31);
            b3 = bArr2[b2 & 255];
            bArr2[b2 & 255] = bArr2[b & 255];
            bArr2[b & 255] = b3;
            this.n = (byte) ((b2 + 1) & 255);
        }
        for (int i3 = 0; i3 < 768; i3++) {
            byte[] bArr4 = this.P;
            int i4 = i3 & 255;
            this.s = bArr4[((this.s + bArr4[i4]) + this.T[i3 & 31]) & 255];
            b2 = bArr4[i4];
            b4 = this.s;
            bArr4[i4] = bArr4[b4 & 255];
            bArr4[b4 & 255] = b2;
        }
        Object obj = new byte[20];
        for (int i5 = 0; i5 < 20; i5++) {
            bArr3 = this.P;
            int i6 = i5 & 255;
            this.s = bArr3[(this.s + bArr3[i6]) & 255];
            b4 = this.s;
            obj[i5] = bArr3[(bArr3[bArr3[b4 & 255] & 255] + 1) & 255];
            byte b5 = bArr3[i6];
            bArr3[i6] = bArr3[b4 & 255];
            bArr3[b4 & 255] = b5;
        }
        System.arraycopy(obj, 0, bArr, i, obj.length);
        reset();
        return obj.length;
    }

    public String getAlgorithmName() {
        return "VMPC-MAC";
    }

    public int getMacSize() {
        return 20;
    }

    public void init(CipherParameters cipherParameters) throws IllegalArgumentException {
        if (cipherParameters instanceof ParametersWithIV) {
            ParametersWithIV parametersWithIV = (ParametersWithIV) cipherParameters;
            KeyParameter keyParameter = (KeyParameter) parametersWithIV.getParameters();
            if (parametersWithIV.getParameters() instanceof KeyParameter) {
                this.workingIV = parametersWithIV.getIV();
                byte[] bArr = this.workingIV;
                if (bArr == null || bArr.length < 1 || bArr.length > 768) {
                    throw new IllegalArgumentException("VMPC-MAC requires 1 to 768 bytes of IV");
                }
                this.workingKey = keyParameter.getKey();
                reset();
                return;
            }
            throw new IllegalArgumentException("VMPC-MAC Init parameters must include a key");
        }
        throw new IllegalArgumentException("VMPC-MAC Init parameters must include an IV");
    }

    public void reset() {
        initKey(this.workingKey, this.workingIV);
        this.n = (byte) 0;
        this.x4 = (byte) 0;
        this.x3 = (byte) 0;
        this.x2 = (byte) 0;
        this.x1 = (byte) 0;
        this.g = (byte) 0;
        this.T = new byte[32];
        for (int i = 0; i < 32; i++) {
            this.T[i] = (byte) 0;
        }
    }

    public void update(byte b) throws IllegalStateException {
        byte[] bArr = this.P;
        byte b2 = this.s;
        byte b3 = this.n;
        this.s = bArr[(b2 + bArr[b3 & 255]) & 255];
        b2 = this.s;
        b = (byte) (b ^ bArr[(bArr[bArr[b2 & 255] & 255] + 1) & 255]);
        byte b4 = this.x4;
        byte b5 = this.x3;
        this.x4 = bArr[(b4 + b5) & 255];
        b4 = this.x2;
        this.x3 = bArr[(b5 + b4) & 255];
        b5 = this.x1;
        this.x2 = bArr[(b4 + b5) & 255];
        this.x1 = bArr[((b5 + b2) + b) & 255];
        byte[] bArr2 = this.T;
        b4 = this.g;
        bArr2[b4 & 31] = (byte) (bArr2[b4 & 31] ^ this.x1);
        bArr2[(b4 + 1) & 31] = (byte) (bArr2[(b4 + 1) & 31] ^ this.x2);
        bArr2[(b4 + 2) & 31] = (byte) (bArr2[(b4 + 2) & 31] ^ this.x3);
        bArr2[(b4 + 3) & 31] = (byte) (bArr2[(b4 + 3) & 31] ^ this.x4);
        this.g = (byte) ((b4 + 4) & 31);
        b = bArr[b3 & 255];
        bArr[b3 & 255] = bArr[b2 & 255];
        bArr[b2 & 255] = b;
        this.n = (byte) ((b3 + 1) & 255);
    }

    public void update(byte[] bArr, int i, int i2) throws DataLengthException, IllegalStateException {
        if (i + i2 <= bArr.length) {
            for (int i3 = 0; i3 < i2; i3++) {
                update(bArr[i + i3]);
            }
            return;
        }
        throw new DataLengthException("input buffer too short");
    }
}
