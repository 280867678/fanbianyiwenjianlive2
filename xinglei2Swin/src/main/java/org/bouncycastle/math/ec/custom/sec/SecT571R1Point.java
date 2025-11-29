package org.bouncycastle.math.ec.custom.sec;

import org.bouncycastle.math.ec.ECConstants;
import org.bouncycastle.math.ec.ECCurve;
import org.bouncycastle.math.ec.ECFieldElement;
import org.bouncycastle.math.ec.ECPoint;
import org.bouncycastle.math.ec.ECPoint.AbstractF2m;
import org.bouncycastle.math.raw.Nat;
import org.bouncycastle.math.raw.Nat576;

public class SecT571R1Point extends AbstractF2m {
    SecT571R1Point(ECCurve eCCurve, ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2) {
        super(eCCurve, eCFieldElement, eCFieldElement2);
    }

    SecT571R1Point(ECCurve eCCurve, ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2, ECFieldElement[] eCFieldElementArr) {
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
        SecT571FieldElement secT571FieldElement = (SecT571FieldElement) eCPoint2.x;
        SecT571FieldElement secT571FieldElement2 = (SecT571FieldElement) eCPoint.getRawXCoord();
        if (secT571FieldElement.isZero()) {
            return secT571FieldElement2.isZero() ? curve.getInfinity() : eCPoint3.add(eCPoint2);
        } else {
            long[] jArr;
            long[] jArr2;
            long[] jArr3;
            SecT571FieldElement secT571FieldElement3 = (SecT571FieldElement) eCPoint2.y;
            SecT571FieldElement secT571FieldElement4 = (SecT571FieldElement) eCPoint2.zs[0];
            SecT571FieldElement secT571FieldElement5 = (SecT571FieldElement) eCPoint.getRawYCoord();
            SecT571FieldElement secT571FieldElement6 = (SecT571FieldElement) eCPoint3.getZCoord(0);
            long[] create64 = Nat576.create64();
            long[] create642 = Nat576.create64();
            long[] create643 = Nat576.create64();
            long[] create644 = Nat576.create64();
            long[] precompMultiplicand = secT571FieldElement4.isOne() ? null : SecT571Field.precompMultiplicand(secT571FieldElement4.x);
            if (precompMultiplicand == null) {
                jArr = secT571FieldElement2.x;
                jArr2 = secT571FieldElement5.x;
            } else {
                SecT571Field.multiplyPrecomp(secT571FieldElement2.x, precompMultiplicand, create642);
                SecT571Field.multiplyPrecomp(secT571FieldElement5.x, precompMultiplicand, create644);
                jArr = create642;
                jArr2 = create644;
            }
            long[] precompMultiplicand2 = secT571FieldElement6.isOne() ? null : SecT571Field.precompMultiplicand(secT571FieldElement6.x);
            long[] jArr4 = secT571FieldElement.x;
            if (precompMultiplicand2 == null) {
                jArr3 = secT571FieldElement3.x;
            } else {
                SecT571Field.multiplyPrecomp(jArr4, precompMultiplicand2, create64);
                SecT571Field.multiplyPrecomp(secT571FieldElement3.x, precompMultiplicand2, create643);
                jArr4 = create64;
                jArr3 = create643;
            }
            SecT571Field.add(jArr3, jArr2, create643);
            SecT571Field.add(jArr4, jArr, create644);
            if (Nat576.isZero64(create644)) {
                return Nat576.isZero64(create643) ? twice() : curve.getInfinity();
            } else {
                ECFieldElement yCoord;
                SecT571FieldElement secT571FieldElement7;
                ECFieldElement eCFieldElement;
                ECFieldElement divide;
                if (secT571FieldElement2.isZero()) {
                    eCPoint3 = normalize();
                    secT571FieldElement = (SecT571FieldElement) eCPoint3.getXCoord();
                    yCoord = eCPoint3.getYCoord();
                    divide = yCoord.add(secT571FieldElement5).divide(secT571FieldElement);
                    ECFieldElement eCFieldElement2 = (SecT571FieldElement) divide.square().add(divide).add(secT571FieldElement).addOne();
                    if (eCFieldElement2.isZero()) {
                        return new SecT571R1Point(curve, eCFieldElement2, SecT571R1Curve.SecT571R1_B_SQRT);
                    }
                    yCoord = (SecT571FieldElement) divide.multiply(secT571FieldElement.add(eCFieldElement2)).add(eCFieldElement2).add(yCoord).divide(eCFieldElement2).add(eCFieldElement2);
                    secT571FieldElement7 = (SecT571FieldElement) curve.fromBigInteger(ECConstants.ONE);
                    eCFieldElement = eCFieldElement2;
                } else {
                    SecT571Field.square(create644, create644);
                    long[] precompMultiplicand3 = SecT571Field.precompMultiplicand(create643);
                    SecT571Field.multiplyPrecomp(jArr4, precompMultiplicand3, create64);
                    SecT571Field.multiplyPrecomp(jArr, precompMultiplicand3, create642);
                    eCFieldElement = new SecT571FieldElement(create64);
                    SecT571Field.multiply(create64, create642, eCFieldElement.x);
                    if (eCFieldElement.isZero()) {
                        return new SecT571R1Point(curve, eCFieldElement, SecT571R1Curve.SecT571R1_B_SQRT);
                    }
                    secT571FieldElement7 = new SecT571FieldElement(create643);
                    SecT571Field.multiplyPrecomp(create644, precompMultiplicand3, secT571FieldElement7.x);
                    if (precompMultiplicand2 != null) {
                        precompMultiplicand3 = secT571FieldElement7.x;
                        SecT571Field.multiplyPrecomp(precompMultiplicand3, precompMultiplicand2, precompMultiplicand3);
                    }
                    precompMultiplicand2 = Nat576.createExt64();
                    SecT571Field.add(create642, create644, create644);
                    SecT571Field.squareAddToExt(create644, precompMultiplicand2);
                    SecT571Field.add(secT571FieldElement3.x, secT571FieldElement4.x, create644);
                    SecT571Field.multiplyAddToExt(create644, secT571FieldElement7.x, precompMultiplicand2);
                    divide = new SecT571FieldElement(create644);
                    SecT571Field.reduce(precompMultiplicand2, divide.x);
                    if (precompMultiplicand != null) {
                        precompMultiplicand2 = secT571FieldElement7.x;
                        SecT571Field.multiplyPrecomp(precompMultiplicand2, precompMultiplicand, precompMultiplicand2);
                    }
                    yCoord = divide;
                }
                return new SecT571R1Point(curve, eCFieldElement, yCoord, new ECFieldElement[]{secT571FieldElement7});
            }
        }
    }

    protected ECPoint detach() {
        return new SecT571R1Point(null, getAffineXCoord(), getAffineYCoord());
    }

    protected boolean getCompressionYTilde() {
        ECFieldElement rawXCoord = getRawXCoord();
        boolean z = false;
        if (rawXCoord.isZero()) {
            return false;
        }
        if (getRawYCoord().testBitZero() != rawXCoord.testBitZero()) {
            z = true;
        }
        return z;
    }

    public ECFieldElement getYCoord() {
        ECFieldElement eCFieldElement = this.x;
        ECFieldElement eCFieldElement2 = this.y;
        if (!isInfinity()) {
            if (!eCFieldElement.isZero()) {
                eCFieldElement = eCFieldElement2.add(eCFieldElement).multiply(eCFieldElement);
                eCFieldElement2 = this.zs[0];
                if (!eCFieldElement2.isOne()) {
                    eCFieldElement = eCFieldElement.divide(eCFieldElement2);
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
        ECFieldElement eCFieldElement2 = this.y;
        ECFieldElement eCFieldElement3 = this.zs[0];
        return new SecT571R1Point(this.curve, eCFieldElement, eCFieldElement2.add(eCFieldElement3), new ECFieldElement[]{eCFieldElement3});
    }

    public ECPoint twice() {
        if (isInfinity()) {
            return this;
        }
        ECCurve curve = getCurve();
        SecT571FieldElement secT571FieldElement = (SecT571FieldElement) this.x;
        if (secT571FieldElement.isZero()) {
            return curve.getInfinity();
        }
        long[] jArr;
        SecT571FieldElement secT571FieldElement2 = (SecT571FieldElement) this.y;
        SecT571FieldElement secT571FieldElement3 = (SecT571FieldElement) this.zs[0];
        long[] create64 = Nat576.create64();
        long[] create642 = Nat576.create64();
        long[] precompMultiplicand = secT571FieldElement3.isOne() ? null : SecT571Field.precompMultiplicand(secT571FieldElement3.x);
        long[] jArr2 = secT571FieldElement2.x;
        if (precompMultiplicand == null) {
            jArr = secT571FieldElement3.x;
        } else {
            SecT571Field.multiplyPrecomp(jArr2, precompMultiplicand, create64);
            SecT571Field.square(secT571FieldElement3.x, create642);
            jArr2 = create64;
            jArr = create642;
        }
        long[] create643 = Nat576.create64();
        SecT571Field.square(secT571FieldElement2.x, create643);
        SecT571Field.addBothTo(jArr2, jArr, create643);
        if (Nat576.isZero64(create643)) {
            return new SecT571R1Point(curve, new SecT571FieldElement(create643), SecT571R1Curve.SecT571R1_B_SQRT);
        }
        long[] createExt64 = Nat576.createExt64();
        SecT571Field.multiplyAddToExt(create643, jArr2, createExt64);
        ECFieldElement secT571FieldElement4 = new SecT571FieldElement(create64);
        SecT571Field.square(create643, secT571FieldElement4.x);
        SecT571FieldElement secT571FieldElement5 = new SecT571FieldElement(create643);
        if (precompMultiplicand != null) {
            create643 = secT571FieldElement5.x;
            SecT571Field.multiply(create643, jArr, create643);
        }
        long[] jArr3 = secT571FieldElement.x;
        if (precompMultiplicand != null) {
            SecT571Field.multiplyPrecomp(jArr3, precompMultiplicand, create642);
            jArr3 = create642;
        }
        SecT571Field.squareAddToExt(jArr3, createExt64);
        SecT571Field.reduce(createExt64, create642);
        SecT571Field.addBothTo(secT571FieldElement4.x, secT571FieldElement5.x, create642);
        return new SecT571R1Point(curve, secT571FieldElement4, new SecT571FieldElement(create642), new ECFieldElement[]{secT571FieldElement5});
    }

    public ECPoint twicePlus(ECPoint eCPoint) {
        if (isInfinity()) {
            return eCPoint;
        }
        if (eCPoint.isInfinity()) {
            return twice();
        }
        ECCurve curve = getCurve();
        SecT571FieldElement secT571FieldElement = (SecT571FieldElement) this.x;
        if (secT571FieldElement.isZero()) {
            return eCPoint;
        }
        SecT571FieldElement secT571FieldElement2 = (SecT571FieldElement) eCPoint.getRawXCoord();
        SecT571FieldElement secT571FieldElement3 = (SecT571FieldElement) eCPoint.getZCoord(0);
        if (!secT571FieldElement2.isZero()) {
            if (secT571FieldElement3.isOne()) {
                secT571FieldElement3 = (SecT571FieldElement) this.y;
                SecT571FieldElement secT571FieldElement4 = (SecT571FieldElement) this.zs[0];
                SecT571FieldElement secT571FieldElement5 = (SecT571FieldElement) eCPoint.getRawYCoord();
                long[] create64 = Nat576.create64();
                long[] create642 = Nat576.create64();
                long[] create643 = Nat576.create64();
                long[] create644 = Nat576.create64();
                SecT571Field.square(secT571FieldElement.x, create64);
                SecT571Field.square(secT571FieldElement3.x, create642);
                SecT571Field.square(secT571FieldElement4.x, create643);
                SecT571Field.multiply(secT571FieldElement3.x, secT571FieldElement4.x, create644);
                SecT571Field.addBothTo(create643, create642, create644);
                long[] precompMultiplicand = SecT571Field.precompMultiplicand(create643);
                SecT571Field.multiplyPrecomp(secT571FieldElement5.x, precompMultiplicand, create643);
                SecT571Field.add(create643, create642, create643);
                long[] createExt64 = Nat576.createExt64();
                SecT571Field.multiplyAddToExt(create643, create644, createExt64);
                SecT571Field.multiplyPrecompAddToExt(create64, precompMultiplicand, createExt64);
                SecT571Field.reduce(createExt64, create643);
                SecT571Field.multiplyPrecomp(secT571FieldElement2.x, precompMultiplicand, create64);
                SecT571Field.add(create64, create644, create642);
                SecT571Field.square(create642, create642);
                if (Nat576.isZero64(create642)) {
                    return Nat576.isZero64(create643) ? eCPoint.twice() : curve.getInfinity();
                } else {
                    if (Nat576.isZero64(create643)) {
                        return new SecT571R1Point(curve, new SecT571FieldElement(create643), SecT571R1Curve.SecT571R1_B_SQRT);
                    }
                    ECFieldElement secT571FieldElement6 = new SecT571FieldElement();
                    SecT571Field.square(create643, secT571FieldElement6.x);
                    long[] jArr = secT571FieldElement6.x;
                    SecT571Field.multiply(jArr, create64, jArr);
                    secT571FieldElement2 = new SecT571FieldElement(create64);
                    SecT571Field.multiply(create643, create642, secT571FieldElement2.x);
                    long[] jArr2 = secT571FieldElement2.x;
                    SecT571Field.multiplyPrecomp(jArr2, precompMultiplicand, jArr2);
                    ECFieldElement secT571FieldElement7 = new SecT571FieldElement(create642);
                    SecT571Field.add(create643, create642, secT571FieldElement7.x);
                    jArr2 = secT571FieldElement7.x;
                    SecT571Field.square(jArr2, jArr2);
                    Nat.zero64(18, createExt64);
                    SecT571Field.multiplyAddToExt(secT571FieldElement7.x, create644, createExt64);
                    SecT571Field.addOne(secT571FieldElement5.x, create644);
                    SecT571Field.multiplyAddToExt(create644, secT571FieldElement2.x, createExt64);
                    SecT571Field.reduce(createExt64, secT571FieldElement7.x);
                    return new SecT571R1Point(curve, secT571FieldElement6, secT571FieldElement7, new ECFieldElement[]{secT571FieldElement2});
                }
            }
        }
        return twice().add(eCPoint);
    }
}
