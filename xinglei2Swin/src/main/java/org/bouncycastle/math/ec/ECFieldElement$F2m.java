package org.bouncycastle.math.ec;

import java.math.BigInteger;
import org.bouncycastle.util.Arrays;

public class ECFieldElement$F2m extends ECFieldElement$AbstractF2m {
    public static final int GNB = 1;
    public static final int PPB = 3;
    public static final int TPB = 2;
    private int[] ks;
    private int m;
    private int representation;
    LongArray x;

    public ECFieldElement$F2m(int i, int i2, int i3, int i4, BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > i) {
            throw new IllegalArgumentException("x value invalid in F2m field element");
        }
        if (i3 == 0 && i4 == 0) {
            this.representation = 2;
            this.ks = new int[]{i2};
        } else if (i3 >= i4) {
            throw new IllegalArgumentException("k2 must be smaller than k3");
        } else if (i3 > 0) {
            this.representation = 3;
            this.ks = new int[]{i2, i3, i4};
        } else {
            throw new IllegalArgumentException("k2 must be larger than 0");
        }
        this.m = i;
        this.x = new LongArray(bigInteger);
    }

    ECFieldElement$F2m(int i, int[] iArr, LongArray longArray) {
        this.m = i;
        this.representation = iArr.length == 1 ? 2 : 3;
        this.ks = iArr;
        this.x = longArray;
    }

    public ECFieldElement add(ECFieldElement eCFieldElement) {
        LongArray longArray = (LongArray) this.x.clone();
        longArray.addShiftedByWords(((ECFieldElement$F2m) eCFieldElement).x, 0);
        return new ECFieldElement$F2m(this.m, this.ks, longArray);
    }

    public ECFieldElement addOne() {
        return new ECFieldElement$F2m(this.m, this.ks, this.x.addOne());
    }

    public int bitLength() {
        return this.x.degree();
    }

    public ECFieldElement divide(ECFieldElement eCFieldElement) {
        return multiply(eCFieldElement.invert());
    }

    public boolean equals(Object obj) {
        boolean z = true;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ECFieldElement$F2m)) {
            return false;
        }
        ECFieldElement$F2m eCFieldElement$F2m = (ECFieldElement$F2m) obj;
        if (this.m != eCFieldElement$F2m.m || this.representation != eCFieldElement$F2m.representation || !Arrays.areEqual(this.ks, eCFieldElement$F2m.ks) || !this.x.equals(eCFieldElement$F2m.x)) {
            z = false;
        }
        return z;
    }

    public String getFieldName() {
        return "F2m";
    }

    public int getFieldSize() {
        return this.m;
    }

    public int getK1() {
        return this.ks[0];
    }

    public int getK2() {
        int[] iArr = this.ks;
        return iArr.length >= 2 ? iArr[1] : 0;
    }

    public int getK3() {
        int[] iArr = this.ks;
        return iArr.length >= 3 ? iArr[2] : 0;
    }

    public int getM() {
        return this.m;
    }

    public int getRepresentation() {
        return this.representation;
    }

    public int hashCode() {
        return (this.x.hashCode() ^ this.m) ^ Arrays.hashCode(this.ks);
    }

    public ECFieldElement invert() {
        int i = this.m;
        int[] iArr = this.ks;
        return new ECFieldElement$F2m(i, iArr, this.x.modInverse(i, iArr));
    }

    public boolean isOne() {
        return this.x.isOne();
    }

    public boolean isZero() {
        return this.x.isZero();
    }

    public ECFieldElement multiply(ECFieldElement eCFieldElement) {
        int i = this.m;
        int[] iArr = this.ks;
        return new ECFieldElement$F2m(i, iArr, this.x.modMultiply(((ECFieldElement$F2m) eCFieldElement).x, i, iArr));
    }

    public ECFieldElement multiplyMinusProduct(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2, ECFieldElement eCFieldElement3) {
        return multiplyPlusProduct(eCFieldElement, eCFieldElement2, eCFieldElement3);
    }

    public ECFieldElement multiplyPlusProduct(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2, ECFieldElement eCFieldElement3) {
        LongArray longArray = this.x;
        LongArray longArray2 = ((ECFieldElement$F2m) eCFieldElement).x;
        LongArray longArray3 = ((ECFieldElement$F2m) eCFieldElement2).x;
        LongArray longArray4 = ((ECFieldElement$F2m) eCFieldElement3).x;
        LongArray multiply = longArray.multiply(longArray2, this.m, this.ks);
        longArray3 = longArray3.multiply(longArray4, this.m, this.ks);
        if (multiply == longArray || multiply == longArray2) {
            multiply = (LongArray) multiply.clone();
        }
        multiply.addShiftedByWords(longArray3, 0);
        multiply.reduce(this.m, this.ks);
        return new ECFieldElement$F2m(this.m, this.ks, multiply);
    }

    public ECFieldElement negate() {
        return this;
    }

    public ECFieldElement sqrt() {
        if (!this.x.isZero()) {
            if (!this.x.isOne()) {
                return squarePow(this.m - 1);
            }
        }
        return this;
    }

    public ECFieldElement square() {
        int i = this.m;
        int[] iArr = this.ks;
        return new ECFieldElement$F2m(i, iArr, this.x.modSquare(i, iArr));
    }

    public ECFieldElement squareMinusProduct(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2) {
        return squarePlusProduct(eCFieldElement, eCFieldElement2);
    }

    public ECFieldElement squarePlusProduct(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2) {
        LongArray longArray = this.x;
        LongArray longArray2 = ((ECFieldElement$F2m) eCFieldElement).x;
        LongArray longArray3 = ((ECFieldElement$F2m) eCFieldElement2).x;
        LongArray square = longArray.square(this.m, this.ks);
        longArray2 = longArray2.multiply(longArray3, this.m, this.ks);
        if (square == longArray) {
            square = (LongArray) square.clone();
        }
        square.addShiftedByWords(longArray2, 0);
        square.reduce(this.m, this.ks);
        return new ECFieldElement$F2m(this.m, this.ks, square);
    }

    public ECFieldElement squarePow(int i) {
        if (i < 1) {
            return this;
        }
        int i2 = this.m;
        int[] iArr = this.ks;
        return new ECFieldElement$F2m(i2, iArr, this.x.modSquareN(i, i2, iArr));
    }

    public ECFieldElement subtract(ECFieldElement eCFieldElement) {
        return add(eCFieldElement);
    }

    public boolean testBitZero() {
        return this.x.testBitZero();
    }

    public BigInteger toBigInteger() {
        return this.x.toBigInteger();
    }
}
