package org.bouncycastle.math.p154ec;

import java.math.BigInteger;
import java.util.Random;
import org.bouncycastle.util.Arrays;
import org.bouncycastle.util.BigIntegers;
import org.bouncycastle.util.Integers;

/* renamed from: org.bouncycastle.math.ec.ECFieldElement */
/* loaded from: classes3.dex */
public abstract class ECFieldElement implements ECConstants {

    /* renamed from: org.bouncycastle.math.ec.ECFieldElement$AbstractF2m */
    /* loaded from: classes4.dex */
    public static abstract class AbstractF2m extends ECFieldElement {
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v1, types: [org.bouncycastle.math.ec.ECFieldElement] */
        /* JADX WARN: Type inference failed for: r3v3 */
        /* JADX WARN: Type inference failed for: r4v3, types: [org.bouncycastle.math.ec.ECFieldElement] */
        public ECFieldElement halfTrace() {
            int fieldSize = getFieldSize();
            if ((fieldSize & 1) != 0) {
                int i = (fieldSize + 1) >>> 1;
                int numberOfLeadingZeros = 31 - Integers.numberOfLeadingZeros(i);
                int i2 = 1;
                ECFieldElement eCFieldElement = this;
                while (numberOfLeadingZeros > 0) {
                    eCFieldElement = eCFieldElement.squarePow(i2 << 1).add(eCFieldElement);
                    numberOfLeadingZeros--;
                    i2 = i >>> numberOfLeadingZeros;
                    if ((i2 & 1) != 0) {
                        eCFieldElement = eCFieldElement.squarePow(2).add(this);
                    }
                }
                return eCFieldElement;
            }
            throw new IllegalStateException("Half-trace only defined for odd m");
        }

        public boolean hasFastTrace() {
            return false;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v1, types: [org.bouncycastle.math.ec.ECFieldElement] */
        /* JADX WARN: Type inference failed for: r3v3 */
        /* JADX WARN: Type inference failed for: r4v2, types: [org.bouncycastle.math.ec.ECFieldElement] */
        public int trace() {
            int fieldSize = getFieldSize();
            int numberOfLeadingZeros = 31 - Integers.numberOfLeadingZeros(fieldSize);
            int i = 1;
            ECFieldElement eCFieldElement = this;
            while (numberOfLeadingZeros > 0) {
                eCFieldElement = eCFieldElement.squarePow(i).add(eCFieldElement);
                numberOfLeadingZeros--;
                i = fieldSize >>> numberOfLeadingZeros;
                if ((i & 1) != 0) {
                    eCFieldElement = eCFieldElement.square().add(this);
                }
            }
            if (eCFieldElement.isZero()) {
                return 0;
            }
            if (eCFieldElement.isOne()) {
                return 1;
            }
            throw new IllegalStateException("Internal error in trace calculation");
        }
    }

    /* renamed from: org.bouncycastle.math.ec.ECFieldElement$AbstractFp */
    /* loaded from: classes4.dex */
    public static abstract class AbstractFp extends ECFieldElement {
    }

    /* renamed from: org.bouncycastle.math.ec.ECFieldElement$F2m */
    /* loaded from: classes4.dex */
    public static class F2m extends AbstractF2m {
        public static final int GNB = 1;
        public static final int PPB = 3;
        public static final int TPB = 2;

        /* renamed from: ks */
        private int[] f5274ks;

        /* renamed from: m */
        private int f5275m;
        private int representation;

        /* renamed from: x */
        LongArray f5276x;

        public F2m(int i, int i2, int i3, int i4, BigInteger bigInteger) {
            if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > i) {
                throw new IllegalArgumentException("x value invalid in F2m field element");
            }
            if (i3 == 0 && i4 == 0) {
                this.representation = 2;
                this.f5274ks = new int[]{i2};
            } else if (i3 >= i4) {
                throw new IllegalArgumentException("k2 must be smaller than k3");
            } else if (i3 > 0) {
                this.representation = 3;
                this.f5274ks = new int[]{i2, i3, i4};
            } else {
                throw new IllegalArgumentException("k2 must be larger than 0");
            }
            this.f5275m = i;
            this.f5276x = new LongArray(bigInteger);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public F2m(int i, int[] iArr, LongArray longArray) {
            this.f5275m = i;
            this.representation = iArr.length == 1 ? 2 : 3;
            this.f5274ks = iArr;
            this.f5276x = longArray;
        }

        @Override // org.bouncycastle.math.p154ec.ECFieldElement
        public ECFieldElement add(ECFieldElement eCFieldElement) {
            LongArray longArray = (LongArray) this.f5276x.clone();
            longArray.addShiftedByWords(((F2m) eCFieldElement).f5276x, 0);
            return new F2m(this.f5275m, this.f5274ks, longArray);
        }

        @Override // org.bouncycastle.math.p154ec.ECFieldElement
        public ECFieldElement addOne() {
            return new F2m(this.f5275m, this.f5274ks, this.f5276x.addOne());
        }

        @Override // org.bouncycastle.math.p154ec.ECFieldElement
        public int bitLength() {
            return this.f5276x.degree();
        }

        @Override // org.bouncycastle.math.p154ec.ECFieldElement
        public ECFieldElement divide(ECFieldElement eCFieldElement) {
            return multiply(eCFieldElement.invert());
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof F2m)) {
                return false;
            }
            F2m f2m = (F2m) obj;
            return this.f5275m == f2m.f5275m && this.representation == f2m.representation && Arrays.areEqual(this.f5274ks, f2m.f5274ks) && this.f5276x.equals(f2m.f5276x);
        }

        @Override // org.bouncycastle.math.p154ec.ECFieldElement
        public String getFieldName() {
            return "F2m";
        }

        @Override // org.bouncycastle.math.p154ec.ECFieldElement
        public int getFieldSize() {
            return this.f5275m;
        }

        public int getK1() {
            return this.f5274ks[0];
        }

        public int getK2() {
            int[] iArr = this.f5274ks;
            if (iArr.length >= 2) {
                return iArr[1];
            }
            return 0;
        }

        public int getK3() {
            int[] iArr = this.f5274ks;
            if (iArr.length >= 3) {
                return iArr[2];
            }
            return 0;
        }

        public int getM() {
            return this.f5275m;
        }

        public int getRepresentation() {
            return this.representation;
        }

        public int hashCode() {
            return (this.f5276x.hashCode() ^ this.f5275m) ^ Arrays.hashCode(this.f5274ks);
        }

        @Override // org.bouncycastle.math.p154ec.ECFieldElement
        public ECFieldElement invert() {
            int i = this.f5275m;
            int[] iArr = this.f5274ks;
            return new F2m(i, iArr, this.f5276x.modInverse(i, iArr));
        }

        @Override // org.bouncycastle.math.p154ec.ECFieldElement
        public boolean isOne() {
            return this.f5276x.isOne();
        }

        @Override // org.bouncycastle.math.p154ec.ECFieldElement
        public boolean isZero() {
            return this.f5276x.isZero();
        }

        @Override // org.bouncycastle.math.p154ec.ECFieldElement
        public ECFieldElement multiply(ECFieldElement eCFieldElement) {
            int i = this.f5275m;
            int[] iArr = this.f5274ks;
            return new F2m(i, iArr, this.f5276x.modMultiply(((F2m) eCFieldElement).f5276x, i, iArr));
        }

        @Override // org.bouncycastle.math.p154ec.ECFieldElement
        public ECFieldElement multiplyMinusProduct(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2, ECFieldElement eCFieldElement3) {
            return multiplyPlusProduct(eCFieldElement, eCFieldElement2, eCFieldElement3);
        }

        @Override // org.bouncycastle.math.p154ec.ECFieldElement
        public ECFieldElement multiplyPlusProduct(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2, ECFieldElement eCFieldElement3) {
            LongArray longArray = this.f5276x;
            LongArray longArray2 = ((F2m) eCFieldElement).f5276x;
            LongArray longArray3 = ((F2m) eCFieldElement2).f5276x;
            LongArray longArray4 = ((F2m) eCFieldElement3).f5276x;
            LongArray multiply = longArray.multiply(longArray2, this.f5275m, this.f5274ks);
            LongArray multiply2 = longArray3.multiply(longArray4, this.f5275m, this.f5274ks);
            if (multiply == longArray || multiply == longArray2) {
                multiply = (LongArray) multiply.clone();
            }
            multiply.addShiftedByWords(multiply2, 0);
            multiply.reduce(this.f5275m, this.f5274ks);
            return new F2m(this.f5275m, this.f5274ks, multiply);
        }

        @Override // org.bouncycastle.math.p154ec.ECFieldElement
        public ECFieldElement negate() {
            return this;
        }

        @Override // org.bouncycastle.math.p154ec.ECFieldElement
        public ECFieldElement sqrt() {
            return (this.f5276x.isZero() || this.f5276x.isOne()) ? this : squarePow(this.f5275m - 1);
        }

        @Override // org.bouncycastle.math.p154ec.ECFieldElement
        public ECFieldElement square() {
            int i = this.f5275m;
            int[] iArr = this.f5274ks;
            return new F2m(i, iArr, this.f5276x.modSquare(i, iArr));
        }

        @Override // org.bouncycastle.math.p154ec.ECFieldElement
        public ECFieldElement squareMinusProduct(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2) {
            return squarePlusProduct(eCFieldElement, eCFieldElement2);
        }

        @Override // org.bouncycastle.math.p154ec.ECFieldElement
        public ECFieldElement squarePlusProduct(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2) {
            LongArray longArray = this.f5276x;
            LongArray longArray2 = ((F2m) eCFieldElement).f5276x;
            LongArray longArray3 = ((F2m) eCFieldElement2).f5276x;
            LongArray square = longArray.square(this.f5275m, this.f5274ks);
            LongArray multiply = longArray2.multiply(longArray3, this.f5275m, this.f5274ks);
            if (square == longArray) {
                square = (LongArray) square.clone();
            }
            square.addShiftedByWords(multiply, 0);
            square.reduce(this.f5275m, this.f5274ks);
            return new F2m(this.f5275m, this.f5274ks, square);
        }

        @Override // org.bouncycastle.math.p154ec.ECFieldElement
        public ECFieldElement squarePow(int i) {
            if (i < 1) {
                return this;
            }
            int i2 = this.f5275m;
            int[] iArr = this.f5274ks;
            return new F2m(i2, iArr, this.f5276x.modSquareN(i, i2, iArr));
        }

        @Override // org.bouncycastle.math.p154ec.ECFieldElement
        public ECFieldElement subtract(ECFieldElement eCFieldElement) {
            return add(eCFieldElement);
        }

        @Override // org.bouncycastle.math.p154ec.ECFieldElement
        public boolean testBitZero() {
            return this.f5276x.testBitZero();
        }

        @Override // org.bouncycastle.math.p154ec.ECFieldElement
        public BigInteger toBigInteger() {
            return this.f5276x.toBigInteger();
        }
    }

    /* renamed from: org.bouncycastle.math.ec.ECFieldElement$Fp */
    /* loaded from: classes4.dex */
    public static class C9870Fp extends AbstractFp {

        /* renamed from: q */
        BigInteger f5277q;

        /* renamed from: r */
        BigInteger f5278r;

        /* renamed from: x */
        BigInteger f5279x;

        public C9870Fp(BigInteger bigInteger, BigInteger bigInteger2) {
            this(bigInteger, calculateResidue(bigInteger), bigInteger2);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public C9870Fp(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
            if (bigInteger3 == null || bigInteger3.signum() < 0 || bigInteger3.compareTo(bigInteger) >= 0) {
                throw new IllegalArgumentException("x value invalid in Fp field element");
            }
            this.f5277q = bigInteger;
            this.f5278r = bigInteger2;
            this.f5279x = bigInteger3;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static BigInteger calculateResidue(BigInteger bigInteger) {
            int bitLength = bigInteger.bitLength();
            if (bitLength < 96 || bigInteger.shiftRight(bitLength - 64).longValue() != -1) {
                return null;
            }
            return ECConstants.ONE.shiftLeft(bitLength).subtract(bigInteger);
        }

        private ECFieldElement checkSqrt(ECFieldElement eCFieldElement) {
            if (eCFieldElement.square().equals(this)) {
                return eCFieldElement;
            }
            return null;
        }

        private BigInteger[] lucasSequence(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
            int bitLength = bigInteger3.bitLength();
            int lowestSetBit = bigInteger3.getLowestSetBit();
            BigInteger bigInteger4 = ECConstants.ONE;
            BigInteger bigInteger5 = ECConstants.TWO;
            BigInteger bigInteger6 = ECConstants.ONE;
            BigInteger bigInteger7 = bigInteger;
            BigInteger bigInteger8 = bigInteger6;
            for (int i = bitLength - 1; i >= lowestSetBit + 1; i--) {
                bigInteger6 = modMult(bigInteger6, bigInteger8);
                if (bigInteger3.testBit(i)) {
                    bigInteger8 = modMult(bigInteger6, bigInteger2);
                    bigInteger4 = modMult(bigInteger4, bigInteger7);
                    bigInteger5 = modReduce(bigInteger7.multiply(bigInteger5).subtract(bigInteger.multiply(bigInteger6)));
                    bigInteger7 = modReduce(bigInteger7.multiply(bigInteger7).subtract(bigInteger8.shiftLeft(1)));
                } else {
                    bigInteger4 = modReduce(bigInteger4.multiply(bigInteger5).subtract(bigInteger6));
                    bigInteger7 = modReduce(bigInteger7.multiply(bigInteger5).subtract(bigInteger.multiply(bigInteger6)));
                    bigInteger5 = modReduce(bigInteger5.multiply(bigInteger5).subtract(bigInteger6.shiftLeft(1)));
                    bigInteger8 = bigInteger6;
                }
            }
            BigInteger modMult = modMult(bigInteger6, bigInteger8);
            BigInteger modMult2 = modMult(modMult, bigInteger2);
            BigInteger modReduce = modReduce(bigInteger4.multiply(bigInteger5).subtract(modMult));
            BigInteger modReduce2 = modReduce(bigInteger7.multiply(bigInteger5).subtract(bigInteger.multiply(modMult)));
            BigInteger modMult3 = modMult(modMult, modMult2);
            for (int i2 = 1; i2 <= lowestSetBit; i2++) {
                modReduce = modMult(modReduce, modReduce2);
                modReduce2 = modReduce(modReduce2.multiply(modReduce2).subtract(modMult3.shiftLeft(1)));
                modMult3 = modMult(modMult3, modMult3);
            }
            return new BigInteger[]{modReduce, modReduce2};
        }

        @Override // org.bouncycastle.math.p154ec.ECFieldElement
        public ECFieldElement add(ECFieldElement eCFieldElement) {
            return new C9870Fp(this.f5277q, this.f5278r, modAdd(this.f5279x, eCFieldElement.toBigInteger()));
        }

        @Override // org.bouncycastle.math.p154ec.ECFieldElement
        public ECFieldElement addOne() {
            BigInteger add = this.f5279x.add(ECConstants.ONE);
            if (add.compareTo(this.f5277q) == 0) {
                add = ECConstants.ZERO;
            }
            return new C9870Fp(this.f5277q, this.f5278r, add);
        }

        @Override // org.bouncycastle.math.p154ec.ECFieldElement
        public ECFieldElement divide(ECFieldElement eCFieldElement) {
            return new C9870Fp(this.f5277q, this.f5278r, modMult(this.f5279x, modInverse(eCFieldElement.toBigInteger())));
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof C9870Fp)) {
                return false;
            }
            C9870Fp fp = (C9870Fp) obj;
            return this.f5277q.equals(fp.f5277q) && this.f5279x.equals(fp.f5279x);
        }

        @Override // org.bouncycastle.math.p154ec.ECFieldElement
        public String getFieldName() {
            return "Fp";
        }

        @Override // org.bouncycastle.math.p154ec.ECFieldElement
        public int getFieldSize() {
            return this.f5277q.bitLength();
        }

        public BigInteger getQ() {
            return this.f5277q;
        }

        public int hashCode() {
            return this.f5277q.hashCode() ^ this.f5279x.hashCode();
        }

        @Override // org.bouncycastle.math.p154ec.ECFieldElement
        public ECFieldElement invert() {
            return new C9870Fp(this.f5277q, this.f5278r, modInverse(this.f5279x));
        }

        protected BigInteger modAdd(BigInteger bigInteger, BigInteger bigInteger2) {
            BigInteger add = bigInteger.add(bigInteger2);
            return add.compareTo(this.f5277q) >= 0 ? add.subtract(this.f5277q) : add;
        }

        protected BigInteger modDouble(BigInteger bigInteger) {
            BigInteger shiftLeft = bigInteger.shiftLeft(1);
            return shiftLeft.compareTo(this.f5277q) >= 0 ? shiftLeft.subtract(this.f5277q) : shiftLeft;
        }

        protected BigInteger modHalf(BigInteger bigInteger) {
            if (bigInteger.testBit(0)) {
                bigInteger = this.f5277q.add(bigInteger);
            }
            return bigInteger.shiftRight(1);
        }

        protected BigInteger modHalfAbs(BigInteger bigInteger) {
            if (bigInteger.testBit(0)) {
                bigInteger = this.f5277q.subtract(bigInteger);
            }
            return bigInteger.shiftRight(1);
        }

        protected BigInteger modInverse(BigInteger bigInteger) {
            return BigIntegers.modOddInverse(this.f5277q, bigInteger);
        }

        protected BigInteger modMult(BigInteger bigInteger, BigInteger bigInteger2) {
            return modReduce(bigInteger.multiply(bigInteger2));
        }

        protected BigInteger modReduce(BigInteger bigInteger) {
            if (this.f5278r == null) {
                return bigInteger.mod(this.f5277q);
            }
            boolean z = bigInteger.signum() < 0;
            if (z) {
                bigInteger = bigInteger.abs();
            }
            int bitLength = this.f5277q.bitLength();
            boolean equals = this.f5278r.equals(ECConstants.ONE);
            while (bigInteger.bitLength() > bitLength + 1) {
                BigInteger shiftRight = bigInteger.shiftRight(bitLength);
                BigInteger subtract = bigInteger.subtract(shiftRight.shiftLeft(bitLength));
                if (!equals) {
                    shiftRight = shiftRight.multiply(this.f5278r);
                }
                bigInteger = shiftRight.add(subtract);
            }
            while (bigInteger.compareTo(this.f5277q) >= 0) {
                bigInteger = bigInteger.subtract(this.f5277q);
            }
            return (!z || bigInteger.signum() == 0) ? bigInteger : this.f5277q.subtract(bigInteger);
        }

        protected BigInteger modSubtract(BigInteger bigInteger, BigInteger bigInteger2) {
            BigInteger subtract = bigInteger.subtract(bigInteger2);
            return subtract.signum() < 0 ? subtract.add(this.f5277q) : subtract;
        }

        @Override // org.bouncycastle.math.p154ec.ECFieldElement
        public ECFieldElement multiply(ECFieldElement eCFieldElement) {
            return new C9870Fp(this.f5277q, this.f5278r, modMult(this.f5279x, eCFieldElement.toBigInteger()));
        }

        @Override // org.bouncycastle.math.p154ec.ECFieldElement
        public ECFieldElement multiplyMinusProduct(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2, ECFieldElement eCFieldElement3) {
            BigInteger bigInteger = this.f5279x;
            BigInteger bigInteger2 = eCFieldElement.toBigInteger();
            BigInteger bigInteger3 = eCFieldElement2.toBigInteger();
            BigInteger bigInteger4 = eCFieldElement3.toBigInteger();
            return new C9870Fp(this.f5277q, this.f5278r, modReduce(bigInteger.multiply(bigInteger2).subtract(bigInteger3.multiply(bigInteger4))));
        }

        @Override // org.bouncycastle.math.p154ec.ECFieldElement
        public ECFieldElement multiplyPlusProduct(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2, ECFieldElement eCFieldElement3) {
            BigInteger bigInteger = this.f5279x;
            BigInteger bigInteger2 = eCFieldElement.toBigInteger();
            BigInteger bigInteger3 = eCFieldElement2.toBigInteger();
            BigInteger bigInteger4 = eCFieldElement3.toBigInteger();
            return new C9870Fp(this.f5277q, this.f5278r, modReduce(bigInteger.multiply(bigInteger2).add(bigInteger3.multiply(bigInteger4))));
        }

        @Override // org.bouncycastle.math.p154ec.ECFieldElement
        public ECFieldElement negate() {
            if (this.f5279x.signum() == 0) {
                return this;
            }
            BigInteger bigInteger = this.f5277q;
            return new C9870Fp(bigInteger, this.f5278r, bigInteger.subtract(this.f5279x));
        }

        @Override // org.bouncycastle.math.p154ec.ECFieldElement
        public ECFieldElement sqrt() {
            if (isZero() || isOne()) {
                return this;
            }
            if (!this.f5277q.testBit(0)) {
                throw new RuntimeException("not done yet");
            } else if (this.f5277q.testBit(1)) {
                BigInteger add = this.f5277q.shiftRight(2).add(ECConstants.ONE);
                BigInteger bigInteger = this.f5277q;
                return checkSqrt(new C9870Fp(bigInteger, this.f5278r, this.f5279x.modPow(add, bigInteger)));
            } else if (this.f5277q.testBit(2)) {
                BigInteger modPow = this.f5279x.modPow(this.f5277q.shiftRight(3), this.f5277q);
                BigInteger modMult = modMult(modPow, this.f5279x);
                if (modMult(modMult, modPow).equals(ECConstants.ONE)) {
                    return checkSqrt(new C9870Fp(this.f5277q, this.f5278r, modMult));
                }
                return checkSqrt(new C9870Fp(this.f5277q, this.f5278r, modMult(modMult, ECConstants.TWO.modPow(this.f5277q.shiftRight(2), this.f5277q))));
            } else {
                BigInteger shiftRight = this.f5277q.shiftRight(1);
                if (!this.f5279x.modPow(shiftRight, this.f5277q).equals(ECConstants.ONE)) {
                    return null;
                }
                BigInteger bigInteger2 = this.f5279x;
                BigInteger modDouble = modDouble(modDouble(bigInteger2));
                BigInteger add2 = shiftRight.add(ECConstants.ONE);
                BigInteger subtract = this.f5277q.subtract(ECConstants.ONE);
                Random random = new Random();
                while (true) {
                    BigInteger bigInteger3 = new BigInteger(this.f5277q.bitLength(), random);
                    if (bigInteger3.compareTo(this.f5277q) < 0 && modReduce(bigInteger3.multiply(bigInteger3).subtract(modDouble)).modPow(shiftRight, this.f5277q).equals(subtract)) {
                        BigInteger[] lucasSequence = lucasSequence(bigInteger3, bigInteger2, add2);
                        BigInteger bigInteger4 = lucasSequence[0];
                        BigInteger bigInteger5 = lucasSequence[1];
                        if (modMult(bigInteger5, bigInteger5).equals(modDouble)) {
                            return new C9870Fp(this.f5277q, this.f5278r, modHalfAbs(bigInteger5));
                        }
                        if (!bigInteger4.equals(ECConstants.ONE) && !bigInteger4.equals(subtract)) {
                            return null;
                        }
                    }
                }
            }
        }

        @Override // org.bouncycastle.math.p154ec.ECFieldElement
        public ECFieldElement square() {
            BigInteger bigInteger = this.f5277q;
            BigInteger bigInteger2 = this.f5278r;
            BigInteger bigInteger3 = this.f5279x;
            return new C9870Fp(bigInteger, bigInteger2, modMult(bigInteger3, bigInteger3));
        }

        @Override // org.bouncycastle.math.p154ec.ECFieldElement
        public ECFieldElement squareMinusProduct(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2) {
            BigInteger bigInteger = this.f5279x;
            BigInteger bigInteger2 = eCFieldElement.toBigInteger();
            BigInteger bigInteger3 = eCFieldElement2.toBigInteger();
            return new C9870Fp(this.f5277q, this.f5278r, modReduce(bigInteger.multiply(bigInteger).subtract(bigInteger2.multiply(bigInteger3))));
        }

        @Override // org.bouncycastle.math.p154ec.ECFieldElement
        public ECFieldElement squarePlusProduct(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2) {
            BigInteger bigInteger = this.f5279x;
            BigInteger bigInteger2 = eCFieldElement.toBigInteger();
            BigInteger bigInteger3 = eCFieldElement2.toBigInteger();
            return new C9870Fp(this.f5277q, this.f5278r, modReduce(bigInteger.multiply(bigInteger).add(bigInteger2.multiply(bigInteger3))));
        }

        @Override // org.bouncycastle.math.p154ec.ECFieldElement
        public ECFieldElement subtract(ECFieldElement eCFieldElement) {
            return new C9870Fp(this.f5277q, this.f5278r, modSubtract(this.f5279x, eCFieldElement.toBigInteger()));
        }

        @Override // org.bouncycastle.math.p154ec.ECFieldElement
        public BigInteger toBigInteger() {
            return this.f5279x;
        }
    }

    public abstract ECFieldElement add(ECFieldElement eCFieldElement);

    public abstract ECFieldElement addOne();

    public int bitLength() {
        return toBigInteger().bitLength();
    }

    public abstract ECFieldElement divide(ECFieldElement eCFieldElement);

    public byte[] getEncoded() {
        return BigIntegers.asUnsignedByteArray((getFieldSize() + 7) / 8, toBigInteger());
    }

    public abstract String getFieldName();

    public abstract int getFieldSize();

    public abstract ECFieldElement invert();

    public boolean isOne() {
        return bitLength() == 1;
    }

    public boolean isZero() {
        return toBigInteger().signum() == 0;
    }

    public abstract ECFieldElement multiply(ECFieldElement eCFieldElement);

    public ECFieldElement multiplyMinusProduct(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2, ECFieldElement eCFieldElement3) {
        return multiply(eCFieldElement).subtract(eCFieldElement2.multiply(eCFieldElement3));
    }

    public ECFieldElement multiplyPlusProduct(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2, ECFieldElement eCFieldElement3) {
        return multiply(eCFieldElement).add(eCFieldElement2.multiply(eCFieldElement3));
    }

    public abstract ECFieldElement negate();

    public abstract ECFieldElement sqrt();

    public abstract ECFieldElement square();

    public ECFieldElement squareMinusProduct(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2) {
        return square().subtract(eCFieldElement.multiply(eCFieldElement2));
    }

    public ECFieldElement squarePlusProduct(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2) {
        return square().add(eCFieldElement.multiply(eCFieldElement2));
    }

    public ECFieldElement squarePow(int i) {
        ECFieldElement eCFieldElement = this;
        for (int i2 = 0; i2 < i; i2++) {
            eCFieldElement = eCFieldElement.square();
        }
        return eCFieldElement;
    }

    public abstract ECFieldElement subtract(ECFieldElement eCFieldElement);

    public boolean testBitZero() {
        return toBigInteger().testBit(0);
    }

    public abstract BigInteger toBigInteger();

    public String toString() {
        return toBigInteger().toString(16);
    }
}
