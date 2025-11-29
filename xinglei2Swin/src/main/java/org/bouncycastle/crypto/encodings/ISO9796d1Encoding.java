package org.bouncycastle.crypto.encodings;

import java.math.BigInteger;
import org.bouncycastle.crypto.AsymmetricBlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.params.ParametersWithRandom;
import org.bouncycastle.crypto.params.RSAKeyParameters;
import org.eclipse.jetty.http.HttpTokens;

public class ISO9796d1Encoding implements AsymmetricBlockCipher {
    private static final BigInteger SIX = BigInteger.valueOf(6);
    private static final BigInteger SIXTEEN = BigInteger.valueOf(16);
    private static byte[] inverse = new byte[]{(byte) 8, (byte) 15, (byte) 6, (byte) 1, (byte) 5, (byte) 2, (byte) 11, (byte) 12, (byte) 3, (byte) 4, HttpTokens.CARRIAGE_RETURN, (byte) 10, (byte) 14, (byte) 9, (byte) 0, (byte) 7};
    private static byte[] shadows = new byte[]{(byte) 14, (byte) 3, (byte) 5, (byte) 8, (byte) 9, (byte) 4, (byte) 2, (byte) 15, (byte) 0, HttpTokens.CARRIAGE_RETURN, (byte) 11, (byte) 6, (byte) 7, (byte) 10, (byte) 12, (byte) 1};
    private int bitSize;
    private AsymmetricBlockCipher engine;
    private boolean forEncryption;
    private BigInteger modulus;
    private int padBits = 0;

    public ISO9796d1Encoding(AsymmetricBlockCipher asymmetricBlockCipher) {
        this.engine = asymmetricBlockCipher;
    }

    private static byte[] convertOutputDecryptOnly(BigInteger bigInteger) {
        Object toByteArray = bigInteger.toByteArray();
        if (toByteArray[0] != (byte) 0) {
            return toByteArray;
        }
        Object obj = new byte[(toByteArray.length - 1)];
        System.arraycopy(toByteArray, 1, obj, 0, obj.length);
        return obj;
    }

    private byte[] decodeBlock(byte[] bArr, int i, int i2) throws InvalidCipherTextException {
        bArr = this.engine.processBlock(bArr, i, i2);
        i = (this.bitSize + 13) / 16;
        BigInteger bigInteger = new BigInteger(1, bArr);
        if (!bigInteger.mod(SIXTEEN).equals(SIX)) {
            if (this.modulus.subtract(bigInteger).mod(SIXTEEN).equals(SIX)) {
                bigInteger = this.modulus.subtract(bigInteger);
            } else {
                throw new InvalidCipherTextException("resulting integer iS or (modulus - iS) is not congruent to 6 mod 16");
            }
        }
        bArr = convertOutputDecryptOnly(bigInteger);
        if ((bArr[bArr.length - 1] & 15) == 6) {
            bArr[bArr.length - 1] = (byte) (((bArr[bArr.length - 1] & 255) >>> 4) | (inverse[(bArr[bArr.length - 2] & 255) >> 4] << 4));
            byte[] bArr2 = shadows;
            int i3 = 0;
            bArr[0] = (byte) (bArr2[bArr[1] & 15] | (bArr2[(bArr[1] & 255) >>> 4] << 4));
            int i4 = 0;
            Object obj = null;
            int i5 = 1;
            for (i2 = bArr.length - 1; i2 >= bArr.length - (i * 2); i2 -= 2) {
                byte[] bArr3 = shadows;
                int i6 = bArr3[bArr[i2] & 15] | (bArr3[(bArr[i2] & 255) >>> 4] << 4);
                int i7 = i2 - 1;
                if (((bArr[i7] ^ i6) & 255) != 0) {
                    if (obj == null) {
                        i5 = (bArr[i7] ^ i6) & 255;
                        i4 = i7;
                        obj = 1;
                    } else {
                        throw new InvalidCipherTextException("invalid tsums in block");
                    }
                }
            }
            bArr[i4] = (byte) 0;
            byte[] bArr4 = new byte[((bArr.length - i4) / 2)];
            while (i3 < bArr4.length) {
                bArr4[i3] = bArr[((i3 * 2) + i4) + 1];
                i3++;
            }
            this.padBits = i5 - 1;
            return bArr4;
        }
        throw new InvalidCipherTextException("invalid forcing byte in block");
    }

    private byte[] encodeBlock(byte[] bArr, int i, int i2) throws InvalidCipherTextException {
        int length;
        int i3 = this.bitSize;
        Object obj = new byte[((i3 + 7) / 8)];
        int i4 = 1;
        int i5 = this.padBits + 1;
        i3 = (i3 + 13) / 16;
        int i6 = 0;
        while (i6 < i3) {
            if (i6 > i3 - i2) {
                int i7 = i3 - i6;
                System.arraycopy(bArr, (i + i2) - i7, obj, obj.length - i3, i7);
            } else {
                System.arraycopy(bArr, i, obj, obj.length - (i6 + i2), i2);
            }
            i6 += i2;
        }
        for (length = obj.length - (i3 * 2); length != obj.length; length += 2) {
            byte b = obj[(obj.length - i3) + (length / 2)];
            byte[] bArr2 = shadows;
            obj[length] = (byte) (bArr2[b & 15] | (bArr2[(b & 255) >>> 4] << 4));
            obj[length + 1] = b;
        }
        length = obj.length - (i2 * 2);
        obj[length] = (byte) (obj[length] ^ i5);
        obj[obj.length - 1] = (byte) ((obj[obj.length - 1] << 4) | 6);
        length = 8 - ((this.bitSize - 1) % 8);
        if (length != 8) {
            obj[0] = (byte) (obj[0] & (255 >>> length));
            obj[0] = (byte) ((128 >>> length) | obj[0]);
            i4 = 0;
        } else {
            obj[0] = null;
            obj[1] = (byte) (obj[1] | 128);
        }
        return this.engine.processBlock(obj, i4, obj.length - i4);
    }

    public int getInputBlockSize() {
        int inputBlockSize = this.engine.getInputBlockSize();
        return this.forEncryption ? (inputBlockSize + 1) / 2 : inputBlockSize;
    }

    public int getOutputBlockSize() {
        int outputBlockSize = this.engine.getOutputBlockSize();
        return this.forEncryption ? outputBlockSize : (outputBlockSize + 1) / 2;
    }

    public int getPadBits() {
        return this.padBits;
    }

    public AsymmetricBlockCipher getUnderlyingCipher() {
        return this.engine;
    }

    public void init(boolean z, CipherParameters cipherParameters) {
        RSAKeyParameters rSAKeyParameters = cipherParameters instanceof ParametersWithRandom ? (RSAKeyParameters) ((ParametersWithRandom) cipherParameters).getParameters() : (RSAKeyParameters) cipherParameters;
        this.engine.init(z, cipherParameters);
        this.modulus = rSAKeyParameters.getModulus();
        this.bitSize = this.modulus.bitLength();
        this.forEncryption = z;
    }

    public byte[] processBlock(byte[] bArr, int i, int i2) throws InvalidCipherTextException {
        return this.forEncryption ? encodeBlock(bArr, i, i2) : decodeBlock(bArr, i, i2);
    }

    public void setPadBits(int i) {
        if (i <= 7) {
            this.padBits = i;
            return;
        }
        throw new IllegalArgumentException("padBits > 7");
    }
}
