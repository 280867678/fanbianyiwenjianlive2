package org.bouncycastle.math.ec;

import java.math.BigInteger;
import org.bouncycastle.math.ec.ECPoint.AbstractFp;

public class ECPoint$Fp extends AbstractFp {
    ECPoint$Fp(ECCurve eCCurve, ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2) {
        super(eCCurve, eCFieldElement, eCFieldElement2);
    }

    ECPoint$Fp(ECCurve eCCurve, ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2, ECFieldElement[] eCFieldElementArr) {
        super(eCCurve, eCFieldElement, eCFieldElement2, eCFieldElementArr);
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public org.bouncycastle.math.ec.ECPoint add(org.bouncycastle.math.ec.ECPoint r17) {
        /*
        r16 = this;
        r0 = r16;
        r1 = r17;
        r2 = r16.isInfinity();
        if (r2 == 0) goto L_0x000b;
    L_0x000a:
        return r1;
    L_0x000b:
        r2 = r17.isInfinity();
        if (r2 == 0) goto L_0x0012;
    L_0x0011:
        return r0;
    L_0x0012:
        if (r0 != r1) goto L_0x0019;
    L_0x0014:
        r1 = r16.twice();
        return r1;
    L_0x0019:
        r2 = r16.getCurve();
        r3 = r2.getCoordinateSystem();
        r4 = r0.x;
        r5 = r0.y;
        r6 = r1.x;
        r7 = r1.y;
        if (r3 == 0) goto L_0x01d0;
    L_0x002b:
        r8 = 1;
        r9 = 0;
        if (r3 == r8) goto L_0x013e;
    L_0x002f:
        r10 = 4;
        r11 = 2;
        if (r3 == r11) goto L_0x003e;
    L_0x0033:
        if (r3 != r10) goto L_0x0036;
    L_0x0035:
        goto L_0x003e;
    L_0x0036:
        r1 = new java.lang.IllegalStateException;
        r2 = "unsupported coordinate system";
        r1.<init>(r2);
        throw r1;
    L_0x003e:
        r12 = r0.zs;
        r12 = r12[r9];
        r1 = r1.zs;
        r1 = r1[r9];
        r13 = r12.isOne();
        if (r13 != 0) goto L_0x00a4;
    L_0x004c:
        r15 = r12.equals(r1);
        if (r15 == 0) goto L_0x00a4;
    L_0x0052:
        r1 = r4.subtract(r6);
        r7 = r5.subtract(r7);
        r13 = r1.isZero();
        if (r13 == 0) goto L_0x0070;
    L_0x0060:
        r1 = r7.isZero();
        if (r1 == 0) goto L_0x006b;
    L_0x0066:
        r1 = r16.twice();
        return r1;
    L_0x006b:
        r1 = r2.getInfinity();
        return r1;
    L_0x0070:
        r13 = r1.square();
        r4 = r4.multiply(r13);
        r6 = r6.multiply(r13);
        r13 = r4.subtract(r6);
        r5 = r13.multiply(r5);
        r13 = r7.square();
        r13 = r13.subtract(r4);
        r6 = r13.subtract(r6);
        r4 = r4.subtract(r6);
        r4 = r4.multiply(r7);
        r4 = r4.subtract(r5);
        r1 = r1.multiply(r12);
        r9 = r6;
    L_0x00a1:
        r14 = 0;
        goto L_0x0122;
    L_0x00a4:
        if (r13 == 0) goto L_0x00a7;
    L_0x00a6:
        goto L_0x00b7;
    L_0x00a7:
        r15 = r12.square();
        r6 = r15.multiply(r6);
        r15 = r15.multiply(r12);
        r7 = r15.multiply(r7);
    L_0x00b7:
        r15 = r1.isOne();
        if (r15 == 0) goto L_0x00be;
    L_0x00bd:
        goto L_0x00ce;
    L_0x00be:
        r14 = r1.square();
        r4 = r14.multiply(r4);
        r14 = r14.multiply(r1);
        r5 = r14.multiply(r5);
    L_0x00ce:
        r6 = r4.subtract(r6);
        r7 = r5.subtract(r7);
        r14 = r6.isZero();
        if (r14 == 0) goto L_0x00ec;
    L_0x00dc:
        r1 = r7.isZero();
        if (r1 == 0) goto L_0x00e7;
    L_0x00e2:
        r1 = r16.twice();
        return r1;
    L_0x00e7:
        r1 = r2.getInfinity();
        return r1;
    L_0x00ec:
        r14 = r6.square();
        r8 = r14.multiply(r6);
        r4 = r14.multiply(r4);
        r9 = r7.square();
        r9 = r9.add(r8);
        r11 = r0.two(r4);
        r9 = r9.subtract(r11);
        r4 = r4.subtract(r9);
        r4 = r4.multiplyMinusProduct(r7, r8, r5);
        if (r13 != 0) goto L_0x0117;
    L_0x0112:
        r5 = r6.multiply(r12);
        goto L_0x0118;
    L_0x0117:
        r5 = r6;
    L_0x0118:
        if (r15 != 0) goto L_0x011f;
    L_0x011a:
        r1 = r5.multiply(r1);
        goto L_0x0120;
    L_0x011f:
        r1 = r5;
    L_0x0120:
        if (r1 != r6) goto L_0x00a1;
    L_0x0122:
        if (r3 != r10) goto L_0x0132;
    L_0x0124:
        r3 = r0.calculateJacobianModifiedW(r1, r14);
        r5 = 2;
        r5 = new org.bouncycastle.math.ec.ECFieldElement[r5];
        r8 = 0;
        r5[r8] = r1;
        r6 = 1;
        r5[r6] = r3;
        goto L_0x0138;
    L_0x0132:
        r6 = 1;
        r8 = 0;
        r5 = new org.bouncycastle.math.ec.ECFieldElement[r6];
        r5[r8] = r1;
    L_0x0138:
        r1 = new org.bouncycastle.math.ec.ECPoint$Fp;
        r1.<init>(r2, r9, r4, r5);
        return r1;
    L_0x013e:
        r8 = 0;
        r3 = r0.zs;
        r3 = r3[r8];
        r1 = r1.zs;
        r1 = r1[r8];
        r8 = r3.isOne();
        r9 = r1.isOne();
        if (r8 == 0) goto L_0x0152;
    L_0x0151:
        goto L_0x0156;
    L_0x0152:
        r7 = r7.multiply(r3);
    L_0x0156:
        if (r9 == 0) goto L_0x0159;
    L_0x0158:
        goto L_0x015d;
    L_0x0159:
        r5 = r5.multiply(r1);
    L_0x015d:
        r7 = r7.subtract(r5);
        if (r8 == 0) goto L_0x0164;
    L_0x0163:
        goto L_0x0168;
    L_0x0164:
        r6 = r6.multiply(r3);
    L_0x0168:
        if (r9 == 0) goto L_0x016b;
    L_0x016a:
        goto L_0x016f;
    L_0x016b:
        r4 = r4.multiply(r1);
    L_0x016f:
        r6 = r6.subtract(r4);
        r10 = r6.isZero();
        if (r10 == 0) goto L_0x0189;
    L_0x0179:
        r1 = r7.isZero();
        if (r1 == 0) goto L_0x0184;
    L_0x017f:
        r1 = r16.twice();
        return r1;
    L_0x0184:
        r1 = r2.getInfinity();
        return r1;
    L_0x0189:
        if (r8 == 0) goto L_0x018d;
    L_0x018b:
        r3 = r1;
        goto L_0x0194;
    L_0x018d:
        if (r9 == 0) goto L_0x0190;
    L_0x018f:
        goto L_0x0194;
    L_0x0190:
        r3 = r3.multiply(r1);
    L_0x0194:
        r1 = r6.square();
        r8 = r1.multiply(r6);
        r1 = r1.multiply(r4);
        r4 = r7.square();
        r4 = r4.multiply(r3);
        r4 = r4.subtract(r8);
        r9 = r0.two(r1);
        r4 = r4.subtract(r9);
        r6 = r6.multiply(r4);
        r1 = r1.subtract(r4);
        r1 = r1.multiplyMinusProduct(r7, r5, r8);
        r3 = r8.multiply(r3);
        r4 = new org.bouncycastle.math.ec.ECPoint$Fp;
        r5 = 1;
        r5 = new org.bouncycastle.math.ec.ECFieldElement[r5];
        r7 = 0;
        r5[r7] = r3;
        r4.<init>(r2, r6, r1, r5);
        return r4;
    L_0x01d0:
        r1 = r6.subtract(r4);
        r3 = r7.subtract(r5);
        r7 = r1.isZero();
        if (r7 == 0) goto L_0x01ee;
    L_0x01de:
        r1 = r3.isZero();
        if (r1 == 0) goto L_0x01e9;
    L_0x01e4:
        r1 = r16.twice();
        return r1;
    L_0x01e9:
        r1 = r2.getInfinity();
        return r1;
    L_0x01ee:
        r1 = r3.divide(r1);
        r3 = r1.square();
        r3 = r3.subtract(r4);
        r3 = r3.subtract(r6);
        r4 = r4.subtract(r3);
        r1 = r1.multiply(r4);
        r1 = r1.subtract(r5);
        r4 = new org.bouncycastle.math.ec.ECPoint$Fp;
        r4.<init>(r2, r3, r1);
        return r4;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECPoint$Fp.add(org.bouncycastle.math.ec.ECPoint):org.bouncycastle.math.ec.ECPoint");
    }

    protected ECFieldElement calculateJacobianModifiedW(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2) {
        ECFieldElement a = getCurve().getA();
        if (!a.isZero()) {
            if (!eCFieldElement.isOne()) {
                if (eCFieldElement2 == null) {
                    eCFieldElement2 = eCFieldElement.square();
                }
                eCFieldElement = eCFieldElement2.square();
                eCFieldElement2 = a.negate();
                return eCFieldElement2.bitLength() < a.bitLength() ? eCFieldElement.multiply(eCFieldElement2).negate() : eCFieldElement.multiply(a);
            }
        }
        return a;
    }

    protected ECPoint detach() {
        return new ECPoint$Fp(null, getAffineXCoord(), getAffineYCoord());
    }

    protected ECFieldElement doubleProductFromSquares(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2, ECFieldElement eCFieldElement3, ECFieldElement eCFieldElement4) {
        return eCFieldElement.add(eCFieldElement2).square().subtract(eCFieldElement3).subtract(eCFieldElement4);
    }

    protected ECFieldElement eight(ECFieldElement eCFieldElement) {
        return four(two(eCFieldElement));
    }

    protected ECFieldElement four(ECFieldElement eCFieldElement) {
        return two(two(eCFieldElement));
    }

    protected ECFieldElement getJacobianModifiedW() {
        ECFieldElement[] eCFieldElementArr = this.zs;
        ECFieldElement eCFieldElement = eCFieldElementArr[1];
        if (eCFieldElement != null) {
            return eCFieldElement;
        }
        eCFieldElement = calculateJacobianModifiedW(eCFieldElementArr[0], null);
        eCFieldElementArr[1] = eCFieldElement;
        return eCFieldElement;
    }

    public ECFieldElement getZCoord(int i) {
        return (i == 1 && 4 == getCurveCoordinateSystem()) ? getJacobianModifiedW() : super.getZCoord(i);
    }

    public ECPoint negate() {
        if (isInfinity()) {
            return this;
        }
        ECCurve curve = getCurve();
        return curve.getCoordinateSystem() != 0 ? new ECPoint$Fp(curve, this.x, this.y.negate(), this.zs) : new ECPoint$Fp(curve, this.x, this.y.negate());
    }

    protected ECFieldElement three(ECFieldElement eCFieldElement) {
        return two(eCFieldElement).add(eCFieldElement);
    }

    public ECPoint threeTimes() {
        if (isInfinity()) {
            return this;
        }
        ECFieldElement eCFieldElement = this.y;
        if (eCFieldElement.isZero()) {
            return this;
        }
        ECCurve curve = getCurve();
        int coordinateSystem = curve.getCoordinateSystem();
        if (coordinateSystem != 0) {
            return coordinateSystem != 4 ? twice().add(this) : twiceJacobianModified(false).add(this);
        } else {
            ECFieldElement eCFieldElement2 = this.x;
            ECFieldElement two = two(eCFieldElement);
            ECFieldElement square = two.square();
            ECFieldElement add = three(eCFieldElement2.square()).add(getCurve().getA());
            ECFieldElement subtract = three(eCFieldElement2).multiply(square).subtract(add.square());
            if (subtract.isZero()) {
                return getCurve().getInfinity();
            }
            two = subtract.multiply(two).invert();
            add = subtract.multiply(two).multiply(add);
            two = square.square().multiply(two).subtract(add);
            square = two.subtract(add).multiply(add.add(two)).add(eCFieldElement2);
            return new ECPoint$Fp(curve, square, eCFieldElement2.subtract(square).multiply(two).subtract(eCFieldElement));
        }
    }

    public ECPoint timesPow2(int i) {
        ECPoint eCPoint = this;
        int i2 = i;
        if (i2 >= 0) {
            if (i2 != 0) {
                if (!isInfinity()) {
                    if (i2 == 1) {
                        return twice();
                    }
                    ECCurve curve = getCurve();
                    ECFieldElement eCFieldElement = eCPoint.y;
                    if (eCFieldElement.isZero()) {
                        return curve.getInfinity();
                    }
                    int coordinateSystem = curve.getCoordinateSystem();
                    ECFieldElement a = curve.getA();
                    ECFieldElement eCFieldElement2 = eCPoint.x;
                    ECFieldElement[] eCFieldElementArr = eCPoint.zs;
                    ECFieldElement fromBigInteger = eCFieldElementArr.length < 1 ? curve.fromBigInteger(ECConstants.ONE) : eCFieldElementArr[0];
                    String str = "unsupported coordinate system";
                    if (!(fromBigInteger.isOne() || coordinateSystem == 0)) {
                        if (coordinateSystem == 1) {
                            a = fromBigInteger.square();
                            eCFieldElement2 = eCFieldElement2.multiply(fromBigInteger);
                            eCFieldElement = eCFieldElement.multiply(a);
                        } else if (coordinateSystem == 2) {
                            a = null;
                        } else if (coordinateSystem == 4) {
                            a = getJacobianModifiedW();
                        } else {
                            throw new IllegalStateException(str);
                        }
                        a = calculateJacobianModifiedW(fromBigInteger, a);
                    }
                    ECFieldElement eCFieldElement3 = a;
                    a = eCFieldElement;
                    int i3 = 0;
                    while (i3 < i2) {
                        if (a.isZero()) {
                            return curve.getInfinity();
                        }
                        ECFieldElement three = three(eCFieldElement2.square());
                        ECFieldElement two = two(a);
                        a = two.multiply(a);
                        eCFieldElement2 = two(eCFieldElement2.multiply(a));
                        a = two(a.square());
                        if (!eCFieldElement3.isZero()) {
                            three = three.add(eCFieldElement3);
                            eCFieldElement3 = two(a.multiply(eCFieldElement3));
                        }
                        ECFieldElement subtract = three.square().subtract(two(eCFieldElement2));
                        a = three.multiply(eCFieldElement2.subtract(subtract)).subtract(a);
                        fromBigInteger = fromBigInteger.isOne() ? two : two.multiply(fromBigInteger);
                        i3++;
                        eCFieldElement2 = subtract;
                    }
                    if (coordinateSystem == 0) {
                        ECFieldElement invert = fromBigInteger.invert();
                        ECFieldElement square = invert.square();
                        return new ECPoint$Fp(curve, eCFieldElement2.multiply(square), a.multiply(square.multiply(invert)));
                    } else if (coordinateSystem == 1) {
                        return new ECPoint$Fp(curve, eCFieldElement2.multiply(fromBigInteger), a, new ECFieldElement[]{fromBigInteger.multiply(fromBigInteger.square())});
                    } else if (coordinateSystem == 2) {
                        return new ECPoint$Fp(curve, eCFieldElement2, a, new ECFieldElement[]{fromBigInteger});
                    } else if (coordinateSystem == 4) {
                        return new ECPoint$Fp(curve, eCFieldElement2, a, new ECFieldElement[]{fromBigInteger, eCFieldElement3});
                    } else {
                        throw new IllegalStateException(str);
                    }
                }
            }
            return eCPoint;
        }
        throw new IllegalArgumentException("'e' cannot be negative");
    }

    public ECPoint twice() {
        if (isInfinity()) {
            return this;
        }
        ECCurve curve = getCurve();
        ECFieldElement eCFieldElement = this.y;
        if (eCFieldElement.isZero()) {
            return curve.getInfinity();
        }
        int coordinateSystem = curve.getCoordinateSystem();
        ECFieldElement eCFieldElement2 = this.x;
        ECFieldElement divide;
        if (coordinateSystem == 0) {
            divide = three(eCFieldElement2.square()).add(getCurve().getA()).divide(two(eCFieldElement));
            ECFieldElement subtract = divide.square().subtract(two(eCFieldElement2));
            return new ECPoint$Fp(curve, subtract, divide.multiply(eCFieldElement2.subtract(subtract)).subtract(eCFieldElement));
        } else if (coordinateSystem == 1) {
            divide = this.zs[0];
            r6 = divide.isOne();
            r7 = curve.getA();
            if (!(r7.isZero() || r6)) {
                r7 = r7.multiply(divide.square());
            }
            r7 = r7.add(three(eCFieldElement2.square()));
            divide = r6 ? eCFieldElement : eCFieldElement.multiply(divide);
            eCFieldElement = r6 ? eCFieldElement.square() : divide.multiply(eCFieldElement);
            eCFieldElement2 = four(eCFieldElement2.multiply(eCFieldElement));
            r8 = r7.square().subtract(two(eCFieldElement2));
            r9 = two(divide);
            r10 = r8.multiply(r9);
            eCFieldElement = two(eCFieldElement);
            eCFieldElement2 = eCFieldElement2.subtract(r8).multiply(r7).subtract(two(eCFieldElement.square()));
            eCFieldElement = r6 ? two(eCFieldElement) : r9.square();
            return new ECPoint$Fp(curve, r10, eCFieldElement2, new ECFieldElement[]{two(eCFieldElement).multiply(divide)});
        } else if (coordinateSystem == 2) {
            divide = this.zs[0];
            r6 = divide.isOne();
            r7 = eCFieldElement.square();
            r8 = r7.square();
            r9 = curve.getA();
            r10 = r9.negate();
            if (r10.toBigInteger().equals(BigInteger.valueOf(3))) {
                r9 = r6 ? divide : divide.square();
                r9 = three(eCFieldElement2.add(r9).multiply(eCFieldElement2.subtract(r9)));
                eCFieldElement2 = r7.multiply(eCFieldElement2);
            } else {
                ECFieldElement three = three(eCFieldElement2.square());
                if (!r6) {
                    if (r9.isZero()) {
                        r9 = three;
                    } else {
                        ECFieldElement square = divide.square().square();
                        r9 = r10.bitLength() < r9.bitLength() ? three.subtract(square.multiply(r10)) : square.multiply(r9);
                    }
                    eCFieldElement2 = eCFieldElement2.multiply(r7);
                }
                r9 = three.add(r9);
                eCFieldElement2 = eCFieldElement2.multiply(r7);
            }
            eCFieldElement2 = four(eCFieldElement2);
            r7 = r9.square().subtract(two(eCFieldElement2));
            eCFieldElement2 = eCFieldElement2.subtract(r7).multiply(r9).subtract(eight(r8));
            eCFieldElement = two(eCFieldElement);
            if (!r6) {
                eCFieldElement = eCFieldElement.multiply(divide);
            }
            return new ECPoint$Fp(curve, r7, eCFieldElement2, new ECFieldElement[]{eCFieldElement});
        } else if (coordinateSystem == 4) {
            return twiceJacobianModified(true);
        } else {
            throw new IllegalStateException("unsupported coordinate system");
        }
    }

    protected ECPoint$Fp twiceJacobianModified(boolean z) {
        ECFieldElement eCFieldElement = this.x;
        ECFieldElement eCFieldElement2 = this.y;
        ECFieldElement eCFieldElement3 = this.zs[0];
        ECFieldElement jacobianModifiedW = getJacobianModifiedW();
        ECFieldElement add = three(eCFieldElement.square()).add(jacobianModifiedW);
        ECFieldElement two = two(eCFieldElement2);
        eCFieldElement2 = two.multiply(eCFieldElement2);
        eCFieldElement = two(eCFieldElement.multiply(eCFieldElement2));
        ECFieldElement subtract = add.square().subtract(two(eCFieldElement));
        eCFieldElement2 = two(eCFieldElement2.square());
        eCFieldElement = add.multiply(eCFieldElement.subtract(subtract)).subtract(eCFieldElement2);
        ECFieldElement two2 = z ? two(eCFieldElement2.multiply(jacobianModifiedW)) : null;
        if (!eCFieldElement3.isOne()) {
            two = two.multiply(eCFieldElement3);
        }
        return new ECPoint$Fp(getCurve(), subtract, eCFieldElement, new ECFieldElement[]{two, two2});
    }

    public ECPoint twicePlus(ECPoint eCPoint) {
        if (this == eCPoint) {
            return threeTimes();
        }
        if (isInfinity()) {
            return eCPoint;
        }
        if (eCPoint.isInfinity()) {
            return twice();
        }
        ECFieldElement eCFieldElement = this.y;
        if (eCFieldElement.isZero()) {
            return eCPoint;
        }
        ECCurve curve = getCurve();
        int coordinateSystem = curve.getCoordinateSystem();
        if (coordinateSystem != 0) {
            return coordinateSystem != 4 ? twice().add(eCPoint) : twiceJacobianModified(false).add(eCPoint);
        } else {
            ECFieldElement eCFieldElement2 = this.x;
            ECFieldElement eCFieldElement3 = eCPoint.x;
            ECFieldElement eCFieldElement4 = eCPoint.y;
            ECFieldElement subtract = eCFieldElement3.subtract(eCFieldElement2);
            eCFieldElement4 = eCFieldElement4.subtract(eCFieldElement);
            if (subtract.isZero()) {
                return eCFieldElement4.isZero() ? threeTimes() : this;
            } else {
                ECFieldElement square = subtract.square();
                ECFieldElement subtract2 = square.multiply(two(eCFieldElement2).add(eCFieldElement3)).subtract(eCFieldElement4.square());
                if (subtract2.isZero()) {
                    return curve.getInfinity();
                }
                ECFieldElement invert = subtract2.multiply(subtract).invert();
                eCFieldElement4 = subtract2.multiply(invert).multiply(eCFieldElement4);
                subtract = two(eCFieldElement).multiply(square).multiply(subtract).multiply(invert).subtract(eCFieldElement4);
                eCFieldElement4 = subtract.subtract(eCFieldElement4).multiply(eCFieldElement4.add(subtract)).add(eCFieldElement3);
                return new ECPoint$Fp(curve, eCFieldElement4, eCFieldElement2.subtract(eCFieldElement4).multiply(subtract).subtract(eCFieldElement));
            }
        }
    }

    protected ECFieldElement two(ECFieldElement eCFieldElement) {
        return eCFieldElement.add(eCFieldElement);
    }
}
