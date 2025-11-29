package org.bouncycastle.math.ec;

import java.math.BigInteger;

public abstract class AbstractECMultiplier implements ECMultiplier {
    protected ECPoint checkResult(ECPoint eCPoint) {
        return ECAlgorithms.implCheckResult(eCPoint);
    }

    public ECPoint multiply(ECPoint eCPoint, BigInteger bigInteger) {
        int signum = bigInteger.signum();
        if (signum != 0) {
            if (!eCPoint.isInfinity()) {
                eCPoint = multiplyPositive(eCPoint, bigInteger.abs());
                if (signum <= 0) {
                    eCPoint = eCPoint.negate();
                }
                return checkResult(eCPoint);
            }
        }
        return eCPoint.getCurve().getInfinity();
    }

    protected abstract ECPoint multiplyPositive(ECPoint eCPoint, BigInteger bigInteger);
}
