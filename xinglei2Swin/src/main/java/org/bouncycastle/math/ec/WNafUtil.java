package org.bouncycastle.math.ec;

import com.slzhibo.library.utils.ConstantUtils;
import java.math.BigInteger;

public abstract class WNafUtil {
    private static final int[] DEFAULT_WINDOW_SIZE_CUTOFFS = new int[]{13, 41, 121, 337, 897, ConstantUtils.BIG_ANIM_PROP_TYPE};
    private static final byte[] EMPTY_BYTES = new byte[0];
    private static final int[] EMPTY_INTS = new int[0];
    private static final ECPoint[] EMPTY_POINTS = new ECPoint[0];
    private static final int MAX_WIDTH = 16;
    public static final String PRECOMP_NAME = "bc_wnaf";

    public static void configureBasepoint(ECPoint eCPoint) {
        ECCurve curve = eCPoint.getCurve();
        if (curve != null) {
            BigInteger order = curve.getOrder();
            final int min = Math.min(16, getWindowSize(order == null ? curve.getFieldSize() + 1 : order.bitLength()) + 3);
            curve.precompute(eCPoint, PRECOMP_NAME, new PreCompCallback() {
                public PreCompInfo precompute(PreCompInfo preCompInfo) {
                    WNafPreCompInfo wNafPreCompInfo = preCompInfo instanceof WNafPreCompInfo ? (WNafPreCompInfo) preCompInfo : null;
                    if (wNafPreCompInfo == null || wNafPreCompInfo.getConfWidth() != min) {
                        PreCompInfo wNafPreCompInfo2 = new WNafPreCompInfo();
                        wNafPreCompInfo2.setPromotionCountdown(0);
                        wNafPreCompInfo2.setConfWidth(min);
                        if (wNafPreCompInfo != null) {
                            wNafPreCompInfo2.setPreComp(wNafPreCompInfo.getPreComp());
                            wNafPreCompInfo2.setPreCompNeg(wNafPreCompInfo.getPreCompNeg());
                            wNafPreCompInfo2.setTwice(wNafPreCompInfo.getTwice());
                            wNafPreCompInfo2.setWidth(wNafPreCompInfo.getWidth());
                        }
                        return wNafPreCompInfo2;
                    }
                    wNafPreCompInfo.setPromotionCountdown(0);
                    return wNafPreCompInfo;
                }
            });
        }
    }

    public static int[] generateCompactNaf(BigInteger bigInteger) {
        if ((bigInteger.bitLength() >>> 16) != 0) {
            throw new IllegalArgumentException("'k' must have bitlength < 2^16");
        } else if (bigInteger.signum() == 0) {
            return EMPTY_INTS;
        } else {
            BigInteger add = bigInteger.shiftLeft(1).add(bigInteger);
            int bitLength = add.bitLength();
            int[] iArr = new int[(bitLength >> 1)];
            add = add.xor(bigInteger);
            bitLength--;
            int i = 1;
            int i2 = 0;
            int i3 = 0;
            while (i < bitLength) {
                if (add.testBit(i)) {
                    int i4 = i2 + 1;
                    iArr[i2] = i3 | ((bigInteger.testBit(i) ? -1 : 1) << 16);
                    i++;
                    i2 = i4;
                    i3 = 1;
                } else {
                    i3++;
                }
                i++;
            }
            int i5 = i2 + 1;
            iArr[i2] = 65536 | i3;
            if (iArr.length > i5) {
                iArr = trim(iArr, i5);
            }
            return iArr;
        }
    }

    public static int[] generateCompactWindowNaf(int i, BigInteger bigInteger) {
        if (i == 2) {
            return generateCompactNaf(bigInteger);
        }
        if (i < 2 || i > 16) {
            throw new IllegalArgumentException("'width' must be in the range [2, 16]");
        } else if ((bigInteger.bitLength() >>> 16) != 0) {
            throw new IllegalArgumentException("'k' must have bitlength < 2^16");
        } else if (bigInteger.signum() == 0) {
            return EMPTY_INTS;
        } else {
            int[] iArr = new int[((bigInteger.bitLength() / i) + 1)];
            int i2 = 1 << i;
            int i3 = i2 - 1;
            int i4 = i2 >>> 1;
            BigInteger bigInteger2 = bigInteger;
            int i5 = 0;
            int i6 = 0;
            boolean z = false;
            while (i5 <= bigInteger2.bitLength()) {
                if (bigInteger2.testBit(i5) == z) {
                    i5++;
                } else {
                    bigInteger2 = bigInteger2.shiftRight(i5);
                    int intValue = bigInteger2.intValue() & i3;
                    if (z) {
                        intValue++;
                    }
                    z = (intValue & i4) != 0;
                    if (z) {
                        intValue -= i2;
                    }
                    if (i6 > 0) {
                        i5--;
                    }
                    int i7 = i6 + 1;
                    iArr[i6] = i5 | (intValue << 16);
                    i5 = i;
                    i6 = i7;
                }
            }
            if (iArr.length > i6) {
                iArr = trim(iArr, i6);
            }
            return iArr;
        }
    }

    public static byte[] generateJSF(BigInteger bigInteger, BigInteger bigInteger2) {
        byte[] bArr = new byte[(Math.max(bigInteger.bitLength(), bigInteger2.bitLength()) + 1)];
        BigInteger bigInteger3 = bigInteger;
        BigInteger bigInteger4 = bigInteger2;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            if ((i | i2) == 0 && bigInteger3.bitLength() <= i3) {
                if (bigInteger4.bitLength() <= i3) {
                    break;
                }
            }
            int intValue = ((bigInteger3.intValue() >>> i3) + i) & 7;
            int intValue2 = ((bigInteger4.intValue() >>> i3) + i2) & 7;
            int i5 = intValue & 1;
            if (i5 != 0) {
                i5 -= intValue & 2;
                if (intValue + i5 == 4 && (intValue2 & 3) == 2) {
                    i5 = -i5;
                }
            }
            int i6 = intValue2 & 1;
            if (i6 != 0) {
                i6 -= intValue2 & 2;
                if (intValue2 + i6 == 4 && (intValue & 3) == 2) {
                    i6 = -i6;
                }
            }
            if ((i << 1) == i5 + 1) {
                i ^= 1;
            }
            if ((i2 << 1) == i6 + 1) {
                i2 ^= 1;
            }
            i3++;
            if (i3 == 30) {
                bigInteger3 = bigInteger3.shiftRight(30);
                bigInteger4 = bigInteger4.shiftRight(30);
                i3 = 0;
            }
            intValue = i4 + 1;
            bArr[i4] = (byte) ((i5 << 4) | (i6 & 15));
            i4 = intValue;
        }
        return bArr.length > i4 ? trim(bArr, i4) : bArr;
    }

    public static byte[] generateNaf(BigInteger bigInteger) {
        if (bigInteger.signum() == 0) {
            return EMPTY_BYTES;
        }
        BigInteger add = bigInteger.shiftLeft(1).add(bigInteger);
        int bitLength = add.bitLength() - 1;
        byte[] bArr = new byte[bitLength];
        add = add.xor(bigInteger);
        int i = 1;
        while (i < bitLength) {
            if (add.testBit(i)) {
                bArr[i - 1] = (byte) (bigInteger.testBit(i) ? -1 : 1);
                i++;
            }
            i++;
        }
        bArr[bitLength - 1] = (byte) 1;
        return bArr;
    }

    public static byte[] generateWindowNaf(int i, BigInteger bigInteger) {
        if (i == 2) {
            return generateNaf(bigInteger);
        }
        if (i < 2 || i > 8) {
            throw new IllegalArgumentException("'width' must be in the range [2, 8]");
        } else if (bigInteger.signum() == 0) {
            return EMPTY_BYTES;
        } else {
            byte[] bArr = new byte[(bigInteger.bitLength() + 1)];
            int i2 = 1 << i;
            int i3 = i2 - 1;
            int i4 = i2 >>> 1;
            BigInteger bigInteger2 = bigInteger;
            int i5 = 0;
            int i6 = 0;
            boolean z = false;
            while (i5 <= bigInteger2.bitLength()) {
                if (bigInteger2.testBit(i5) == z) {
                    i5++;
                } else {
                    bigInteger2 = bigInteger2.shiftRight(i5);
                    int intValue = bigInteger2.intValue() & i3;
                    if (z) {
                        intValue++;
                    }
                    z = (intValue & i4) != 0;
                    if (z) {
                        intValue -= i2;
                    }
                    if (i6 > 0) {
                        i5--;
                    }
                    i6 += i5;
                    i5 = i6 + 1;
                    bArr[i6] = (byte) intValue;
                    i6 = i5;
                    i5 = i;
                }
            }
            if (bArr.length > i6) {
                bArr = trim(bArr, i6);
            }
            return bArr;
        }
    }

    public static int getNafWeight(BigInteger bigInteger) {
        return bigInteger.signum() == 0 ? 0 : bigInteger.shiftLeft(1).add(bigInteger).xor(bigInteger).bitCount();
    }

    public static WNafPreCompInfo getWNafPreCompInfo(ECPoint eCPoint) {
        return getWNafPreCompInfo(eCPoint.getCurve().getPreCompInfo(eCPoint, PRECOMP_NAME));
    }

    public static WNafPreCompInfo getWNafPreCompInfo(PreCompInfo preCompInfo) {
        return preCompInfo instanceof WNafPreCompInfo ? (WNafPreCompInfo) preCompInfo : null;
    }

    public static int getWindowSize(int i) {
        return getWindowSize(i, DEFAULT_WINDOW_SIZE_CUTOFFS, 16);
    }

    public static int getWindowSize(int i, int i2) {
        return getWindowSize(i, DEFAULT_WINDOW_SIZE_CUTOFFS, i2);
    }

    public static int getWindowSize(int i, int[] iArr) {
        return getWindowSize(i, iArr, 16);
    }

    public static int getWindowSize(int i, int[] iArr, int i2) {
        int i3 = 0;
        while (i3 < iArr.length) {
            if (i < iArr[i3]) {
                break;
            }
            i3++;
        }
        return Math.max(2, Math.min(i2, i3 + 2));
    }

    public static WNafPreCompInfo precompute(final ECPoint eCPoint, final int i, final boolean z) {
        final ECCurve curve = eCPoint.getCurve();
        return (WNafPreCompInfo) curve.precompute(eCPoint, PRECOMP_NAME, new PreCompCallback() {
            private boolean checkExisting(WNafPreCompInfo wNafPreCompInfo, int i, int i2, boolean z) {
                return wNafPreCompInfo != null && wNafPreCompInfo.getWidth() >= Math.max(wNafPreCompInfo.getConfWidth(), i) && checkTable(wNafPreCompInfo.getPreComp(), i2) && (!z || checkTable(wNafPreCompInfo.getPreCompNeg(), i2));
            }

            private boolean checkTable(ECPoint[] eCPointArr, int i) {
                return eCPointArr != null && eCPointArr.length >= i;
            }

            public PreCompInfo precompute(PreCompInfo preCompInfo) {
                ECFieldElement eCFieldElement = null;
                WNafPreCompInfo wNafPreCompInfo = preCompInfo instanceof WNafPreCompInfo ? (WNafPreCompInfo) preCompInfo : null;
                int max = Math.max(2, Math.min(16, i));
                if (checkExisting(wNafPreCompInfo, max, 1 << (max - 2), z)) {
                    wNafPreCompInfo.decrementPromotionCountdown();
                    return wNafPreCompInfo;
                }
                ECPoint[] preComp;
                ECPoint[] preCompNeg;
                ECPoint twice;
                int i;
                PreCompInfo wNafPreCompInfo2 = new WNafPreCompInfo();
                if (wNafPreCompInfo != null) {
                    wNafPreCompInfo2.setPromotionCountdown(wNafPreCompInfo.decrementPromotionCountdown());
                    wNafPreCompInfo2.setConfWidth(wNafPreCompInfo.getConfWidth());
                    preComp = wNafPreCompInfo.getPreComp();
                    preCompNeg = wNafPreCompInfo.getPreCompNeg();
                    twice = wNafPreCompInfo.getTwice();
                } else {
                    twice = null;
                    preComp = twice;
                    preCompNeg = preComp;
                }
                max = Math.min(16, Math.max(wNafPreCompInfo2.getConfWidth(), max));
                int i2 = 1 << (max - 2);
                int i3 = 0;
                if (preComp == null) {
                    preComp = WNafUtil.EMPTY_POINTS;
                    i = 0;
                } else {
                    i = preComp.length;
                }
                if (i < i2) {
                    preComp = WNafUtil.resizeTable(preComp, i2);
                    if (i2 == 1) {
                        preComp[0] = eCPoint.normalize();
                    } else {
                        int i4;
                        if (i == 0) {
                            preComp[0] = eCPoint;
                            i4 = 1;
                        } else {
                            i4 = i;
                        }
                        if (i2 == 2) {
                            preComp[1] = eCPoint.threeTimes();
                        } else {
                            int coordinateSystem;
                            ECPoint createPoint;
                            ECPoint eCPoint = preComp[i4 - 1];
                            if (twice == null) {
                                twice = preComp[0].twice();
                                if (!twice.isInfinity() && ECAlgorithms.isFpCurve(curve) && curve.getFieldSize() >= 64) {
                                    coordinateSystem = curve.getCoordinateSystem();
                                    if (coordinateSystem == 2 || coordinateSystem == 3 || coordinateSystem == 4) {
                                        eCFieldElement = twice.getZCoord(0);
                                        createPoint = curve.createPoint(twice.getXCoord().toBigInteger(), twice.getYCoord().toBigInteger());
                                        ECFieldElement square = eCFieldElement.square();
                                        eCPoint = eCPoint.scaleX(square).scaleY(square.multiply(eCFieldElement));
                                        if (i == 0) {
                                            preComp[0] = eCPoint;
                                        }
                                        while (i4 < i2) {
                                            coordinateSystem = i4 + 1;
                                            eCPoint = eCPoint.add(createPoint);
                                            preComp[i4] = eCPoint;
                                            i4 = coordinateSystem;
                                        }
                                    }
                                }
                            }
                            createPoint = twice;
                            while (i4 < i2) {
                                coordinateSystem = i4 + 1;
                                eCPoint = eCPoint.add(createPoint);
                                preComp[i4] = eCPoint;
                                i4 = coordinateSystem;
                            }
                        }
                        curve.normalizeAll(preComp, i, i2 - i, eCFieldElement);
                    }
                }
                if (z) {
                    ECPoint[] eCPointArr;
                    if (preCompNeg == null) {
                        eCPointArr = new ECPoint[i2];
                    } else {
                        i3 = preCompNeg.length;
                        if (i3 < i2) {
                            eCPointArr = WNafUtil.resizeTable(preCompNeg, i2);
                        }
                        while (i3 < i2) {
                            preCompNeg[i3] = preComp[i3].negate();
                            i3++;
                        }
                    }
                    preCompNeg = eCPointArr;
                    while (i3 < i2) {
                        preCompNeg[i3] = preComp[i3].negate();
                        i3++;
                    }
                }
                wNafPreCompInfo2.setPreComp(preComp);
                wNafPreCompInfo2.setPreCompNeg(preCompNeg);
                wNafPreCompInfo2.setTwice(twice);
                wNafPreCompInfo2.setWidth(max);
                return wNafPreCompInfo2;
            }
        });
    }

    public static WNafPreCompInfo precomputeWithPointMap(ECPoint eCPoint, final ECPointMap eCPointMap, final WNafPreCompInfo wNafPreCompInfo, final boolean z) {
        return (WNafPreCompInfo) eCPoint.getCurve().precompute(eCPoint, PRECOMP_NAME, new PreCompCallback() {
            private boolean checkExisting(WNafPreCompInfo wNafPreCompInfo, int i, int i2, boolean z) {
                return wNafPreCompInfo != null && wNafPreCompInfo.getWidth() >= i && checkTable(wNafPreCompInfo.getPreComp(), i2) && (!z || checkTable(wNafPreCompInfo.getPreCompNeg(), i2));
            }

            private boolean checkTable(ECPoint[] eCPointArr, int i) {
                return eCPointArr != null && eCPointArr.length >= i;
            }

            public PreCompInfo precompute(PreCompInfo preCompInfo) {
                preCompInfo = preCompInfo instanceof WNafPreCompInfo ? (WNafPreCompInfo) preCompInfo : null;
                int width = wNafPreCompInfo.getWidth();
                if (checkExisting(preCompInfo, width, wNafPreCompInfo.getPreComp().length, z)) {
                    preCompInfo.decrementPromotionCountdown();
                    return preCompInfo;
                }
                preCompInfo = new WNafPreCompInfo();
                preCompInfo.setPromotionCountdown(wNafPreCompInfo.getPromotionCountdown());
                ECPoint twice = wNafPreCompInfo.getTwice();
                if (twice != null) {
                    preCompInfo.setTwice(eCPointMap.map(twice));
                }
                ECPoint[] preComp = wNafPreCompInfo.getPreComp();
                ECPoint[] eCPointArr = new ECPoint[preComp.length];
                for (int i = 0; i < preComp.length; i++) {
                    eCPointArr[i] = eCPointMap.map(preComp[i]);
                }
                preCompInfo.setPreComp(eCPointArr);
                preCompInfo.setWidth(width);
                if (z) {
                    ECPoint[] eCPointArr2 = new ECPoint[eCPointArr.length];
                    for (int i2 = 0; i2 < eCPointArr2.length; i2++) {
                        eCPointArr2[i2] = eCPointArr[i2].negate();
                    }
                    preCompInfo.setPreCompNeg(eCPointArr2);
                }
                return preCompInfo;
            }
        });
    }

    private static ECPoint[] resizeTable(ECPoint[] eCPointArr, int i) {
        Object obj = new ECPoint[i];
        System.arraycopy(eCPointArr, 0, obj, 0, eCPointArr.length);
        return obj;
    }

    private static byte[] trim(byte[] bArr, int i) {
        Object obj = new byte[i];
        System.arraycopy(bArr, 0, obj, 0, obj.length);
        return obj;
    }

    private static int[] trim(int[] iArr, int i) {
        Object obj = new int[i];
        System.arraycopy(iArr, 0, obj, 0, obj.length);
        return obj;
    }
}
