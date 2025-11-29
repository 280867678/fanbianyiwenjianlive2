package org.bouncycastle.crypto.generators;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.crypto.params.GOST3410Parameters;
import org.bouncycastle.crypto.params.GOST3410ValidationParameters;
import org.bouncycastle.util.BigIntegers;

public class GOST3410ParametersGenerator {
    private static final BigInteger ONE = BigInteger.valueOf(1);
    private static final BigInteger TWO = BigInteger.valueOf(2);
    private SecureRandom init_random;
    private int size;
    private int typeproc;

    private int procedure_A(int i, int i2, BigInteger[] bigIntegerArr, int i3) {
        BigInteger add;
        GOST3410ParametersGenerator gOST3410ParametersGenerator = this;
        int i4 = i;
        while (true) {
            if (i4 >= 0) {
                if (i4 <= 65536) {
                    break;
                }
            }
            i4 = gOST3410ParametersGenerator.init_random.nextInt() / 32768;
        }
        int i5 = i2;
        while (true) {
            if (i5 >= 0 && i5 <= 65536) {
                if (i5 / 2 != 0) {
                    break;
                }
            }
            i5 = (gOST3410ParametersGenerator.init_random.nextInt() / 32768) + 1;
        }
        BigInteger bigInteger = new BigInteger(Integer.toString(i5));
        BigInteger bigInteger2 = new BigInteger("19381");
        Object obj = new BigInteger[1];
        BigInteger bigInteger3 = new BigInteger(Integer.toString(i4));
        i4 = 0;
        obj[0] = bigInteger3;
        Object obj2 = new int[]{i3};
        int i6 = 0;
        int i7 = 0;
        while (obj2[i6] >= 17) {
            Object obj3 = new int[(obj2.length + 1)];
            System.arraycopy(obj2, 0, obj3, 0, obj2.length);
            obj2 = new int[obj3.length];
            System.arraycopy(obj3, 0, obj2, 0, obj3.length);
            i7 = i6 + 1;
            obj2[i7] = obj2[i6] / 2;
            i6 = i7;
        }
        BigInteger[] bigIntegerArr2 = new BigInteger[(i7 + 1)];
        int i8 = 16;
        bigIntegerArr2[i7] = new BigInteger("8003", 16);
        int i9 = i7 - 1;
        Object obj4 = obj;
        i5 = 0;
        while (i5 < i7) {
            int i10 = obj2[i9] / i8;
            while (true) {
                BigInteger bigInteger4;
                Object obj5 = new BigInteger[obj4.length];
                System.arraycopy(obj4, i4, obj5, i4, obj4.length);
                Object obj6 = new BigInteger[(i10 + 1)];
                System.arraycopy(obj5, i4, obj6, i4, obj5.length);
                int i11 = 0;
                while (i11 < i10) {
                    int i12 = i11 + 1;
                    obj6[i12] = obj6[i11].multiply(bigInteger2).add(bigInteger).mod(TWO.pow(i8));
                    i11 = i12;
                }
                BigInteger bigInteger5 = new BigInteger("0");
                for (i11 = 0; i11 < i10; i11++) {
                    bigInteger5 = bigInteger5.add(obj6[i11].multiply(TWO.pow(i11 * 16)));
                }
                obj6[i4] = obj6[i10];
                int i13 = i9 + 1;
                add = TWO.pow(obj2[i9] - 1).divide(bigIntegerArr2[i13]).add(TWO.pow(obj2[i9] - 1).multiply(bigInteger5).divide(bigIntegerArr2[i13].multiply(TWO.pow(i10 * 16))));
                if (add.mod(TWO).compareTo(ONE) == 0) {
                    add = add.add(ONE);
                }
                int i14 = 0;
                while (true) {
                    BigInteger bigInteger6 = bigInteger;
                    bigInteger5 = bigInteger2;
                    long j = (long) i14;
                    i3 = i7;
                    bigIntegerArr2[i9] = bigIntegerArr2[i13].multiply(add.add(BigInteger.valueOf(j))).add(ONE);
                    bigInteger4 = bigInteger6;
                    if (bigIntegerArr2[i9].compareTo(TWO.pow(obj2[i9])) != 1) {
                        if (TWO.modPow(bigIntegerArr2[i13].multiply(add.add(BigInteger.valueOf(j))), bigIntegerArr2[i9]).compareTo(ONE) == 0 && TWO.modPow(add.add(BigInteger.valueOf(j)), bigIntegerArr2[i9]).compareTo(ONE) != 0) {
                            break;
                        }
                        i14 += 2;
                        i7 = i3;
                        bigInteger2 = bigInteger5;
                        bigInteger = bigInteger4;
                    } else {
                        break;
                    }
                }
                i7 = i3;
                bigInteger2 = bigInteger5;
                obj4 = obj6;
                bigInteger = bigInteger4;
                i4 = 0;
                i8 = 16;
            }
            i9--;
            if (i9 < 0) {
                bigIntegerArr[0] = bigIntegerArr2[0];
                bigIntegerArr[1] = bigIntegerArr2[1];
                add = obj6[0];
                break;
            }
            i5++;
            i7 = i3;
            bigInteger2 = bigInteger5;
            obj4 = obj6;
            bigInteger = bigInteger4;
            i4 = 0;
            i8 = 16;
        }
        add = obj4[0];
        return add.intValue();
    }

    private long procedure_Aa(long j, long j2, BigInteger[] bigIntegerArr, int i) {
        BigInteger add;
        GOST3410ParametersGenerator gOST3410ParametersGenerator = this;
        long j3 = j;
        while (true) {
            if (j3 >= 0) {
                if (j3 <= 4294967296L) {
                    break;
                }
            }
            j3 = (long) (gOST3410ParametersGenerator.init_random.nextInt() * 2);
        }
        long j4 = j2;
        while (true) {
            if (j4 >= 0 && j4 <= 4294967296L) {
                if (j4 / 2 != 0) {
                    break;
                }
            }
            j4 = (long) ((gOST3410ParametersGenerator.init_random.nextInt() * 2) + 1);
        }
        BigInteger bigInteger = new BigInteger(Long.toString(j4));
        BigInteger bigInteger2 = new BigInteger("97781173");
        Object obj = new BigInteger[1];
        BigInteger bigInteger3 = new BigInteger(Long.toString(j3));
        int i2 = 0;
        obj[0] = bigInteger3;
        Object obj2 = new int[]{i};
        int i3 = 0;
        int i4 = 0;
        while (obj2[i3] >= 33) {
            Object obj3 = new int[(obj2.length + 1)];
            System.arraycopy(obj2, 0, obj3, 0, obj2.length);
            obj2 = new int[obj3.length];
            System.arraycopy(obj3, 0, obj2, 0, obj3.length);
            i4 = i3 + 1;
            obj2[i4] = obj2[i3] / 2;
            i3 = i4;
        }
        BigInteger[] bigIntegerArr2 = new BigInteger[(i4 + 1)];
        bigIntegerArr2[i4] = new BigInteger("8000000B", 16);
        int i5 = i4 - 1;
        Object obj4 = obj;
        int i6 = 0;
        while (i6 < i4) {
            int i7 = 32;
            int i8 = obj2[i5] / 32;
            while (true) {
                BigInteger bigInteger4;
                Object obj5 = new BigInteger[obj4.length];
                System.arraycopy(obj4, i2, obj5, i2, obj4.length);
                Object obj6 = new BigInteger[(i8 + 1)];
                System.arraycopy(obj5, i2, obj6, i2, obj5.length);
                int i9 = 0;
                while (i9 < i8) {
                    int i10 = i9 + 1;
                    obj6[i10] = obj6[i9].multiply(bigInteger2).add(bigInteger).mod(TWO.pow(i7));
                    i9 = i10;
                }
                BigInteger bigInteger5 = new BigInteger("0");
                for (i9 = 0; i9 < i8; i9++) {
                    bigInteger5 = bigInteger5.add(obj6[i9].multiply(TWO.pow(i9 * 32)));
                }
                obj6[i2] = obj6[i8];
                int i11 = i5 + 1;
                add = TWO.pow(obj2[i5] - 1).divide(bigIntegerArr2[i11]).add(TWO.pow(obj2[i5] - 1).multiply(bigInteger5).divide(bigIntegerArr2[i11].multiply(TWO.pow(i8 * 32))));
                if (add.mod(TWO).compareTo(ONE) == 0) {
                    add = add.add(ONE);
                }
                i9 = 0;
                while (true) {
                    bigInteger4 = bigInteger;
                    bigInteger5 = bigInteger2;
                    long j5 = (long) i9;
                    bigIntegerArr2[i5] = bigIntegerArr2[i11].multiply(add.add(BigInteger.valueOf(j5))).add(ONE);
                    i = i4;
                    if (bigIntegerArr2[i5].compareTo(TWO.pow(obj2[i5])) != 1) {
                        if (TWO.modPow(bigIntegerArr2[i11].multiply(add.add(BigInteger.valueOf(j5))), bigIntegerArr2[i5]).compareTo(ONE) == 0 && TWO.modPow(add.add(BigInteger.valueOf(j5)), bigIntegerArr2[i5]).compareTo(ONE) != 0) {
                            break;
                        }
                        i9 += 2;
                        bigInteger = bigInteger4;
                        i4 = i;
                        bigInteger2 = bigInteger5;
                    } else {
                        break;
                    }
                }
                bigInteger = bigInteger4;
                i4 = i;
                bigInteger2 = bigInteger5;
                obj4 = obj6;
                i2 = 0;
                i7 = 32;
            }
            i5--;
            if (i5 < 0) {
                bigIntegerArr[0] = bigIntegerArr2[0];
                bigIntegerArr[1] = bigIntegerArr2[1];
                add = obj6[0];
                break;
            }
            i6++;
            bigInteger = bigInteger4;
            i4 = i;
            bigInteger2 = bigInteger5;
            obj4 = obj6;
            i2 = 0;
        }
        add = obj4[0];
        return add.longValue();
    }

    private void procedure_B(int i, int i2, BigInteger[] bigIntegerArr) {
        GOST3410ParametersGenerator gOST3410ParametersGenerator = this;
        int i3 = i;
        while (true) {
            if (i3 >= 0) {
                if (i3 <= 65536) {
                    break;
                }
            }
            i3 = gOST3410ParametersGenerator.init_random.nextInt() / 32768;
        }
        int i4 = i2;
        while (true) {
            if (i4 >= 0 && i4 <= 65536) {
                if (i4 / 2 != 0) {
                    break;
                }
            }
            i4 = (gOST3410ParametersGenerator.init_random.nextInt() / 32768) + 1;
        }
        BigInteger[] bigIntegerArr2 = new BigInteger[2];
        BigInteger bigInteger = new BigInteger(Integer.toString(i4));
        BigInteger bigInteger2 = new BigInteger("19381");
        i3 = procedure_A(i3, i4, bigIntegerArr2, 256);
        BigInteger bigInteger3 = bigIntegerArr2[0];
        i3 = procedure_A(i3, i4, bigIntegerArr2, 512);
        BigInteger bigInteger4 = bigIntegerArr2[0];
        BigInteger[] bigIntegerArr3 = new BigInteger[65];
        bigIntegerArr3[0] = new BigInteger(Integer.toString(i3));
        while (true) {
            i3 = 0;
            while (i3 < 64) {
                int i5 = i3 + 1;
                bigIntegerArr3[i5] = bigIntegerArr3[i3].multiply(bigInteger2).add(bigInteger).mod(TWO.pow(16));
                i3 = i5;
            }
            BigInteger bigInteger5 = new BigInteger("0");
            for (i3 = 0; i3 < 64; i3++) {
                bigInteger5 = bigInteger5.add(bigIntegerArr3[i3].multiply(TWO.pow(i3 * 16)));
            }
            bigIntegerArr3[0] = bigIntegerArr3[64];
            int i6 = 1024;
            BigInteger add = TWO.pow(1023).divide(bigInteger3.multiply(bigInteger4)).add(TWO.pow(1023).multiply(bigInteger5).divide(bigInteger3.multiply(bigInteger4).multiply(TWO.pow(1024))));
            if (add.mod(TWO).compareTo(ONE) == 0) {
                add = add.add(ONE);
            }
            BigInteger bigInteger6 = add;
            i3 = 0;
            while (true) {
                long j = (long) i3;
                BigInteger add2 = bigInteger3.multiply(bigInteger4).multiply(bigInteger6.add(BigInteger.valueOf(j))).add(ONE);
                if (add2.compareTo(TWO.pow(i6)) == 1) {
                    break;
                } else if (TWO.modPow(bigInteger3.multiply(bigInteger4).multiply(bigInteger6.add(BigInteger.valueOf(j))), add2).compareTo(ONE) != 0 || TWO.modPow(bigInteger3.multiply(bigInteger6.add(BigInteger.valueOf(j))), add2).compareTo(ONE) == 0) {
                    i3 += 2;
                    i6 = 1024;
                } else {
                    bigIntegerArr[0] = add2;
                    bigIntegerArr[1] = bigInteger3;
                    return;
                }
            }
        }
    }

    private void procedure_Bb(long j, long j2, BigInteger[] bigIntegerArr) {
        GOST3410ParametersGenerator gOST3410ParametersGenerator = this;
        long j3 = j;
        while (true) {
            if (j3 >= 0) {
                if (j3 <= 4294967296L) {
                    break;
                }
            }
            j3 = (long) (gOST3410ParametersGenerator.init_random.nextInt() * 2);
        }
        long j4 = j2;
        while (true) {
            if (j4 >= 0 && j4 <= 4294967296L) {
                if (j4 / 2 != 0) {
                    break;
                }
            }
            j4 = (long) ((gOST3410ParametersGenerator.init_random.nextInt() * 2) + 1);
        }
        BigInteger[] bigIntegerArr2 = new BigInteger[2];
        BigInteger bigInteger = new BigInteger(Long.toString(j4));
        BigInteger bigInteger2 = new BigInteger("97781173");
        long j5 = j4;
        BigInteger[] bigIntegerArr3 = bigIntegerArr2;
        j3 = procedure_Aa(j3, j5, bigIntegerArr3, 256);
        BigInteger bigInteger3 = bigIntegerArr2[0];
        long procedure_Aa = procedure_Aa(j3, j5, bigIntegerArr3, 512);
        BigInteger bigInteger4 = bigIntegerArr2[0];
        BigInteger[] bigIntegerArr4 = new BigInteger[33];
        bigIntegerArr4[0] = new BigInteger(Long.toString(procedure_Aa));
        while (true) {
            int i = 0;
            while (i < 32) {
                int i2 = i + 1;
                bigIntegerArr4[i2] = bigIntegerArr4[i].multiply(bigInteger2).add(bigInteger).mod(TWO.pow(32));
                i = i2;
            }
            BigInteger bigInteger5 = new BigInteger("0");
            for (i = 0; i < 32; i++) {
                bigInteger5 = bigInteger5.add(bigIntegerArr4[i].multiply(TWO.pow(i * 32)));
            }
            bigIntegerArr4[0] = bigIntegerArr4[32];
            int i3 = 1024;
            BigInteger add = TWO.pow(1023).divide(bigInteger3.multiply(bigInteger4)).add(TWO.pow(1023).multiply(bigInteger5).divide(bigInteger3.multiply(bigInteger4).multiply(TWO.pow(1024))));
            if (add.mod(TWO).compareTo(ONE) == 0) {
                add = add.add(ONE);
            }
            int i4 = 0;
            while (true) {
                j5 = (long) i4;
                bigInteger5 = bigInteger3.multiply(bigInteger4).multiply(add.add(BigInteger.valueOf(j5))).add(ONE);
                if (bigInteger5.compareTo(TWO.pow(i3)) == 1) {
                    break;
                } else if (TWO.modPow(bigInteger3.multiply(bigInteger4).multiply(add.add(BigInteger.valueOf(j5))), bigInteger5).compareTo(ONE) != 0 || TWO.modPow(bigInteger3.multiply(add.add(BigInteger.valueOf(j5))), bigInteger5).compareTo(ONE) == 0) {
                    i4 += 2;
                    i3 = 1024;
                } else {
                    bigIntegerArr[0] = bigInteger5;
                    bigIntegerArr[1] = bigInteger3;
                    return;
                }
            }
        }
    }

    private BigInteger procedure_C(BigInteger bigInteger, BigInteger bigInteger2) {
        BigInteger subtract = bigInteger.subtract(ONE);
        bigInteger2 = subtract.divide(bigInteger2);
        int bitLength = bigInteger.bitLength();
        while (true) {
            BigInteger createRandomBigInteger = BigIntegers.createRandomBigInteger(bitLength, this.init_random);
            if (createRandomBigInteger.compareTo(ONE) > 0 && createRandomBigInteger.compareTo(subtract) < 0) {
                createRandomBigInteger = createRandomBigInteger.modPow(bigInteger2, bigInteger);
                if (createRandomBigInteger.compareTo(ONE) != 0) {
                    return createRandomBigInteger;
                }
            }
        }
    }

    public GOST3410Parameters generateParameters() {
        BigInteger[] bigIntegerArr = new BigInteger[2];
        String str = "Ooops! key size 512 or 1024 bit.";
        int nextInt;
        if (this.typeproc == 1) {
            nextInt = this.init_random.nextInt();
            int nextInt2 = this.init_random.nextInt();
            int i = this.size;
            if (i == 512) {
                procedure_A(nextInt, nextInt2, bigIntegerArr, 512);
            } else if (i == 1024) {
                procedure_B(nextInt, nextInt2, bigIntegerArr);
            } else {
                throw new IllegalArgumentException(str);
            }
            BigInteger bigInteger = bigIntegerArr[0];
            BigInteger bigInteger2 = bigIntegerArr[1];
            return new GOST3410Parameters(bigInteger, bigInteger2, procedure_C(bigInteger, bigInteger2), new GOST3410ValidationParameters(nextInt, nextInt2));
        }
        long nextLong = this.init_random.nextLong();
        long nextLong2 = this.init_random.nextLong();
        nextInt = this.size;
        if (nextInt == 512) {
            procedure_Aa(nextLong, nextLong2, bigIntegerArr, 512);
        } else if (nextInt == 1024) {
            procedure_Bb(nextLong, nextLong2, bigIntegerArr);
        } else {
            throw new IllegalStateException(str);
        }
        BigInteger bigInteger3 = bigIntegerArr[0];
        bigInteger2 = bigIntegerArr[1];
        return new GOST3410Parameters(bigInteger3, bigInteger2, procedure_C(bigInteger3, bigInteger2), new GOST3410ValidationParameters(nextLong, nextLong2));
    }

    public void init(int i, int i2, SecureRandom secureRandom) {
        this.size = i;
        this.typeproc = i2;
        this.init_random = secureRandom;
    }
}
