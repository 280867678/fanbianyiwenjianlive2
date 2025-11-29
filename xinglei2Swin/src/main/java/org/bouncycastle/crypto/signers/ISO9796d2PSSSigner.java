package org.bouncycastle.crypto.signers;

import java.security.SecureRandom;
import org.bouncycastle.crypto.AsymmetricBlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.CryptoException;
import org.bouncycastle.crypto.CryptoServicesRegistrar;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.SignerWithRecovery;
import org.bouncycastle.crypto.params.ParametersWithRandom;
import org.bouncycastle.crypto.params.ParametersWithSalt;
import org.bouncycastle.crypto.params.RSAKeyParameters;

public class ISO9796d2PSSSigner implements SignerWithRecovery {
    public static final int TRAILER_IMPLICIT = 188;
    public static final int TRAILER_RIPEMD128 = 13004;
    public static final int TRAILER_RIPEMD160 = 12748;
    public static final int TRAILER_SHA1 = 13260;
    public static final int TRAILER_SHA256 = 13516;
    public static final int TRAILER_SHA384 = 14028;
    public static final int TRAILER_SHA512 = 13772;
    public static final int TRAILER_WHIRLPOOL = 14284;
    private byte[] block;
    private AsymmetricBlockCipher cipher;
    private Digest digest;
    private boolean fullMessage;
    private int hLen;
    private int keyBits;
    private byte[] mBuf;
    private int messageLength;
    private byte[] preBlock;
    private int preMStart;
    private byte[] preSig;
    private int preTLength;
    private SecureRandom random;
    private byte[] recoveredMessage;
    private int saltLength;
    private byte[] standardSalt;
    private int trailer;

    public ISO9796d2PSSSigner(AsymmetricBlockCipher asymmetricBlockCipher, Digest digest, int i) {
        this(asymmetricBlockCipher, digest, i, false);
    }

    public ISO9796d2PSSSigner(AsymmetricBlockCipher asymmetricBlockCipher, Digest digest, int i, boolean z) {
        int i2;
        this.cipher = asymmetricBlockCipher;
        this.digest = digest;
        this.hLen = digest.getDigestSize();
        this.saltLength = i;
        if (z) {
            i2 = 188;
        } else {
            Integer trailer = ISOTrailers.getTrailer(digest);
            if (trailer != null) {
                i2 = trailer.intValue();
            } else {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("no valid trailer for digest: ");
                stringBuilder.append(digest.getAlgorithmName());
                throw new IllegalArgumentException(stringBuilder.toString());
            }
        }
        this.trailer = i2;
    }

    private void ItoOSP(int i, byte[] bArr) {
        bArr[0] = (byte) (i >>> 24);
        bArr[1] = (byte) (i >>> 16);
        bArr[2] = (byte) (i >>> 8);
        bArr[3] = (byte) (i >>> 0);
    }

    private void LtoOSP(long j, byte[] bArr) {
        bArr[0] = (byte) ((int) (j >>> 56));
        bArr[1] = (byte) ((int) (j >>> 48));
        bArr[2] = (byte) ((int) (j >>> 40));
        bArr[3] = (byte) ((int) (j >>> 32));
        bArr[4] = (byte) ((int) (j >>> 24));
        bArr[5] = (byte) ((int) (j >>> 16));
        bArr[6] = (byte) ((int) (j >>> 8));
        bArr[7] = (byte) ((int) (j >>> 0));
    }

    private void clearBlock(byte[] bArr) {
        for (int i = 0; i != bArr.length; i++) {
            bArr[i] = (byte) 0;
        }
    }

    private boolean isSameAs(byte[] bArr, byte[] bArr2) {
        boolean z = this.messageLength == bArr2.length;
        for (int i = 0; i != bArr2.length; i++) {
            if (bArr[i] != bArr2[i]) {
                z = false;
            }
        }
        return z;
    }

    private byte[] maskGeneratorFunction1(byte[] bArr, int i, int i2, int i3) {
        Object obj = new byte[i3];
        Object obj2 = new byte[this.hLen];
        byte[] bArr2 = new byte[4];
        this.digest.reset();
        int i4 = 0;
        while (true) {
            int i5 = this.hLen;
            if (i4 >= i3 / i5) {
                break;
            }
            ItoOSP(i4, bArr2);
            this.digest.update(bArr, i, i2);
            this.digest.update(bArr2, 0, bArr2.length);
            this.digest.doFinal(obj2, 0);
            i5 = this.hLen;
            System.arraycopy(obj2, 0, obj, i4 * i5, i5);
            i4++;
        }
        if (i5 * i4 < i3) {
            ItoOSP(i4, bArr2);
            this.digest.update(bArr, i, i2);
            this.digest.update(bArr2, 0, bArr2.length);
            this.digest.doFinal(obj2, 0);
            int i6 = this.hLen;
            System.arraycopy(obj2, 0, obj, i4 * i6, obj.length - (i4 * i6));
        }
        return obj;
    }

    public byte[] generateSignature() throws CryptoException {
        int i;
        byte[] bArr = new byte[this.digest.getDigestSize()];
        this.digest.doFinal(bArr, 0);
        byte[] bArr2 = new byte[8];
        LtoOSP((long) (this.messageLength * 8), bArr2);
        this.digest.update(bArr2, 0, bArr2.length);
        this.digest.update(this.mBuf, 0, this.messageLength);
        this.digest.update(bArr, 0, bArr.length);
        Object obj = this.standardSalt;
        if (obj == null) {
            obj = new byte[this.saltLength];
            this.random.nextBytes(obj);
        }
        this.digest.update(obj, 0, obj.length);
        Object obj2 = new byte[this.digest.getDigestSize()];
        this.digest.doFinal(obj2, 0);
        boolean z = true;
        int i2 = this.trailer == 188 ? 1 : 2;
        Object obj3 = this.block;
        int length = obj3.length;
        int i3 = this.messageLength;
        length = ((((length - i3) - obj.length) - this.hLen) - i2) - 1;
        obj3[length] = 1;
        length++;
        System.arraycopy(this.mBuf, 0, obj3, length, i3);
        System.arraycopy(obj, 0, this.block, length + this.messageLength, obj.length);
        bArr = maskGeneratorFunction1(obj2, 0, obj2.length, (this.block.length - this.hLen) - i2);
        for (i = 0; i != bArr.length; i++) {
            byte[] bArr3 = this.block;
            bArr3[i] = (byte) (bArr3[i] ^ bArr[i]);
        }
        obj = this.block;
        i = obj.length;
        length = this.hLen;
        System.arraycopy(obj2, 0, obj, (i - length) - i2, length);
        int i4 = this.trailer;
        if (i4 == 188) {
            bArr = this.block;
            bArr[bArr.length - 1] = PSSSigner.TRAILER_IMPLICIT;
        } else {
            byte[] bArr4 = this.block;
            bArr4[bArr4.length - 2] = (byte) (i4 >>> 8);
            bArr4[bArr4.length - 1] = (byte) i4;
        }
        bArr = this.block;
        bArr[0] = (byte) (bArr[0] & 127);
        bArr = this.cipher.processBlock(bArr, 0, bArr.length);
        int i5 = this.messageLength;
        this.recoveredMessage = new byte[i5];
        if (i5 > this.mBuf.length) {
            z = false;
        }
        this.fullMessage = z;
        obj2 = this.mBuf;
        Object obj4 = this.recoveredMessage;
        System.arraycopy(obj2, 0, obj4, 0, obj4.length);
        clearBlock(this.mBuf);
        clearBlock(this.block);
        this.messageLength = 0;
        return bArr;
    }

    public byte[] getRecoveredMessage() {
        return this.recoveredMessage;
    }

    public boolean hasFullMessage() {
        return this.fullMessage;
    }

    public void init(boolean z, CipherParameters cipherParameters) {
        Object obj;
        SecureRandom random;
        int i = this.saltLength;
        if (cipherParameters instanceof ParametersWithRandom) {
            ParametersWithRandom parametersWithRandom = (ParametersWithRandom) cipherParameters;
            obj = (RSAKeyParameters) parametersWithRandom.getParameters();
            if (z) {
                random = parametersWithRandom.getRandom();
            }
            this.cipher.init(z, obj);
            this.keyBits = obj.getModulus().bitLength();
            this.block = new byte[((this.keyBits + 7) / 8)];
            if (this.trailer == 188) {
                this.mBuf = new byte[((((this.block.length - this.digest.getDigestSize()) - i) - 1) - 1)];
            } else {
                this.mBuf = new byte[((((this.block.length - this.digest.getDigestSize()) - i) - 1) - 2)];
            }
            reset();
        }
        if (cipherParameters instanceof ParametersWithSalt) {
            ParametersWithSalt parametersWithSalt = (ParametersWithSalt) cipherParameters;
            obj = (RSAKeyParameters) parametersWithSalt.getParameters();
            this.standardSalt = parametersWithSalt.getSalt();
            byte[] bArr = this.standardSalt;
            i = bArr.length;
            if (bArr.length != this.saltLength) {
                throw new IllegalArgumentException("Fixed salt is of wrong length");
            }
        } else {
            obj = (RSAKeyParameters) cipherParameters;
            if (z) {
                random = CryptoServicesRegistrar.getSecureRandom();
            }
        }
        this.cipher.init(z, obj);
        this.keyBits = obj.getModulus().bitLength();
        this.block = new byte[((this.keyBits + 7) / 8)];
        if (this.trailer == 188) {
            this.mBuf = new byte[((((this.block.length - this.digest.getDigestSize()) - i) - 1) - 2)];
        } else {
            this.mBuf = new byte[((((this.block.length - this.digest.getDigestSize()) - i) - 1) - 1)];
        }
        reset();
        this.random = random;
        this.cipher.init(z, obj);
        this.keyBits = obj.getModulus().bitLength();
        this.block = new byte[((this.keyBits + 7) / 8)];
        if (this.trailer == 188) {
            this.mBuf = new byte[((((this.block.length - this.digest.getDigestSize()) - i) - 1) - 1)];
        } else {
            this.mBuf = new byte[((((this.block.length - this.digest.getDigestSize()) - i) - 1) - 2)];
        }
        reset();
    }

    public void reset() {
        this.digest.reset();
        this.messageLength = 0;
        byte[] bArr = this.mBuf;
        if (bArr != null) {
            clearBlock(bArr);
        }
        bArr = this.recoveredMessage;
        if (bArr != null) {
            clearBlock(bArr);
            this.recoveredMessage = null;
        }
        this.fullMessage = false;
        if (this.preSig != null) {
            this.preSig = null;
            clearBlock(this.preBlock);
            this.preBlock = null;
        }
    }

    public void update(byte b) {
        if (this.preSig == null) {
            int i = this.messageLength;
            byte[] bArr = this.mBuf;
            if (i < bArr.length) {
                this.messageLength = i + 1;
                bArr[i] = b;
                return;
            }
        }
        this.digest.update(b);
    }

    public void update(byte[] bArr, int i, int i2) {
        if (this.preSig == null) {
            while (i2 > 0 && this.messageLength < this.mBuf.length) {
                update(bArr[i]);
                i++;
                i2--;
            }
        }
        if (i2 > 0) {
            this.digest.update(bArr, i, i2);
        }
    }

    public void updateWithRecoveredMessage(byte[] bArr) throws InvalidCipherTextException {
        Object obj;
        int intValue;
        Object processBlock = this.cipher.processBlock(bArr, 0, bArr.length);
        int length = processBlock.length;
        int i = this.keyBits;
        if (length < (i + 7) / 8) {
            obj = new byte[((i + 7) / 8)];
            System.arraycopy(processBlock, 0, obj, obj.length - processBlock.length, processBlock.length);
            clearBlock(processBlock);
            processBlock = obj;
        }
        boolean z = true;
        int i2 = 2;
        if (((processBlock[processBlock.length - 1] & 255) ^ 188) == 0) {
            i2 = 1;
        } else {
            length = ((processBlock[processBlock.length - 2] & 255) << 8) | (processBlock[processBlock.length - 1] & 255);
            Integer trailer = ISOTrailers.getTrailer(this.digest);
            if (trailer != null) {
                intValue = trailer.intValue();
                if (length != intValue) {
                    if (intValue != ISOTrailers.TRAILER_SHA512_256 || length != 16588) {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("signer initialised with wrong digest for trailer ");
                        stringBuilder.append(length);
                        throw new IllegalStateException(stringBuilder.toString());
                    }
                }
            } else {
                throw new IllegalArgumentException("unrecognised hash in signature");
            }
        }
        this.digest.doFinal(new byte[this.hLen], 0);
        length = processBlock.length;
        intValue = this.hLen;
        byte[] maskGeneratorFunction1 = maskGeneratorFunction1(processBlock, (length - intValue) - i2, intValue, (processBlock.length - intValue) - i2);
        for (intValue = 0; intValue != maskGeneratorFunction1.length; intValue++) {
            processBlock[intValue] = (byte) (processBlock[intValue] ^ maskGeneratorFunction1[intValue]);
        }
        processBlock[0] = (byte) (processBlock[0] & 127);
        intValue = 0;
        while (intValue != processBlock.length) {
            if (processBlock[intValue] == (byte) 1) {
                break;
            }
            intValue++;
        }
        intValue++;
        if (intValue >= processBlock.length) {
            clearBlock(processBlock);
        }
        if (intValue <= 1) {
            z = false;
        }
        this.fullMessage = z;
        this.recoveredMessage = new byte[((maskGeneratorFunction1.length - intValue) - this.saltLength)];
        obj = this.recoveredMessage;
        System.arraycopy(processBlock, intValue, obj, 0, obj.length);
        obj = this.recoveredMessage;
        System.arraycopy(obj, 0, this.mBuf, 0, obj.length);
        this.preSig = bArr;
        this.preBlock = processBlock;
        this.preMStart = intValue;
        this.preTLength = i2;
    }

    public boolean verifySignature(byte[] r9) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r8 = this;
        r0 = r8.hLen;
        r0 = new byte[r0];
        r1 = r8.digest;
        r2 = 0;
        r1.doFinal(r0, r2);
        r1 = r8.preSig;
        if (r1 != 0) goto L_0x0013;
    L_0x000e:
        r8.updateWithRecoveredMessage(r9);	 Catch:{ Exception -> 0x0012 }
        goto L_0x0019;
    L_0x0012:
        return r2;
    L_0x0013:
        r9 = org.bouncycastle.util.Arrays.areEqual(r1, r9);
        if (r9 == 0) goto L_0x00b1;
    L_0x0019:
        r9 = r8.preBlock;
        r1 = r8.preMStart;
        r3 = r8.preTLength;
        r4 = 0;
        r8.preSig = r4;
        r8.preBlock = r4;
        r4 = 8;
        r5 = new byte[r4];
        r6 = r8.recoveredMessage;
        r6 = r6.length;
        r6 = r6 * 8;
        r6 = (long) r6;
        r8.LtoOSP(r6, r5);
        r4 = r8.digest;
        r6 = r5.length;
        r4.update(r5, r2, r6);
        r4 = r8.recoveredMessage;
        r5 = r4.length;
        if (r5 == 0) goto L_0x0042;
    L_0x003c:
        r5 = r8.digest;
        r6 = r4.length;
        r5.update(r4, r2, r6);
    L_0x0042:
        r4 = r8.digest;
        r5 = r0.length;
        r4.update(r0, r2, r5);
        r0 = r8.standardSalt;
        if (r0 == 0) goto L_0x0053;
    L_0x004c:
        r1 = r8.digest;
        r4 = r0.length;
        r1.update(r0, r2, r4);
        goto L_0x005e;
    L_0x0053:
        r0 = r8.digest;
        r4 = r8.recoveredMessage;
        r4 = r4.length;
        r1 = r1 + r4;
        r4 = r8.saltLength;
        r0.update(r9, r1, r4);
    L_0x005e:
        r0 = r8.digest;
        r0 = r0.getDigestSize();
        r0 = new byte[r0];
        r1 = r8.digest;
        r1.doFinal(r0, r2);
        r1 = r9.length;
        r1 = r1 - r3;
        r3 = r0.length;
        r1 = r1 - r3;
        r3 = 1;
        r4 = 0;
        r5 = 1;
    L_0x0072:
        r6 = r0.length;
        if (r4 == r6) goto L_0x0081;
    L_0x0075:
        r6 = r0[r4];
        r7 = r1 + r4;
        r7 = r9[r7];
        if (r6 == r7) goto L_0x007e;
    L_0x007d:
        r5 = 0;
    L_0x007e:
        r4 = r4 + 1;
        goto L_0x0072;
    L_0x0081:
        r8.clearBlock(r9);
        r8.clearBlock(r0);
        if (r5 != 0) goto L_0x0093;
    L_0x0089:
        r8.fullMessage = r2;
        r8.messageLength = r2;
        r9 = r8.recoveredMessage;
        r8.clearBlock(r9);
        return r2;
    L_0x0093:
        r9 = r8.messageLength;
        if (r9 == 0) goto L_0x00a9;
    L_0x0097:
        r9 = r8.mBuf;
        r0 = r8.recoveredMessage;
        r9 = r8.isSameAs(r9, r0);
        if (r9 != 0) goto L_0x00a9;
    L_0x00a1:
        r8.messageLength = r2;
        r9 = r8.mBuf;
        r8.clearBlock(r9);
        return r2;
    L_0x00a9:
        r8.messageLength = r2;
        r9 = r8.mBuf;
        r8.clearBlock(r9);
        return r3;
    L_0x00b1:
        r9 = new java.lang.IllegalStateException;
        r0 = "updateWithRecoveredMessage called on different signature";
        r9.<init>(r0);
        goto L_0x00ba;
    L_0x00b9:
        throw r9;
    L_0x00ba:
        goto L_0x00b9;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.crypto.signers.ISO9796d2PSSSigner.verifySignature(byte[]):boolean");
    }
}
