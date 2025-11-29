package org.bouncycastle.crypto.engines;

public class VMPCKSA3Engine extends VMPCEngine {
    public String getAlgorithmName() {
        return "VMPC-KSA3";
    }

    protected void initKey(byte[] bArr, byte[] bArr2) {
        int i;
        this.s = (byte) 0;
        this.P = new byte[256];
        for (int i2 = 0; i2 < 256; i2++) {
            this.P[i2] = (byte) i2;
        }
        for (i = 0; i < 768; i++) {
            byte[] bArr3 = this.P;
            int i3 = i & 255;
            this.s = bArr3[((this.s + bArr3[i3]) + bArr[i % bArr.length]) & 255];
            byte b = bArr3[i3];
            byte b2 = this.s;
            bArr3[i3] = bArr3[b2 & 255];
            bArr3[b2 & 255] = b;
        }
        for (i = 0; i < 768; i++) {
            byte[] bArr4 = this.P;
            int i4 = i & 255;
            this.s = bArr4[((this.s + bArr4[i4]) + bArr2[i % bArr2.length]) & 255];
            byte b3 = bArr4[i4];
            byte b4 = this.s;
            bArr4[i4] = bArr4[b4 & 255];
            bArr4[b4 & 255] = b3;
        }
        for (int i5 = 0; i5 < 768; i5++) {
            byte[] bArr5 = this.P;
            i3 = i5 & 255;
            this.s = bArr5[((this.s + bArr5[i3]) + bArr[i5 % bArr.length]) & 255];
            b = bArr5[i3];
            b2 = this.s;
            bArr5[i3] = bArr5[b2 & 255];
            bArr5[b2 & 255] = b;
        }
        this.n = (byte) 0;
    }
}
