package org.bouncycastle.crypto.generators;

import java.math.BigInteger;
import org.bouncycastle.crypto.AsymmetricCipherKeyPair;
import org.bouncycastle.crypto.AsymmetricCipherKeyPairGenerator;
import org.bouncycastle.crypto.KeyGenerationParameters;
import org.bouncycastle.crypto.params.AsymmetricKeyParameter;
import org.bouncycastle.crypto.params.RSAKeyGenerationParameters;
import org.bouncycastle.crypto.params.RSAKeyParameters;
import org.bouncycastle.crypto.params.RSAPrivateCrtKeyParameters;
import org.bouncycastle.math.Primes;
import org.bouncycastle.math.ec.WNafUtil;
import org.bouncycastle.util.BigIntegers;

public class RSAKeyPairGenerator implements AsymmetricCipherKeyPairGenerator {
    private static final BigInteger ONE = BigInteger.valueOf(1);
    private RSAKeyGenerationParameters param;

    private static int getNumberOfIterations(int i, int i2) {
        int i3 = 4;
        if (i >= 1536) {
            if (i2 <= 100) {
                i3 = 3;
            } else if (i2 > 128) {
                i3 = 4 + (((i2 - 128) + 1) / 2);
            }
            return i3;
        }
        int i4 = 5;
        if (i >= 1024) {
            if (i2 > 100) {
                i3 = i2 <= 112 ? 5 : (((i2 - 112) + 1) / 2) + 5;
            }
            return i3;
        } else if (i >= 512) {
            if (i2 > 80) {
                i4 = i2 <= 100 ? 7 : (((i2 - 100) + 1) / 2) + 7;
            }
            return i4;
        } else {
            i = 40;
            if (i2 > 80) {
                i = 40 + (((i2 - 80) + 1) / 2);
            }
            return i;
        }
    }

    protected BigInteger chooseRandomPrime(int i, BigInteger bigInteger, BigInteger bigInteger2) {
        for (int i2 = 0; i2 != i * 5; i2++) {
            BigInteger createRandomPrime = BigIntegers.createRandomPrime(i, 1, this.param.getRandom());
            if (!createRandomPrime.mod(bigInteger).equals(ONE)) {
                if (createRandomPrime.multiply(createRandomPrime).compareTo(bigInteger2) >= 0) {
                    if (isProbablePrime(createRandomPrime)) {
                        if (bigInteger.gcd(createRandomPrime.subtract(ONE)).equals(ONE)) {
                            return createRandomPrime;
                        }
                    }
                }
            }
        }
        throw new IllegalStateException("unable to generate prime number for RSA key");
    }

    public AsymmetricCipherKeyPair generateKeyPair() {
        int strength = this.param.getStrength();
        int i = (strength + 1) / 2;
        int i2 = strength - i;
        int i3 = strength / 2;
        int i4 = i3 - 100;
        int i5 = strength / 3;
        if (i4 < i5) {
            i4 = i5;
        }
        i5 = strength >> 2;
        BigInteger pow = BigInteger.valueOf(2).pow(i3);
        BigInteger shiftLeft = ONE.shiftLeft(strength - 1);
        BigInteger shiftLeft2 = ONE.shiftLeft(i4);
        AsymmetricCipherKeyPair asymmetricCipherKeyPair = null;
        Object obj = null;
        while (obj == null) {
            RSAKeyPairGenerator rSAKeyPairGenerator;
            BigInteger chooseRandomPrime;
            BigInteger chooseRandomPrime2;
            BigInteger bigInteger;
            BigInteger publicExponent = rSAKeyPairGenerator.param.getPublicExponent();
            while (true) {
                chooseRandomPrime = rSAKeyPairGenerator.chooseRandomPrime(i, publicExponent, shiftLeft);
                while (true) {
                    chooseRandomPrime2 = rSAKeyPairGenerator.chooseRandomPrime(i2, publicExponent, shiftLeft);
                    BigInteger abs = chooseRandomPrime2.subtract(chooseRandomPrime).abs();
                    if (abs.bitLength() >= i4) {
                        if (abs.compareTo(shiftLeft2) > 0) {
                            abs = chooseRandomPrime.multiply(chooseRandomPrime2);
                            if (abs.bitLength() == strength) {
                                break;
                            }
                            chooseRandomPrime = chooseRandomPrime.max(chooseRandomPrime2);
                        }
                    }
                    rSAKeyPairGenerator = this;
                    strength = strength;
                }
                if (WNafUtil.getNafWeight(abs) >= i5) {
                    break;
                }
            }
            if (chooseRandomPrime.compareTo(chooseRandomPrime2) < 0) {
                bigInteger = chooseRandomPrime;
                chooseRandomPrime = chooseRandomPrime2;
            } else {
                bigInteger = chooseRandomPrime2;
            }
            chooseRandomPrime2 = chooseRandomPrime.subtract(ONE);
            BigInteger subtract = bigInteger.subtract(ONE);
            int i6 = strength;
            BigInteger modInverse = publicExponent.modInverse(chooseRandomPrime2.divide(chooseRandomPrime2.gcd(subtract)).multiply(subtract));
            if (modInverse.compareTo(pow) > 0) {
                BigInteger remainder = modInverse.remainder(chooseRandomPrime2);
                BigInteger remainder2 = modInverse.remainder(subtract);
                BigInteger modOddInverse = BigIntegers.modOddInverse(chooseRandomPrime, bigInteger);
                AsymmetricKeyParameter rSAKeyParameters = new RSAKeyParameters(false, abs, publicExponent);
                AsymmetricKeyParameter asymmetricKeyParameter = r13;
                AsymmetricKeyParameter rSAPrivateCrtKeyParameters = new RSAPrivateCrtKeyParameters(abs, publicExponent, modInverse, chooseRandomPrime, bigInteger, remainder, remainder2, modOddInverse);
                asymmetricCipherKeyPair = new AsymmetricCipherKeyPair(rSAKeyParameters, asymmetricKeyParameter);
                obj = 1;
            }
            rSAKeyPairGenerator = this;
            strength = i6;
        }
        return asymmetricCipherKeyPair;
    }

    public void init(KeyGenerationParameters keyGenerationParameters) {
        this.param = (RSAKeyGenerationParameters) keyGenerationParameters;
    }

    protected boolean isProbablePrime(BigInteger bigInteger) {
        return !Primes.hasAnySmallFactors(bigInteger) && Primes.isMRProbablePrime(bigInteger, this.param.getRandom(), getNumberOfIterations(bigInteger.bitLength(), this.param.getCertainty()));
    }
}
