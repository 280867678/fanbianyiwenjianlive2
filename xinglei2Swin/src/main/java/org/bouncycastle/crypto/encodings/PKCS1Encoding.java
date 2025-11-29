package org.bouncycastle.crypto.encodings;

import java.security.SecureRandom;
import org.bouncycastle.crypto.AsymmetricBlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.CryptoServicesRegistrar;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.params.AsymmetricKeyParameter;
import org.bouncycastle.crypto.params.ParametersWithRandom;
import org.bouncycastle.util.Arrays;
import org.bouncycastle.util.Properties;

public class PKCS1Encoding implements AsymmetricBlockCipher {
    private static final int HEADER_LENGTH = 10;
    public static final String NOT_STRICT_LENGTH_ENABLED_PROPERTY = "org.bouncycastle.pkcs1.not_strict";
    public static final String STRICT_LENGTH_ENABLED_PROPERTY = "org.bouncycastle.pkcs1.strict";
    private byte[] blockBuffer;
    private AsymmetricBlockCipher engine;
    private byte[] fallback = null;
    private boolean forEncryption;
    private boolean forPrivateKey;
    private int pLen = -1;
    private SecureRandom random;
    private boolean useStrictLength;

    public PKCS1Encoding(AsymmetricBlockCipher asymmetricBlockCipher) {
        this.engine = asymmetricBlockCipher;
        this.useStrictLength = useStrict();
    }

    public PKCS1Encoding(AsymmetricBlockCipher asymmetricBlockCipher, int i) {
        this.engine = asymmetricBlockCipher;
        this.useStrictLength = useStrict();
        this.pLen = i;
    }

    public PKCS1Encoding(AsymmetricBlockCipher asymmetricBlockCipher, byte[] bArr) {
        this.engine = asymmetricBlockCipher;
        this.useStrictLength = useStrict();
        this.fallback = bArr;
        this.pLen = bArr.length;
    }

    private static int checkPkcs1Encoding(byte[] bArr, int i) {
        i++;
        int length = bArr.length - i;
        int i2 = 0 | (bArr[0] ^ 2);
        for (int i3 = 1; i3 < length; i3++) {
            byte b = bArr[i3];
            int i4 = b | (b >> 1);
            i4 |= i4 >> 2;
            i2 |= ((i4 | (i4 >> 4)) & 1) - 1;
        }
        int i5 = bArr[bArr.length - i] | i2;
        i5 |= i5 >> 1;
        i5 |= i5 >> 2;
        return (((i5 | (i5 >> 4)) & 1) - 1) ^ -1;
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private byte[] decodeBlock(byte[] r5, int r6, int r7) throws org.bouncycastle.crypto.InvalidCipherTextException {
        /*
        r4 = this;
        r0 = r4.pLen;
        r1 = -1;
        if (r0 == r1) goto L_0x000a;
    L_0x0005:
        r5 = r4.decodeBlockOrRandom(r5, r6, r7);
        return r5;
    L_0x000a:
        r0 = r4.engine;
        r5 = r0.processBlock(r5, r6, r7);
        r6 = r4.useStrictLength;
        r7 = r5.length;
        r0 = r4.engine;
        r0 = r0.getOutputBlockSize();
        r1 = 1;
        r2 = 0;
        if (r7 == r0) goto L_0x001f;
    L_0x001d:
        r7 = 1;
        goto L_0x0020;
    L_0x001f:
        r7 = 0;
    L_0x0020:
        r6 = r6 & r7;
        r7 = r5.length;
        r0 = r4.getOutputBlockSize();
        if (r7 >= r0) goto L_0x002a;
    L_0x0028:
        r5 = r4.blockBuffer;
    L_0x002a:
        r7 = r5[r2];
        r0 = r4.forPrivateKey;
        if (r0 == 0) goto L_0x0037;
    L_0x0030:
        r0 = 2;
        if (r7 == r0) goto L_0x0035;
    L_0x0033:
        r0 = 1;
        goto L_0x003a;
    L_0x0035:
        r0 = 0;
        goto L_0x003a;
    L_0x0037:
        if (r7 == r1) goto L_0x0035;
    L_0x0039:
        goto L_0x0033;
    L_0x003a:
        r7 = r4.findStart(r7, r5);
        r7 = r7 + r1;
        r3 = 10;
        if (r7 >= r3) goto L_0x0044;
    L_0x0043:
        goto L_0x0045;
    L_0x0044:
        r1 = 0;
    L_0x0045:
        r0 = r0 | r1;
        if (r0 != 0) goto L_0x005e;
    L_0x0048:
        if (r6 != 0) goto L_0x0053;
    L_0x004a:
        r6 = r5.length;
        r6 = r6 - r7;
        r6 = new byte[r6];
        r0 = r6.length;
        java.lang.System.arraycopy(r5, r7, r6, r2, r0);
        return r6;
    L_0x0053:
        org.bouncycastle.util.Arrays.fill(r5, r2);
        r5 = new org.bouncycastle.crypto.InvalidCipherTextException;
        r6 = "block incorrect size";
        r5.<init>(r6);
        throw r5;
    L_0x005e:
        org.bouncycastle.util.Arrays.fill(r5, r2);
        r5 = new org.bouncycastle.crypto.InvalidCipherTextException;
        r6 = "block incorrect";
        r5.<init>(r6);
        goto L_0x006a;
    L_0x0069:
        throw r5;
    L_0x006a:
        goto L_0x0069;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.crypto.encodings.PKCS1Encoding.decodeBlock(byte[], int, int):byte[]");
    }

    private byte[] decodeBlockOrRandom(byte[] bArr, int i, int i2) throws InvalidCipherTextException {
        if (this.forPrivateKey) {
            bArr = this.engine.processBlock(bArr, i, i2);
            byte[] bArr2 = this.fallback;
            if (bArr2 == null) {
                bArr2 = new byte[this.pLen];
                this.random.nextBytes(bArr2);
            }
            if ((this.useStrictLength & (bArr.length != this.engine.getOutputBlockSize() ? 1 : 0)) != 0) {
                bArr = this.blockBuffer;
            }
            i2 = checkPkcs1Encoding(bArr, this.pLen);
            byte[] bArr3 = new byte[this.pLen];
            int i3 = 0;
            while (true) {
                int i4 = this.pLen;
                if (i3 < i4) {
                    bArr3[i3] = (byte) ((bArr[(bArr.length - i4) + i3] & (i2 ^ -1)) | (bArr2[i3] & i2));
                    i3++;
                } else {
                    Arrays.fill(bArr, (byte) 0);
                    return bArr3;
                }
            }
        }
        throw new InvalidCipherTextException("sorry, this method is only for decryption, not for signing");
    }

    private byte[] encodeBlock(byte[] bArr, int i, int i2) throws InvalidCipherTextException {
        if (i2 <= getInputBlockSize()) {
            Object obj = new byte[this.engine.getInputBlockSize()];
            int i3;
            if (this.forPrivateKey) {
                obj[0] = 1;
                for (i3 = 1; i3 != (obj.length - i2) - 1; i3++) {
                    obj[i3] = (byte) -1;
                }
            } else {
                this.random.nextBytes(obj);
                obj[0] = (byte) 2;
                for (i3 = 1; i3 != (obj.length - i2) - 1; i3++) {
                    while (obj[i3] == (byte) 0) {
                        obj[i3] = (byte) this.random.nextInt();
                    }
                }
            }
            obj[(obj.length - i2) - 1] = null;
            System.arraycopy(bArr, i, obj, obj.length - i2, i2);
            return this.engine.processBlock(obj, 0, obj.length);
        }
        throw new IllegalArgumentException("input data too large");
    }

    private int findStart(byte b, byte[] bArr) throws InvalidCipherTextException {
        int i = 0;
        int i2 = -1;
        for (int i3 = 1; i3 != bArr.length; i3++) {
            byte b2 = bArr[i3];
            if (((b2 == (byte) 0 ? 1 : 0) & (i2 < 0 ? 1 : 0)) != 0) {
                i2 = i3;
            }
            i |= (b2 != (byte) -1 ? 1 : 0) & ((b == (byte) 1 ? 1 : 0) & (i2 < 0 ? 1 : 0));
        }
        return i != 0 ? -1 : i2;
    }

    private boolean useStrict() {
        return Properties.isOverrideSetTo(NOT_STRICT_LENGTH_ENABLED_PROPERTY, true) ? false : true ^ Properties.isOverrideSetTo(STRICT_LENGTH_ENABLED_PROPERTY, false);
    }

    public int getInputBlockSize() {
        int inputBlockSize = this.engine.getInputBlockSize();
        return this.forEncryption ? inputBlockSize - 10 : inputBlockSize;
    }

    public int getOutputBlockSize() {
        int outputBlockSize = this.engine.getOutputBlockSize();
        return this.forEncryption ? outputBlockSize : outputBlockSize - 10;
    }

    public AsymmetricBlockCipher getUnderlyingCipher() {
        return this.engine;
    }

    public void init(boolean z, CipherParameters cipherParameters) {
        AsymmetricKeyParameter asymmetricKeyParameter;
        if (cipherParameters instanceof ParametersWithRandom) {
            ParametersWithRandom parametersWithRandom = (ParametersWithRandom) cipherParameters;
            this.random = parametersWithRandom.getRandom();
            asymmetricKeyParameter = (AsymmetricKeyParameter) parametersWithRandom.getParameters();
        } else {
            asymmetricKeyParameter = (AsymmetricKeyParameter) cipherParameters;
            if (!asymmetricKeyParameter.isPrivate() && z) {
                this.random = CryptoServicesRegistrar.getSecureRandom();
            }
        }
        this.engine.init(z, cipherParameters);
        this.forPrivateKey = asymmetricKeyParameter.isPrivate();
        this.forEncryption = z;
        this.blockBuffer = new byte[this.engine.getOutputBlockSize()];
        if (this.pLen > 0 && this.fallback == null) {
            if (this.random == null) {
                throw new IllegalArgumentException("encoder requires random");
            }
        }
    }

    public byte[] processBlock(byte[] bArr, int i, int i2) throws InvalidCipherTextException {
        return this.forEncryption ? encodeBlock(bArr, i, i2) : decodeBlock(bArr, i, i2);
    }
}
