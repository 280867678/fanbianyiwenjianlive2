package org.bouncycastle.math.ec;

import java.math.BigInteger;
import java.util.Hashtable;
import org.bouncycastle.crypto.CryptoServicesRegistrar;

public abstract class ECPoint {
    protected static final ECFieldElement[] EMPTY_ZS = new ECFieldElement[0];
    protected ECCurve curve;
    protected Hashtable preCompTable;
    protected ECFieldElement x;
    protected ECFieldElement y;
    protected ECFieldElement[] zs;

    public static abstract class AbstractF2m extends ECPoint {
        protected AbstractF2m(ECCurve eCCurve, ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2) {
            super(eCCurve, eCFieldElement, eCFieldElement2);
        }

        protected AbstractF2m(ECCurve eCCurve, ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2, ECFieldElement[] eCFieldElementArr) {
            super(eCCurve, eCFieldElement, eCFieldElement2, eCFieldElementArr);
        }

        protected boolean satisfiesCurveEquation() {
            ECCurve curve = getCurve();
            ECFieldElement eCFieldElement = this.x;
            ECFieldElement a = curve.getA();
            ECFieldElement b = curve.getB();
            int coordinateSystem = curve.getCoordinateSystem();
            ECFieldElement eCFieldElement2;
            ECFieldElement eCFieldElement3;
            if (coordinateSystem == 6) {
                eCFieldElement2 = this.zs[0];
                boolean isOne = eCFieldElement2.isOne();
                if (eCFieldElement.isZero()) {
                    Object multiply;
                    eCFieldElement = this.y.square();
                    if (!isOne) {
                        multiply = b.multiply(eCFieldElement2.square());
                    }
                    return eCFieldElement.equals(multiply);
                }
                Object add;
                eCFieldElement3 = this.y;
                eCFieldElement = eCFieldElement.square();
                if (isOne) {
                    eCFieldElement2 = eCFieldElement3.square().add(eCFieldElement3).add(a);
                    add = eCFieldElement.square().add(b);
                } else {
                    ECFieldElement square = eCFieldElement2.square();
                    ECFieldElement square2 = square.square();
                    eCFieldElement2 = eCFieldElement3.add(eCFieldElement2).multiplyPlusProduct(eCFieldElement3, a, square);
                    add = eCFieldElement.squarePlusProduct(b, square2);
                }
                return eCFieldElement2.multiply(eCFieldElement).equals(add);
            }
            eCFieldElement3 = this.y;
            Object multiply2 = eCFieldElement3.add(eCFieldElement).multiply(eCFieldElement3);
            if (coordinateSystem != 0) {
                if (coordinateSystem == 1) {
                    eCFieldElement2 = this.zs[0];
                    if (!eCFieldElement2.isOne()) {
                        square = eCFieldElement2.multiply(eCFieldElement2.square());
                        multiply2 = multiply2.multiply(eCFieldElement2);
                        a = a.multiply(eCFieldElement2);
                        b = b.multiply(square);
                    }
                } else {
                    throw new IllegalStateException("unsupported coordinate system");
                }
            }
            return multiply2.equals(eCFieldElement.add(a).multiply(eCFieldElement.square()).add(b));
        }

        protected boolean satisfiesOrder() {
            BigInteger cofactor = this.curve.getCofactor();
            boolean z = true;
            if (ECConstants.TWO.equals(cofactor)) {
                if (((ECFieldElement$AbstractF2m) normalize().getAffineXCoord()).trace() == 0) {
                    z = false;
                }
                return z;
            } else if (!ECConstants.FOUR.equals(cofactor)) {
                return super.satisfiesOrder();
            } else {
                ECPoint normalize = normalize();
                ECFieldElement affineXCoord = normalize.getAffineXCoord();
                ECCurve eCCurve = this.curve;
                ECFieldElement solveQuadraticEquation = ((org.bouncycastle.math.ec.ECCurve.AbstractF2m) eCCurve).solveQuadraticEquation(affineXCoord.add(eCCurve.getA()));
                if (solveQuadraticEquation == null) {
                    return false;
                }
                if (((ECFieldElement$AbstractF2m) affineXCoord.multiply(solveQuadraticEquation).add(normalize.getAffineYCoord())).trace() != 0) {
                    z = false;
                }
                return z;
            }
        }

        public ECPoint scaleX(ECFieldElement eCFieldElement) {
            if (isInfinity()) {
                return this;
            }
            int curveCoordinateSystem = getCurveCoordinateSystem();
            ECFieldElement rawXCoord;
            ECFieldElement rawYCoord;
            if (curveCoordinateSystem == 5) {
                rawXCoord = getRawXCoord();
                rawYCoord = getRawYCoord();
                return getCurve().createRawPoint(rawXCoord, rawYCoord.add(rawXCoord).divide(eCFieldElement).add(rawXCoord.multiply(eCFieldElement)), getRawZCoords());
            } else if (curveCoordinateSystem != 6) {
                return super.scaleX(eCFieldElement);
            } else {
                rawXCoord = getRawXCoord();
                rawYCoord = getRawYCoord();
                ECFieldElement eCFieldElement2 = getRawZCoords()[0];
                ECFieldElement multiply = rawXCoord.multiply(eCFieldElement.square());
                rawXCoord = rawYCoord.add(rawXCoord).add(multiply);
                eCFieldElement = eCFieldElement2.multiply(eCFieldElement);
                return getCurve().createRawPoint(multiply, rawXCoord, new ECFieldElement[]{eCFieldElement});
            }
        }

        public ECPoint scaleXNegateY(ECFieldElement eCFieldElement) {
            return scaleX(eCFieldElement);
        }

        public ECPoint scaleY(ECFieldElement eCFieldElement) {
            if (isInfinity()) {
                return this;
            }
            int curveCoordinateSystem = getCurveCoordinateSystem();
            if (curveCoordinateSystem != 5 && curveCoordinateSystem != 6) {
                return super.scaleY(eCFieldElement);
            }
            ECFieldElement rawXCoord = getRawXCoord();
            return getCurve().createRawPoint(rawXCoord, getRawYCoord().add(rawXCoord).multiply(eCFieldElement).add(rawXCoord), getRawZCoords());
        }

        public ECPoint scaleYNegateX(ECFieldElement eCFieldElement) {
            return scaleY(eCFieldElement);
        }

        public ECPoint subtract(ECPoint eCPoint) {
            return eCPoint.isInfinity() ? this : add(eCPoint.negate());
        }

        public AbstractF2m tau() {
            if (isInfinity()) {
                return this;
            }
            ECPoint createRawPoint;
            ECCurve curve = getCurve();
            int coordinateSystem = curve.getCoordinateSystem();
            ECFieldElement eCFieldElement = this.x;
            if (coordinateSystem != 0) {
                if (coordinateSystem != 1) {
                    if (coordinateSystem != 5) {
                        if (coordinateSystem != 6) {
                            throw new IllegalStateException("unsupported coordinate system");
                        }
                    }
                }
                ECFieldElement eCFieldElement2 = this.y;
                ECFieldElement eCFieldElement3 = this.zs[0];
                createRawPoint = curve.createRawPoint(eCFieldElement.square(), eCFieldElement2.square(), new ECFieldElement[]{eCFieldElement3.square()});
                return (AbstractF2m) createRawPoint;
            }
            createRawPoint = curve.createRawPoint(eCFieldElement.square(), this.y.square());
            return (AbstractF2m) createRawPoint;
        }

        public AbstractF2m tauPow(int i) {
            if (isInfinity()) {
                return this;
            }
            ECPoint createRawPoint;
            ECCurve curve = getCurve();
            int coordinateSystem = curve.getCoordinateSystem();
            ECFieldElement eCFieldElement = this.x;
            if (coordinateSystem != 0) {
                if (coordinateSystem != 1) {
                    if (coordinateSystem != 5) {
                        if (coordinateSystem != 6) {
                            throw new IllegalStateException("unsupported coordinate system");
                        }
                    }
                }
                ECFieldElement eCFieldElement2 = this.y;
                ECFieldElement eCFieldElement3 = this.zs[0];
                createRawPoint = curve.createRawPoint(eCFieldElement.squarePow(i), eCFieldElement2.squarePow(i), new ECFieldElement[]{eCFieldElement3.squarePow(i)});
                return (AbstractF2m) createRawPoint;
            }
            createRawPoint = curve.createRawPoint(eCFieldElement.squarePow(i), this.y.squarePow(i));
            return (AbstractF2m) createRawPoint;
        }
    }

    public static abstract class AbstractFp extends ECPoint {
        protected AbstractFp(ECCurve eCCurve, ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2) {
            super(eCCurve, eCFieldElement, eCFieldElement2);
        }

        protected AbstractFp(ECCurve eCCurve, ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2, ECFieldElement[] eCFieldElementArr) {
            super(eCCurve, eCFieldElement, eCFieldElement2, eCFieldElementArr);
        }

        protected boolean getCompressionYTilde() {
            return getAffineYCoord().testBitZero();
        }

        protected boolean satisfiesCurveEquation() {
            ECFieldElement eCFieldElement = this.x;
            ECFieldElement eCFieldElement2 = this.y;
            ECFieldElement a = this.curve.getA();
            ECFieldElement b = this.curve.getB();
            Object square = eCFieldElement2.square();
            int curveCoordinateSystem = getCurveCoordinateSystem();
            if (curveCoordinateSystem != 0) {
                ECFieldElement eCFieldElement3;
                ECFieldElement square2;
                if (curveCoordinateSystem != 1) {
                    if (!(curveCoordinateSystem == 2 || curveCoordinateSystem == 3)) {
                        if (curveCoordinateSystem != 4) {
                            throw new IllegalStateException("unsupported coordinate system");
                        }
                    }
                    eCFieldElement3 = this.zs[0];
                    if (!eCFieldElement3.isOne()) {
                        eCFieldElement3 = eCFieldElement3.square();
                        square2 = eCFieldElement3.square();
                        eCFieldElement3 = eCFieldElement3.multiply(square2);
                        a = a.multiply(square2);
                        b = b.multiply(eCFieldElement3);
                    }
                } else {
                    eCFieldElement3 = this.zs[0];
                    if (!eCFieldElement3.isOne()) {
                        square2 = eCFieldElement3.square();
                        ECFieldElement multiply = eCFieldElement3.multiply(square2);
                        square = square.multiply(eCFieldElement3);
                        a = a.multiply(square2);
                        b = b.multiply(multiply);
                    }
                }
            }
            return square.equals(eCFieldElement.square().add(a).multiply(eCFieldElement).add(b));
        }

        public ECPoint subtract(ECPoint eCPoint) {
            return eCPoint.isInfinity() ? this : add(eCPoint.negate());
        }
    }

    protected ECPoint(ECCurve eCCurve, ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2) {
        this(eCCurve, eCFieldElement, eCFieldElement2, getInitialZCoords(eCCurve));
    }

    protected ECPoint(ECCurve eCCurve, ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2, ECFieldElement[] eCFieldElementArr) {
        this.preCompTable = null;
        this.curve = eCCurve;
        this.x = eCFieldElement;
        this.y = eCFieldElement2;
        this.zs = eCFieldElementArr;
    }

    protected static ECFieldElement[] getInitialZCoords(ECCurve eCCurve) {
        int coordinateSystem = eCCurve == null ? 0 : eCCurve.getCoordinateSystem();
        if (coordinateSystem == 0 || coordinateSystem == 5) {
            return EMPTY_ZS;
        }
        ECFieldElement fromBigInteger = eCCurve.fromBigInteger(ECConstants.ONE);
        if (!(coordinateSystem == 1 || coordinateSystem == 2)) {
            if (coordinateSystem == 3) {
                return new ECFieldElement[]{fromBigInteger, fromBigInteger, fromBigInteger};
            } else if (coordinateSystem == 4) {
                return new ECFieldElement[]{fromBigInteger, eCCurve.getA()};
            } else if (coordinateSystem != 6) {
                throw new IllegalArgumentException("unknown coordinate system");
            }
        }
        return new ECFieldElement[]{fromBigInteger};
    }

    public abstract ECPoint add(ECPoint eCPoint);

    protected void checkNormalized() {
        if (!isNormalized()) {
            throw new IllegalStateException("point not in normal form");
        }
    }

    protected ECPoint createScaledPoint(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2) {
        return getCurve().createRawPoint(getRawXCoord().multiply(eCFieldElement), getRawYCoord().multiply(eCFieldElement2));
    }

    protected abstract ECPoint detach();

    public boolean equals(Object obj) {
        return obj == this ? true : !(obj instanceof ECPoint) ? false : equals((ECPoint) obj);
    }

    public boolean equals(ECPoint eCPoint) {
        boolean z = false;
        if (eCPoint == null) {
            return false;
        }
        ECCurve curve = getCurve();
        ECCurve curve2 = eCPoint.getCurve();
        Object obj = curve == null ? 1 : null;
        Object obj2 = curve2 == null ? 1 : null;
        boolean isInfinity = isInfinity();
        boolean isInfinity2 = eCPoint.isInfinity();
        if (!isInfinity) {
            if (!isInfinity2) {
                ECPoint eCPoint2;
                if (obj == null || obj2 == null) {
                    if (obj != null) {
                        eCPoint = eCPoint.normalize();
                    } else {
                        if (obj2 != null) {
                            eCPoint2 = eCPoint;
                            eCPoint = normalize();
                        } else if (!curve.equals(curve2)) {
                            return false;
                        } else {
                            ECPoint[] eCPointArr = new ECPoint[]{this, curve.importPoint(eCPoint)};
                            curve.normalizeAll(eCPointArr);
                            eCPoint = eCPointArr[0];
                            eCPoint2 = eCPointArr[1];
                        }
                        if (eCPoint.getXCoord().equals(eCPoint2.getXCoord()) && eCPoint.getYCoord().equals(eCPoint2.getYCoord())) {
                            z = true;
                        }
                        return z;
                    }
                }
                eCPoint2 = eCPoint;
                eCPoint = this;
                z = true;
                return z;
            }
        }
        if (isInfinity && isInfinity2 && !(obj == null && obj2 == null && !curve.equals(curve2))) {
            z = true;
        }
        return z;
    }

    public ECFieldElement getAffineXCoord() {
        checkNormalized();
        return getXCoord();
    }

    public ECFieldElement getAffineYCoord() {
        checkNormalized();
        return getYCoord();
    }

    protected abstract boolean getCompressionYTilde();

    public ECCurve getCurve() {
        return this.curve;
    }

    protected int getCurveCoordinateSystem() {
        ECCurve eCCurve = this.curve;
        return eCCurve == null ? 0 : eCCurve.getCoordinateSystem();
    }

    public final ECPoint getDetachedPoint() {
        return normalize().detach();
    }

    public byte[] getEncoded(boolean z) {
        if (isInfinity()) {
            return new byte[1];
        }
        ECPoint normalize = normalize();
        Object encoded = normalize.getXCoord().getEncoded();
        if (z) {
            Object obj = new byte[(encoded.length + 1)];
            obj[0] = (byte) (normalize.getCompressionYTilde() ? 3 : 2);
            System.arraycopy(encoded, 0, obj, 1, encoded.length);
            return obj;
        }
        obj = normalize.getYCoord().getEncoded();
        Object obj2 = new byte[((encoded.length + obj.length) + 1)];
        obj2[0] = (byte) 4;
        System.arraycopy(encoded, 0, obj2, 1, encoded.length);
        System.arraycopy(obj, 0, obj2, encoded.length + 1, obj.length);
        return obj2;
    }

    public final ECFieldElement getRawXCoord() {
        return this.x;
    }

    public final ECFieldElement getRawYCoord() {
        return this.y;
    }

    protected final ECFieldElement[] getRawZCoords() {
        return this.zs;
    }

    public ECFieldElement getXCoord() {
        return this.x;
    }

    public ECFieldElement getYCoord() {
        return this.y;
    }

    public ECFieldElement getZCoord(int i) {
        if (i >= 0) {
            ECFieldElement[] eCFieldElementArr = this.zs;
            if (i < eCFieldElementArr.length) {
                return eCFieldElementArr[i];
            }
        }
        return null;
    }

    public ECFieldElement[] getZCoords() {
        Object obj = this.zs;
        int length = obj.length;
        if (length == 0) {
            return EMPTY_ZS;
        }
        Object obj2 = new ECFieldElement[length];
        System.arraycopy(obj, 0, obj2, 0, length);
        return obj2;
    }

    public int hashCode() {
        ECCurve curve = getCurve();
        int hashCode = curve == null ? 0 : curve.hashCode() ^ -1;
        if (isInfinity()) {
            return hashCode;
        }
        ECPoint normalize = normalize();
        return (hashCode ^ (normalize.getXCoord().hashCode() * 17)) ^ (normalize.getYCoord().hashCode() * 257);
    }

    boolean implIsValid(final boolean z, final boolean z2) {
        if (isInfinity()) {
            return true;
        }
        return ((ValidityPrecompInfo) getCurve().precompute(this, "bc_validity", new PreCompCallback() {
            public PreCompInfo precompute(PreCompInfo preCompInfo) {
                preCompInfo = preCompInfo instanceof ValidityPrecompInfo ? (ValidityPrecompInfo) preCompInfo : null;
                if (preCompInfo == null) {
                    preCompInfo = new ValidityPrecompInfo();
                }
                if (preCompInfo.hasFailed()) {
                    return preCompInfo;
                }
                if (!preCompInfo.hasCurveEquationPassed()) {
                    if (z || ECPoint.this.satisfiesCurveEquation()) {
                        preCompInfo.reportCurveEquationPassed();
                    } else {
                        preCompInfo.reportFailed();
                        return preCompInfo;
                    }
                }
                if (z2 && !preCompInfo.hasOrderPassed()) {
                    if (ECPoint.this.satisfiesOrder()) {
                        preCompInfo.reportOrderPassed();
                    } else {
                        preCompInfo.reportFailed();
                        return preCompInfo;
                    }
                }
                return preCompInfo;
            }
        })).hasFailed() ^ true;
    }

    public boolean isInfinity() {
        if (!(this.x == null || this.y == null)) {
            ECFieldElement[] eCFieldElementArr = this.zs;
            if (eCFieldElementArr.length <= 0 || !eCFieldElementArr[0].isZero()) {
                return false;
            }
        }
        return true;
    }

    public boolean isNormalized() {
        int curveCoordinateSystem = getCurveCoordinateSystem();
        return curveCoordinateSystem == 0 || curveCoordinateSystem == 5 || isInfinity() || this.zs[0].isOne();
    }

    public boolean isValid() {
        return implIsValid(false, true);
    }

    boolean isValidPartial() {
        return implIsValid(false, false);
    }

    public ECPoint multiply(BigInteger bigInteger) {
        return getCurve().getMultiplier().multiply(this, bigInteger);
    }

    public abstract ECPoint negate();

    public ECPoint normalize() {
        if (isInfinity()) {
            return this;
        }
        int curveCoordinateSystem = getCurveCoordinateSystem();
        if (curveCoordinateSystem == 0 || curveCoordinateSystem == 5) {
            return this;
        }
        ECFieldElement zCoord = getZCoord(0);
        if (zCoord.isOne()) {
            return this;
        }
        if (this.curve != null) {
            ECFieldElement randomFieldElementMult = this.curve.randomFieldElementMult(CryptoServicesRegistrar.getSecureRandom());
            return normalize(zCoord.multiply(randomFieldElementMult).invert().multiply(randomFieldElementMult));
        }
        throw new IllegalStateException("Detached points must be in affine coordinates");
    }

    ECPoint normalize(ECFieldElement eCFieldElement) {
        int curveCoordinateSystem = getCurveCoordinateSystem();
        if (curveCoordinateSystem != 1) {
            if (curveCoordinateSystem == 2 || curveCoordinateSystem == 3 || curveCoordinateSystem == 4) {
                ECFieldElement square = eCFieldElement.square();
                return createScaledPoint(square, square.multiply(eCFieldElement));
            } else if (curveCoordinateSystem != 6) {
                throw new IllegalStateException("not a projective coordinate system");
            }
        }
        return createScaledPoint(eCFieldElement, eCFieldElement);
    }

    protected abstract boolean satisfiesCurveEquation();

    protected boolean satisfiesOrder() {
        boolean z = true;
        if (ECConstants.ONE.equals(this.curve.getCofactor())) {
            return true;
        }
        BigInteger order = this.curve.getOrder();
        if (order != null) {
            if (!ECAlgorithms.referenceMultiply(this, order).isInfinity()) {
                z = false;
            }
        }
        return z;
    }

    public ECPoint scaleX(ECFieldElement eCFieldElement) {
        return isInfinity() ? this : getCurve().createRawPoint(getRawXCoord().multiply(eCFieldElement), getRawYCoord(), getRawZCoords());
    }

    public ECPoint scaleXNegateY(ECFieldElement eCFieldElement) {
        return isInfinity() ? this : getCurve().createRawPoint(getRawXCoord().multiply(eCFieldElement), getRawYCoord().negate(), getRawZCoords());
    }

    public ECPoint scaleY(ECFieldElement eCFieldElement) {
        return isInfinity() ? this : getCurve().createRawPoint(getRawXCoord(), getRawYCoord().multiply(eCFieldElement), getRawZCoords());
    }

    public ECPoint scaleYNegateX(ECFieldElement eCFieldElement) {
        return isInfinity() ? this : getCurve().createRawPoint(getRawXCoord().negate(), getRawYCoord().multiply(eCFieldElement), getRawZCoords());
    }

    public abstract ECPoint subtract(ECPoint eCPoint);

    public ECPoint threeTimes() {
        return twicePlus(this);
    }

    public ECPoint timesPow2(int i) {
        if (i >= 0) {
            ECPoint eCPoint = this;
            while (true) {
                i--;
                if (i < 0) {
                    return eCPoint;
                }
                eCPoint = eCPoint.twice();
            }
        } else {
            throw new IllegalArgumentException("'e' cannot be negative");
        }
    }

    public String toString() {
        if (isInfinity()) {
            return "INF";
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append('(');
        stringBuffer.append(getRawXCoord());
        stringBuffer.append(',');
        stringBuffer.append(getRawYCoord());
        for (Object append : this.zs) {
            stringBuffer.append(',');
            stringBuffer.append(append);
        }
        stringBuffer.append(')');
        return stringBuffer.toString();
    }

    public abstract ECPoint twice();

    public ECPoint twicePlus(ECPoint eCPoint) {
        return twice().add(eCPoint);
    }
}
