package org.bouncycastle.math.ec;

import java.math.BigInteger;
import org.bouncycastle.util.Integers;

public class WNafL2RMultiplier extends AbstractECMultiplier {
    protected ECPoint multiplyPositive(ECPoint eCPoint, BigInteger bigInteger) {
        WNafPreCompInfo precompute = WNafUtil.precompute(eCPoint, WNafUtil.getWindowSize(bigInteger.bitLength()), true);
        ECPoint[] preComp = precompute.getPreComp();
        ECPoint[] preCompNeg = precompute.getPreCompNeg();
        int width = precompute.getWidth();
        int[] generateCompactWindowNaf = WNafUtil.generateCompactWindowNaf(width, bigInteger);
        eCPoint = eCPoint.getCurve().getInfinity();
        int length = generateCompactWindowNaf.length;
        if (length > 1) {
            ECPoint add;
            length--;
            int i = generateCompactWindowNaf[length];
            int i2 = i >> 16;
            i &= 65535;
            int abs = Math.abs(i2);
            ECPoint[] eCPointArr = i2 < 0 ? preCompNeg : preComp;
            if ((abs << 2) < (1 << width)) {
                int numberOfLeadingZeros = 32 - Integers.numberOfLeadingZeros(abs);
                int i3 = width - numberOfLeadingZeros;
                add = eCPointArr[((1 << (width - 1)) - 1) >>> 1].add(eCPointArr[(((abs ^ (1 << (numberOfLeadingZeros - 1))) << i3) + 1) >>> 1]);
                i -= i3;
            } else {
                add = eCPointArr[abs >>> 1];
            }
            eCPoint = add.timesPow2(i);
        }
        while (length > 0) {
            length--;
            width = generateCompactWindowNaf[length];
            i2 = width >> 16;
            eCPoint = eCPoint.twicePlus((i2 < 0 ? preCompNeg : preComp)[Math.abs(i2) >>> 1]).timesPow2(width & 65535);
        }
        return eCPoint;
    }
}
