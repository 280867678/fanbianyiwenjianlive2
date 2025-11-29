package org.bouncycastle.crypto.digests;

import androidx.core.view.MotionEventCompat;
import java.lang.reflect.Array;
import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.ExtendedDigest;
import org.bouncycastle.crypto.engines.GOST28147Engine;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.params.ParametersWithSBox;
import org.bouncycastle.util.Arrays;
import org.bouncycastle.util.Memoable;
import org.bouncycastle.util.Pack;

public class GOST3411Digest implements ExtendedDigest, Memoable {
    private static final byte[] C2 = new byte[]{(byte) 0, (byte) -1, (byte) 0, (byte) -1, (byte) 0, (byte) -1, (byte) 0, (byte) -1, (byte) -1, (byte) 0, (byte) -1, (byte) 0, (byte) -1, (byte) 0, (byte) -1, (byte) 0, (byte) 0, (byte) -1, (byte) -1, (byte) 0, (byte) -1, (byte) 0, (byte) 0, (byte) -1, (byte) -1, (byte) 0, (byte) 0, (byte) 0, (byte) -1, (byte) -1, (byte) 0, (byte) -1};
    private static final int DIGEST_LENGTH = 32;
    private byte[][] C;
    private byte[] H;
    private byte[] K;
    private byte[] L;
    private byte[] M;
    byte[] S;
    private byte[] Sum;
    byte[] U;
    byte[] V;
    byte[] W;
    byte[] a;
    private long byteCount;
    private BlockCipher cipher;
    private byte[] sBox;
    short[] wS;
    short[] w_S;
    private byte[] xBuf;
    private int xBufOff;

    public GOST3411Digest() {
        this.H = new byte[32];
        this.L = new byte[32];
        this.M = new byte[32];
        this.Sum = new byte[32];
        this.C = (byte[][]) Array.newInstance(byte.class, new int[]{4, 32});
        this.xBuf = new byte[32];
        this.cipher = new GOST28147Engine();
        this.K = new byte[32];
        this.a = new byte[8];
        this.wS = new short[16];
        this.w_S = new short[16];
        this.S = new byte[32];
        this.U = new byte[32];
        this.V = new byte[32];
        this.W = new byte[32];
        this.sBox = GOST28147Engine.getSBox("D-A");
        this.cipher.init(true, new ParametersWithSBox(null, this.sBox));
        reset();
    }

    public GOST3411Digest(GOST3411Digest gOST3411Digest) {
        this.H = new byte[32];
        this.L = new byte[32];
        this.M = new byte[32];
        this.Sum = new byte[32];
        this.C = (byte[][]) Array.newInstance(byte.class, new int[]{4, 32});
        this.xBuf = new byte[32];
        this.cipher = new GOST28147Engine();
        this.K = new byte[32];
        this.a = new byte[8];
        this.wS = new short[16];
        this.w_S = new short[16];
        this.S = new byte[32];
        this.U = new byte[32];
        this.V = new byte[32];
        this.W = new byte[32];
        reset(gOST3411Digest);
    }

    public GOST3411Digest(byte[] bArr) {
        this.H = new byte[32];
        this.L = new byte[32];
        this.M = new byte[32];
        this.Sum = new byte[32];
        this.C = (byte[][]) Array.newInstance(byte.class, new int[]{4, 32});
        this.xBuf = new byte[32];
        this.cipher = new GOST28147Engine();
        this.K = new byte[32];
        this.a = new byte[8];
        this.wS = new short[16];
        this.w_S = new short[16];
        this.S = new byte[32];
        this.U = new byte[32];
        this.V = new byte[32];
        this.W = new byte[32];
        this.sBox = Arrays.clone(bArr);
        this.cipher.init(true, new ParametersWithSBox(null, this.sBox));
        reset();
    }

    private byte[] A(byte[] bArr) {
        for (int i = 0; i < 8; i++) {
            this.a[i] = (byte) (bArr[i] ^ bArr[i + 8]);
        }
        System.arraycopy(bArr, 8, bArr, 0, 24);
        System.arraycopy(this.a, 0, bArr, 24, 8);
        return bArr;
    }

    private void E(byte[] bArr, byte[] bArr2, int i, byte[] bArr3, int i2) {
        this.cipher.init(true, new KeyParameter(bArr));
        this.cipher.processBlock(bArr3, i2, bArr2, i);
    }

    private byte[] P(byte[] bArr) {
        for (int i = 0; i < 8; i++) {
            byte[] bArr2 = this.K;
            int i2 = i * 4;
            bArr2[i2] = bArr[i];
            bArr2[i2 + 1] = bArr[i + 8];
            bArr2[i2 + 2] = bArr[i + 16];
            bArr2[i2 + 3] = bArr[i + 24];
        }
        return this.K;
    }

    private void cpyBytesToShort(byte[] bArr, short[] sArr) {
        for (int i = 0; i < bArr.length / 2; i++) {
            int i2 = i * 2;
            sArr[i] = (short) ((bArr[i2] & 255) | ((bArr[i2 + 1] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK));
        }
    }

    private void cpyShortToBytes(short[] sArr, byte[] bArr) {
        for (int i = 0; i < bArr.length / 2; i++) {
            int i2 = i * 2;
            bArr[i2 + 1] = (byte) (sArr[i] >> 8);
            bArr[i2] = (byte) sArr[i];
        }
    }

    private void finish() {
        Pack.longToLittleEndian(this.byteCount * 8, this.L, 0);
        while (this.xBufOff != 0) {
            update((byte) 0);
        }
        processBlock(this.L, 0);
        processBlock(this.Sum, 0);
    }

    private void fw(byte[] bArr) {
        cpyBytesToShort(bArr, this.wS);
        Object obj = this.w_S;
        Object obj2 = this.wS;
        obj[15] = (short) (((((obj2[0] ^ obj2[1]) ^ obj2[2]) ^ obj2[3]) ^ obj2[12]) ^ obj2[15]);
        System.arraycopy(obj2, 1, obj, 0, 15);
        cpyShortToBytes(this.w_S, bArr);
    }

    private void sumByteArray(byte[] bArr) {
        int i = 0;
        int i2 = 0;
        while (true) {
            byte[] bArr2 = this.Sum;
            if (i != bArr2.length) {
                int i3 = ((bArr2[i] & 255) + (bArr[i] & 255)) + i2;
                bArr2[i] = (byte) i3;
                i2 = i3 >>> 8;
                i++;
            } else {
                return;
            }
        }
    }

    public Memoable copy() {
        return new GOST3411Digest(this);
    }

    public int doFinal(byte[] bArr, int i) {
        finish();
        Object obj = this.H;
        System.arraycopy(obj, 0, bArr, i, obj.length);
        reset();
        return 32;
    }

    public String getAlgorithmName() {
        return "GOST3411";
    }

    public int getByteLength() {
        return 32;
    }

    public int getDigestSize() {
        return 32;
    }

    protected void processBlock(byte[] bArr, int i) {
        int i2;
        System.arraycopy(bArr, i, this.M, 0, 32);
        System.arraycopy(this.H, 0, this.U, 0, 32);
        System.arraycopy(this.M, 0, this.V, 0, 32);
        for (i2 = 0; i2 < 32; i2++) {
            this.W[i2] = (byte) (this.U[i2] ^ this.V[i2]);
        }
        E(P(this.W), this.S, 0, this.H, 0);
        for (i2 = 1; i2 < 4; i2++) {
            byte[] A = A(this.U);
            for (int i3 = 0; i3 < 32; i3++) {
                this.U[i3] = (byte) (A[i3] ^ this.C[i2][i3]);
            }
            this.V = A(A(this.V));
            for (i = 0; i < 32; i++) {
                this.W[i] = (byte) (this.U[i] ^ this.V[i]);
            }
            int i4 = i2 * 8;
            E(P(this.W), this.S, i4, this.H, i4);
        }
        for (i2 = 0; i2 < 12; i2++) {
            fw(this.S);
        }
        for (i2 = 0; i2 < 32; i2++) {
            A = this.S;
            A[i2] = (byte) (A[i2] ^ this.M[i2]);
        }
        fw(this.S);
        for (i2 = 0; i2 < 32; i2++) {
            A = this.S;
            A[i2] = (byte) (this.H[i2] ^ A[i2]);
        }
        for (i2 = 0; i2 < 61; i2++) {
            fw(this.S);
        }
        Object obj = this.S;
        Object obj2 = this.H;
        System.arraycopy(obj, 0, obj2, 0, obj2.length);
    }

    public void reset() {
        this.byteCount = 0;
        this.xBufOff = 0;
        int i = 0;
        while (true) {
            byte[] bArr = this.H;
            if (i >= bArr.length) {
                break;
            }
            bArr[i] = (byte) 0;
            i++;
        }
        i = 0;
        while (true) {
            bArr = this.L;
            if (i >= bArr.length) {
                break;
            }
            bArr[i] = (byte) 0;
            i++;
        }
        i = 0;
        while (true) {
            bArr = this.M;
            if (i >= bArr.length) {
                break;
            }
            bArr[i] = (byte) 0;
            i++;
        }
        i = 0;
        while (true) {
            byte[][] bArr2 = this.C;
            if (i >= bArr2[1].length) {
                break;
            }
            bArr2[1][i] = (byte) 0;
            i++;
        }
        i = 0;
        while (true) {
            bArr2 = this.C;
            if (i >= bArr2[3].length) {
                break;
            }
            bArr2[3][i] = (byte) 0;
            i++;
        }
        i = 0;
        while (true) {
            bArr = this.Sum;
            if (i >= bArr.length) {
                break;
            }
            bArr[i] = (byte) 0;
            i++;
        }
        i = 0;
        while (true) {
            bArr = this.xBuf;
            if (i < bArr.length) {
                bArr[i] = (byte) 0;
                i++;
            } else {
                Object obj = C2;
                System.arraycopy(obj, 0, this.C[2], 0, obj.length);
                return;
            }
        }
    }

    public void reset(Memoable memoable) {
        GOST3411Digest gOST3411Digest = (GOST3411Digest) memoable;
        this.sBox = gOST3411Digest.sBox;
        this.cipher.init(true, new ParametersWithSBox(null, this.sBox));
        reset();
        Object obj = gOST3411Digest.H;
        System.arraycopy(obj, 0, this.H, 0, obj.length);
        obj = gOST3411Digest.L;
        System.arraycopy(obj, 0, this.L, 0, obj.length);
        obj = gOST3411Digest.M;
        System.arraycopy(obj, 0, this.M, 0, obj.length);
        obj = gOST3411Digest.Sum;
        System.arraycopy(obj, 0, this.Sum, 0, obj.length);
        byte[][] bArr = gOST3411Digest.C;
        System.arraycopy(bArr[1], 0, this.C[1], 0, bArr[1].length);
        bArr = gOST3411Digest.C;
        System.arraycopy(bArr[2], 0, this.C[2], 0, bArr[2].length);
        bArr = gOST3411Digest.C;
        System.arraycopy(bArr[3], 0, this.C[3], 0, bArr[3].length);
        obj = gOST3411Digest.xBuf;
        System.arraycopy(obj, 0, this.xBuf, 0, obj.length);
        this.xBufOff = gOST3411Digest.xBufOff;
        this.byteCount = gOST3411Digest.byteCount;
    }

    public void update(byte b) {
        byte[] bArr = this.xBuf;
        int i = this.xBufOff;
        this.xBufOff = i + 1;
        bArr[i] = b;
        if (this.xBufOff == bArr.length) {
            sumByteArray(bArr);
            processBlock(this.xBuf, 0);
            this.xBufOff = 0;
        }
        this.byteCount++;
    }

    public void update(byte[] bArr, int i, int i2) {
        while (this.xBufOff != 0 && i2 > 0) {
            update(bArr[i]);
            i++;
            i2--;
        }
        while (true) {
            Object obj = this.xBuf;
            if (i2 <= obj.length) {
                break;
            }
            System.arraycopy(bArr, i, obj, 0, obj.length);
            sumByteArray(this.xBuf);
            processBlock(this.xBuf, 0);
            byte[] bArr2 = this.xBuf;
            i += bArr2.length;
            i2 -= bArr2.length;
            this.byteCount += (long) bArr2.length;
        }
        while (i2 > 0) {
            update(bArr[i]);
            i++;
            i2--;
        }
    }
}
