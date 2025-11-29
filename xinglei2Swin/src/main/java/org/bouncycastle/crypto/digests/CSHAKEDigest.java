package org.bouncycastle.crypto.digests;

import org.bouncycastle.util.Arrays;

public class CSHAKEDigest extends SHAKEDigest {
    private static final byte[] padding = new byte[100];
    private final byte[] diff;

    public CSHAKEDigest(int i, byte[] bArr, byte[] bArr2) {
        super(i);
        if (bArr == null || bArr.length == 0) {
            if (bArr2 != null) {
                if (bArr2.length == 0) {
                }
            }
            this.diff = null;
            return;
        }
        this.diff = Arrays.concatenate(XofUtils.leftEncode((long) (this.rate / 8)), encodeString(bArr), encodeString(bArr2));
        diffPadAndAbsorb();
    }

    private void diffPadAndAbsorb() {
        int i = this.rate / 8;
        byte[] bArr = this.diff;
        absorb(bArr, 0, bArr.length);
        int length = this.diff.length % i;
        if (length != 0) {
            while (true) {
                i -= length;
                bArr = padding;
                if (i > bArr.length) {
                    absorb(bArr, 0, bArr.length);
                    length = padding.length;
                } else {
                    absorb(bArr, 0, i);
                    return;
                }
            }
        }
    }

    private byte[] encodeString(byte[] bArr) {
        if (bArr != null) {
            if (bArr.length != 0) {
                return Arrays.concatenate(XofUtils.leftEncode(((long) bArr.length) * 8), bArr);
            }
        }
        return XofUtils.leftEncode(0);
    }

    public int doOutput(byte[] bArr, int i, int i2) {
        if (this.diff == null) {
            return super.doOutput(bArr, i, i2);
        }
        if (!this.squeezing) {
            absorbBits(0, 2);
        }
        squeeze(bArr, i, ((long) i2) * 8);
        return i2;
    }

    public String getAlgorithmName() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("CSHAKE");
        stringBuilder.append(this.fixedOutputLength);
        return stringBuilder.toString();
    }

    public void reset() {
        super.reset();
        if (this.diff != null) {
            diffPadAndAbsorb();
        }
    }
}
