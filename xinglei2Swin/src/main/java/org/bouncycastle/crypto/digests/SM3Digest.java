package org.bouncycastle.crypto.digests;

import org.bouncycastle.util.Memoable;
import org.bouncycastle.util.Pack;

public class SM3Digest extends GeneralDigest {
    private static final int BLOCK_SIZE = 16;
    private static final int DIGEST_LENGTH = 32;
    private static final int[] T = new int[64];
    private int[] V;
    private int[] W;
    private int[] inwords;
    private int xOff;

    static {
        int i = 0;
        while (true) {
            int i2 = 16;
            if (i >= 16) {
                break;
            }
            T[i] = (2043430169 >>> (32 - i)) | (2043430169 << i);
            i++;
        }
        while (i2 < 64) {
            i = i2 % 32;
            T[i2] = (2055708042 >>> (32 - i)) | (2055708042 << i);
            i2++;
        }
    }

    public SM3Digest() {
        this.V = new int[8];
        this.inwords = new int[16];
        this.W = new int[68];
        reset();
    }

    public SM3Digest(SM3Digest sM3Digest) {
        super(sM3Digest);
        this.V = new int[8];
        this.inwords = new int[16];
        this.W = new int[68];
        copyIn(sM3Digest);
    }

    private int FF0(int i, int i2, int i3) {
        return (i ^ i2) ^ i3;
    }

    private int FF1(int i, int i2, int i3) {
        return ((i & i3) | (i & i2)) | (i2 & i3);
    }

    private int GG0(int i, int i2, int i3) {
        return (i ^ i2) ^ i3;
    }

    private int GG1(int i, int i2, int i3) {
        return ((i ^ -1) & i3) | (i2 & i);
    }

    private int P0(int i) {
        return (i ^ ((i << 9) | (i >>> 23))) ^ ((i << 17) | (i >>> 15));
    }

    private int P1(int i) {
        return (i ^ ((i << 15) | (i >>> 17))) ^ ((i << 23) | (i >>> 9));
    }

    private void copyIn(SM3Digest sM3Digest) {
        Object obj = sM3Digest.V;
        Object obj2 = this.V;
        System.arraycopy(obj, 0, obj2, 0, obj2.length);
        obj = sM3Digest.inwords;
        obj2 = this.inwords;
        System.arraycopy(obj, 0, obj2, 0, obj2.length);
        this.xOff = sM3Digest.xOff;
    }

    public Memoable copy() {
        return new SM3Digest(this);
    }

    public int doFinal(byte[] bArr, int i) {
        finish();
        Pack.intToBigEndian(this.V, bArr, i);
        reset();
        return 32;
    }

    public String getAlgorithmName() {
        return "SM3";
    }

    public int getDigestSize() {
        return 32;
    }

    protected void processBlock() {
        int i;
        int i2;
        SM3Digest sM3Digest = this;
        int i3 = 0;
        while (true) {
            i = 16;
            if (i3 >= 16) {
                break;
            }
            sM3Digest.W[i3] = sM3Digest.inwords[i3];
            i3++;
        }
        for (i3 = 16; i3 < 68; i3++) {
            int[] iArr = sM3Digest.W;
            int i4 = iArr[i3 - 3];
            i4 = (i4 >>> 17) | (i4 << 15);
            i2 = iArr[i3 - 13];
            iArr[i3] = (P1(i4 ^ (iArr[i3 - 16] ^ iArr[i3 - 9])) ^ ((i2 >>> 25) | (i2 << 7))) ^ sM3Digest.W[i3 - 6];
        }
        int[] iArr2 = sM3Digest.V;
        int i5 = iArr2[0];
        i2 = iArr2[1];
        int i6 = iArr2[2];
        int i7 = iArr2[3];
        int i8 = iArr2[4];
        int i9 = iArr2[5];
        int i10 = iArr2[6];
        int i11 = iArr2[7];
        int i12 = i10;
        i3 = 0;
        int i13 = i2;
        i2 = i5;
        i5 = i13;
        int i14 = i7;
        i7 = i6;
        i6 = i14;
        int i15 = i9;
        i9 = i8;
        i8 = i15;
        while (i3 < i) {
            int i16 = (i2 << 12) | (i2 >>> 20);
            int i17 = (i16 + i9) + T[i3];
            i17 = (i17 << 7) | (i17 >>> 25);
            i16 = i17 ^ i16;
            int[] iArr3 = sM3Digest.W;
            int i18 = iArr3[i3];
            i = ((FF0(i2, i5, i7) + i6) + i16) + (i18 ^ iArr3[i3 + 4]);
            i5 = (i5 << 9) | (i5 >>> 23);
            i3++;
            i11 = i12;
            i12 = (i8 << 19) | (i8 >>> 13);
            i8 = i9;
            i9 = P0(((GG0(i9, i8, i12) + i11) + i17) + i18);
            i6 = i7;
            i7 = i5;
            i5 = i2;
            i2 = i;
            i = 16;
        }
        i = i5;
        i5 = i2;
        i2 = i6;
        i6 = i7;
        i7 = i8;
        i8 = i9;
        i3 = 16;
        while (i3 < 64) {
            i9 = (i5 << 12) | (i5 >>> 20);
            i16 = (i9 + i8) + T[i3];
            i16 = (i16 << 7) | (i16 >>> 25);
            i9 = i16 ^ i9;
            int[] iArr4 = sM3Digest.W;
            int i19 = iArr4[i3];
            i2 = ((FF1(i5, i, i6) + i2) + i9) + (i19 ^ iArr4[i3 + 4]);
            i = (i >>> 23) | (i << 9);
            i3++;
            i11 = i12;
            i12 = (i7 >>> 13) | (i7 << 19);
            i7 = i8;
            i8 = P0(((GG1(i8, i7, i12) + i11) + i16) + i19);
            i13 = i6;
            i6 = i;
            i = i5;
            i5 = i2;
            i2 = i13;
        }
        iArr2 = sM3Digest.V;
        iArr2[0] = i5 ^ iArr2[0];
        iArr2[1] = i ^ iArr2[1];
        iArr2[2] = iArr2[2] ^ i6;
        iArr2[3] = iArr2[3] ^ i2;
        iArr2[4] = iArr2[4] ^ i8;
        iArr2[5] = iArr2[5] ^ i7;
        iArr2[6] = iArr2[6] ^ i12;
        iArr2[7] = iArr2[7] ^ i11;
        sM3Digest.xOff = 0;
    }

    protected void processLength(long j) {
        int i = this.xOff;
        if (i > 14) {
            this.inwords[i] = 0;
            this.xOff = i + 1;
            processBlock();
        }
        while (true) {
            i = this.xOff;
            if (i < 14) {
                this.inwords[i] = 0;
                this.xOff = i + 1;
            } else {
                int[] iArr = this.inwords;
                this.xOff = i + 1;
                iArr[i] = (int) (j >>> 32);
                i = this.xOff;
                this.xOff = i + 1;
                iArr[i] = (int) j;
                return;
            }
        }
    }

    protected void processWord(byte[] bArr, int i) {
        i++;
        i++;
        int i2 = (bArr[i + 1] & 255) | ((((bArr[i] & 255) << 24) | ((bArr[i] & 255) << 16)) | ((bArr[i] & 255) << 8));
        int[] iArr = this.inwords;
        int i3 = this.xOff;
        iArr[i3] = i2;
        this.xOff = i3 + 1;
        if (this.xOff >= 16) {
            processBlock();
        }
    }

    public void reset() {
        super.reset();
        int[] iArr = this.V;
        iArr[0] = 1937774191;
        iArr[1] = 1226093241;
        iArr[2] = 388252375;
        iArr[3] = -628488704;
        iArr[4] = -1452330820;
        iArr[5] = 372324522;
        iArr[6] = -477237683;
        iArr[7] = -1325724082;
        this.xOff = 0;
    }

    public void reset(Memoable memoable) {
        SM3Digest sM3Digest = (SM3Digest) memoable;
        super.copyIn(sM3Digest);
        copyIn(sM3Digest);
    }
}
