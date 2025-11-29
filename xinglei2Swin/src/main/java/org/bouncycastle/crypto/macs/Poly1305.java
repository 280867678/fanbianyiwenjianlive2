package org.bouncycastle.crypto.macs;

import com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupFlag;
import org.bouncycastle.asn1.cmc.BodyPartID;
import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.Mac;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.params.ParametersWithIV;
import org.bouncycastle.util.Pack;

public class Poly1305 implements Mac {
    private static final int BLOCK_SIZE = 16;
    private final BlockCipher cipher;
    private final byte[] currentBlock;
    private int currentBlockOffset;
    private int h0;
    private int h1;
    private int h2;
    private int h3;
    private int h4;
    private int k0;
    private int k1;
    private int k2;
    private int k3;
    private int r0;
    private int r1;
    private int r2;
    private int r3;
    private int r4;
    private int s1;
    private int s2;
    private int s3;
    private int s4;
    private final byte[] singleByte;

    public Poly1305() {
        this.singleByte = new byte[1];
        this.currentBlock = new byte[16];
        this.currentBlockOffset = 0;
        this.cipher = null;
    }

    public Poly1305(BlockCipher blockCipher) {
        this.singleByte = new byte[1];
        this.currentBlock = new byte[16];
        this.currentBlockOffset = 0;
        if (blockCipher.getBlockSize() == 16) {
            this.cipher = blockCipher;
            return;
        }
        throw new IllegalArgumentException("Poly1305 requires a 128 bit block cipher.");
    }

    private static final long mul32x32_64(int i, int i2) {
        return (((long) i) & BodyPartID.bodyIdMax) * ((long) i2);
    }

    private void processBlock() {
        int i = this.currentBlockOffset;
        if (i < 16) {
            r0.currentBlock[i] = (byte) 1;
            for (i++; i < 16; i++) {
                r0.currentBlock[i] = (byte) 0;
            }
        }
        long littleEndianToInt = ((long) Pack.littleEndianToInt(r0.currentBlock, 0)) & BodyPartID.bodyIdMax;
        long littleEndianToInt2 = ((long) Pack.littleEndianToInt(r0.currentBlock, 4)) & BodyPartID.bodyIdMax;
        long littleEndianToInt3 = ((long) Pack.littleEndianToInt(r0.currentBlock, 8)) & BodyPartID.bodyIdMax;
        long littleEndianToInt4 = BodyPartID.bodyIdMax & ((long) Pack.littleEndianToInt(r0.currentBlock, 12));
        r0.h0 = (int) (((long) r0.h0) + (littleEndianToInt & 67108863));
        r0.h1 = (int) (((long) r0.h1) + ((((littleEndianToInt2 << 32) | littleEndianToInt) >>> 26) & 67108863));
        r0.h2 = (int) (((long) r0.h2) + (((littleEndianToInt2 | (littleEndianToInt3 << 32)) >>> 20) & 67108863));
        r0.h3 = (int) (((long) r0.h3) + ((((littleEndianToInt4 << 32) | littleEndianToInt3) >>> 14) & 67108863));
        r0.h4 = (int) (((long) r0.h4) + (littleEndianToInt4 >>> 8));
        if (r0.currentBlockOffset == 16) {
            r0.h4 += 16777216;
        }
        littleEndianToInt = (((mul32x32_64(r0.h0, r0.r0) + mul32x32_64(r0.h1, r0.s4)) + mul32x32_64(r0.h2, r0.s3)) + mul32x32_64(r0.h3, r0.s2)) + mul32x32_64(r0.h4, r0.s1);
        long mul32x32_64 = (((mul32x32_64(r0.h0, r0.r1) + mul32x32_64(r0.h1, r0.r0)) + mul32x32_64(r0.h2, r0.s4)) + mul32x32_64(r0.h3, r0.s3)) + mul32x32_64(r0.h4, r0.s2);
        long mul32x32_642 = (((mul32x32_64(r0.h0, r0.r2) + mul32x32_64(r0.h1, r0.r1)) + mul32x32_64(r0.h2, r0.r0)) + mul32x32_64(r0.h3, r0.s4)) + mul32x32_64(r0.h4, r0.s3);
        long mul32x32_643 = (((mul32x32_64(r0.h0, r0.r3) + mul32x32_64(r0.h1, r0.r2)) + mul32x32_64(r0.h2, r0.r1)) + mul32x32_64(r0.h3, r0.r0)) + mul32x32_64(r0.h4, r0.s4);
        long mul32x32_644 = (((mul32x32_64(r0.h0, r0.r4) + mul32x32_64(r0.h1, r0.r3)) + mul32x32_64(r0.h2, r0.r2)) + mul32x32_64(r0.h3, r0.r1)) + mul32x32_64(r0.h4, r0.r0);
        r0.h0 = ((int) littleEndianToInt) & 67108863;
        mul32x32_64 += littleEndianToInt >>> 26;
        r0.h1 = ((int) mul32x32_64) & 67108863;
        mul32x32_642 += mul32x32_64 >>> 26;
        r0.h2 = ((int) mul32x32_642) & 67108863;
        mul32x32_643 += mul32x32_642 >>> 26;
        r0.h3 = ((int) mul32x32_643) & 67108863;
        mul32x32_644 += mul32x32_643 >>> 26;
        r0.h4 = ((int) mul32x32_644) & 67108863;
        r0.h0 += ((int) (mul32x32_644 >>> 26)) * 5;
        i = r0.h1;
        int i2 = r0.h0;
        r0.h1 = i + (i2 >>> 26);
        r0.h0 = i2 & 67108863;
    }

    private void setKey(byte[] bArr, byte[] bArr2) {
        if (bArr.length == 32) {
            if (this.cipher != null) {
                if (bArr2 == null || bArr2.length != 16) {
                    throw new IllegalArgumentException("Poly1305 requires a 128 bit IV.");
                }
            }
            int i = 0;
            int littleEndianToInt = Pack.littleEndianToInt(bArr, 0);
            int littleEndianToInt2 = Pack.littleEndianToInt(bArr, 4);
            int littleEndianToInt3 = Pack.littleEndianToInt(bArr, 8);
            int littleEndianToInt4 = Pack.littleEndianToInt(bArr, 12);
            this.r0 = 67108863 & littleEndianToInt;
            this.r1 = ((littleEndianToInt >>> 26) | (littleEndianToInt2 << 6)) & 67108611;
            this.r2 = ((littleEndianToInt2 >>> 20) | (littleEndianToInt3 << 12)) & 67092735;
            this.r3 = ((littleEndianToInt3 >>> 14) | (littleEndianToInt4 << 18)) & 66076671;
            this.r4 = (littleEndianToInt4 >>> 8) & 1048575;
            this.s1 = this.r1 * 5;
            this.s2 = this.r2 * 5;
            this.s3 = this.r3 * 5;
            this.s4 = this.r4 * 5;
            BlockCipher blockCipher = this.cipher;
            if (blockCipher == null) {
                i = 16;
            } else {
                byte[] bArr3 = new byte[16];
                blockCipher.init(true, new KeyParameter(bArr, 16, 16));
                this.cipher.processBlock(bArr2, 0, bArr3, 0);
                bArr = bArr3;
            }
            this.k0 = Pack.littleEndianToInt(bArr, i + 0);
            this.k1 = Pack.littleEndianToInt(bArr, i + 4);
            this.k2 = Pack.littleEndianToInt(bArr, i + 8);
            this.k3 = Pack.littleEndianToInt(bArr, i + 12);
            return;
        }
        throw new IllegalArgumentException("Poly1305 key must be 256 bits.");
    }

    public int doFinal(byte[] bArr, int i) throws DataLengthException, IllegalStateException {
        if (i + 16 <= bArr.length) {
            if (this.currentBlockOffset > 0) {
                processBlock();
            }
            int i2 = this.h1;
            int i3 = this.h0;
            this.h1 = i2 + (i3 >>> 26);
            this.h0 = i3 & 67108863;
            i3 = this.h2;
            int i4 = this.h1;
            this.h2 = i3 + (i4 >>> 26);
            this.h1 = i4 & 67108863;
            i3 = this.h3;
            i4 = this.h2;
            this.h3 = i3 + (i4 >>> 26);
            this.h2 = i4 & 67108863;
            i3 = this.h4;
            i4 = this.h3;
            this.h4 = i3 + (i4 >>> 26);
            this.h3 = i4 & 67108863;
            i3 = this.h0;
            i4 = this.h4;
            this.h0 = i3 + ((i4 >>> 26) * 5);
            this.h4 = i4 & 67108863;
            i3 = this.h1;
            i4 = this.h0;
            this.h1 = i3 + (i4 >>> 26);
            this.h0 = i4 & 67108863;
            i3 = this.h0;
            i4 = i3 + 5;
            int i5 = i4 >>> 26;
            i4 &= 67108863;
            int i6 = this.h1;
            i5 += i6;
            int i7 = i5 >>> 26;
            i5 &= 67108863;
            int i8 = this.h2;
            i7 += i8;
            int i9 = i7 >>> 26;
            i7 &= 67108863;
            int i10 = this.h3;
            i9 += i10;
            int i11 = i9 >>> 26;
            i2 = 67108863 & i9;
            i9 = this.h4;
            i11 = (i11 + i9) - BasePopupFlag.AS_HEIGHT_AS_ANCHOR;
            int i12 = (i11 >>> 31) - 1;
            int i13 = i12 ^ -1;
            this.h0 = (i3 & i13) | (i4 & i12);
            this.h1 = (i6 & i13) | (i5 & i12);
            this.h2 = (i8 & i13) | (i7 & i12);
            this.h3 = (i2 & i12) | (i10 & i13);
            this.h4 = (i9 & i13) | (i11 & i12);
            i2 = this.h0;
            i3 = this.h1;
            long j = (((long) (i2 | (i3 << 26))) & BodyPartID.bodyIdMax) + (((long) this.k0) & BodyPartID.bodyIdMax);
            i2 = i3 >>> 6;
            i3 = this.h2;
            long j2 = (((long) (i2 | (i3 << 20))) & BodyPartID.bodyIdMax) + (((long) this.k1) & BodyPartID.bodyIdMax);
            i2 = i3 >>> 12;
            i3 = this.h3;
            long j3 = (((long) (i2 | (i3 << 14))) & BodyPartID.bodyIdMax) + (((long) this.k2) & BodyPartID.bodyIdMax);
            long j4 = (((long) ((i3 >>> 18) | (this.h4 << 8))) & BodyPartID.bodyIdMax) + (BodyPartID.bodyIdMax & ((long) this.k3));
            Pack.intToLittleEndian((int) j, bArr, i);
            j2 += j >>> 32;
            Pack.intToLittleEndian((int) j2, bArr, i + 4);
            j3 += j2 >>> 32;
            Pack.intToLittleEndian((int) j3, bArr, i + 8);
            Pack.intToLittleEndian((int) (j4 + (j3 >>> 32)), bArr, i + 12);
            reset();
            return 16;
        }
        throw new OutputLengthException("Output buffer is too short.");
    }

    public String getAlgorithmName() {
        if (this.cipher == null) {
            return "Poly1305";
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Poly1305-");
        stringBuilder.append(this.cipher.getAlgorithmName());
        return stringBuilder.toString();
    }

    public int getMacSize() {
        return 16;
    }

    public void init(CipherParameters cipherParameters) throws IllegalArgumentException {
        byte[] bArr;
        if (this.cipher == null) {
            bArr = null;
        } else if (cipherParameters instanceof ParametersWithIV) {
            ParametersWithIV parametersWithIV = (ParametersWithIV) cipherParameters;
            bArr = parametersWithIV.getIV();
            cipherParameters = parametersWithIV.getParameters();
        } else {
            throw new IllegalArgumentException("Poly1305 requires an IV when used with a block cipher.");
        }
        if (cipherParameters instanceof KeyParameter) {
            setKey(((KeyParameter) cipherParameters).getKey(), bArr);
            reset();
            return;
        }
        throw new IllegalArgumentException("Poly1305 requires a key.");
    }

    public void reset() {
        this.currentBlockOffset = 0;
        this.h4 = 0;
        this.h3 = 0;
        this.h2 = 0;
        this.h1 = 0;
        this.h0 = 0;
    }

    public void update(byte b) throws IllegalStateException {
        byte[] bArr = this.singleByte;
        bArr[0] = b;
        update(bArr, 0, 1);
    }

    public void update(byte[] bArr, int i, int i2) throws DataLengthException, IllegalStateException {
        int i3 = 0;
        while (i2 > i3) {
            if (this.currentBlockOffset == 16) {
                processBlock();
                this.currentBlockOffset = 0;
            }
            int min = Math.min(i2 - i3, 16 - this.currentBlockOffset);
            System.arraycopy(bArr, i3 + i, this.currentBlock, this.currentBlockOffset, min);
            i3 += min;
            this.currentBlockOffset += min;
        }
    }
}
