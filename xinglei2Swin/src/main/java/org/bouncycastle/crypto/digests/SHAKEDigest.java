package org.bouncycastle.crypto.digests;

import org.bouncycastle.crypto.Xof;

public class SHAKEDigest extends KeccakDigest implements Xof {
    public SHAKEDigest() {
        this(128);
    }

    public SHAKEDigest(int i) {
        super(checkBitLength(i));
    }

    public SHAKEDigest(SHAKEDigest sHAKEDigest) {
        super((KeccakDigest) sHAKEDigest);
    }

    private static int checkBitLength(int i) {
        if (i != 128) {
            if (i != 256) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("'bitLength' ");
                stringBuilder.append(i);
                stringBuilder.append(" not supported for SHAKE");
                throw new IllegalArgumentException(stringBuilder.toString());
            }
        }
        return i;
    }

    public int doFinal(byte[] bArr, int i) {
        return doFinal(bArr, i, getDigestSize());
    }

    protected int doFinal(byte[] bArr, int i, byte b, int i2) {
        return doFinal(bArr, i, getDigestSize(), b, i2);
    }

    public int doFinal(byte[] bArr, int i, int i2) {
        int doOutput = doOutput(bArr, i, i2);
        reset();
        return doOutput;
    }

    protected int doFinal(byte[] bArr, int i, int i2, byte b, int i3) {
        if (i3 < 0 || i3 > 7) {
            throw new IllegalArgumentException("'partialBits' must be in the range [0,7]");
        }
        int i4 = (b & ((1 << i3) - 1)) | (15 << i3);
        i3 += 4;
        if (i3 >= 8) {
            absorb((byte) i4);
            i3 -= 8;
            i4 >>>= 8;
        }
        if (i3 > 0) {
            absorbBits(i4, i3);
        }
        squeeze(bArr, i, ((long) i2) * 8);
        reset();
        return i2;
    }

    public int doOutput(byte[] bArr, int i, int i2) {
        if (!this.squeezing) {
            absorbBits(15, 4);
        }
        squeeze(bArr, i, ((long) i2) * 8);
        return i2;
    }

    public String getAlgorithmName() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SHAKE");
        stringBuilder.append(this.fixedOutputLength);
        return stringBuilder.toString();
    }
}
