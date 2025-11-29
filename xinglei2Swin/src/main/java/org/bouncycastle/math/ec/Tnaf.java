package org.bouncycastle.math.ec;

import java.math.BigInteger;
import org.bouncycastle.math.ec.ECCurve.AbstractF2m;

class Tnaf {
    private static final BigInteger MINUS_ONE = ECConstants.ONE.negate();
    private static final BigInteger MINUS_THREE = ECConstants.THREE.negate();
    private static final BigInteger MINUS_TWO = ECConstants.TWO.negate();
    public static final byte POW_2_WIDTH = (byte) 16;
    public static final byte WIDTH = (byte) 4;
    public static final ZTauElement[] alpha0;
    public static final byte[][] alpha0Tnaf;
    public static final ZTauElement[] alpha1;
    public static final byte[][] alpha1Tnaf;

    static {
        r1 = new ZTauElement[9];
        BigInteger bigInteger = MINUS_ONE;
        r1[5] = new ZTauElement(bigInteger, bigInteger);
        r1[6] = null;
        r1[7] = new ZTauElement(ECConstants.ONE, MINUS_ONE);
        r1[8] = null;
        alpha0 = r1;
        r1 = new byte[8][];
        r1[1] = new byte[]{(byte) 1};
        r1[2] = null;
        r1[3] = new byte[]{(byte) -1, (byte) 0, (byte) 1};
        r1[4] = null;
        r1[5] = new byte[]{(byte) 1, (byte) 0, (byte) 1};
        r1[6] = null;
        r1[7] = new byte[]{(byte) -1, (byte) 0, (byte) 0, (byte) 1};
        alpha0Tnaf = r1;
        r0 = new ZTauElement[9];
        BigInteger bigInteger2 = ECConstants.ONE;
        r0[7] = new ZTauElement(bigInteger2, bigInteger2);
        r0[8] = null;
        alpha1 = r0;
        r0 = new byte[8][];
        r0[1] = new byte[]{(byte) 1};
        r0[2] = null;
        r0[3] = new byte[]{(byte) -1, (byte) 0, (byte) 1};
        r0[4] = null;
        r0[5] = new byte[]{(byte) 1, (byte) 0, (byte) 1};
        r0[6] = null;
        r0[7] = new byte[]{(byte) -1, (byte) 0, (byte) 0, (byte) -1};
        alpha1Tnaf = r0;
    }

    Tnaf() {
    }

    public static SimpleBigDecimal approximateDivisionByN(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, byte b, int i, int i2) {
        int i3 = ((i + 5) / 2) + i2;
        bigInteger = bigInteger2.multiply(bigInteger.shiftRight(((i - i3) - 2) + b));
        bigInteger = bigInteger.add(bigInteger3.multiply(bigInteger.shiftRight(i)));
        i3 -= i2;
        bigInteger2 = bigInteger.shiftRight(i3);
        if (bigInteger.testBit(i3 - 1)) {
            bigInteger2 = bigInteger2.add(ECConstants.ONE);
        }
        return new SimpleBigDecimal(bigInteger2, i2);
    }

    public static BigInteger[] getLucas(byte b, int i, boolean z) {
        BigInteger bigInteger;
        BigInteger valueOf;
        if (b != (byte) 1) {
            if (b != (byte) -1) {
                throw new IllegalArgumentException("mu must be 1 or -1");
            }
        }
        if (z) {
            bigInteger = ECConstants.TWO;
            valueOf = BigInteger.valueOf((long) b);
        } else {
            bigInteger = ECConstants.ZERO;
            valueOf = ECConstants.ONE;
        }
        BigInteger bigInteger2 = valueOf;
        valueOf = bigInteger;
        int i2 = 1;
        while (i2 < i) {
            i2++;
            BigInteger bigInteger3 = bigInteger2;
            bigInteger2 = (b == (byte) 1 ? bigInteger2 : bigInteger2.negate()).subtract(valueOf.shiftLeft(1));
            valueOf = bigInteger3;
        }
        return new BigInteger[]{valueOf, bigInteger2};
    }

    public static byte getMu(int i) {
        return (byte) (i == 0 ? -1 : 1);
    }

    public static byte getMu(AbstractF2m abstractF2m) {
        if (abstractF2m.isKoblitz()) {
            return abstractF2m.getA().isZero() ? (byte) -1 : (byte) 1;
        } else {
            throw new IllegalArgumentException("No Koblitz curve (ABC), TNAF multiplication not possible");
        }
    }

    public static byte getMu(ECFieldElement eCFieldElement) {
        return (byte) (eCFieldElement.isZero() ? -1 : 1);
    }

    public static ECPoint.AbstractF2m[] getPreComp(ECPoint.AbstractF2m abstractF2m, byte b) {
        byte[][] bArr = b == (byte) 0 ? alpha0Tnaf : alpha1Tnaf;
        ECPoint[] eCPointArr = new ECPoint.AbstractF2m[((bArr.length + 1) >>> 1)];
        eCPointArr[0] = abstractF2m;
        int length = bArr.length;
        for (int i = 3; i < length; i += 2) {
            eCPointArr[i >>> 1] = multiplyFromTnaf(abstractF2m, bArr[i]);
        }
        abstractF2m.getCurve().normalizeAll(eCPointArr);
        return eCPointArr;
    }

    protected static int getShiftsForCofactor(BigInteger bigInteger) {
        if (bigInteger != null) {
            if (bigInteger.equals(ECConstants.TWO)) {
                return 1;
            }
            if (bigInteger.equals(ECConstants.FOUR)) {
                return 2;
            }
        }
        throw new IllegalArgumentException("h (Cofactor) must be 2 or 4");
    }

    public static BigInteger[] getSi(int i, int i2, BigInteger bigInteger) {
        byte mu = getMu(i2);
        int shiftsForCofactor = getShiftsForCofactor(bigInteger);
        BigInteger[] lucas = getLucas(mu, (i + 3) - i2, false);
        if (mu == (byte) 1) {
            lucas[0] = lucas[0].negate();
            lucas[1] = lucas[1].negate();
        }
        BigInteger shiftRight = ECConstants.ONE.add(lucas[1]).shiftRight(shiftsForCofactor);
        BigInteger negate = ECConstants.ONE.add(lucas[0]).shiftRight(shiftsForCofactor).negate();
        return new BigInteger[]{shiftRight, negate};
    }

    public static BigInteger[] getSi(AbstractF2m abstractF2m) {
        if (abstractF2m.isKoblitz()) {
            int fieldSize = abstractF2m.getFieldSize();
            int intValue = abstractF2m.getA().toBigInteger().intValue();
            byte mu = getMu(intValue);
            int shiftsForCofactor = getShiftsForCofactor(abstractF2m.getCofactor());
            BigInteger[] lucas = getLucas(mu, (fieldSize + 3) - intValue, false);
            if (mu == (byte) 1) {
                lucas[0] = lucas[0].negate();
                lucas[1] = lucas[1].negate();
            }
            BigInteger shiftRight = ECConstants.ONE.add(lucas[1]).shiftRight(shiftsForCofactor);
            BigInteger negate = ECConstants.ONE.add(lucas[0]).shiftRight(shiftsForCofactor).negate();
            return new BigInteger[]{shiftRight, negate};
        }
        throw new IllegalArgumentException("si is defined for Koblitz curves only");
    }

    public static BigInteger getTw(byte b, int i) {
        if (i == 4) {
            return b == (byte) 1 ? BigInteger.valueOf(6) : BigInteger.valueOf(10);
        } else {
            BigInteger[] lucas = getLucas(b, i, false);
            BigInteger bit = ECConstants.ZERO.setBit(i);
            return ECConstants.TWO.multiply(lucas[0]).multiply(lucas[1].modInverse(bit)).mod(bit);
        }
    }

    public static ECPoint.AbstractF2m multiplyFromTnaf(ECPoint.AbstractF2m abstractF2m, byte[] bArr) {
        ECPoint eCPoint = (ECPoint.AbstractF2m) abstractF2m.negate();
        ECPoint.AbstractF2m abstractF2m2 = (ECPoint.AbstractF2m) abstractF2m.getCurve().getInfinity();
        int i = 0;
        for (int length = bArr.length - 1; length >= 0; length--) {
            i++;
            byte b = bArr[length];
            if (b != (byte) 0) {
                abstractF2m2 = (ECPoint.AbstractF2m) abstractF2m2.tauPow(i).add(b > (byte) 0 ? abstractF2m : eCPoint);
                i = 0;
            }
        }
        return i > 0 ? abstractF2m2.tauPow(i) : abstractF2m2;
    }

    public static ECPoint.AbstractF2m multiplyRTnaf(ECPoint.AbstractF2m abstractF2m, BigInteger bigInteger) {
        AbstractF2m abstractF2m2 = (AbstractF2m) abstractF2m.getCurve();
        int fieldSize = abstractF2m2.getFieldSize();
        int intValue = abstractF2m2.getA().toBigInteger().intValue();
        byte mu = getMu(intValue);
        byte b = (byte) intValue;
        return multiplyTnaf(abstractF2m, partModReduction(bigInteger, fieldSize, b, abstractF2m2.getSi(), mu, (byte) 10));
    }

    public static ECPoint.AbstractF2m multiplyTnaf(ECPoint.AbstractF2m abstractF2m, ZTauElement zTauElement) {
        return multiplyFromTnaf(abstractF2m, tauAdicNaf(getMu(((AbstractF2m) abstractF2m.getCurve()).getA()), zTauElement));
    }

    public static BigInteger norm(byte b, ZTauElement zTauElement) {
        BigInteger add;
        BigInteger bigInteger = zTauElement.u;
        bigInteger = bigInteger.multiply(bigInteger);
        BigInteger multiply = zTauElement.u.multiply(zTauElement.v);
        BigInteger bigInteger2 = zTauElement.v;
        bigInteger2 = bigInteger2.multiply(bigInteger2).shiftLeft(1);
        if (b == (byte) 1) {
            add = bigInteger.add(multiply);
        } else if (b == (byte) -1) {
            add = bigInteger.subtract(multiply);
        } else {
            throw new IllegalArgumentException("mu must be 1 or -1");
        }
        return add.add(bigInteger2);
    }

    public static SimpleBigDecimal norm(byte b, SimpleBigDecimal simpleBigDecimal, SimpleBigDecimal simpleBigDecimal2) {
        SimpleBigDecimal add;
        SimpleBigDecimal multiply = simpleBigDecimal.multiply(simpleBigDecimal);
        simpleBigDecimal = simpleBigDecimal.multiply(simpleBigDecimal2);
        simpleBigDecimal2 = simpleBigDecimal2.multiply(simpleBigDecimal2).shiftLeft(1);
        if (b == (byte) 1) {
            add = multiply.add(simpleBigDecimal);
        } else if (b == (byte) -1) {
            add = multiply.subtract(simpleBigDecimal);
        } else {
            throw new IllegalArgumentException("mu must be 1 or -1");
        }
        return add.add(simpleBigDecimal2);
    }

    public static ZTauElement partModReduction(BigInteger bigInteger, int i, byte b, BigInteger[] bigIntegerArr, byte b2, byte b3) {
        byte b4 = b2;
        BigInteger add = b4 == (byte) 1 ? bigIntegerArr[0].add(bigIntegerArr[1]) : bigIntegerArr[0].subtract(bigIntegerArr[1]);
        int i2 = i;
        BigInteger bigInteger2 = bigInteger;
        BigInteger bigInteger3 = getLucas(b4, i, true)[1];
        byte b5 = b;
        int i3 = i;
        byte b6 = b3;
        ZTauElement round = round(approximateDivisionByN(bigInteger2, bigIntegerArr[0], bigInteger3, b5, i3, b6), approximateDivisionByN(bigInteger2, bigIntegerArr[1], bigInteger3, b5, i3, b6), b4);
        return new ZTauElement(bigInteger.subtract(add.multiply(round.u)).subtract(BigInteger.valueOf(2).multiply(bigIntegerArr[1]).multiply(round.v)), bigIntegerArr[1].multiply(round.u).subtract(bigIntegerArr[0].multiply(round.v)));
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static org.bouncycastle.math.ec.ZTauElement round(org.bouncycastle.math.ec.SimpleBigDecimal r7, org.bouncycastle.math.ec.SimpleBigDecimal r8, byte r9) {
        /*
        r0 = r7.getScale();
        r1 = r8.getScale();
        if (r1 != r0) goto L_0x00ac;
    L_0x000a:
        r0 = -1;
        r1 = 1;
        if (r9 == r1) goto L_0x0019;
    L_0x000e:
        if (r9 != r0) goto L_0x0011;
    L_0x0010:
        goto L_0x0019;
    L_0x0011:
        r7 = new java.lang.IllegalArgumentException;
        r8 = "mu must be 1 or -1";
        r7.<init>(r8);
        throw r7;
    L_0x0019:
        r2 = r7.round();
        r3 = r8.round();
        r7 = r7.subtract(r2);
        r8 = r8.subtract(r3);
        r4 = r7.add(r7);
        if (r9 != r1) goto L_0x0034;
    L_0x002f:
        r4 = r4.add(r8);
        goto L_0x0038;
    L_0x0034:
        r4 = r4.subtract(r8);
    L_0x0038:
        r5 = r8.add(r8);
        r5 = r5.add(r8);
        r8 = r5.add(r8);
        if (r9 != r1) goto L_0x004f;
    L_0x0046:
        r5 = r7.subtract(r5);
        r7 = r7.add(r8);
        goto L_0x0057;
    L_0x004f:
        r5 = r7.add(r5);
        r7 = r7.subtract(r8);
    L_0x0057:
        r8 = org.bouncycastle.math.ec.ECConstants.ONE;
        r8 = r4.compareTo(r8);
        r6 = 0;
        if (r8 < 0) goto L_0x006c;
    L_0x0060:
        r8 = MINUS_ONE;
        r8 = r5.compareTo(r8);
        if (r8 >= 0) goto L_0x0069;
    L_0x0068:
        goto L_0x0074;
    L_0x0069:
        r8 = 0;
        r6 = 1;
        goto L_0x0077;
    L_0x006c:
        r8 = org.bouncycastle.math.ec.ECConstants.TWO;
        r8 = r7.compareTo(r8);
        if (r8 < 0) goto L_0x0076;
    L_0x0074:
        r8 = r9;
        goto L_0x0077;
    L_0x0076:
        r8 = 0;
    L_0x0077:
        r1 = MINUS_ONE;
        r1 = r4.compareTo(r1);
        if (r1 >= 0) goto L_0x008a;
    L_0x007f:
        r7 = org.bouncycastle.math.ec.ECConstants.ONE;
        r7 = r5.compareTo(r7);
        if (r7 < 0) goto L_0x0088;
    L_0x0087:
        goto L_0x0092;
    L_0x0088:
        r6 = -1;
        goto L_0x0094;
    L_0x008a:
        r0 = MINUS_TWO;
        r7 = r7.compareTo(r0);
        if (r7 >= 0) goto L_0x0094;
    L_0x0092:
        r7 = -r9;
        r8 = (byte) r7;
    L_0x0094:
        r0 = (long) r6;
        r7 = java.math.BigInteger.valueOf(r0);
        r7 = r2.add(r7);
        r8 = (long) r8;
        r8 = java.math.BigInteger.valueOf(r8);
        r8 = r3.add(r8);
        r9 = new org.bouncycastle.math.ec.ZTauElement;
        r9.<init>(r7, r8);
        return r9;
    L_0x00ac:
        r7 = new java.lang.IllegalArgumentException;
        r8 = "lambda0 and lambda1 do not have same scale";
        r7.<init>(r8);
        throw r7;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.Tnaf.round(org.bouncycastle.math.ec.SimpleBigDecimal, org.bouncycastle.math.ec.SimpleBigDecimal, byte):org.bouncycastle.math.ec.ZTauElement");
    }

    public static ECPoint.AbstractF2m tau(ECPoint.AbstractF2m abstractF2m) {
        return abstractF2m.tau();
    }

    public static byte[] tauAdicNaf(byte b, ZTauElement zTauElement) {
        if (b != (byte) 1) {
            if (b != (byte) -1) {
                throw new IllegalArgumentException("mu must be 1 or -1");
            }
        }
        int bitLength = norm(b, zTauElement).bitLength();
        Object obj = new byte[(bitLength > 30 ? bitLength + 4 : 34)];
        BigInteger bigInteger = zTauElement.u;
        BigInteger bigInteger2 = zTauElement.v;
        int i = 0;
        int i2 = 0;
        while (true) {
            if (bigInteger.equals(ECConstants.ZERO)) {
                if (bigInteger2.equals(ECConstants.ZERO)) {
                    i++;
                    Object obj2 = new byte[i];
                    System.arraycopy(obj, 0, obj2, 0, i);
                    return obj2;
                }
            }
            if (bigInteger.testBit(0)) {
                obj[i2] = (byte) ECConstants.TWO.subtract(bigInteger.subtract(bigInteger2.shiftLeft(1)).mod(ECConstants.FOUR)).intValue();
                bigInteger = obj[i2] == (byte) 1 ? bigInteger.clearBit(0) : bigInteger.add(ECConstants.ONE);
                i = i2;
            } else {
                obj[i2] = null;
            }
            BigInteger shiftRight = bigInteger.shiftRight(1);
            bigInteger2 = b == (byte) 1 ? bigInteger2.add(shiftRight) : bigInteger2.subtract(shiftRight);
            i2++;
            BigInteger negate = bigInteger.shiftRight(1).negate();
            bigInteger = bigInteger2;
            bigInteger2 = negate;
        }
    }

    public static byte[] tauAdicWNaf(byte b, ZTauElement zTauElement, byte b2, BigInteger bigInteger, BigInteger bigInteger2, ZTauElement[] zTauElementArr) {
        if (b != (byte) 1) {
            if (b != (byte) -1) {
                throw new IllegalArgumentException("mu must be 1 or -1");
            }
        }
        int bitLength = norm(b, zTauElement).bitLength();
        byte[] bArr = new byte[(bitLength > 30 ? (bitLength + 4) + b2 : b2 + 34)];
        BigInteger shiftRight = bigInteger.shiftRight(1);
        BigInteger bigInteger3 = zTauElement.u;
        BigInteger bigInteger4 = zTauElement.v;
        int i = 0;
        while (true) {
            BigInteger mod;
            if (bigInteger3.equals(ECConstants.ZERO)) {
                if (bigInteger4.equals(ECConstants.ZERO)) {
                    return bArr;
                }
            }
            if (bigInteger3.testBit(0)) {
                int i2;
                Object obj;
                mod = bigInteger3.add(bigInteger4.multiply(bigInteger2)).mod(bigInteger);
                if (mod.compareTo(shiftRight) >= 0) {
                    mod = mod.subtract(bigInteger);
                }
                byte intValue = (byte) mod.intValue();
                bArr[i] = intValue;
                if (intValue < (byte) 0) {
                    i2 = (byte) (-intValue);
                    obj = null;
                } else {
                    i2 = intValue;
                    obj = 1;
                }
                if (obj != null) {
                    bigInteger3 = bigInteger3.subtract(zTauElementArr[i2].u);
                    bigInteger4 = bigInteger4.subtract(zTauElementArr[i2].v);
                } else {
                    bigInteger3 = bigInteger3.add(zTauElementArr[i2].u);
                    bigInteger4 = bigInteger4.add(zTauElementArr[i2].v);
                }
            } else {
                bArr[i] = (byte) 0;
            }
            mod = bigInteger3.shiftRight(1);
            bigInteger4 = b == (byte) 1 ? bigInteger4.add(mod) : bigInteger4.subtract(mod);
            i++;
            BigInteger negate = bigInteger3.shiftRight(1).negate();
            bigInteger3 = bigInteger4;
            bigInteger4 = negate;
        }
    }
}
