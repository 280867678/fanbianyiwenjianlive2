package org.bouncycastle.math.ec;

import java.math.BigInteger;
import org.bouncycastle.math.ec.ECCurve.AbstractF2m;
import org.bouncycastle.math.raw.Nat;

public class ECCurve$F2m extends AbstractF2m {
    private static final int F2M_DEFAULT_COORDS = 6;
    private ECPoint$F2m infinity;
    private int k1;
    private int k2;
    private int k3;
    private int m;

    public ECCurve$F2m(int i, int i2, int i3, int i4, BigInteger bigInteger, BigInteger bigInteger2) {
        this(i, i2, i3, i4, bigInteger, bigInteger2, null, null);
    }

    public ECCurve$F2m(int i, int i2, int i3, int i4, BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4) {
        super(i, i2, i3, i4);
        this.m = i;
        this.k1 = i2;
        this.k2 = i3;
        this.k3 = i4;
        this.order = bigInteger3;
        this.cofactor = bigInteger4;
        this.infinity = new ECPoint$F2m(this, null, null);
        this.a = fromBigInteger(bigInteger);
        this.b = fromBigInteger(bigInteger2);
        this.coord = 6;
    }

    protected ECCurve$F2m(int i, int i2, int i3, int i4, ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2, BigInteger bigInteger, BigInteger bigInteger2) {
        super(i, i2, i3, i4);
        this.m = i;
        this.k1 = i2;
        this.k2 = i3;
        this.k3 = i4;
        this.order = bigInteger;
        this.cofactor = bigInteger2;
        this.infinity = new ECPoint$F2m(this, null, null);
        this.a = eCFieldElement;
        this.b = eCFieldElement2;
        this.coord = 6;
    }

    public ECCurve$F2m(int i, int i2, BigInteger bigInteger, BigInteger bigInteger2) {
        this(i, i2, 0, 0, bigInteger, bigInteger2, null, null);
    }

    public ECCurve$F2m(int i, int i2, BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4) {
        this(i, i2, 0, 0, bigInteger, bigInteger2, bigInteger3, bigInteger4);
    }

    protected ECCurve cloneCurve() {
        return new ECCurve$F2m(this.m, this.k1, this.k2, this.k3, this.a, this.b, this.order, this.cofactor);
    }

    public ECLookupTable createCacheSafeLookupTable(ECPoint[] eCPointArr, int i, int i2) {
        final int i3 = (this.m + 63) >>> 6;
        int i4 = 0;
        final int[] iArr = isTrinomial() ? new int[]{this.k1} : new int[]{this.k1, this.k2, this.k3};
        final long[] jArr = new long[((i2 * i3) * 2)];
        int i5 = 0;
        while (i4 < i2) {
            ECPoint eCPoint = eCPointArr[i + i4];
            ((ECFieldElement$F2m) eCPoint.getRawXCoord()).x.copyTo(jArr, i5);
            i5 += i3;
            ((ECFieldElement$F2m) eCPoint.getRawYCoord()).x.copyTo(jArr, i5);
            i5 += i3;
            i4++;
        }
        i4 = i2;
        return new AbstractECLookupTable() {
            private ECPoint createPoint(long[] jArr, long[] jArr2) {
                return ECCurve$F2m.this.createRawPoint(new ECFieldElement$F2m(ECCurve$F2m.this.m, iArr, new LongArray(jArr)), new ECFieldElement$F2m(ECCurve$F2m.this.m, iArr, new LongArray(jArr2)));
            }

            public int getSize() {
                return i4;
            }

            public ECPoint lookup(int i) {
                long[] create64 = Nat.create64(i3);
                long[] create642 = Nat.create64(i3);
                int i2 = 0;
                for (int i3 = 0; i3 < i4; i3++) {
                    int i4;
                    long j = (long) (((i3 ^ i) - 1) >> 31);
                    int i5 = 0;
                    while (true) {
                        i4 = i3;
                        if (i5 >= i4) {
                            break;
                        }
                        long j2 = create64[i5];
                        long[] jArr = jArr;
                        create64[i5] = j2 ^ (jArr[i2 + i5] & j);
                        create642[i5] = create642[i5] ^ (jArr[(i4 + i2) + i5] & j);
                        i5++;
                    }
                    i2 += i4 * 2;
                }
                return createPoint(create64, create642);
            }

            public ECPoint lookupVar(int i) {
                long[] create64 = Nat.create64(i3);
                long[] create642 = Nat.create64(i3);
                i = (i * i3) * 2;
                int i2 = 0;
                while (true) {
                    int i3 = i3;
                    if (i2 >= i3) {
                        return createPoint(create64, create642);
                    }
                    long[] jArr = jArr;
                    create64[i2] = jArr[i + i2];
                    create642[i2] = jArr[(i3 + i) + i2];
                    i2++;
                }
            }
        };
    }

    protected ECMultiplier createDefaultMultiplier() {
        return isKoblitz() ? new WTauNafMultiplier() : super.createDefaultMultiplier();
    }

    protected ECPoint createRawPoint(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2) {
        return new ECPoint$F2m(this, eCFieldElement, eCFieldElement2);
    }

    protected ECPoint createRawPoint(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2, ECFieldElement[] eCFieldElementArr) {
        return new ECPoint$F2m(this, eCFieldElement, eCFieldElement2, eCFieldElementArr);
    }

    public ECFieldElement fromBigInteger(BigInteger bigInteger) {
        return new ECFieldElement$F2m(this.m, this.k1, this.k2, this.k3, bigInteger);
    }

    public int getFieldSize() {
        return this.m;
    }

    public ECPoint getInfinity() {
        return this.infinity;
    }

    public int getK1() {
        return this.k1;
    }

    public int getK2() {
        return this.k2;
    }

    public int getK3() {
        return this.k3;
    }

    public int getM() {
        return this.m;
    }

    public boolean isTrinomial() {
        return this.k2 == 0 && this.k3 == 0;
    }

    public boolean supportsCoordinateSystem(int i) {
        return i == 0 || i == 1 || i == 6;
    }
}
