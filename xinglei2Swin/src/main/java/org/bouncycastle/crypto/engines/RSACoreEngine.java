package org.bouncycastle.crypto.engines;

import java.math.BigInteger;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.params.ParametersWithRandom;
import org.bouncycastle.crypto.params.RSAKeyParameters;
import org.bouncycastle.crypto.params.RSAPrivateCrtKeyParameters;
import org.bouncycastle.util.Arrays;

class RSACoreEngine {
    private boolean forEncryption;
    private RSAKeyParameters key;

    RSACoreEngine() {
    }

    public BigInteger convertInput(byte[] bArr, int i, int i2) {
        String str = "input too large for RSA cipher.";
        if (i2 <= getInputBlockSize() + 1) {
            if (i2 == getInputBlockSize() + 1) {
                if (!this.forEncryption) {
                    throw new DataLengthException(str);
                }
            }
            if (!(i == 0 && i2 == bArr.length)) {
                Object obj = new byte[i2];
                System.arraycopy(bArr, i, obj, 0, i2);
                bArr = obj;
            }
            BigInteger bigInteger = new BigInteger(1, bArr);
            if (bigInteger.compareTo(this.key.getModulus()) < 0) {
                return bigInteger;
            }
            throw new DataLengthException(str);
        }
        throw new DataLengthException(str);
    }

    public byte[] convertOutput(BigInteger bigInteger) {
        byte[] toByteArray = bigInteger.toByteArray();
        if (!this.forEncryption) {
            byte[] bArr;
            if (toByteArray[0] == (byte) 0) {
                bArr = new byte[(toByteArray.length - 1)];
                System.arraycopy(toByteArray, 1, bArr, 0, bArr.length);
            } else {
                bArr = new byte[toByteArray.length];
                System.arraycopy(toByteArray, 0, bArr, 0, bArr.length);
            }
            Arrays.fill(toByteArray, (byte) 0);
            return bArr;
        } else if (toByteArray[0] == (byte) 0 && toByteArray.length > getOutputBlockSize()) {
            r0 = new byte[(toByteArray.length - 1)];
            System.arraycopy(toByteArray, 1, r0, 0, r0.length);
            return r0;
        } else if (toByteArray.length >= getOutputBlockSize()) {
            return toByteArray;
        } else {
            r0 = new byte[getOutputBlockSize()];
            System.arraycopy(toByteArray, 0, r0, r0.length - toByteArray.length, toByteArray.length);
            return r0;
        }
    }

    public int getInputBlockSize() {
        int bitLength = (this.key.getModulus().bitLength() + 7) / 8;
        return this.forEncryption ? bitLength - 1 : bitLength;
    }

    public int getOutputBlockSize() {
        int bitLength = (this.key.getModulus().bitLength() + 7) / 8;
        return this.forEncryption ? bitLength : bitLength - 1;
    }

    public void init(boolean z, CipherParameters cipherParameters) {
        if (cipherParameters instanceof ParametersWithRandom) {
            cipherParameters = ((ParametersWithRandom) cipherParameters).getParameters();
        }
        this.key = (RSAKeyParameters) cipherParameters;
        this.forEncryption = z;
    }

    public BigInteger processBlock(BigInteger bigInteger) {
        RSAKeyParameters rSAKeyParameters = this.key;
        if (!(rSAKeyParameters instanceof RSAPrivateCrtKeyParameters)) {
            return bigInteger.modPow(rSAKeyParameters.getExponent(), this.key.getModulus());
        }
        RSAPrivateCrtKeyParameters rSAPrivateCrtKeyParameters = (RSAPrivateCrtKeyParameters) rSAKeyParameters;
        BigInteger p = rSAPrivateCrtKeyParameters.getP();
        BigInteger q = rSAPrivateCrtKeyParameters.getQ();
        BigInteger dp = rSAPrivateCrtKeyParameters.getDP();
        BigInteger dq = rSAPrivateCrtKeyParameters.getDQ();
        BigInteger qInv = rSAPrivateCrtKeyParameters.getQInv();
        dp = bigInteger.remainder(p).modPow(dp, p);
        bigInteger = bigInteger.remainder(q).modPow(dq, q);
        return dp.subtract(bigInteger).multiply(qInv).mod(p).multiply(q).add(bigInteger);
    }
}
