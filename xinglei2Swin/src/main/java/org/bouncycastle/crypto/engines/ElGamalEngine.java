package org.bouncycastle.crypto.engines;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.crypto.AsymmetricBlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.CryptoServicesRegistrar;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.params.ElGamalKeyParameters;
import org.bouncycastle.crypto.params.ElGamalPrivateKeyParameters;
import org.bouncycastle.crypto.params.ElGamalPublicKeyParameters;
import org.bouncycastle.crypto.params.ParametersWithRandom;
import org.bouncycastle.util.BigIntegers;

public class ElGamalEngine implements AsymmetricBlockCipher {
    private static final BigInteger ONE = BigInteger.valueOf(1);
    private static final BigInteger TWO = BigInteger.valueOf(2);
    private static final BigInteger ZERO = BigInteger.valueOf(0);
    private int bitSize;
    private boolean forEncryption;
    private ElGamalKeyParameters key;
    private SecureRandom random;

    public int getInputBlockSize() {
        return this.forEncryption ? (this.bitSize - 1) / 8 : ((this.bitSize + 7) / 8) * 2;
    }

    public int getOutputBlockSize() {
        return this.forEncryption ? ((this.bitSize + 7) / 8) * 2 : (this.bitSize - 1) / 8;
    }

    public void init(boolean z, CipherParameters cipherParameters) {
        SecureRandom random;
        if (cipherParameters instanceof ParametersWithRandom) {
            ParametersWithRandom parametersWithRandom = (ParametersWithRandom) cipherParameters;
            this.key = (ElGamalKeyParameters) parametersWithRandom.getParameters();
            random = parametersWithRandom.getRandom();
        } else {
            this.key = (ElGamalKeyParameters) cipherParameters;
            random = CryptoServicesRegistrar.getSecureRandom();
        }
        this.random = random;
        this.forEncryption = z;
        this.bitSize = this.key.getParameters().getP().bitLength();
        if (z) {
            if (!(this.key instanceof ElGamalPublicKeyParameters)) {
                throw new IllegalArgumentException("ElGamalPublicKeyParameters are required for encryption.");
            }
        } else if (!(this.key instanceof ElGamalPrivateKeyParameters)) {
            throw new IllegalArgumentException("ElGamalPrivateKeyParameters are required for decryption.");
        }
    }

    public byte[] processBlock(byte[] bArr, int i, int i2) {
        if (this.key != null) {
            String str = "input too large for ElGamal cipher.\n";
            if (i2 <= (this.forEncryption ? ((this.bitSize - 1) + 7) / 8 : getInputBlockSize())) {
                BigInteger p = this.key.getParameters().getP();
                Object obj;
                if (this.key instanceof ElGamalPrivateKeyParameters) {
                    i2 /= 2;
                    Object obj2 = new byte[i2];
                    obj = new byte[i2];
                    System.arraycopy(bArr, i, obj2, 0, obj2.length);
                    System.arraycopy(bArr, i + obj2.length, obj, 0, obj.length);
                    return BigIntegers.asUnsignedByteArray(new BigInteger(1, obj2).modPow(p.subtract(ONE).subtract(((ElGamalPrivateKeyParameters) this.key).getX()), p).multiply(new BigInteger(1, obj)).mod(p));
                }
                if (!(i == 0 && i2 == bArr.length)) {
                    Object obj3 = new byte[i2];
                    System.arraycopy(bArr, i, obj3, 0, i2);
                    bArr = obj3;
                }
                BigInteger bigInteger = new BigInteger(1, bArr);
                if (bigInteger.compareTo(p) < 0) {
                    BigInteger createRandomBigInteger;
                    ElGamalPublicKeyParameters elGamalPublicKeyParameters = (ElGamalPublicKeyParameters) this.key;
                    i2 = p.bitLength();
                    while (true) {
                        createRandomBigInteger = BigIntegers.createRandomBigInteger(i2, this.random);
                        if (!createRandomBigInteger.equals(ZERO)) {
                            if (createRandomBigInteger.compareTo(p.subtract(TWO)) <= 0) {
                                break;
                            }
                        }
                    }
                    BigInteger modPow = this.key.getParameters().getG().modPow(createRandomBigInteger, p);
                    BigInteger mod = bigInteger.multiply(elGamalPublicKeyParameters.getY().modPow(createRandomBigInteger, p)).mod(p);
                    Object toByteArray = modPow.toByteArray();
                    Object toByteArray2 = mod.toByteArray();
                    obj = new byte[getOutputBlockSize()];
                    if (toByteArray.length > obj.length / 2) {
                        System.arraycopy(toByteArray, 1, obj, (obj.length / 2) - (toByteArray.length - 1), toByteArray.length - 1);
                    } else {
                        System.arraycopy(toByteArray, 0, obj, (obj.length / 2) - toByteArray.length, toByteArray.length);
                    }
                    if (toByteArray2.length > obj.length / 2) {
                        System.arraycopy(toByteArray2, 1, obj, obj.length - (toByteArray2.length - 1), toByteArray2.length - 1);
                    } else {
                        System.arraycopy(toByteArray2, 0, obj, obj.length - toByteArray2.length, toByteArray2.length);
                    }
                    return obj;
                }
                throw new DataLengthException(str);
            }
            throw new DataLengthException(str);
        }
        throw new IllegalStateException("ElGamal engine not initialised");
    }
}
