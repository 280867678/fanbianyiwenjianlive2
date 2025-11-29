package org.bouncycastle.math.ec;

import java.math.BigInteger;
import org.bouncycastle.math.ec.ECPoint.AbstractF2m;

public class WTauNafMultiplier extends AbstractECMultiplier {
    static final String PRECOMP_NAME = "bc_wtnaf";

    private static AbstractF2m multiplyFromWTnaf(AbstractF2m abstractF2m, byte[] bArr) {
        int i;
        ECCurve.AbstractF2m abstractF2m2 = (ECCurve.AbstractF2m) abstractF2m.getCurve();
        AbstractF2m[] preComp = ((WTauNafPreCompInfo) abstractF2m2.precompute(abstractF2m, PRECOMP_NAME, new WTauNafMultiplier$1(abstractF2m, abstractF2m2.getA().toBigInteger().byteValue()))).getPreComp();
        AbstractF2m[] abstractF2mArr = new AbstractF2m[preComp.length];
        for (i = 0; i < preComp.length; i++) {
            abstractF2mArr[i] = (AbstractF2m) preComp[i].negate();
        }
        AbstractF2m abstractF2m3 = (AbstractF2m) abstractF2m.getCurve().getInfinity();
        int i2 = 0;
        for (i = bArr.length - 1; i >= 0; i--) {
            i2++;
            byte b = bArr[i];
            if (b != (byte) 0) {
                abstractF2m3 = (AbstractF2m) abstractF2m3.tauPow(i2).add(b > (byte) 0 ? preComp[b >>> 1] : abstractF2mArr[(-b) >>> 1]);
                i2 = 0;
            }
        }
        return i2 > 0 ? abstractF2m3.tauPow(i2) : abstractF2m3;
    }

    private AbstractF2m multiplyWTnaf(AbstractF2m abstractF2m, ZTauElement zTauElement, byte b, byte b2) {
        return multiplyFromWTnaf(abstractF2m, Tnaf.tauAdicWNaf(b2, zTauElement, (byte) 4, BigInteger.valueOf(16), Tnaf.getTw(b2, 4), b == (byte) 0 ? Tnaf.alpha0 : Tnaf.alpha1));
    }

    protected ECPoint multiplyPositive(ECPoint eCPoint, BigInteger bigInteger) {
        if (eCPoint instanceof AbstractF2m) {
            AbstractF2m abstractF2m = (AbstractF2m) eCPoint;
            ECCurve.AbstractF2m abstractF2m2 = (ECCurve.AbstractF2m) abstractF2m.getCurve();
            int fieldSize = abstractF2m2.getFieldSize();
            byte byteValue = abstractF2m2.getA().toBigInteger().byteValue();
            byte mu = Tnaf.getMu(byteValue);
            return multiplyWTnaf(abstractF2m, Tnaf.partModReduction(bigInteger, fieldSize, byteValue, abstractF2m2.getSi(), mu, (byte) 10), byteValue, mu);
        }
        throw new IllegalArgumentException("Only ECPoint.AbstractF2m can be used in WTauNafMultiplier");
    }
}
