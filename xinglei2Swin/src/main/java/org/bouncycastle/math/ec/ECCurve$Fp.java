package org.bouncycastle.math.ec;

import java.math.BigInteger;
import org.bouncycastle.math.ec.ECCurve.AbstractFp;

public class ECCurve$Fp extends AbstractFp {
    private static final int FP_DEFAULT_COORDS = 4;
    ECPoint$Fp infinity;
    BigInteger q;
    BigInteger r;

    public ECCurve$Fp(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        this(bigInteger, bigInteger2, bigInteger3, null, null);
    }

    public ECCurve$Fp(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4, BigInteger bigInteger5) {
        super(bigInteger);
        this.q = bigInteger;
        this.r = ECFieldElement$Fp.calculateResidue(bigInteger);
        this.infinity = new ECPoint$Fp(this, null, null);
        this.a = fromBigInteger(bigInteger2);
        this.b = fromBigInteger(bigInteger3);
        this.order = bigInteger4;
        this.cofactor = bigInteger5;
        this.coord = 4;
    }

    protected ECCurve$Fp(BigInteger bigInteger, BigInteger bigInteger2, ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2, BigInteger bigInteger3, BigInteger bigInteger4) {
        super(bigInteger);
        this.q = bigInteger;
        this.r = bigInteger2;
        this.infinity = new ECPoint$Fp(this, null, null);
        this.a = eCFieldElement;
        this.b = eCFieldElement2;
        this.order = bigInteger3;
        this.cofactor = bigInteger4;
        this.coord = 4;
    }

    protected ECCurve cloneCurve() {
        return new ECCurve$Fp(this.q, this.r, this.a, this.b, this.order, this.cofactor);
    }

    protected ECPoint createRawPoint(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2) {
        return new ECPoint$Fp(this, eCFieldElement, eCFieldElement2);
    }

    protected ECPoint createRawPoint(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2, ECFieldElement[] eCFieldElementArr) {
        return new ECPoint$Fp(this, eCFieldElement, eCFieldElement2, eCFieldElementArr);
    }

    public ECFieldElement fromBigInteger(BigInteger bigInteger) {
        return new ECFieldElement$Fp(this.q, this.r, bigInteger);
    }

    public int getFieldSize() {
        return this.q.bitLength();
    }

    public ECPoint getInfinity() {
        return this.infinity;
    }

    public BigInteger getQ() {
        return this.q;
    }

    public ECPoint importPoint(ECPoint eCPoint) {
        if (!(this == eCPoint.getCurve() || getCoordinateSystem() != 2 || eCPoint.isInfinity())) {
            int coordinateSystem = eCPoint.getCurve().getCoordinateSystem();
            if (coordinateSystem == 2 || coordinateSystem == 3 || coordinateSystem == 4) {
                return new ECPoint$Fp(this, fromBigInteger(eCPoint.x.toBigInteger()), fromBigInteger(eCPoint.y.toBigInteger()), new ECFieldElement[]{fromBigInteger(eCPoint.zs[0].toBigInteger())});
            }
        }
        return super.importPoint(eCPoint);
    }

    public boolean supportsCoordinateSystem(int i) {
        return i == 0 || i == 1 || i == 2 || i == 4;
    }
}
