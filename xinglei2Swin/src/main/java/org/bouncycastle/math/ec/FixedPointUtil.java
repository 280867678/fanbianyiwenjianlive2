package org.bouncycastle.math.ec;

import java.math.BigInteger;

public class FixedPointUtil {
    public static final String PRECOMP_NAME = "bc_fixed_point";

    public static int getCombSize(ECCurve eCCurve) {
        BigInteger order = eCCurve.getOrder();
        return order == null ? eCCurve.getFieldSize() + 1 : order.bitLength();
    }

    public static FixedPointPreCompInfo getFixedPointPreCompInfo(PreCompInfo preCompInfo) {
        return preCompInfo instanceof FixedPointPreCompInfo ? (FixedPointPreCompInfo) preCompInfo : null;
    }

    public static FixedPointPreCompInfo precompute(final ECPoint eCPoint) {
        final ECCurve curve = eCPoint.getCurve();
        return (FixedPointPreCompInfo) curve.precompute(eCPoint, PRECOMP_NAME, new PreCompCallback() {
            private boolean checkExisting(FixedPointPreCompInfo fixedPointPreCompInfo, int i) {
                return fixedPointPreCompInfo != null && checkTable(fixedPointPreCompInfo.getLookupTable(), i);
            }

            private boolean checkTable(ECLookupTable eCLookupTable, int i) {
                return eCLookupTable != null && eCLookupTable.getSize() >= i;
            }

            public PreCompInfo precompute(PreCompInfo preCompInfo) {
                preCompInfo = preCompInfo instanceof FixedPointPreCompInfo ? (FixedPointPreCompInfo) preCompInfo : null;
                int combSize = FixedPointUtil.getCombSize(curve);
                int i = combSize > 250 ? 6 : 5;
                int i2 = 1 << i;
                if (checkExisting(preCompInfo, i2)) {
                    return preCompInfo;
                }
                int i3;
                combSize = ((combSize + i) - 1) / i;
                ECPoint[] eCPointArr = new ECPoint[(i + 1)];
                eCPointArr[0] = eCPoint;
                for (i3 = 1; i3 < i; i3++) {
                    eCPointArr[i3] = eCPointArr[i3 - 1].timesPow2(combSize);
                }
                eCPointArr[i] = eCPointArr[0].subtract(eCPointArr[1]);
                curve.normalizeAll(eCPointArr);
                ECPoint[] eCPointArr2 = new ECPoint[i2];
                eCPointArr2[0] = eCPointArr[0];
                for (i3 = i - 1; i3 >= 0; i3--) {
                    ECPoint eCPoint = eCPointArr[i3];
                    int i4 = 1 << i3;
                    for (int i5 = i4; i5 < i2; i5 += i4 << 1) {
                        eCPointArr2[i5] = eCPointArr2[i5 - i4].add(eCPoint);
                    }
                }
                curve.normalizeAll(eCPointArr2);
                PreCompInfo fixedPointPreCompInfo = new FixedPointPreCompInfo();
                fixedPointPreCompInfo.setLookupTable(curve.createCacheSafeLookupTable(eCPointArr2, 0, eCPointArr2.length));
                fixedPointPreCompInfo.setOffset(eCPointArr[i]);
                fixedPointPreCompInfo.setWidth(i);
                return fixedPointPreCompInfo;
            }
        });
    }
}
