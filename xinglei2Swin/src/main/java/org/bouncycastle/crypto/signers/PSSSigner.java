package org.bouncycastle.crypto.signers;

import java.security.SecureRandom;
import org.bouncycastle.crypto.AsymmetricBlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.CryptoException;
import org.bouncycastle.crypto.CryptoServicesRegistrar;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.Signer;
import org.bouncycastle.crypto.params.ParametersWithRandom;
import org.bouncycastle.crypto.params.RSABlindingParameters;
import org.bouncycastle.crypto.params.RSAKeyParameters;

public class PSSSigner implements Signer {
    public static final byte TRAILER_IMPLICIT = (byte) -68;
    private byte[] block;
    private AsymmetricBlockCipher cipher;
    private Digest contentDigest;
    private int emBits;
    private int hLen;
    private byte[] mDash;
    private Digest mgfDigest;
    private int mgfhLen;
    private SecureRandom random;
    private int sLen;
    private boolean sSet;
    private byte[] salt;
    private byte trailer;

    public PSSSigner(AsymmetricBlockCipher asymmetricBlockCipher, Digest digest, int i) {
        this(asymmetricBlockCipher, digest, i, (byte) TRAILER_IMPLICIT);
    }

    public PSSSigner(AsymmetricBlockCipher asymmetricBlockCipher, Digest digest, int i, byte b) {
        this(asymmetricBlockCipher, digest, digest, i, b);
    }

    public PSSSigner(AsymmetricBlockCipher asymmetricBlockCipher, Digest digest, Digest digest2, int i) {
        this(asymmetricBlockCipher, digest, digest2, i, (byte) TRAILER_IMPLICIT);
    }

    public PSSSigner(AsymmetricBlockCipher asymmetricBlockCipher, Digest digest, Digest digest2, int i, byte b) {
        this.cipher = asymmetricBlockCipher;
        this.contentDigest = digest;
        this.mgfDigest = digest2;
        this.hLen = digest.getDigestSize();
        this.mgfhLen = digest2.getDigestSize();
        this.sSet = false;
        this.sLen = i;
        this.salt = new byte[i];
        this.mDash = new byte[((i + 8) + this.hLen)];
        this.trailer = b;
    }

    public PSSSigner(AsymmetricBlockCipher asymmetricBlockCipher, Digest digest, Digest digest2, byte[] bArr) {
        this(asymmetricBlockCipher, digest, digest2, bArr, (byte) TRAILER_IMPLICIT);
    }

    public PSSSigner(AsymmetricBlockCipher asymmetricBlockCipher, Digest digest, Digest digest2, byte[] bArr, byte b) {
        this.cipher = asymmetricBlockCipher;
        this.contentDigest = digest;
        this.mgfDigest = digest2;
        this.hLen = digest.getDigestSize();
        this.mgfhLen = digest2.getDigestSize();
        this.sSet = true;
        this.sLen = bArr.length;
        this.salt = bArr;
        this.mDash = new byte[((this.sLen + 8) + this.hLen)];
        this.trailer = b;
    }

    public PSSSigner(AsymmetricBlockCipher asymmetricBlockCipher, Digest digest, byte[] bArr) {
        this(asymmetricBlockCipher, digest, digest, bArr, (byte) TRAILER_IMPLICIT);
    }

    private void ItoOSP(int i, byte[] bArr) {
        bArr[0] = (byte) (i >>> 24);
        bArr[1] = (byte) (i >>> 16);
        bArr[2] = (byte) (i >>> 8);
        bArr[3] = (byte) (i >>> 0);
    }

    private void clearBlock(byte[] bArr) {
        for (int i = 0; i != bArr.length; i++) {
            bArr[i] = (byte) 0;
        }
    }

    private byte[] maskGeneratorFunction1(byte[] bArr, int i, int i2, int i3) {
        Object obj = new byte[i3];
        Object obj2 = new byte[this.mgfhLen];
        byte[] bArr2 = new byte[4];
        this.mgfDigest.reset();
        int i4 = 0;
        while (true) {
            int i5 = this.mgfhLen;
            if (i4 >= i3 / i5) {
                break;
            }
            ItoOSP(i4, bArr2);
            this.mgfDigest.update(bArr, i, i2);
            this.mgfDigest.update(bArr2, 0, bArr2.length);
            this.mgfDigest.doFinal(obj2, 0);
            i5 = this.mgfhLen;
            System.arraycopy(obj2, 0, obj, i4 * i5, i5);
            i4++;
        }
        if (i5 * i4 < i3) {
            ItoOSP(i4, bArr2);
            this.mgfDigest.update(bArr, i, i2);
            this.mgfDigest.update(bArr2, 0, bArr2.length);
            this.mgfDigest.doFinal(obj2, 0);
            int i6 = this.mgfhLen;
            System.arraycopy(obj2, 0, obj, i4 * i6, obj.length - (i4 * i6));
        }
        return obj;
    }

    public byte[] generateSignature() throws CryptoException, DataLengthException {
        Object obj;
        Object obj2;
        int length;
        int i;
        Digest digest = this.contentDigest;
        byte[] bArr = this.mDash;
        digest.doFinal(bArr, (bArr.length - this.hLen) - this.sLen);
        if (this.sLen != 0) {
            if (!this.sSet) {
                this.random.nextBytes(this.salt);
            }
            obj = this.salt;
            obj2 = this.mDash;
            length = obj2.length;
            i = this.sLen;
            System.arraycopy(obj, 0, obj2, length - i, i);
        }
        obj = new byte[this.hLen];
        Digest digest2 = this.contentDigest;
        byte[] bArr2 = this.mDash;
        digest2.update(bArr2, 0, bArr2.length);
        this.contentDigest.doFinal(obj, 0);
        obj2 = this.block;
        length = obj2.length;
        i = this.sLen;
        length = (length - i) - 1;
        int i2 = this.hLen;
        obj2[(length - i2) - 1] = 1;
        System.arraycopy(this.salt, 0, obj2, ((obj2.length - i) - i2) - 1, i);
        byte[] maskGeneratorFunction1 = maskGeneratorFunction1(obj, 0, obj.length, (this.block.length - this.hLen) - 1);
        for (length = 0; length != maskGeneratorFunction1.length; length++) {
            byte[] bArr3 = this.block;
            bArr3[length] = (byte) (bArr3[length] ^ maskGeneratorFunction1[length]);
        }
        obj2 = this.block;
        length = obj2.length;
        i = this.hLen;
        System.arraycopy(obj, 0, obj2, (length - i) - 1, i);
        maskGeneratorFunction1 = this.block;
        maskGeneratorFunction1[0] = (byte) ((255 >>> ((maskGeneratorFunction1.length * 8) - this.emBits)) & maskGeneratorFunction1[0]);
        maskGeneratorFunction1[maskGeneratorFunction1.length - 1] = this.trailer;
        byte[] processBlock = this.cipher.processBlock(maskGeneratorFunction1, 0, maskGeneratorFunction1.length);
        clearBlock(this.block);
        return processBlock;
    }

    public void init(boolean z, CipherParameters cipherParameters) {
        CipherParameters parameters;
        RSAKeyParameters publicKey;
        if (cipherParameters instanceof ParametersWithRandom) {
            ParametersWithRandom parametersWithRandom = (ParametersWithRandom) cipherParameters;
            parameters = parametersWithRandom.getParameters();
            this.random = parametersWithRandom.getRandom();
        } else {
            if (z) {
                this.random = CryptoServicesRegistrar.getSecureRandom();
            }
            parameters = cipherParameters;
        }
        if (parameters instanceof RSABlindingParameters) {
            publicKey = ((RSABlindingParameters) parameters).getPublicKey();
            this.cipher.init(z, cipherParameters);
        } else {
            publicKey = (RSAKeyParameters) parameters;
            this.cipher.init(z, parameters);
        }
        this.emBits = publicKey.getModulus().bitLength() - 1;
        int i = this.emBits;
        if (i >= ((this.hLen * 8) + (this.sLen * 8)) + 9) {
            this.block = new byte[((i + 7) / 8)];
            reset();
            return;
        }
        throw new IllegalArgumentException("key too small for specified hash and salt lengths");
    }

    public void reset() {
        this.contentDigest.reset();
    }

    public void update(byte b) {
        this.contentDigest.update(b);
    }

    public void update(byte[] bArr, int i, int i2) {
        this.contentDigest.update(bArr, i, i2);
    }

    public boolean verifySignature(byte[] r8) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r7 = this;
        r0 = r7.contentDigest;
        r1 = r7.mDash;
        r2 = r1.length;
        r3 = r7.hLen;
        r2 = r2 - r3;
        r3 = r7.sLen;
        r2 = r2 - r3;
        r0.doFinal(r1, r2);
        r0 = 0;
        r1 = r7.cipher;	 Catch:{ Exception -> 0x00f6 }
        r2 = r8.length;	 Catch:{ Exception -> 0x00f6 }
        r8 = r1.processBlock(r8, r0, r2);	 Catch:{ Exception -> 0x00f6 }
        r1 = r7.block;	 Catch:{ Exception -> 0x00f6 }
        r2 = r7.block;	 Catch:{ Exception -> 0x00f6 }
        r2 = r2.length;	 Catch:{ Exception -> 0x00f6 }
        r3 = r8.length;	 Catch:{ Exception -> 0x00f6 }
        r2 = r2 - r3;	 Catch:{ Exception -> 0x00f6 }
        org.bouncycastle.util.Arrays.fill(r1, r0, r2, r0);	 Catch:{ Exception -> 0x00f6 }
        r1 = r7.block;	 Catch:{ Exception -> 0x00f6 }
        r2 = r7.block;	 Catch:{ Exception -> 0x00f6 }
        r2 = r2.length;	 Catch:{ Exception -> 0x00f6 }
        r3 = r8.length;	 Catch:{ Exception -> 0x00f6 }
        r2 = r2 - r3;	 Catch:{ Exception -> 0x00f6 }
        r3 = r8.length;	 Catch:{ Exception -> 0x00f6 }
        java.lang.System.arraycopy(r8, r0, r1, r2, r3);	 Catch:{ Exception -> 0x00f6 }
        r8 = r7.block;
        r1 = r8.length;
        r1 = r1 * 8;
        r2 = r7.emBits;
        r1 = r1 - r2;
        r2 = 255; // 0xff float:3.57E-43 double:1.26E-321;
        r1 = r2 >>> r1;
        r3 = r8[r0];
        r2 = r2 & r3;
        r3 = r8[r0];
        r3 = r3 & r1;
        if (r2 != r3) goto L_0x00f1;
    L_0x003f:
        r2 = r8.length;
        r3 = 1;
        r2 = r2 - r3;
        r2 = r8[r2];
        r4 = r7.trailer;
        if (r2 == r4) goto L_0x004a;
    L_0x0048:
        goto L_0x00f1;
    L_0x004a:
        r2 = r8.length;
        r4 = r7.hLen;
        r2 = r2 - r4;
        r2 = r2 - r3;
        r5 = r8.length;
        r5 = r5 - r4;
        r5 = r5 - r3;
        r8 = r7.maskGeneratorFunction1(r8, r2, r4, r5);
        r2 = 0;
    L_0x0057:
        r4 = r8.length;
        if (r2 == r4) goto L_0x0067;
    L_0x005a:
        r4 = r7.block;
        r5 = r4[r2];
        r6 = r8[r2];
        r5 = r5 ^ r6;
        r5 = (byte) r5;
        r4[r2] = r5;
        r2 = r2 + 1;
        goto L_0x0057;
    L_0x0067:
        r8 = r7.block;
        r2 = r8[r0];
        r1 = r1 & r2;
        r1 = (byte) r1;
        r8[r0] = r1;
        r8 = 0;
    L_0x0070:
        r1 = r7.block;
        r2 = r1.length;
        r4 = r7.hLen;
        r2 = r2 - r4;
        r5 = r7.sLen;
        r2 = r2 - r5;
        r2 = r2 + -2;
        if (r8 == r2) goto L_0x0088;
    L_0x007d:
        r2 = r1[r8];
        if (r2 == 0) goto L_0x0085;
    L_0x0081:
        r7.clearBlock(r1);
        return r0;
    L_0x0085:
        r8 = r8 + 1;
        goto L_0x0070;
    L_0x0088:
        r8 = r1.length;
        r8 = r8 - r4;
        r8 = r8 - r5;
        r8 = r8 + -2;
        r8 = r1[r8];
        if (r8 == r3) goto L_0x0095;
    L_0x0091:
        r7.clearBlock(r1);
        return r0;
    L_0x0095:
        r8 = r7.sSet;
        if (r8 == 0) goto L_0x00a3;
    L_0x0099:
        r8 = r7.salt;
        r1 = r7.mDash;
        r2 = r1.length;
        r2 = r2 - r5;
        java.lang.System.arraycopy(r8, r0, r1, r2, r5);
        goto L_0x00ae;
    L_0x00a3:
        r8 = r1.length;
        r8 = r8 - r5;
        r8 = r8 - r4;
        r8 = r8 - r3;
        r2 = r7.mDash;
        r4 = r2.length;
        r4 = r4 - r5;
        java.lang.System.arraycopy(r1, r8, r2, r4, r5);
    L_0x00ae:
        r8 = r7.contentDigest;
        r1 = r7.mDash;
        r2 = r1.length;
        r8.update(r1, r0, r2);
        r8 = r7.contentDigest;
        r1 = r7.mDash;
        r2 = r1.length;
        r4 = r7.hLen;
        r2 = r2 - r4;
        r8.doFinal(r1, r2);
        r8 = r7.block;
        r8 = r8.length;
        r1 = r7.hLen;
        r8 = r8 - r1;
        r8 = r8 - r3;
        r2 = r7.mDash;
        r2 = r2.length;
        r2 = r2 - r1;
    L_0x00cc:
        r1 = r7.mDash;
        r4 = r1.length;
        if (r2 == r4) goto L_0x00e8;
    L_0x00d1:
        r4 = r7.block;
        r4 = r4[r8];
        r5 = r1[r2];
        r4 = r4 ^ r5;
        if (r4 == 0) goto L_0x00e3;
    L_0x00da:
        r7.clearBlock(r1);
        r8 = r7.block;
        r7.clearBlock(r8);
        return r0;
    L_0x00e3:
        r8 = r8 + 1;
        r2 = r2 + 1;
        goto L_0x00cc;
    L_0x00e8:
        r7.clearBlock(r1);
        r8 = r7.block;
        r7.clearBlock(r8);
        return r3;
    L_0x00f1:
        r8 = r7.block;
        r7.clearBlock(r8);
    L_0x00f6:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.crypto.signers.PSSSigner.verifySignature(byte[]):boolean");
    }
}
