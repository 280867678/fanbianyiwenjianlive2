package org.bouncycastle.math.ec;

import java.math.BigInteger;
import org.bouncycastle.math.ec.ECCurve.AbstractF2m;
import org.bouncycastle.math.ec.endo.ECEndomorphism;
import org.bouncycastle.math.ec.endo.EndoUtil;
import org.bouncycastle.math.ec.endo.GLVEndomorphism;
import org.bouncycastle.math.field.FiniteField;
import org.bouncycastle.math.field.PolynomialExtensionField;
import org.bouncycastle.math.raw.Nat;

public class ECAlgorithms {
    public static ECPoint cleanPoint(ECCurve eCCurve, ECPoint eCPoint) {
        if (eCCurve.equals(eCPoint.getCurve())) {
            return eCCurve.decodePoint(eCPoint.getEncoded(false));
        }
        throw new IllegalArgumentException("Point must be on the same curve");
    }

    static ECPoint implCheckResult(ECPoint eCPoint) {
        if (eCPoint.isValidPartial()) {
            return eCPoint;
        }
        throw new IllegalStateException("Invalid result");
    }

    private static ECPoint implShamirsTrickFixedPoint(ECPoint eCPoint, BigInteger bigInteger, ECPoint eCPoint2, BigInteger bigInteger2) {
        BigInteger bigInteger3 = bigInteger;
        BigInteger bigInteger4 = bigInteger2;
        ECCurve curve = eCPoint.getCurve();
        int combSize = FixedPointUtil.getCombSize(curve);
        if (bigInteger.bitLength() > combSize || bigInteger2.bitLength() > combSize) {
            throw new IllegalStateException("fixed-point comb doesn't support scalars larger than the curve order");
        }
        ECPoint multiply;
        ECPoint multiply2;
        FixedPointPreCompInfo precompute = FixedPointUtil.precompute(eCPoint);
        FixedPointPreCompInfo precompute2 = FixedPointUtil.precompute(eCPoint2);
        ECLookupTable lookupTable = precompute.getLookupTable();
        ECLookupTable lookupTable2 = precompute2.getLookupTable();
        int width = precompute.getWidth();
        if (width != precompute2.getWidth()) {
            AbstractECMultiplier fixedPointCombMultiplier = new FixedPointCombMultiplier();
            multiply = fixedPointCombMultiplier.multiply(eCPoint, bigInteger3);
            multiply2 = fixedPointCombMultiplier.multiply(eCPoint2, bigInteger4);
        } else {
            combSize = ((combSize + width) - 1) / width;
            ECPoint infinity = curve.getInfinity();
            width *= combSize;
            int[] fromBigInteger = Nat.fromBigInteger(width, bigInteger3);
            int[] fromBigInteger2 = Nat.fromBigInteger(width, bigInteger4);
            width--;
            ECPoint eCPoint3 = infinity;
            for (int i = 0; i < combSize; i++) {
                int i2 = 0;
                int i3 = 0;
                for (int i4 = width - i; i4 >= 0; i4 -= combSize) {
                    int i5 = i4 >>> 5;
                    int i6 = i4 & 31;
                    int i7 = fromBigInteger[i5] >>> i6;
                    i2 = ((i2 ^ (i7 >>> 1)) << 1) ^ i7;
                    i5 = fromBigInteger2[i5] >>> i6;
                    i3 = ((i3 ^ (i5 >>> 1)) << 1) ^ i5;
                }
                eCPoint3 = eCPoint3.twicePlus(lookupTable.lookupVar(i2).add(lookupTable2.lookupVar(i3)));
            }
            multiply = eCPoint3.add(precompute.getOffset());
            multiply2 = precompute2.getOffset();
        }
        return multiply.add(multiply2);
    }

    static ECPoint implShamirsTrickJsf(ECPoint eCPoint, BigInteger bigInteger, ECPoint eCPoint2, BigInteger bigInteger2) {
        ECCurve curve = eCPoint.getCurve();
        ECPoint infinity = curve.getInfinity();
        ECPoint add = eCPoint.add(eCPoint2);
        ECPoint subtract = eCPoint.subtract(eCPoint2);
        curve.normalizeAll(new ECPoint[]{eCPoint2, subtract, eCPoint, add});
        ECPoint[] eCPointArr = new ECPoint[]{r5[3].negate(), r5[2].negate(), r5[1].negate(), r5[0].negate(), infinity, r5[0], r5[1], r5[2], r5[3]};
        byte[] generateJSF = WNafUtil.generateJSF(bigInteger, bigInteger2);
        int length = generateJSF.length;
        while (true) {
            length--;
            if (length < 0) {
                return infinity;
            }
            byte b = generateJSF[length];
            infinity = infinity.twicePlus(eCPointArr[((((b << 24) >> 28) * 3) + 4) + ((b << 28) >> 28)]);
        }
    }

    static ECPoint implShamirsTrickWNaf(ECPoint eCPoint, BigInteger bigInteger, ECPoint eCPoint2, BigInteger bigInteger2) {
        Object obj = null;
        Object obj2 = bigInteger.signum() < 0 ? 1 : null;
        if (bigInteger2.signum() < 0) {
            obj = 1;
        }
        BigInteger abs = bigInteger.abs();
        BigInteger abs2 = bigInteger2.abs();
        int windowSize = WNafUtil.getWindowSize(abs.bitLength(), 8);
        int windowSize2 = WNafUtil.getWindowSize(abs2.bitLength(), 8);
        WNafPreCompInfo precompute = WNafUtil.precompute(eCPoint, windowSize, true);
        WNafPreCompInfo precompute2 = WNafUtil.precompute(eCPoint2, windowSize2, true);
        windowSize2 = FixedPointUtil.getCombSize(eCPoint.getCurve());
        if (obj2 == null && obj == null && bigInteger.bitLength() <= windowSize2 && bigInteger2.bitLength() <= windowSize2 && precompute.isPromoted() && precompute2.isPromoted()) {
            return implShamirsTrickFixedPoint(eCPoint, bigInteger, eCPoint2, bigInteger2);
        }
        int min = Math.min(8, precompute.getWidth());
        int min2 = Math.min(8, precompute2.getWidth());
        return implShamirsTrickWNaf(obj2 != null ? precompute.getPreCompNeg() : precompute.getPreComp(), obj2 != null ? precompute.getPreComp() : precompute.getPreCompNeg(), WNafUtil.generateWindowNaf(min, abs), obj != null ? precompute2.getPreCompNeg() : precompute2.getPreComp(), obj != null ? precompute2.getPreComp() : precompute2.getPreCompNeg(), WNafUtil.generateWindowNaf(min2, abs2));
    }

    static ECPoint implShamirsTrickWNaf(ECEndomorphism eCEndomorphism, ECPoint eCPoint, BigInteger bigInteger, BigInteger bigInteger2) {
        Object obj = null;
        Object obj2 = bigInteger.signum() < 0 ? 1 : null;
        if (bigInteger2.signum() < 0) {
            obj = 1;
        }
        bigInteger = bigInteger.abs();
        bigInteger2 = bigInteger2.abs();
        WNafPreCompInfo precompute = WNafUtil.precompute(eCPoint, WNafUtil.getWindowSize(Math.max(bigInteger.bitLength(), bigInteger2.bitLength()), 8), true);
        WNafPreCompInfo precomputeWithPointMap = WNafUtil.precomputeWithPointMap(EndoUtil.mapPoint(eCEndomorphism, eCPoint), eCEndomorphism.getPointMap(), precompute, true);
        int min = Math.min(8, precompute.getWidth());
        int min2 = Math.min(8, precomputeWithPointMap.getWidth());
        return implShamirsTrickWNaf(obj2 != null ? precompute.getPreCompNeg() : precompute.getPreComp(), obj2 != null ? precompute.getPreComp() : precompute.getPreCompNeg(), WNafUtil.generateWindowNaf(min, bigInteger), obj != null ? precomputeWithPointMap.getPreCompNeg() : precomputeWithPointMap.getPreComp(), obj != null ? precomputeWithPointMap.getPreComp() : precomputeWithPointMap.getPreCompNeg(), WNafUtil.generateWindowNaf(min2, bigInteger2));
    }

    private static ECPoint implShamirsTrickWNaf(ECPoint[] eCPointArr, ECPoint[] eCPointArr2, byte[] bArr, ECPoint[] eCPointArr3, ECPoint[] eCPointArr4, byte[] bArr2) {
        int max = Math.max(bArr.length, bArr2.length);
        ECPoint infinity = eCPointArr[0].getCurve().getInfinity();
        max--;
        ECPoint eCPoint = infinity;
        int i = 0;
        while (max >= 0) {
            int i2 = max < bArr.length ? bArr[max] : 0;
            int i3 = max < bArr2.length ? bArr2[max] : 0;
            if ((i2 | i3) == 0) {
                i++;
            } else {
                ECPoint add;
                if (i2 != 0) {
                    add = infinity.add((i2 < 0 ? eCPointArr2 : eCPointArr)[Math.abs(i2) >>> 1]);
                } else {
                    add = infinity;
                }
                if (i3 != 0) {
                    add = add.add((i3 < 0 ? eCPointArr4 : eCPointArr3)[Math.abs(i3) >>> 1]);
                }
                if (i > 0) {
                    eCPoint = eCPoint.timesPow2(i);
                    i = 0;
                }
                eCPoint = eCPoint.twicePlus(add);
            }
            max--;
        }
        return i > 0 ? eCPoint.timesPow2(i) : eCPoint;
    }

    static ECPoint implSumOfMultiplies(ECEndomorphism eCEndomorphism, ECPoint[] eCPointArr, BigInteger[] bigIntegerArr) {
        ECPoint[] eCPointArr2 = eCPointArr;
        int length = eCPointArr2.length;
        int i = length << 1;
        boolean[] zArr = new boolean[i];
        WNafPreCompInfo[] wNafPreCompInfoArr = new WNafPreCompInfo[i];
        byte[][] bArr = new byte[i][];
        ECPointMap pointMap = eCEndomorphism.getPointMap();
        int i2 = 0;
        while (i2 < length) {
            int i3 = i2 << 1;
            int i4 = i3 + 1;
            BigInteger bigInteger = bigIntegerArr[i3];
            zArr[i3] = bigInteger.signum() < 0;
            bigInteger = bigInteger.abs();
            BigInteger bigInteger2 = bigIntegerArr[i4];
            zArr[i4] = bigInteger2.signum() < 0;
            bigInteger2 = bigInteger2.abs();
            int windowSize = WNafUtil.getWindowSize(Math.max(bigInteger.bitLength(), bigInteger2.bitLength()), 8);
            ECPoint eCPoint = eCPointArr2[i2];
            WNafPreCompInfo precompute = WNafUtil.precompute(eCPoint, windowSize, true);
            WNafPreCompInfo precomputeWithPointMap = WNafUtil.precomputeWithPointMap(EndoUtil.mapPoint(eCEndomorphism, eCPoint), pointMap, precompute, true);
            int min = Math.min(8, precompute.getWidth());
            int min2 = Math.min(8, precomputeWithPointMap.getWidth());
            wNafPreCompInfoArr[i3] = precompute;
            wNafPreCompInfoArr[i4] = precomputeWithPointMap;
            bArr[i3] = WNafUtil.generateWindowNaf(min, bigInteger);
            bArr[i4] = WNafUtil.generateWindowNaf(min2, bigInteger2);
            i2++;
            eCPointArr2 = eCPointArr;
        }
        return implSumOfMultiplies(zArr, wNafPreCompInfoArr, bArr);
    }

    static ECPoint implSumOfMultiplies(ECPoint[] eCPointArr, BigInteger[] bigIntegerArr) {
        int length = eCPointArr.length;
        boolean[] zArr = new boolean[length];
        WNafPreCompInfo[] wNafPreCompInfoArr = new WNafPreCompInfo[length];
        byte[][] bArr = new byte[length][];
        for (int i = 0; i < length; i++) {
            BigInteger bigInteger = bigIntegerArr[i];
            zArr[i] = bigInteger.signum() < 0;
            bigInteger = bigInteger.abs();
            WNafPreCompInfo precompute = WNafUtil.precompute(eCPointArr[i], WNafUtil.getWindowSize(bigInteger.bitLength(), 8), true);
            int min = Math.min(8, precompute.getWidth());
            wNafPreCompInfoArr[i] = precompute;
            bArr[i] = WNafUtil.generateWindowNaf(min, bigInteger);
        }
        return implSumOfMultiplies(zArr, wNafPreCompInfoArr, bArr);
    }

    private static ECPoint implSumOfMultiplies(boolean[] zArr, WNafPreCompInfo[] wNafPreCompInfoArr, byte[][] bArr) {
        int i = 0;
        for (byte[] length : bArr) {
            i = Math.max(i, length.length);
        }
        ECPoint infinity = wNafPreCompInfoArr[0].getPreComp()[0].getCurve().getInfinity();
        i--;
        ECPoint eCPoint = infinity;
        int i2 = 0;
        while (i >= 0) {
            ECPoint eCPoint2 = infinity;
            for (int i3 = 0; i3 < r0; i3++) {
                byte[] bArr2 = bArr[i3];
                int i4 = i < bArr2.length ? bArr2[i] : 0;
                if (i4 != 0) {
                    int abs = Math.abs(i4);
                    WNafPreCompInfo wNafPreCompInfo = wNafPreCompInfoArr[i3];
                    eCPoint2 = eCPoint2.add(((i4 < 0) == zArr[i3] ? wNafPreCompInfo.getPreComp() : wNafPreCompInfo.getPreCompNeg())[abs >>> 1]);
                }
            }
            if (eCPoint2 == infinity) {
                i2++;
            } else {
                if (i2 > 0) {
                    eCPoint = eCPoint.timesPow2(i2);
                    i2 = 0;
                }
                eCPoint = eCPoint.twicePlus(eCPoint2);
            }
            i--;
        }
        return i2 > 0 ? eCPoint.timesPow2(i2) : eCPoint;
    }

    static ECPoint implSumOfMultipliesGLV(ECPoint[] eCPointArr, BigInteger[] bigIntegerArr, GLVEndomorphism gLVEndomorphism) {
        int i = 0;
        BigInteger order = eCPointArr[0].getCurve().getOrder();
        int length = eCPointArr.length;
        int i2 = length << 1;
        BigInteger[] bigIntegerArr2 = new BigInteger[i2];
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4++) {
            BigInteger[] decomposeScalar = gLVEndomorphism.decomposeScalar(bigIntegerArr[i4].mod(order));
            int i5 = i3 + 1;
            bigIntegerArr2[i3] = decomposeScalar[0];
            i3 = i5 + 1;
            bigIntegerArr2[i5] = decomposeScalar[1];
        }
        if (gLVEndomorphism.hasEfficientPointMap()) {
            return implSumOfMultiplies((ECEndomorphism) gLVEndomorphism, eCPointArr, bigIntegerArr2);
        }
        ECPoint[] eCPointArr2 = new ECPoint[i2];
        int i6 = 0;
        while (i < length) {
            ECPoint eCPoint = eCPointArr[i];
            ECPoint mapPoint = EndoUtil.mapPoint(gLVEndomorphism, eCPoint);
            i3 = i6 + 1;
            eCPointArr2[i6] = eCPoint;
            i6 = i3 + 1;
            eCPointArr2[i3] = mapPoint;
            i++;
        }
        return implSumOfMultiplies(eCPointArr2, bigIntegerArr2);
    }

    public static ECPoint importPoint(ECCurve eCCurve, ECPoint eCPoint) {
        if (eCCurve.equals(eCPoint.getCurve())) {
            return eCCurve.importPoint(eCPoint);
        }
        throw new IllegalArgumentException("Point must be on the same curve");
    }

    public static boolean isF2mCurve(ECCurve eCCurve) {
        return isF2mField(eCCurve.getField());
    }

    public static boolean isF2mField(FiniteField finiteField) {
        return finiteField.getDimension() > 1 && finiteField.getCharacteristic().equals(ECConstants.TWO) && (finiteField instanceof PolynomialExtensionField);
    }

    public static boolean isFpCurve(ECCurve eCCurve) {
        return isFpField(eCCurve.getField());
    }

    public static boolean isFpField(FiniteField finiteField) {
        return finiteField.getDimension() == 1;
    }

    public static void montgomeryTrick(ECFieldElement[] eCFieldElementArr, int i, int i2) {
        montgomeryTrick(eCFieldElementArr, i, i2, null);
    }

    public static void montgomeryTrick(ECFieldElement[] eCFieldElementArr, int i, int i2, ECFieldElement eCFieldElement) {
        ECFieldElement[] eCFieldElementArr2 = new ECFieldElement[i2];
        int i3 = 0;
        eCFieldElementArr2[0] = eCFieldElementArr[i];
        while (true) {
            i3++;
            if (i3 >= i2) {
                break;
            }
            eCFieldElementArr2[i3] = eCFieldElementArr2[i3 - 1].multiply(eCFieldElementArr[i + i3]);
        }
        i3--;
        if (eCFieldElement != null) {
            eCFieldElementArr2[i3] = eCFieldElementArr2[i3].multiply(eCFieldElement);
        }
        ECFieldElement invert = eCFieldElementArr2[i3].invert();
        while (i3 > 0) {
            int i4 = i3 - 1;
            i3 += i;
            ECFieldElement eCFieldElement2 = eCFieldElementArr[i3];
            eCFieldElementArr[i3] = eCFieldElementArr2[i4].multiply(invert);
            invert = invert.multiply(eCFieldElement2);
            i3 = i4;
        }
        eCFieldElementArr[i] = invert;
    }

    public static ECPoint referenceMultiply(ECPoint eCPoint, BigInteger bigInteger) {
        BigInteger abs = bigInteger.abs();
        ECPoint infinity = eCPoint.getCurve().getInfinity();
        int bitLength = abs.bitLength();
        if (bitLength > 0) {
            if (abs.testBit(0)) {
                infinity = eCPoint;
            }
            for (int i = 1; i < bitLength; i++) {
                eCPoint = eCPoint.twice();
                if (abs.testBit(i)) {
                    infinity = infinity.add(eCPoint);
                }
            }
        }
        return bigInteger.signum() < 0 ? infinity.negate() : infinity;
    }

    public static ECPoint shamirsTrick(ECPoint eCPoint, BigInteger bigInteger, ECPoint eCPoint2, BigInteger bigInteger2) {
        return implCheckResult(implShamirsTrickJsf(eCPoint, bigInteger, importPoint(eCPoint.getCurve(), eCPoint2), bigInteger2));
    }

    public static ECPoint sumOfMultiplies(ECPoint[] eCPointArr, BigInteger[] bigIntegerArr) {
        if (!(eCPointArr == null || bigIntegerArr == null || eCPointArr.length != bigIntegerArr.length)) {
            int i = 1;
            if (eCPointArr.length >= 1) {
                int length = eCPointArr.length;
                if (length == 1) {
                    return eCPointArr[0].multiply(bigIntegerArr[0]);
                }
                if (length == 2) {
                    return sumOfTwoMultiplies(eCPointArr[0], bigIntegerArr[0], eCPointArr[1], bigIntegerArr[1]);
                }
                ECPoint eCPoint = eCPointArr[0];
                ECCurve curve = eCPoint.getCurve();
                ECPoint[] eCPointArr2 = new ECPoint[length];
                eCPointArr2[0] = eCPoint;
                while (i < length) {
                    eCPointArr2[i] = importPoint(curve, eCPointArr[i]);
                    i++;
                }
                ECEndomorphism endomorphism = curve.getEndomorphism();
                return endomorphism instanceof GLVEndomorphism ? implCheckResult(implSumOfMultipliesGLV(eCPointArr2, bigIntegerArr, (GLVEndomorphism) endomorphism)) : implCheckResult(implSumOfMultiplies(eCPointArr2, bigIntegerArr));
            }
        }
        throw new IllegalArgumentException("point and scalar arrays should be non-null, and of equal, non-zero, length");
    }

    public static ECPoint sumOfTwoMultiplies(ECPoint eCPoint, BigInteger bigInteger, ECPoint eCPoint2, BigInteger bigInteger2) {
        ECCurve curve = eCPoint.getCurve();
        eCPoint2 = importPoint(curve, eCPoint2);
        if ((curve instanceof AbstractF2m) && ((AbstractF2m) curve).isKoblitz()) {
            eCPoint = eCPoint.multiply(bigInteger).add(eCPoint2.multiply(bigInteger2));
        } else {
            ECEndomorphism endomorphism = curve.getEndomorphism();
            if (endomorphism instanceof GLVEndomorphism) {
                eCPoint = implSumOfMultipliesGLV(new ECPoint[]{eCPoint, eCPoint2}, new BigInteger[]{bigInteger, bigInteger2}, (GLVEndomorphism) endomorphism);
            } else {
                eCPoint = implShamirsTrickWNaf(eCPoint, bigInteger, eCPoint2, bigInteger2);
            }
        }
        return implCheckResult(eCPoint);
    }

    public static ECPoint validatePoint(ECPoint eCPoint) {
        if (eCPoint.isValid()) {
            return eCPoint;
        }
        throw new IllegalStateException("Invalid point");
    }
}
