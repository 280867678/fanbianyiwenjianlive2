package org.bouncycastle.crypto.signers;

import org.bouncycastle.crypto.AsymmetricBlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.CryptoException;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.SignerWithRecovery;
import org.bouncycastle.crypto.params.RSAKeyParameters;

public class ISO9796d2Signer implements SignerWithRecovery {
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
    private int keyBits;
    private byte[] mBuf;
    private int messageLength;
    private byte[] preBlock;
    private byte[] preSig;
    private byte[] recoveredMessage;
    private int trailer;

    public ISO9796d2Signer(AsymmetricBlockCipher asymmetricBlockCipher, Digest digest) {
        this(asymmetricBlockCipher, digest, false);
    }

    public ISO9796d2Signer(AsymmetricBlockCipher asymmetricBlockCipher, Digest digest, boolean z) {
        int i;
        this.cipher = asymmetricBlockCipher;
        this.digest = digest;
        if (z) {
            i = 188;
        } else {
            Integer trailer = ISOTrailers.getTrailer(digest);
            if (trailer != null) {
                i = trailer.intValue();
            } else {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("no valid trailer for digest: ");
                stringBuilder.append(digest.getAlgorithmName());
                throw new IllegalArgumentException(stringBuilder.toString());
            }
        }
        this.trailer = i;
    }

    private void clearBlock(byte[] bArr) {
        for (int i = 0; i != bArr.length; i++) {
            bArr[i] = (byte) 0;
        }
    }

    private boolean isSameAs(byte[] bArr, byte[] bArr2) {
        int i = this.messageLength;
        byte[] bArr3 = this.mBuf;
        boolean z = true;
        if (i > bArr3.length) {
            if (bArr3.length > bArr2.length) {
                z = false;
            }
            for (i = 0; i != this.mBuf.length; i++) {
                if (bArr[i] != bArr2[i]) {
                    z = false;
                }
            }
        } else {
            if (i != bArr2.length) {
                z = false;
            }
            for (i = 0; i != bArr2.length; i++) {
                if (bArr[i] != bArr2[i]) {
                    z = false;
                }
            }
        }
        return z;
    }

    private boolean returnFalse(byte[] bArr) {
        this.messageLength = 0;
        clearBlock(this.mBuf);
        clearBlock(bArr);
        return false;
    }

    public byte[] generateSignature() throws CryptoException {
        int length;
        int i;
        byte[] bArr;
        int length2;
        byte[] bArr2;
        int digestSize = this.digest.getDigestSize();
        boolean z = true;
        if (this.trailer == 188) {
            byte[] bArr3 = this.block;
            length = (bArr3.length - digestSize) - 1;
            this.digest.doFinal(bArr3, length);
            bArr3 = this.block;
            bArr3[bArr3.length - 1] = PSSSigner.TRAILER_IMPLICIT;
            i = 8;
        } else {
            i = 16;
            bArr = this.block;
            length2 = (bArr.length - digestSize) - 2;
            this.digest.doFinal(bArr, length2);
            bArr = this.block;
            int length3 = bArr.length - 2;
            int i2 = this.trailer;
            bArr[length3] = (byte) (i2 >>> 8);
            bArr[bArr.length - 1] = (byte) i2;
            length = length2;
        }
        length2 = this.messageLength;
        digestSize = ((((digestSize + length2) * 8) + i) + 4) - this.keyBits;
        if (digestSize > 0) {
            length2 -= (digestSize + 7) / 8;
            digestSize = 96;
            length -= length2;
            System.arraycopy(this.mBuf, 0, this.block, length, length2);
            this.recoveredMessage = new byte[length2];
        } else {
            digestSize = 64;
            length -= length2;
            System.arraycopy(this.mBuf, 0, this.block, length, length2);
            this.recoveredMessage = new byte[this.messageLength];
        }
        length--;
        if (length > 0) {
            for (int i3 = length; i3 != 0; i3--) {
                this.block[i3] = (byte) -69;
            }
            bArr2 = this.block;
            bArr2[length] = (byte) (bArr2[length] ^ 1);
            bArr2[0] = (byte) 11;
            bArr2[0] = (byte) (bArr2[0] | digestSize);
        } else {
            bArr2 = this.block;
            bArr2[0] = (byte) 10;
            bArr2[0] = (byte) (bArr2[0] | digestSize);
        }
        AsymmetricBlockCipher asymmetricBlockCipher = this.cipher;
        bArr = this.block;
        bArr2 = asymmetricBlockCipher.processBlock(bArr, 0, bArr.length);
        if ((digestSize & 32) != 0) {
            z = false;
        }
        this.fullMessage = z;
        Object obj = this.mBuf;
        Object obj2 = this.recoveredMessage;
        System.arraycopy(obj, 0, obj2, 0, obj2.length);
        this.messageLength = 0;
        clearBlock(this.mBuf);
        clearBlock(this.block);
        return bArr2;
    }

    public byte[] getRecoveredMessage() {
        return this.recoveredMessage;
    }

    public boolean hasFullMessage() {
        return this.fullMessage;
    }

    public void init(boolean z, CipherParameters cipherParameters) {
        RSAKeyParameters rSAKeyParameters = (RSAKeyParameters) cipherParameters;
        this.cipher.init(z, rSAKeyParameters);
        this.keyBits = rSAKeyParameters.getModulus().bitLength();
        this.block = new byte[((this.keyBits + 7) / 8)];
        if (this.trailer == 188) {
            this.mBuf = new byte[((this.block.length - this.digest.getDigestSize()) - 2)];
        } else {
            this.mBuf = new byte[((this.block.length - this.digest.getDigestSize()) - 3)];
        }
        reset();
    }

    public void reset() {
        this.digest.reset();
        this.messageLength = 0;
        clearBlock(this.mBuf);
        byte[] bArr = this.recoveredMessage;
        if (bArr != null) {
            clearBlock(bArr);
        }
        this.recoveredMessage = null;
        this.fullMessage = false;
        if (this.preSig != null) {
            this.preSig = null;
            clearBlock(this.preBlock);
            this.preBlock = null;
        }
    }

    public void update(byte b) {
        this.digest.update(b);
        int i = this.messageLength;
        byte[] bArr = this.mBuf;
        if (i < bArr.length) {
            bArr[i] = b;
        }
        this.messageLength++;
    }

    public void update(byte[] bArr, int i, int i2) {
        while (i2 > 0 && this.messageLength < this.mBuf.length) {
            update(bArr[i]);
            i++;
            i2--;
        }
        this.digest.update(bArr, i, i2);
        this.messageLength += i2;
    }

    public void updateWithRecoveredMessage(byte[] bArr) throws InvalidCipherTextException {
        Object processBlock = this.cipher.processBlock(bArr, 0, bArr.length);
        String str = "malformed signature";
        if (((processBlock[0] & 192) ^ 64) != 0) {
            throw new InvalidCipherTextException(str);
        } else if (((processBlock[processBlock.length - 1] & 15) ^ 12) == 0) {
            int i;
            int intValue;
            int i2 = 2;
            if (((processBlock[processBlock.length - 1] & 255) ^ 188) == 0) {
                i2 = 1;
            } else {
                i = ((processBlock[processBlock.length - 2] & 255) << 8) | (processBlock[processBlock.length - 1] & 255);
                Integer trailer = ISOTrailers.getTrailer(this.digest);
                if (trailer != null) {
                    intValue = trailer.intValue();
                    if (i != intValue) {
                        if (intValue != ISOTrailers.TRAILER_SHA512_256 || i != 16588) {
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("signer initialised with wrong digest for trailer ");
                            stringBuilder.append(i);
                            throw new IllegalStateException(stringBuilder.toString());
                        }
                    }
                } else {
                    throw new IllegalArgumentException("unrecognised hash in signature");
                }
            }
            i = 0;
            while (i != processBlock.length) {
                if (((processBlock[i] & 15) ^ 10) == 0) {
                    break;
                }
                i++;
            }
            i++;
            intValue = ((processBlock.length - i2) - this.digest.getDigestSize()) - i;
            if (intValue > 0) {
                Object obj;
                if ((processBlock[0] & 32) == 0) {
                    this.fullMessage = true;
                    this.recoveredMessage = new byte[intValue];
                    obj = this.recoveredMessage;
                    System.arraycopy(processBlock, i, obj, 0, obj.length);
                } else {
                    this.fullMessage = false;
                    this.recoveredMessage = new byte[intValue];
                    obj = this.recoveredMessage;
                    System.arraycopy(processBlock, i, obj, 0, obj.length);
                }
                this.preSig = bArr;
                this.preBlock = processBlock;
                Digest digest = this.digest;
                byte[] bArr2 = this.recoveredMessage;
                digest.update(bArr2, 0, bArr2.length);
                Object obj2 = this.recoveredMessage;
                this.messageLength = obj2.length;
                System.arraycopy(obj2, 0, this.mBuf, 0, obj2.length);
                return;
            }
            throw new InvalidCipherTextException("malformed block");
        } else {
            throw new InvalidCipherTextException(str);
        }
    }

    public boolean verifySignature(byte[] r12) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r11 = this;
        r0 = r11.preSig;
        r1 = 0;
        if (r0 != 0) goto L_0x000e;
    L_0x0005:
        r0 = r11.cipher;	 Catch:{ Exception -> 0x000d }
        r2 = r12.length;	 Catch:{ Exception -> 0x000d }
        r12 = r0.processBlock(r12, r1, r2);	 Catch:{ Exception -> 0x000d }
        goto L_0x001b;
    L_0x000d:
        return r1;
    L_0x000e:
        r12 = org.bouncycastle.util.Arrays.areEqual(r0, r12);
        if (r12 == 0) goto L_0x0146;
    L_0x0014:
        r12 = r11.preBlock;
        r0 = 0;
        r11.preSig = r0;
        r11.preBlock = r0;
    L_0x001b:
        r0 = r12[r1];
        r0 = r0 & 192;
        r0 = r0 ^ 64;
        if (r0 == 0) goto L_0x0028;
    L_0x0023:
        r12 = r11.returnFalse(r12);
        return r12;
    L_0x0028:
        r0 = r12.length;
        r2 = 1;
        r0 = r0 - r2;
        r0 = r12[r0];
        r0 = r0 & 15;
        r0 = r0 ^ 12;
        if (r0 == 0) goto L_0x0038;
    L_0x0033:
        r12 = r11.returnFalse(r12);
        return r12;
    L_0x0038:
        r0 = r12.length;
        r0 = r0 - r2;
        r0 = r12[r0];
        r0 = r0 & 255;
        r0 = r0 ^ 188;
        r3 = 2;
        if (r0 != 0) goto L_0x0045;
    L_0x0043:
        r3 = 1;
        goto L_0x0082;
    L_0x0045:
        r0 = r12.length;
        r0 = r0 - r3;
        r0 = r12[r0];
        r0 = r0 & 255;
        r0 = r0 << 8;
        r4 = r12.length;
        r4 = r4 - r2;
        r4 = r12[r4];
        r4 = r4 & 255;
        r0 = r0 | r4;
        r4 = r11.digest;
        r4 = org.bouncycastle.crypto.signers.ISOTrailers.getTrailer(r4);
        if (r4 == 0) goto L_0x013e;
    L_0x005c:
        r4 = r4.intValue();
        if (r0 == r4) goto L_0x0082;
    L_0x0062:
        r5 = 15052; // 0x3acc float:2.1092E-41 double:7.4367E-320;
        if (r4 != r5) goto L_0x006b;
    L_0x0066:
        r4 = 16588; // 0x40cc float:2.3245E-41 double:8.1956E-320;
        if (r0 != r4) goto L_0x006b;
    L_0x006a:
        goto L_0x0082;
    L_0x006b:
        r12 = new java.lang.IllegalStateException;
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = "signer initialised with wrong digest for trailer ";
        r1.append(r2);
        r1.append(r0);
        r0 = r1.toString();
        r12.<init>(r0);
        throw r12;
    L_0x0082:
        r0 = 0;
    L_0x0083:
        r4 = r12.length;
        if (r0 == r4) goto L_0x0092;
    L_0x0086:
        r4 = r12[r0];
        r4 = r4 & 15;
        r4 = r4 ^ 10;
        if (r4 != 0) goto L_0x008f;
    L_0x008e:
        goto L_0x0092;
    L_0x008f:
        r0 = r0 + 1;
        goto L_0x0083;
    L_0x0092:
        r0 = r0 + r2;
        r4 = r11.digest;
        r4 = r4.getDigestSize();
        r4 = new byte[r4];
        r5 = r12.length;
        r5 = r5 - r3;
        r3 = r4.length;
        r5 = r5 - r3;
        r3 = r5 - r0;
        if (r3 > 0) goto L_0x00a8;
    L_0x00a3:
        r12 = r11.returnFalse(r12);
        return r12;
    L_0x00a8:
        r6 = r12[r1];
        r6 = r6 & 32;
        if (r6 != 0) goto L_0x00f1;
    L_0x00ae:
        r11.fullMessage = r2;
        r6 = r11.messageLength;
        if (r6 <= r3) goto L_0x00b9;
    L_0x00b4:
        r12 = r11.returnFalse(r12);
        return r12;
    L_0x00b9:
        r6 = r11.digest;
        r6.reset();
        r6 = r11.digest;
        r6.update(r12, r0, r3);
        r6 = r11.digest;
        r6.doFinal(r4, r1);
        r6 = 0;
        r7 = 1;
    L_0x00ca:
        r8 = r4.length;
        if (r6 == r8) goto L_0x00df;
    L_0x00cd:
        r8 = r5 + r6;
        r9 = r12[r8];
        r10 = r4[r6];
        r9 = r9 ^ r10;
        r9 = (byte) r9;
        r12[r8] = r9;
        r8 = r12[r8];
        if (r8 == 0) goto L_0x00dc;
    L_0x00db:
        r7 = 0;
    L_0x00dc:
        r6 = r6 + 1;
        goto L_0x00ca;
    L_0x00df:
        if (r7 != 0) goto L_0x00e6;
    L_0x00e1:
        r12 = r11.returnFalse(r12);
        return r12;
    L_0x00e6:
        r3 = new byte[r3];
        r11.recoveredMessage = r3;
        r3 = r11.recoveredMessage;
        r4 = r3.length;
        java.lang.System.arraycopy(r12, r0, r3, r1, r4);
        goto L_0x0120;
    L_0x00f1:
        r11.fullMessage = r1;
        r6 = r11.digest;
        r6.doFinal(r4, r1);
        r6 = 0;
        r7 = 1;
    L_0x00fa:
        r8 = r4.length;
        if (r6 == r8) goto L_0x010f;
    L_0x00fd:
        r8 = r5 + r6;
        r9 = r12[r8];
        r10 = r4[r6];
        r9 = r9 ^ r10;
        r9 = (byte) r9;
        r12[r8] = r9;
        r8 = r12[r8];
        if (r8 == 0) goto L_0x010c;
    L_0x010b:
        r7 = 0;
    L_0x010c:
        r6 = r6 + 1;
        goto L_0x00fa;
    L_0x010f:
        if (r7 != 0) goto L_0x0116;
    L_0x0111:
        r12 = r11.returnFalse(r12);
        return r12;
    L_0x0116:
        r3 = new byte[r3];
        r11.recoveredMessage = r3;
        r3 = r11.recoveredMessage;
        r4 = r3.length;
        java.lang.System.arraycopy(r12, r0, r3, r1, r4);
    L_0x0120:
        r0 = r11.messageLength;
        if (r0 == 0) goto L_0x0133;
    L_0x0124:
        r0 = r11.mBuf;
        r3 = r11.recoveredMessage;
        r0 = r11.isSameAs(r0, r3);
        if (r0 != 0) goto L_0x0133;
    L_0x012e:
        r12 = r11.returnFalse(r12);
        return r12;
    L_0x0133:
        r0 = r11.mBuf;
        r11.clearBlock(r0);
        r11.clearBlock(r12);
        r11.messageLength = r1;
        return r2;
    L_0x013e:
        r12 = new java.lang.IllegalArgumentException;
        r0 = "unrecognised hash in signature";
        r12.<init>(r0);
        throw r12;
    L_0x0146:
        r12 = new java.lang.IllegalStateException;
        r0 = "updateWithRecoveredMessage called on different signature";
        r12.<init>(r0);
        goto L_0x014f;
    L_0x014e:
        throw r12;
    L_0x014f:
        goto L_0x014e;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.crypto.signers.ISO9796d2Signer.verifySignature(byte[]):boolean");
    }
}
