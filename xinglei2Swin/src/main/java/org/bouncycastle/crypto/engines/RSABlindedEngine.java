package org.bouncycastle.crypto.engines;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.crypto.AsymmetricBlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.CryptoServicesRegistrar;
import org.bouncycastle.crypto.params.ParametersWithRandom;
import org.bouncycastle.crypto.params.RSAKeyParameters;
import org.bouncycastle.crypto.params.RSAPrivateCrtKeyParameters;
import org.bouncycastle.util.BigIntegers;

public class RSABlindedEngine implements AsymmetricBlockCipher {
    private static final BigInteger ONE = BigInteger.valueOf(1);
    private RSACoreEngine core = new RSACoreEngine();
    private RSAKeyParameters key;
    private SecureRandom random;

    public int getInputBlockSize() {
        return this.core.getInputBlockSize();
    }

    public int getOutputBlockSize() {
        return this.core.getOutputBlockSize();
    }

    public void init(boolean z, CipherParameters cipherParameters) {
        SecureRandom random;
        this.core.init(z, cipherParameters);
        if (cipherParameters instanceof ParametersWithRandom) {
            ParametersWithRandom parametersWithRandom = (ParametersWithRandom) cipherParameters;
            this.key = (RSAKeyParameters) parametersWithRandom.getParameters();
            if (this.key instanceof RSAPrivateCrtKeyParameters) {
                random = parametersWithRandom.getRandom();
            }
            this.random = null;
            return;
        }
        this.key = (RSAKeyParameters) cipherParameters;
        if (this.key instanceof RSAPrivateCrtKeyParameters) {
            random = CryptoServicesRegistrar.getSecureRandom();
        }
        this.random = null;
        return;
        this.random = random;
    }

    public byte[] processBlock(byte[] bArr, int i, int i2) {
        if (this.key != null) {
            BigInteger bigInteger;
            BigInteger convertInput = this.core.convertInput(bArr, i, i2);
            RSAKeyParameters rSAKeyParameters = this.key;
            if (rSAKeyParameters instanceof RSAPrivateCrtKeyParameters) {
                RSAPrivateCrtKeyParameters rSAPrivateCrtKeyParameters = (RSAPrivateCrtKeyParameters) rSAKeyParameters;
                BigInteger publicExponent = rSAPrivateCrtKeyParameters.getPublicExponent();
                if (publicExponent != null) {
                    BigInteger modulus = rSAPrivateCrtKeyParameters.getModulus();
                    bigInteger = ONE;
                    bigInteger = BigIntegers.createRandomInRange(bigInteger, modulus.subtract(bigInteger), this.random);
                    bigInteger = this.core.processBlock(bigInteger.modPow(publicExponent, modulus).multiply(convertInput).mod(modulus)).multiply(BigIntegers.modOddInverse(modulus, bigInteger)).mod(modulus);
                    if (convertInput.equals(bigInteger.modPow(publicExponent, modulus))) {
                        return this.core.convertOutput(bigInteger);
                    }
                    throw new IllegalStateException("RSA engine faulty decryption/signing detected");
                }
            }
            bigInteger = this.core.processBlock(convertInput);
            return this.core.convertOutput(bigInteger);
        }
        throw new IllegalStateException("RSA engine not initialised");
    }
}
