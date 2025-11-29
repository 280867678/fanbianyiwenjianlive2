package org.bouncycastle.math.ec;

import org.bouncycastle.math.ec.ECPoint.AbstractF2m;

public class ECPoint$F2m extends AbstractF2m {
    ECPoint$F2m(ECCurve eCCurve, ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2) {
        super(eCCurve, eCFieldElement, eCFieldElement2);
    }

    ECPoint$F2m(ECCurve eCCurve, ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2, ECFieldElement[] eCFieldElementArr) {
        super(eCCurve, eCFieldElement, eCFieldElement2, eCFieldElementArr);
    }

    public ECPoint add(ECPoint eCPoint) {
        ECPoint eCPoint2 = this;
        ECPoint eCPoint3 = eCPoint;
        if (isInfinity()) {
            return eCPoint3;
        }
        if (eCPoint.isInfinity()) {
            return eCPoint2;
        }
        ECCurve curve = getCurve();
        int coordinateSystem = curve.getCoordinateSystem();
        ECFieldElement eCFieldElement = eCPoint2.x;
        ECFieldElement eCFieldElement2 = eCPoint3.x;
        ECFieldElement eCFieldElement3;
        ECFieldElement eCFieldElement4;
        if (coordinateSystem == 0) {
            eCFieldElement3 = eCPoint2.y;
            eCFieldElement4 = eCPoint3.y;
            eCFieldElement2 = eCFieldElement.add(eCFieldElement2);
            eCFieldElement4 = eCFieldElement3.add(eCFieldElement4);
            if (eCFieldElement2.isZero()) {
                return eCFieldElement4.isZero() ? twice() : curve.getInfinity();
            } else {
                eCFieldElement4 = eCFieldElement4.divide(eCFieldElement2);
                eCFieldElement2 = eCFieldElement4.square().add(eCFieldElement4).add(eCFieldElement2).add(curve.getA());
                return new ECPoint$F2m(curve, eCFieldElement2, eCFieldElement4.multiply(eCFieldElement.add(eCFieldElement2)).add(eCFieldElement2).add(eCFieldElement3));
            }
        } else if (coordinateSystem == 1) {
            eCFieldElement3 = eCPoint2.y;
            r8 = eCPoint2.zs[0];
            r9 = eCPoint3.y;
            eCFieldElement4 = eCPoint3.zs[0];
            r10 = eCFieldElement4.isOne();
            r9 = r8.multiply(r9).add(r10 ? eCFieldElement3 : eCFieldElement3.multiply(eCFieldElement4));
            eCFieldElement2 = r8.multiply(eCFieldElement2).add(r10 ? eCFieldElement : eCFieldElement.multiply(eCFieldElement4));
            if (eCFieldElement2.isZero()) {
                return r9.isZero() ? twice() : curve.getInfinity();
            } else {
                r11 = eCFieldElement2.square();
                r12 = r11.multiply(eCFieldElement2);
                if (!r10) {
                    r8 = r8.multiply(eCFieldElement4);
                }
                ECFieldElement add = r9.add(eCFieldElement2);
                r14 = add.multiplyPlusProduct(r9, r11, curve.getA()).multiply(r8).add(r12);
                ECFieldElement multiply = eCFieldElement2.multiply(r14);
                if (!r10) {
                    r11 = r11.multiply(eCFieldElement4);
                }
                return new ECPoint$F2m(curve, multiply, r9.multiplyPlusProduct(eCFieldElement, eCFieldElement2, eCFieldElement3).multiplyPlusProduct(r11, add, r14), new ECFieldElement[]{r12.multiply(r8)});
            }
        } else if (coordinateSystem != 6) {
            throw new IllegalStateException("unsupported coordinate system");
        } else if (eCFieldElement.isZero()) {
            return eCFieldElement2.isZero() ? curve.getInfinity() : eCPoint3.add(eCPoint2);
        } else {
            eCFieldElement3 = eCPoint2.y;
            r8 = eCPoint2.zs[0];
            r9 = eCPoint3.y;
            eCFieldElement4 = eCPoint3.zs[0];
            r10 = r8.isOne();
            if (r10) {
                r11 = eCFieldElement2;
                r12 = r9;
            } else {
                r11 = eCFieldElement2.multiply(r8);
                r12 = r9.multiply(r8);
            }
            boolean isOne = eCFieldElement4.isOne();
            if (isOne) {
                r14 = eCFieldElement3;
            } else {
                eCFieldElement = eCFieldElement.multiply(eCFieldElement4);
                r14 = eCFieldElement3.multiply(eCFieldElement4);
            }
            r12 = r14.add(r12);
            r14 = eCFieldElement.add(r11);
            if (r14.isZero()) {
                return r12.isZero() ? twice() : curve.getInfinity();
            } else {
                if (eCFieldElement2.isZero()) {
                    eCPoint3 = normalize();
                    eCFieldElement3 = eCPoint3.getXCoord();
                    eCFieldElement4 = eCPoint3.getYCoord();
                    eCFieldElement = eCFieldElement4.add(r9).divide(eCFieldElement3);
                    eCFieldElement2 = eCFieldElement.square().add(eCFieldElement).add(eCFieldElement3).add(curve.getA());
                    if (eCFieldElement2.isZero()) {
                        return new ECPoint$F2m(curve, eCFieldElement2, curve.getB().sqrt());
                    }
                    eCFieldElement4 = eCFieldElement.multiply(eCFieldElement3.add(eCFieldElement2)).add(eCFieldElement2).add(eCFieldElement4).divide(eCFieldElement2).add(eCFieldElement2);
                    eCFieldElement = eCFieldElement2;
                    eCFieldElement3 = eCFieldElement4;
                    eCFieldElement4 = curve.fromBigInteger(ECConstants.ONE);
                } else {
                    eCFieldElement2 = r14.square();
                    eCFieldElement = r12.multiply(eCFieldElement);
                    r9 = r12.multiply(r11);
                    eCFieldElement = eCFieldElement.multiply(r9);
                    if (eCFieldElement.isZero()) {
                        return new ECPoint$F2m(curve, eCFieldElement, curve.getB().sqrt());
                    }
                    r11 = r12.multiply(eCFieldElement2);
                    eCFieldElement4 = !isOne ? r11.multiply(eCFieldElement4) : r11;
                    eCFieldElement3 = r9.add(eCFieldElement2).squarePlusProduct(eCFieldElement4, eCFieldElement3.add(r8));
                    if (!r10) {
                        eCFieldElement4 = eCFieldElement4.multiply(r8);
                    }
                }
                return new ECPoint$F2m(curve, eCFieldElement, eCFieldElement3, new ECFieldElement[]{eCFieldElement4});
            }
        }
    }

    protected ECPoint detach() {
        return new ECPoint$F2m(null, getAffineXCoord(), getAffineYCoord());
    }

    protected boolean getCompressionYTilde() {
        ECFieldElement rawXCoord = getRawXCoord();
        boolean z = false;
        if (rawXCoord.isZero()) {
            return false;
        }
        ECFieldElement rawYCoord = getRawYCoord();
        int curveCoordinateSystem = getCurveCoordinateSystem();
        if (curveCoordinateSystem != 5 && curveCoordinateSystem != 6) {
            return rawYCoord.divide(rawXCoord).testBitZero();
        }
        if (rawYCoord.testBitZero() != rawXCoord.testBitZero()) {
            z = true;
        }
        return z;
    }

    public ECFieldElement getYCoord() {
        int curveCoordinateSystem = getCurveCoordinateSystem();
        if (curveCoordinateSystem != 5 && curveCoordinateSystem != 6) {
            return this.y;
        }
        ECFieldElement eCFieldElement = this.x;
        ECFieldElement eCFieldElement2 = this.y;
        if (!isInfinity()) {
            if (!eCFieldElement.isZero()) {
                eCFieldElement = eCFieldElement2.add(eCFieldElement).multiply(eCFieldElement);
                if (6 == curveCoordinateSystem) {
                    ECFieldElement eCFieldElement3 = this.zs[0];
                    if (!eCFieldElement3.isOne()) {
                        eCFieldElement = eCFieldElement.divide(eCFieldElement3);
                    }
                }
                return eCFieldElement;
            }
        }
        return eCFieldElement2;
    }

    public ECPoint negate() {
        if (isInfinity()) {
            return this;
        }
        ECFieldElement eCFieldElement = this.x;
        if (eCFieldElement.isZero()) {
            return this;
        }
        int curveCoordinateSystem = getCurveCoordinateSystem();
        if (curveCoordinateSystem == 0) {
            return new ECPoint$F2m(this.curve, eCFieldElement, this.y.add(eCFieldElement));
        } else if (curveCoordinateSystem == 1) {
            r1 = this.y;
            r4 = this.zs[0];
            return new ECPoint$F2m(this.curve, eCFieldElement, r1.add(eCFieldElement), new ECFieldElement[]{r4});
        } else if (curveCoordinateSystem == 5) {
            return new ECPoint$F2m(this.curve, eCFieldElement, this.y.addOne());
        } else if (curveCoordinateSystem == 6) {
            r1 = this.y;
            r4 = this.zs[0];
            return new ECPoint$F2m(this.curve, eCFieldElement, r1.add(r4), new ECFieldElement[]{r4});
        } else {
            throw new IllegalStateException("unsupported coordinate system");
        }
    }

    public ECPoint twice() {
        ECPoint eCPoint = this;
        if (isInfinity()) {
            return eCPoint;
        }
        ECCurve curve = getCurve();
        ECFieldElement eCFieldElement = eCPoint.x;
        if (eCFieldElement.isZero()) {
            return curve.getInfinity();
        }
        int coordinateSystem = curve.getCoordinateSystem();
        ECFieldElement add;
        ECFieldElement add2;
        if (coordinateSystem == 0) {
            add = eCPoint.y.divide(eCFieldElement).add(eCFieldElement);
            add2 = add.square().add(add).add(curve.getA());
            return new ECPoint$F2m(curve, add2, eCFieldElement.squarePlusProduct(add2, add.addOne()));
        } else if (coordinateSystem == 1) {
            add = eCPoint.y;
            r6 = eCPoint.zs[0];
            boolean isOne = r6.isOne();
            ECFieldElement multiply = isOne ? eCFieldElement : eCFieldElement.multiply(r6);
            if (!isOne) {
                add = add.multiply(r6);
            }
            eCFieldElement = eCFieldElement.square();
            add = eCFieldElement.add(add);
            add2 = multiply.square();
            r6 = add.add(multiply);
            add = r6.multiplyPlusProduct(add, add2, curve.getA());
            return new ECPoint$F2m(curve, multiply.multiply(add), eCFieldElement.square().multiplyPlusProduct(multiply, add, r6), new ECFieldElement[]{multiply.multiply(add2)});
        } else if (coordinateSystem == 6) {
            add = eCPoint.y;
            r6 = eCPoint.zs[0];
            boolean isOne2 = r6.isOne();
            ECFieldElement multiply2 = isOne2 ? add : add.multiply(r6);
            ECFieldElement square = isOne2 ? r6 : r6.square();
            ECFieldElement a = curve.getA();
            ECFieldElement multiply3 = isOne2 ? a : a.multiply(square);
            ECFieldElement add3 = add.square().add(multiply2).add(multiply3);
            if (add3.isZero()) {
                return new ECPoint$F2m(curve, add3, curve.getB().sqrt());
            }
            ECFieldElement square2;
            ECFieldElement square3 = add3.square();
            ECFieldElement multiply4 = isOne2 ? add3 : add3.multiply(square);
            ECFieldElement b = curve.getB();
            if (b.bitLength() < (curve.getFieldSize() >> 1)) {
                square2 = add.add(eCFieldElement).square();
                square2 = square2.add(add3).add(square).multiply(square2).add(b.isOne() ? multiply3.add(square).square() : multiply3.squarePlusProduct(b, square.square())).add(square3);
                if (!a.isZero()) {
                    if (!a.isOne()) {
                        square2 = square2.add(a.addOne().multiply(multiply4));
                    }
                    return new ECPoint$F2m(curve, square3, square2, new ECFieldElement[]{multiply4});
                }
            } else {
                if (!isOne2) {
                    eCFieldElement = eCFieldElement.multiply(r6);
                }
                square2 = eCFieldElement.squarePlusProduct(add3, multiply2).add(square3);
            }
            square2 = square2.add(multiply4);
            return new ECPoint$F2m(curve, square3, square2, new ECFieldElement[]{multiply4});
        } else {
            throw new IllegalStateException("unsupported coordinate system");
        }
    }

    public ECPoint twicePlus(ECPoint eCPoint) {
        if (isInfinity()) {
            return eCPoint;
        }
        if (eCPoint.isInfinity()) {
            return twice();
        }
        ECCurve curve = getCurve();
        ECFieldElement eCFieldElement = this.x;
        if (eCFieldElement.isZero()) {
            return eCPoint;
        }
        if (curve.getCoordinateSystem() != 6) {
            return twice().add(eCPoint);
        }
        ECFieldElement eCFieldElement2 = eCPoint.x;
        ECFieldElement eCFieldElement3 = eCPoint.zs[0];
        if (!eCFieldElement2.isZero()) {
            if (eCFieldElement3.isOne()) {
                eCFieldElement3 = this.y;
                ECFieldElement eCFieldElement4 = this.zs[0];
                ECFieldElement eCFieldElement5 = eCPoint.y;
                eCFieldElement = eCFieldElement.square();
                ECFieldElement square = eCFieldElement3.square();
                ECFieldElement square2 = eCFieldElement4.square();
                eCFieldElement3 = curve.getA().multiply(square2).add(square).add(eCFieldElement3.multiply(eCFieldElement4));
                eCFieldElement4 = eCFieldElement5.addOne();
                eCFieldElement = curve.getA().add(eCFieldElement4).multiply(square2).add(square).multiplyPlusProduct(eCFieldElement3, eCFieldElement, square2);
                eCFieldElement2 = eCFieldElement2.multiply(square2);
                eCFieldElement5 = eCFieldElement2.add(eCFieldElement3).square();
                if (eCFieldElement5.isZero()) {
                    return eCFieldElement.isZero() ? eCPoint.twice() : curve.getInfinity();
                } else {
                    if (eCFieldElement.isZero()) {
                        return new ECPoint$F2m(curve, eCFieldElement, curve.getB().sqrt());
                    }
                    return new ECPoint$F2m(curve, eCFieldElement.square().multiply(eCFieldElement2), eCFieldElement.add(eCFieldElement5).square().multiplyPlusProduct(eCFieldElement3, eCFieldElement4, eCFieldElement.multiply(eCFieldElement5).multiply(square2)), new ECFieldElement[]{eCFieldElement.multiply(eCFieldElement5).multiply(square2)});
                }
            }
        }
        return twice().add(eCPoint);
    }
}
