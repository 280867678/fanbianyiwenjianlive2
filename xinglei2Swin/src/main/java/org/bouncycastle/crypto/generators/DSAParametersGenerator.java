package org.bouncycastle.crypto.generators;

import com.tencent.smtt.sdk.TbsListener.ErrorCode;
import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.digests.SHA1Digest;
import org.bouncycastle.crypto.params.DSAParameterGenerationParameters;
import org.bouncycastle.crypto.params.DSAParameters;
import org.bouncycastle.crypto.params.DSAValidationParameters;
import org.bouncycastle.crypto.util.DigestFactory;
import org.bouncycastle.util.Arrays;
import org.bouncycastle.util.BigIntegers;
import org.bouncycastle.util.encoders.Hex;

public class DSAParametersGenerator {
    private static final BigInteger ONE = BigInteger.valueOf(1);
    private static final BigInteger TWO = BigInteger.valueOf(2);
    private static final BigInteger ZERO = BigInteger.valueOf(0);
    private int L;
    private int N;
    private int certainty;
    private Digest digest;
    private int iterations;
    private SecureRandom random;
    private int usageIndex;
    private boolean use186_3;

    public DSAParametersGenerator() {
        this(DigestFactory.createSHA1());
    }

    public DSAParametersGenerator(Digest digest) {
        this.digest = digest;
    }

    private static BigInteger calculateGenerator_FIPS186_2(BigInteger bigInteger, BigInteger bigInteger2, SecureRandom secureRandom) {
        BigInteger modPow;
        bigInteger2 = bigInteger.subtract(ONE).divide(bigInteger2);
        BigInteger subtract = bigInteger.subtract(TWO);
        do {
            modPow = BigIntegers.createRandomInRange(TWO, subtract, secureRandom).modPow(bigInteger2, bigInteger);
        } while (modPow.bitLength() <= 1);
        return modPow;
    }

    private static BigInteger calculateGenerator_FIPS186_3_Unverifiable(BigInteger bigInteger, BigInteger bigInteger2, SecureRandom secureRandom) {
        return calculateGenerator_FIPS186_2(bigInteger, bigInteger2, secureRandom);
    }

    private static BigInteger calculateGenerator_FIPS186_3_Verifiable(Digest digest, BigInteger bigInteger, BigInteger bigInteger2, byte[] bArr, int i) {
        bigInteger2 = bigInteger.subtract(ONE).divide(bigInteger2);
        Object decodeStrict = Hex.decodeStrict("6767656E");
        Object obj = new byte[(((bArr.length + decodeStrict.length) + 1) + 2)];
        System.arraycopy(bArr, 0, obj, 0, bArr.length);
        System.arraycopy(decodeStrict, 0, obj, bArr.length, decodeStrict.length);
        obj[obj.length - 3] = (byte) i;
        bArr = new byte[digest.getDigestSize()];
        for (i = 1; i < 65536; i++) {
            inc(obj);
            hash(digest, obj, bArr, 0);
            BigInteger modPow = new BigInteger(1, bArr).modPow(bigInteger2, bigInteger);
            if (modPow.compareTo(TWO) >= 0) {
                return modPow;
            }
        }
        return null;
    }

    private DSAParameters generateParameters_FIPS186_2() {
        byte[] bArr = new byte[20];
        Object obj = new byte[20];
        Object obj2 = new byte[20];
        byte[] bArr2 = new byte[20];
        int i = this.L;
        int i2 = (i - 1) / ErrorCode.STARTDOWNLOAD_1;
        Object obj3 = new byte[(i / 8)];
        if (this.digest instanceof SHA1Digest) {
            while (true) {
                this.random.nextBytes(bArr);
                hash(this.digest, bArr, obj, 0);
                System.arraycopy(bArr, 0, obj2, 0, bArr.length);
                inc(obj2);
                hash(this.digest, obj2, obj2, 0);
                for (int i3 = 0; i3 != bArr2.length; i3++) {
                    bArr2[i3] = (byte) (obj[i3] ^ obj2[i3]);
                }
                bArr2[0] = (byte) (bArr2[0] | -128);
                bArr2[19] = (byte) (bArr2[19] | 1);
                BigInteger bigInteger = new BigInteger(1, bArr2);
                if (isProbablePrime(bigInteger)) {
                    byte[] clone = Arrays.clone(bArr);
                    inc(clone);
                    for (int i4 = 0; i4 < 4096; i4++) {
                        int i5;
                        for (i5 = 1; i5 <= i2; i5++) {
                            inc(clone);
                            hash(this.digest, clone, obj3, obj3.length - (obj.length * i5));
                        }
                        i5 = obj3.length - (obj.length * i2);
                        inc(clone);
                        hash(this.digest, clone, obj, 0);
                        System.arraycopy(obj, obj.length - i5, obj3, 0, i5);
                        obj3[0] = (byte) (obj3[0] | -128);
                        BigInteger bigInteger2 = new BigInteger(1, obj3);
                        bigInteger2 = bigInteger2.subtract(bigInteger2.mod(bigInteger.shiftLeft(1)).subtract(ONE));
                        if (bigInteger2.bitLength() == this.L) {
                            if (isProbablePrime(bigInteger2)) {
                                return new DSAParameters(bigInteger2, bigInteger, calculateGenerator_FIPS186_2(bigInteger2, bigInteger, this.random), new DSAValidationParameters(bArr, i4));
                            }
                        }
                    }
                    continue;
                }
            }
        } else {
            throw new IllegalStateException("can only use SHA-1 for generating FIPS 186-2 parameters");
        }
    }

    private DSAParameters generateParameters_FIPS186_3() {
        BigInteger bit;
        int i;
        BigInteger bigInteger;
        Digest digest = this.digest;
        int digestSize = digest.getDigestSize() * 8;
        byte[] bArr = new byte[(this.N / 8)];
        int i2 = this.L;
        int i3 = (i2 - 1) / digestSize;
        int i4 = (i2 - 1) % digestSize;
        Object obj = new byte[(i2 / 8)];
        Object obj2 = new byte[digest.getDigestSize()];
        loop0:
        while (true) {
            this.random.nextBytes(bArr);
            hash(digest, bArr, obj2, 0);
            bit = new BigInteger(1, obj2).mod(ONE.shiftLeft(this.N - 1)).setBit(0).setBit(this.N - 1);
            if (isProbablePrime(bit)) {
                byte[] clone = Arrays.clone(bArr);
                int i5 = this.L * 4;
                i = 0;
                while (i < i5) {
                    int i6;
                    for (i6 = 1; i6 <= i3; i6++) {
                        inc(clone);
                        hash(digest, clone, obj, obj.length - (obj2.length * i6));
                    }
                    i6 = obj.length - (obj2.length * i3);
                    inc(clone);
                    hash(digest, clone, obj2, 0);
                    System.arraycopy(obj2, obj2.length - i6, obj, 0, i6);
                    obj[0] = (byte) (obj[0] | -128);
                    bigInteger = new BigInteger(1, obj);
                    bigInteger = bigInteger.subtract(bigInteger.mod(bit.shiftLeft(1)).subtract(ONE));
                    if (bigInteger.bitLength() == this.L) {
                        if (isProbablePrime(bigInteger)) {
                            break loop0;
                        }
                    }
                    i++;
                }
                continue;
            }
        }
        digestSize = this.usageIndex;
        if (digestSize >= 0) {
            BigInteger calculateGenerator_FIPS186_3_Verifiable = calculateGenerator_FIPS186_3_Verifiable(digest, bigInteger, bit, bArr, digestSize);
            if (calculateGenerator_FIPS186_3_Verifiable != null) {
                return new DSAParameters(bigInteger, bit, calculateGenerator_FIPS186_3_Verifiable, new DSAValidationParameters(bArr, i, this.usageIndex));
            }
        }
        return new DSAParameters(bigInteger, bit, calculateGenerator_FIPS186_3_Unverifiable(bigInteger, bit, this.random), new DSAValidationParameters(bArr, i));
    }

    private static int getDefaultN(int i) {
        return i > 1024 ? 256 : ErrorCode.STARTDOWNLOAD_1;
    }

    private static int getMinimumIterations(int i) {
        return i <= 1024 ? 40 : (((i - 1) / 1024) * 8) + 48;
    }

    private static void hash(Digest digest, byte[] bArr, byte[] bArr2, int i) {
        digest.update(bArr, 0, bArr.length);
        digest.doFinal(bArr2, i);
    }

    private static void inc(byte[] bArr) {
        int length = bArr.length - 1;
        while (length >= 0) {
            byte b = (byte) ((bArr[length] + 1) & 255);
            bArr[length] = b;
            if (b == (byte) 0) {
                length--;
            } else {
                return;
            }
        }
    }

    private boolean isProbablePrime(BigInteger bigInteger) {
        return bigInteger.isProbablePrime(this.certainty);
    }

    public DSAParameters generateParameters() {
        return this.use186_3 ? generateParameters_FIPS186_3() : generateParameters_FIPS186_2();
    }

    public void init(int i, int i2, SecureRandom secureRandom) {
        this.L = i;
        this.N = getDefaultN(i);
        this.certainty = i2;
        this.iterations = Math.max(getMinimumIterations(this.L), (i2 + 1) / 2);
        this.random = secureRandom;
        this.use186_3 = false;
        this.usageIndex = -1;
    }

    public void init(DSAParameterGenerationParameters dSAParameterGenerationParameters) {
        int l = dSAParameterGenerationParameters.getL();
        int n = dSAParameterGenerationParameters.getN();
        if (l < 1024 || l > 3072 || l % 1024 != 0) {
            throw new IllegalArgumentException("L values must be between 1024 and 3072 and a multiple of 1024");
        }
        if (l == 1024) {
            if (n != ErrorCode.STARTDOWNLOAD_1) {
                throw new IllegalArgumentException("N must be 160 for L = 1024");
            }
        }
        if (l == 2048 && n != 224) {
            if (n != 256) {
                throw new IllegalArgumentException("N must be 224 or 256 for L = 2048");
            }
        }
        if (l == 3072) {
            if (n != 256) {
                throw new IllegalArgumentException("N must be 256 for L = 3072");
            }
        }
        if (this.digest.getDigestSize() * 8 >= n) {
            this.L = l;
            this.N = n;
            this.certainty = dSAParameterGenerationParameters.getCertainty();
            this.iterations = Math.max(getMinimumIterations(l), (this.certainty + 1) / 2);
            this.random = dSAParameterGenerationParameters.getRandom();
            this.use186_3 = true;
            this.usageIndex = dSAParameterGenerationParameters.getUsageIndex();
            return;
        }
        throw new IllegalStateException("Digest output size too small for value of N");
    }
}
