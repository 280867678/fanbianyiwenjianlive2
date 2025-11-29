package org.bouncycastle.crypto.engines;

import org.apache.commons.compress.archivers.tar.TarConstants;
import org.bouncycastle.math.ec.Tnaf;
import org.bouncycastle.util.Memoable;

public class Zuc256CoreEngine extends Zuc128CoreEngine {
    private static final byte[] EK_d = new byte[]{(byte) 34, (byte) 47, (byte) 36, (byte) 42, (byte) 109, (byte) 64, (byte) 64, (byte) 64, (byte) 64, (byte) 64, (byte) 64, (byte) 64, (byte) 64, (byte) 82, Tnaf.POW_2_WIDTH, TarConstants.LF_NORMAL};
    private static final byte[] EK_d128 = new byte[]{(byte) 35, (byte) 47, (byte) 37, (byte) 42, (byte) 109, (byte) 64, (byte) 64, (byte) 64, (byte) 64, (byte) 64, (byte) 64, (byte) 64, (byte) 64, (byte) 82, Tnaf.POW_2_WIDTH, TarConstants.LF_NORMAL};
    private static final byte[] EK_d32 = new byte[]{(byte) 34, (byte) 47, (byte) 37, (byte) 42, (byte) 109, (byte) 64, (byte) 64, (byte) 64, (byte) 64, (byte) 64, (byte) 64, (byte) 64, (byte) 64, (byte) 82, Tnaf.POW_2_WIDTH, TarConstants.LF_NORMAL};
    private static final byte[] EK_d64 = new byte[]{(byte) 35, (byte) 47, (byte) 36, (byte) 42, (byte) 109, (byte) 64, (byte) 64, (byte) 64, (byte) 64, (byte) 64, (byte) 64, (byte) 64, (byte) 64, (byte) 82, Tnaf.POW_2_WIDTH, TarConstants.LF_NORMAL};
    private byte[] theD;

    protected Zuc256CoreEngine() {
        this.theD = EK_d;
    }

    protected Zuc256CoreEngine(int i) {
        if (i == 32) {
            this.theD = EK_d32;
        } else if (i == 64) {
            this.theD = EK_d64;
        } else if (i == 128) {
            this.theD = EK_d128;
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Unsupported length: ");
            stringBuilder.append(i);
            throw new IllegalArgumentException(stringBuilder.toString());
        }
    }

    protected Zuc256CoreEngine(Zuc256CoreEngine zuc256CoreEngine) {
        super(zuc256CoreEngine);
    }

    private static int MAKEU31(byte b, byte b2, byte b3, byte b4) {
        return ((((b & 255) << 23) | ((b2 & 255) << 16)) | ((b3 & 255) << 8)) | (b4 & 255);
    }

    public Memoable copy() {
        return new Zuc256CoreEngine(this);
    }

    public String getAlgorithmName() {
        return "Zuc-256";
    }

    protected int getMaxIterations() {
        return 625;
    }

    public void reset(Memoable memoable) {
        Zuc256CoreEngine zuc256CoreEngine = (Zuc256CoreEngine) memoable;
        super.reset(memoable);
        this.theD = zuc256CoreEngine.theD;
    }

    protected void setKeyAndIV(int[] iArr, byte[] bArr, byte[] bArr2) {
        Zuc256CoreEngine zuc256CoreEngine = this;
        byte[] bArr3 = bArr;
        byte[] bArr4 = bArr2;
        if (bArr3 == null || bArr3.length != 32) {
            throw new IllegalArgumentException("A key of 32 bytes is needed");
        } else if (bArr4 == null || bArr4.length != 25) {
            throw new IllegalArgumentException("An IV of 25 bytes is needed");
        } else {
            iArr[0] = MAKEU31(bArr3[0], zuc256CoreEngine.theD[0], bArr3[21], bArr3[16]);
            iArr[1] = MAKEU31(bArr3[1], zuc256CoreEngine.theD[1], bArr3[22], bArr3[17]);
            iArr[2] = MAKEU31(bArr3[2], zuc256CoreEngine.theD[2], bArr3[23], bArr3[18]);
            iArr[3] = MAKEU31(bArr3[3], zuc256CoreEngine.theD[3], bArr3[24], bArr3[19]);
            iArr[4] = MAKEU31(bArr3[4], zuc256CoreEngine.theD[4], bArr3[25], bArr3[20]);
            iArr[5] = MAKEU31(bArr4[0], (byte) (zuc256CoreEngine.theD[5] | (bArr4[17] & 63)), bArr3[5], bArr3[26]);
            iArr[6] = MAKEU31(bArr4[1], (byte) (zuc256CoreEngine.theD[6] | (bArr4[18] & 63)), bArr3[6], bArr3[27]);
            iArr[7] = MAKEU31(bArr4[10], (byte) (zuc256CoreEngine.theD[7] | (bArr4[19] & 63)), bArr3[7], bArr4[2]);
            iArr[8] = MAKEU31(bArr3[8], (byte) (zuc256CoreEngine.theD[8] | (bArr4[20] & 63)), bArr4[3], bArr4[11]);
            iArr[9] = MAKEU31(bArr3[9], (byte) (zuc256CoreEngine.theD[9] | (bArr4[21] & 63)), bArr4[12], bArr4[4]);
            iArr[10] = MAKEU31(bArr4[5], (byte) (zuc256CoreEngine.theD[10] | (bArr4[22] & 63)), bArr3[10], bArr3[28]);
            iArr[11] = MAKEU31(bArr3[11], (byte) (zuc256CoreEngine.theD[11] | (bArr4[23] & 63)), bArr4[6], bArr4[13]);
            iArr[12] = MAKEU31(bArr3[12], (byte) (zuc256CoreEngine.theD[12] | (bArr4[24] & 63)), bArr4[7], bArr4[14]);
            iArr[13] = MAKEU31(bArr3[13], zuc256CoreEngine.theD[13], bArr4[15], bArr4[8]);
            iArr[14] = MAKEU31(bArr3[14], (byte) (zuc256CoreEngine.theD[14] | ((bArr3[31] >>> 4) & 15)), bArr4[16], bArr4[9]);
            iArr[15] = MAKEU31(bArr3[15], (byte) (zuc256CoreEngine.theD[15] | (bArr3[31] & 15)), bArr3[30], bArr3[29]);
        }
    }
}
