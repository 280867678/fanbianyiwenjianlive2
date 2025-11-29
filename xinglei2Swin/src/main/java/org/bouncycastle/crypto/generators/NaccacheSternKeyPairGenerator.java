package org.bouncycastle.crypto.generators;

import com.slzhibo.library.utils.ConstantUtils;
import com.tencent.smtt.sdk.TbsListener.ErrorCode;
import io.agora.rtc.Constants;
import java.io.PrintStream;
import java.math.BigInteger;
import java.security.SecureRandom;
import java.util.Vector;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.bouncycastle.crypto.AsymmetricCipherKeyPair;
import org.bouncycastle.crypto.AsymmetricCipherKeyPairGenerator;
import org.bouncycastle.crypto.KeyGenerationParameters;
import org.bouncycastle.crypto.params.NaccacheSternKeyGenerationParameters;
import org.bouncycastle.crypto.params.NaccacheSternKeyParameters;
import org.bouncycastle.crypto.params.NaccacheSternPrivateKeyParameters;
import org.bouncycastle.util.BigIntegers;
import org.java_websocket.WebSocketImpl;

public class NaccacheSternKeyPairGenerator implements AsymmetricCipherKeyPairGenerator {
    private static final BigInteger ONE = BigInteger.valueOf(1);
    private static int[] smallPrimes = new int[]{3, 5, 7, 11, 13, 17, 19, 23, 29, 31, 37, 41, 43, 47, 53, 59, 61, 67, 71, 73, 79, 83, 89, 97, 101, 103, 107, 109, 113, 127, 131, 137, 139, ErrorCode.NEEDDOWNLOAD_10, Constants.ERR_PUBLISH_STREAM_CDN_ERROR, 157, 163, ErrorCode.STARTDOWNLOAD_8, ErrorCode.NEEDDOWNLOAD_FALSE_3, 179, 181, 191, 193, 197, 199, 211, ErrorCode.EXCEED_LZMA_RETRY_NUM, ErrorCode.HOST_CONTEXT_IS_NULL, ErrorCode.INSTALL_FROM_UNZIP, ErrorCode.DECOUPLE_INSTLL_SUCCESS, ErrorCode.DECOUPLE_TPATCH_FAIL, ErrorCode.TPATCH_BACKUP_NOT_VALID, 251, 257, TarConstants.VERSION_OFFSET, 269, 271, 277, ConstantUtils.PK_TYPE_PK_ENDING, 283, 293, 307, 311, ErrorCode.ERROR_CANLOADVIDEO_RETURN_FALSE, 317, 331, 337, 347, 349, 353, 359, 367, 373, 379, 383, 389, 397, 401, 409, ErrorCode.INFO_CORE_CHECK_VALIDITY_FALSE, 421, 431, 433, 439, WebSocketImpl.DEFAULT_WSS_PORT, 449, 457, 461, 463, 467, 479, 487, 491, 499, 503, ErrorCode.INFO_CODE_FILEREADER_OPENFILEREADER_FILEPATHISNULL, 521, 523, 541, 547, 557};
    private NaccacheSternKeyGenerationParameters param;

    private static Vector findFirstPrimes(int i) {
        Vector vector = new Vector(i);
        for (int i2 = 0; i2 != i; i2++) {
            vector.addElement(BigInteger.valueOf((long) smallPrimes[i2]));
        }
        return vector;
    }

    private static BigInteger generatePrime(int i, int i2, SecureRandom secureRandom) {
        while (true) {
            BigInteger createRandomPrime = BigIntegers.createRandomPrime(i, i2, secureRandom);
            if (createRandomPrime.bitLength() == i) {
                return createRandomPrime;
            }
        }
    }

    private static int getInt(SecureRandom secureRandom, int i) {
        if (((-i) & i) == i) {
            return (int) ((((long) i) * ((long) (secureRandom.nextInt() & Integer.MAX_VALUE))) >> 31);
        }
        int i2;
        int nextInt;
        do {
            nextInt = secureRandom.nextInt() & Integer.MAX_VALUE;
            i2 = nextInt % i;
        } while ((nextInt - i2) + (i - 1) < 0);
        return i2;
    }

    private static Vector permuteList(Vector vector, SecureRandom secureRandom) {
        Vector vector2 = new Vector();
        Vector vector3 = new Vector();
        for (int i = 0; i < vector.size(); i++) {
            vector3.addElement(vector.elementAt(i));
        }
        vector2.addElement(vector3.elementAt(0));
        while (true) {
            vector3.removeElementAt(0);
            if (vector3.size() == 0) {
                return vector2;
            }
            vector2.insertElementAt(vector3.elementAt(0), getInt(secureRandom, vector2.size() + 1));
        }
    }

    public AsymmetricCipherKeyPair generateKeyPair() {
        NaccacheSternKeyPairGenerator naccacheSternKeyPairGenerator;
        int i;
        BigInteger add;
        BigInteger generatePrime;
        BigInteger bigInteger;
        BigInteger bigInteger2;
        int strength = this.param.getStrength();
        SecureRandom random = this.param.getRandom();
        int certainty = this.param.getCertainty();
        boolean isDebug = this.param.isDebug();
        if (isDebug) {
            PrintStream printStream = System.out;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Fetching first ");
            stringBuilder.append(naccacheSternKeyPairGenerator.param.getCntSmallPrimes());
            stringBuilder.append(" primes.");
            printStream.println(stringBuilder.toString());
        }
        Vector permuteList = permuteList(findFirstPrimes(naccacheSternKeyPairGenerator.param.getCntSmallPrimes()), random);
        BigInteger bigInteger3 = ONE;
        BigInteger bigInteger4 = bigInteger3;
        for (i = 0; i < permuteList.size() / 2; i++) {
            bigInteger4 = bigInteger4.multiply((BigInteger) permuteList.elementAt(i));
        }
        for (i = permuteList.size() / 2; i < permuteList.size(); i++) {
            bigInteger3 = bigInteger3.multiply((BigInteger) permuteList.elementAt(i));
        }
        BigInteger multiply = bigInteger4.multiply(bigInteger3);
        int bitLength = (((strength - multiply.bitLength()) - 48) / 2) + 1;
        BigInteger generatePrime2 = generatePrime(bitLength, certainty, random);
        BigInteger generatePrime3 = generatePrime(bitLength, certainty, random);
        if (isDebug) {
            System.out.println("generating p and q");
        }
        bigInteger4 = generatePrime2.multiply(bigInteger4).shiftLeft(1);
        bigInteger3 = generatePrime3.multiply(bigInteger3).shiftLeft(1);
        long j = 0;
        while (true) {
            BigInteger bigInteger5;
            BigInteger bigInteger6;
            long j2 = j + 1;
            BigInteger generatePrime4 = generatePrime(24, certainty, random);
            add = generatePrime4.multiply(bigInteger4).add(ONE);
            if (add.isProbablePrime(certainty)) {
                while (true) {
                    while (true) {
                        generatePrime = generatePrime(24, certainty, random);
                        if (!generatePrime4.equals(generatePrime)) {
                            break;
                        }
                    }
                    bigInteger5 = bigInteger3;
                    bigInteger3 = generatePrime.multiply(bigInteger3).add(ONE);
                    if (bigInteger3.isProbablePrime(certainty)) {
                        break;
                    }
                    bigInteger3 = add;
                    bigInteger3 = bigInteger5;
                }
                bigInteger6 = bigInteger4;
                if (multiply.gcd(generatePrime4.multiply(generatePrime)).equals(ONE)) {
                    if (add.multiply(bigInteger3).bitLength() >= strength) {
                        break;
                    } else if (isDebug) {
                        PrintStream printStream2 = System.out;
                        StringBuilder stringBuilder2 = new StringBuilder();
                        stringBuilder2.append("key size too small. Should be ");
                        stringBuilder2.append(strength);
                        stringBuilder2.append(" but is actually ");
                        stringBuilder2.append(add.multiply(bigInteger3).bitLength());
                        printStream2.println(stringBuilder2.toString());
                    }
                }
            } else {
                bigInteger5 = bigInteger3;
                bigInteger6 = bigInteger4;
            }
            naccacheSternKeyPairGenerator = this;
            j = j2;
            bigInteger3 = bigInteger5;
            bigInteger4 = bigInteger6;
        }
        String str = "needed ";
        if (isDebug) {
            PrintStream printStream3 = System.out;
            bigInteger = generatePrime3;
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append(str);
            stringBuilder3.append(j2);
            stringBuilder3.append(" tries to generate p and q.");
            printStream3.println(stringBuilder3.toString());
        } else {
            bigInteger = generatePrime3;
        }
        generatePrime3 = add.multiply(bigInteger3);
        BigInteger multiply2 = add.subtract(ONE).multiply(bigInteger3.subtract(ONE));
        if (isDebug) {
            System.out.println("generating g");
        }
        long j3 = 0;
        while (true) {
            int i2;
            SecureRandom secureRandom;
            Object obj;
            BigInteger bigInteger7;
            PrintStream printStream4;
            StringBuilder stringBuilder4;
            String str2;
            Vector vector = new Vector();
            BigInteger bigInteger8 = bigInteger3;
            BigInteger bigInteger9 = add;
            int i3 = 0;
            while (i3 != permuteList.size()) {
                bigInteger3 = multiply2.divide((BigInteger) permuteList.elementAt(i3));
                while (true) {
                    j3++;
                    add = BigIntegers.createRandomPrime(strength, certainty, random);
                    i2 = strength;
                    secureRandom = random;
                    if (!add.modPow(bigInteger3, generatePrime3).equals(ONE)) {
                        break;
                    }
                    strength = i2;
                    random = secureRandom;
                }
                vector.addElement(add);
                i3++;
                strength = i2;
                random = secureRandom;
            }
            i2 = strength;
            secureRandom = random;
            bigInteger2 = ONE;
            for (strength = 0; strength < permuteList.size(); strength++) {
                bigInteger2 = bigInteger2.multiply(((BigInteger) vector.elementAt(strength)).modPow(multiply.divide((BigInteger) permuteList.elementAt(strength)), generatePrime3)).mod(generatePrime3);
            }
            strength = 0;
            while (strength < permuteList.size()) {
                if (bigInteger2.modPow(multiply2.divide((BigInteger) permuteList.elementAt(strength)), generatePrime3).equals(ONE)) {
                    if (isDebug) {
                        printStream = System.out;
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("g has order phi(n)/");
                        stringBuilder.append(permuteList.elementAt(strength));
                        stringBuilder.append("\n g: ");
                        stringBuilder.append(bigInteger2);
                        printStream.println(stringBuilder.toString());
                    }
                    obj = 1;
                    if (obj == null) {
                        if (bigInteger2.modPow(multiply2.divide(BigInteger.valueOf(4)), generatePrime3).equals(ONE)) {
                            if (bigInteger2.modPow(multiply2.divide(generatePrime4), generatePrime3).equals(ONE)) {
                                if (bigInteger2.modPow(multiply2.divide(generatePrime), generatePrime3).equals(ONE)) {
                                    if (bigInteger2.modPow(multiply2.divide(generatePrime2), generatePrime3).equals(ONE)) {
                                        bigInteger7 = bigInteger;
                                        if (bigInteger2.modPow(multiply2.divide(bigInteger7), generatePrime3).equals(ONE)) {
                                            break;
                                        }
                                        if (isDebug) {
                                            printStream = System.out;
                                            stringBuilder = new StringBuilder();
                                            stringBuilder.append("g has order phi(n)/b\n g: ");
                                            stringBuilder.append(bigInteger2);
                                            printStream.println(stringBuilder.toString());
                                        }
                                        bigInteger = bigInteger7;
                                        add = bigInteger9;
                                        bigInteger3 = bigInteger8;
                                        strength = i2;
                                        random = secureRandom;
                                    } else if (isDebug) {
                                        printStream4 = System.out;
                                        stringBuilder4 = new StringBuilder();
                                        str2 = "g has order phi(n)/a\n g: ";
                                    }
                                } else if (isDebug) {
                                    printStream4 = System.out;
                                    stringBuilder4 = new StringBuilder();
                                    str2 = "g has order phi(n)/q'\n g: ";
                                }
                            } else if (isDebug) {
                                printStream4 = System.out;
                                stringBuilder4 = new StringBuilder();
                                str2 = "g has order phi(n)/p'\n g: ";
                            }
                        } else if (isDebug) {
                            printStream4 = System.out;
                            stringBuilder4 = new StringBuilder();
                            str2 = "g has order phi(n)/4\n g:";
                        }
                        stringBuilder4.append(str2);
                        stringBuilder4.append(bigInteger2);
                        printStream4.println(stringBuilder4.toString());
                    }
                    bigInteger7 = bigInteger;
                    bigInteger = bigInteger7;
                    add = bigInteger9;
                    bigInteger3 = bigInteger8;
                    strength = i2;
                    random = secureRandom;
                } else {
                    strength++;
                }
            }
            obj = null;
            if (obj == null) {
                if (bigInteger2.modPow(multiply2.divide(BigInteger.valueOf(4)), generatePrime3).equals(ONE)) {
                    if (bigInteger2.modPow(multiply2.divide(generatePrime4), generatePrime3).equals(ONE)) {
                        if (bigInteger2.modPow(multiply2.divide(generatePrime), generatePrime3).equals(ONE)) {
                            if (bigInteger2.modPow(multiply2.divide(generatePrime2), generatePrime3).equals(ONE)) {
                                bigInteger7 = bigInteger;
                                if (bigInteger2.modPow(multiply2.divide(bigInteger7), generatePrime3).equals(ONE)) {
                                    break;
                                }
                                if (isDebug) {
                                    printStream = System.out;
                                    stringBuilder = new StringBuilder();
                                    stringBuilder.append("g has order phi(n)/b\n g: ");
                                    stringBuilder.append(bigInteger2);
                                    printStream.println(stringBuilder.toString());
                                }
                                bigInteger = bigInteger7;
                                add = bigInteger9;
                                bigInteger3 = bigInteger8;
                                strength = i2;
                                random = secureRandom;
                            } else if (isDebug) {
                                printStream4 = System.out;
                                stringBuilder4 = new StringBuilder();
                                str2 = "g has order phi(n)/a\n g: ";
                            }
                        } else if (isDebug) {
                            printStream4 = System.out;
                            stringBuilder4 = new StringBuilder();
                            str2 = "g has order phi(n)/q'\n g: ";
                        }
                    } else if (isDebug) {
                        printStream4 = System.out;
                        stringBuilder4 = new StringBuilder();
                        str2 = "g has order phi(n)/p'\n g: ";
                    }
                } else if (isDebug) {
                    printStream4 = System.out;
                    stringBuilder4 = new StringBuilder();
                    str2 = "g has order phi(n)/4\n g:";
                }
                stringBuilder4.append(str2);
                stringBuilder4.append(bigInteger2);
                printStream4.println(stringBuilder4.toString());
            }
            bigInteger7 = bigInteger;
            bigInteger = bigInteger7;
            add = bigInteger9;
            bigInteger3 = bigInteger8;
            strength = i2;
            random = secureRandom;
        }
        if (isDebug) {
            PrintStream printStream5 = System.out;
            StringBuilder stringBuilder5 = new StringBuilder();
            stringBuilder5.append(str);
            stringBuilder5.append(j3);
            stringBuilder5.append(" tries to generate g");
            printStream5.println(stringBuilder5.toString());
            System.out.println();
            System.out.println("found new NaccacheStern cipher variables:");
            printStream5 = System.out;
            stringBuilder5 = new StringBuilder();
            stringBuilder5.append("smallPrimes: ");
            stringBuilder5.append(permuteList);
            printStream5.println(stringBuilder5.toString());
            printStream5 = System.out;
            stringBuilder5 = new StringBuilder();
            stringBuilder5.append("sigma:...... ");
            stringBuilder5.append(multiply);
            stringBuilder5.append(" (");
            stringBuilder5.append(multiply.bitLength());
            stringBuilder5.append(" bits)");
            printStream5.println(stringBuilder5.toString());
            printStream5 = System.out;
            stringBuilder5 = new StringBuilder();
            stringBuilder5.append("a:.......... ");
            stringBuilder5.append(generatePrime2);
            printStream5.println(stringBuilder5.toString());
            printStream5 = System.out;
            stringBuilder5 = new StringBuilder();
            stringBuilder5.append("b:.......... ");
            stringBuilder5.append(bigInteger7);
            printStream5.println(stringBuilder5.toString());
            printStream4 = System.out;
            StringBuilder stringBuilder6 = new StringBuilder();
            stringBuilder6.append("p':......... ");
            stringBuilder6.append(generatePrime4);
            printStream4.println(stringBuilder6.toString());
            printStream4 = System.out;
            stringBuilder6 = new StringBuilder();
            stringBuilder6.append("q':......... ");
            stringBuilder6.append(generatePrime);
            printStream4.println(stringBuilder6.toString());
            printStream2 = System.out;
            StringBuilder stringBuilder7 = new StringBuilder();
            stringBuilder7.append("p:.......... ");
            stringBuilder7.append(bigInteger9);
            printStream2.println(stringBuilder7.toString());
            printStream2 = System.out;
            stringBuilder7 = new StringBuilder();
            stringBuilder7.append("q:.......... ");
            stringBuilder7.append(bigInteger8);
            printStream2.println(stringBuilder7.toString());
            printStream2 = System.out;
            stringBuilder7 = new StringBuilder();
            stringBuilder7.append("n:.......... ");
            stringBuilder7.append(generatePrime3);
            printStream2.println(stringBuilder7.toString());
            printStream2 = System.out;
            stringBuilder7 = new StringBuilder();
            stringBuilder7.append("phi(n):..... ");
            stringBuilder7.append(multiply2);
            printStream2.println(stringBuilder7.toString());
            printStream2 = System.out;
            stringBuilder7 = new StringBuilder();
            stringBuilder7.append("g:.......... ");
            stringBuilder7.append(bigInteger2);
            printStream2.println(stringBuilder7.toString());
            System.out.println();
        }
        return new AsymmetricCipherKeyPair(new NaccacheSternKeyParameters(false, bigInteger2, generatePrime3, multiply.bitLength()), new NaccacheSternPrivateKeyParameters(bigInteger2, generatePrime3, multiply.bitLength(), permuteList, multiply2));
    }

    public void init(KeyGenerationParameters keyGenerationParameters) {
        this.param = (NaccacheSternKeyGenerationParameters) keyGenerationParameters;
    }
}
