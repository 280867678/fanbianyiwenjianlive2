package org.bouncycastle.math.ec;

import java.math.BigInteger;
import java.util.Random;
import org.bouncycastle.util.BigIntegers;

public class ECFieldElement$Fp extends ECFieldElement$AbstractFp {
    BigInteger q;
    BigInteger r;
    BigInteger x;

    public ECFieldElement$Fp(BigInteger bigInteger, BigInteger bigInteger2) {
        this(bigInteger, calculateResidue(bigInteger), bigInteger2);
    }

    ECFieldElement$Fp(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        if (bigInteger3 == null || bigInteger3.signum() < 0 || bigInteger3.compareTo(bigInteger) >= 0) {
            throw new IllegalArgumentException("x value invalid in Fp field element");
        }
        this.q = bigInteger;
        this.r = bigInteger2;
        this.x = bigInteger3;
    }

    static BigInteger calculateResidue(BigInteger bigInteger) {
        int bitLength = bigInteger.bitLength();
        return (bitLength < 96 || bigInteger.shiftRight(bitLength - 64).longValue() != -1) ? null : ECConstants.ONE.shiftLeft(bitLength).subtract(bigInteger);
    }

    private ECFieldElement checkSqrt(ECFieldElement eCFieldElement) {
        return eCFieldElement.square().equals(this) ? eCFieldElement : null;
    }

    private BigInteger[] lucasSequence(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        int bitLength = bigInteger3.bitLength();
        int lowestSetBit = bigInteger3.getLowestSetBit();
        BigInteger bigInteger4 = ECConstants.ONE;
        BigInteger bigInteger5 = ECConstants.TWO;
        BigInteger bigInteger6 = ECConstants.ONE;
        BigInteger bigInteger7 = bigInteger;
        BigInteger bigInteger8 = bigInteger5;
        bigInteger5 = bigInteger4;
        bigInteger4 = bigInteger6;
        for (bitLength--; bitLength >= lowestSetBit + 1; bitLength--) {
            bigInteger6 = modMult(bigInteger6, bigInteger4);
            if (bigInteger3.testBit(bitLength)) {
                bigInteger4 = modMult(bigInteger6, bigInteger2);
                bigInteger5 = modMult(bigInteger5, bigInteger7);
                bigInteger8 = modReduce(bigInteger7.multiply(bigInteger8).subtract(bigInteger.multiply(bigInteger6)));
                bigInteger7 = modReduce(bigInteger7.multiply(bigInteger7).subtract(bigInteger4.shiftLeft(1)));
            } else {
                bigInteger4 = modReduce(bigInteger5.multiply(bigInteger8).subtract(bigInteger6));
                bigInteger5 = modReduce(bigInteger7.multiply(bigInteger8).subtract(bigInteger.multiply(bigInteger6)));
                bigInteger8 = modReduce(bigInteger8.multiply(bigInteger8).subtract(bigInteger6.shiftLeft(1)));
                bigInteger7 = bigInteger5;
                bigInteger5 = bigInteger4;
                bigInteger4 = bigInteger6;
            }
        }
        bigInteger3 = modMult(bigInteger6, bigInteger4);
        bigInteger2 = modMult(bigInteger3, bigInteger2);
        BigInteger modReduce = modReduce(bigInteger5.multiply(bigInteger8).subtract(bigInteger3));
        bigInteger = modReduce(bigInteger7.multiply(bigInteger8).subtract(bigInteger.multiply(bigInteger3)));
        bigInteger3 = modMult(bigInteger3, bigInteger2);
        bigInteger2 = bigInteger;
        for (int i = 1; i <= lowestSetBit; i++) {
            modReduce = modMult(modReduce, bigInteger2);
            bigInteger2 = modReduce(bigInteger2.multiply(bigInteger2).subtract(bigInteger3.shiftLeft(1)));
            bigInteger3 = modMult(bigInteger3, bigInteger3);
        }
        return new BigInteger[]{modReduce, bigInteger2};
    }

    public ECFieldElement add(ECFieldElement eCFieldElement) {
        return new ECFieldElement$Fp(this.q, this.r, modAdd(this.x, eCFieldElement.toBigInteger()));
    }

    public ECFieldElement addOne() {
        BigInteger add = this.x.add(ECConstants.ONE);
        if (add.compareTo(this.q) == 0) {
            add = ECConstants.ZERO;
        }
        return new ECFieldElement$Fp(this.q, this.r, add);
    }

    public ECFieldElement divide(ECFieldElement eCFieldElement) {
        return new ECFieldElement$Fp(this.q, this.r, modMult(this.x, modInverse(eCFieldElement.toBigInteger())));
    }

    public boolean equals(Object obj) {
        boolean z = true;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ECFieldElement$Fp)) {
            return false;
        }
        ECFieldElement$Fp eCFieldElement$Fp = (ECFieldElement$Fp) obj;
        if (!this.q.equals(eCFieldElement$Fp.q) || !this.x.equals(eCFieldElement$Fp.x)) {
            z = false;
        }
        return z;
    }

    public String getFieldName() {
        return "Fp";
    }

    public int getFieldSize() {
        return this.q.bitLength();
    }

    public BigInteger getQ() {
        return this.q;
    }

    public int hashCode() {
        return this.q.hashCode() ^ this.x.hashCode();
    }

    public ECFieldElement invert() {
        return new ECFieldElement$Fp(this.q, this.r, modInverse(this.x));
    }

    protected BigInteger modAdd(BigInteger bigInteger, BigInteger bigInteger2) {
        bigInteger = bigInteger.add(bigInteger2);
        return bigInteger.compareTo(this.q) >= 0 ? bigInteger.subtract(this.q) : bigInteger;
    }

    protected BigInteger modDouble(BigInteger bigInteger) {
        bigInteger = bigInteger.shiftLeft(1);
        return bigInteger.compareTo(this.q) >= 0 ? bigInteger.subtract(this.q) : bigInteger;
    }

    protected BigInteger modHalf(BigInteger bigInteger) {
        if (bigInteger.testBit(0)) {
            bigInteger = this.q.add(bigInteger);
        }
        return bigInteger.shiftRight(1);
    }

    protected BigInteger modHalfAbs(BigInteger bigInteger) {
        if (bigInteger.testBit(0)) {
            bigInteger = this.q.subtract(bigInteger);
        }
        return bigInteger.shiftRight(1);
    }

    protected BigInteger modInverse(BigInteger bigInteger) {
        return BigIntegers.modOddInverse(this.q, bigInteger);
    }

    protected BigInteger modMult(BigInteger bigInteger, BigInteger bigInteger2) {
        return modReduce(bigInteger.multiply(bigInteger2));
    }

    protected BigInteger modReduce(BigInteger bigInteger) {
        if (this.r == null) {
            return bigInteger.mod(this.q);
        }
        Object obj = bigInteger.signum() < 0 ? 1 : null;
        if (obj != null) {
            bigInteger = bigInteger.abs();
        }
        int bitLength = this.q.bitLength();
        boolean equals = this.r.equals(ECConstants.ONE);
        while (bigInteger.bitLength() > bitLength + 1) {
            BigInteger shiftRight = bigInteger.shiftRight(bitLength);
            bigInteger = bigInteger.subtract(shiftRight.shiftLeft(bitLength));
            if (!equals) {
                shiftRight = shiftRight.multiply(this.r);
            }
            bigInteger = shiftRight.add(bigInteger);
        }
        while (bigInteger.compareTo(this.q) >= 0) {
            bigInteger = bigInteger.subtract(this.q);
        }
        return (obj == null || bigInteger.signum() == 0) ? bigInteger : this.q.subtract(bigInteger);
    }

    protected BigInteger modSubtract(BigInteger bigInteger, BigInteger bigInteger2) {
        bigInteger = bigInteger.subtract(bigInteger2);
        return bigInteger.signum() < 0 ? bigInteger.add(this.q) : bigInteger;
    }

    public ECFieldElement multiply(ECFieldElement eCFieldElement) {
        return new ECFieldElement$Fp(this.q, this.r, modMult(this.x, eCFieldElement.toBigInteger()));
    }

    public ECFieldElement multiplyMinusProduct(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2, ECFieldElement eCFieldElement3) {
        BigInteger bigInteger = this.x;
        BigInteger toBigInteger = eCFieldElement.toBigInteger();
        BigInteger toBigInteger2 = eCFieldElement2.toBigInteger();
        BigInteger toBigInteger3 = eCFieldElement3.toBigInteger();
        return new ECFieldElement$Fp(this.q, this.r, modReduce(bigInteger.multiply(toBigInteger).subtract(toBigInteger2.multiply(toBigInteger3))));
    }

    public ECFieldElement multiplyPlusProduct(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2, ECFieldElement eCFieldElement3) {
        BigInteger bigInteger = this.x;
        BigInteger toBigInteger = eCFieldElement.toBigInteger();
        BigInteger toBigInteger2 = eCFieldElement2.toBigInteger();
        BigInteger toBigInteger3 = eCFieldElement3.toBigInteger();
        return new ECFieldElement$Fp(this.q, this.r, modReduce(bigInteger.multiply(toBigInteger).add(toBigInteger2.multiply(toBigInteger3))));
    }

    public ECFieldElement negate() {
        if (this.x.signum() == 0) {
            return this;
        }
        BigInteger bigInteger = this.q;
        return new ECFieldElement$Fp(bigInteger, this.r, bigInteger.subtract(this.x));
    }

    public ECFieldElement sqrt() {
        if (!isZero()) {
            if (!isOne()) {
                if (!this.q.testBit(0)) {
                    throw new RuntimeException("not done yet");
                } else if (this.q.testBit(1)) {
                    r0 = this.q.shiftRight(2).add(ECConstants.ONE);
                    BigInteger bigInteger = this.q;
                    return checkSqrt(new ECFieldElement$Fp(bigInteger, this.r, this.x.modPow(r0, bigInteger)));
                } else if (this.q.testBit(2)) {
                    r0 = this.x.modPow(this.q.shiftRight(3), this.q);
                    BigInteger modMult = modMult(r0, this.x);
                    if (modMult(modMult, r0).equals(ECConstants.ONE)) {
                        return checkSqrt(new ECFieldElement$Fp(this.q, this.r, modMult));
                    }
                    return checkSqrt(new ECFieldElement$Fp(this.q, this.r, modMult(modMult, ECConstants.TWO.modPow(this.q.shiftRight(2), this.q))));
                } else {
                    r0 = this.q.shiftRight(1);
                    if (!this.x.modPow(r0, this.q).equals(ECConstants.ONE)) {
                        return null;
                    }
                    BigInteger bigInteger2 = this.x;
                    BigInteger modDouble = modDouble(modDouble(bigInteger2));
                    BigInteger add = r0.add(ECConstants.ONE);
                    BigInteger subtract = this.q.subtract(ECConstants.ONE);
                    Random random = new Random();
                    while (true) {
                        BigInteger bigInteger3 = new BigInteger(this.q.bitLength(), random);
                        if (bigInteger3.compareTo(this.q) < 0 && modReduce(bigInteger3.multiply(bigInteger3).subtract(modDouble)).modPow(r0, this.q).equals(subtract)) {
                            BigInteger[] lucasSequence = lucasSequence(bigInteger3, bigInteger2, add);
                            BigInteger bigInteger4 = lucasSequence[0];
                            bigInteger3 = lucasSequence[1];
                            if (modMult(bigInteger3, bigInteger3).equals(modDouble)) {
                                return new ECFieldElement$Fp(this.q, this.r, modHalfAbs(bigInteger3));
                            }
                            if (!(bigInteger4.equals(ECConstants.ONE) || bigInteger4.equals(subtract))) {
                                return null;
                            }
                        }
                    }
                }
            }
        }
        return this;
    }

    public ECFieldElement square() {
        BigInteger bigInteger = this.q;
        BigInteger bigInteger2 = this.r;
        BigInteger bigInteger3 = this.x;
        return new ECFieldElement$Fp(bigInteger, bigInteger2, modMult(bigInteger3, bigInteger3));
    }

    public ECFieldElement squareMinusProduct(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2) {
        BigInteger bigInteger = this.x;
        BigInteger toBigInteger = eCFieldElement.toBigInteger();
        BigInteger toBigInteger2 = eCFieldElement2.toBigInteger();
        return new ECFieldElement$Fp(this.q, this.r, modReduce(bigInteger.multiply(bigInteger).subtract(toBigInteger.multiply(toBigInteger2))));
    }

    public ECFieldElement squarePlusProduct(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2) {
        BigInteger bigInteger = this.x;
        BigInteger toBigInteger = eCFieldElement.toBigInteger();
        BigInteger toBigInteger2 = eCFieldElement2.toBigInteger();
        return new ECFieldElement$Fp(this.q, this.r, modReduce(bigInteger.multiply(bigInteger).add(toBigInteger.multiply(toBigInteger2))));
    }

    public ECFieldElement subtract(ECFieldElement eCFieldElement) {
        return new ECFieldElement$Fp(this.q, this.r, modSubtract(this.x, eCFieldElement.toBigInteger()));
    }

    public BigInteger toBigInteger() {
        return this.x;
    }
}
