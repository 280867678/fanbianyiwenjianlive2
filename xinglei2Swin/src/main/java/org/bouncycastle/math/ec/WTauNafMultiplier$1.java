package org.bouncycastle.math.ec;

import org.bouncycastle.math.ec.ECPoint.AbstractF2m;

class WTauNafMultiplier$1 implements PreCompCallback {
    final /* synthetic */ byte val$a;
    final /* synthetic */ AbstractF2m val$p;

    WTauNafMultiplier$1(AbstractF2m abstractF2m, byte b) {
        this.val$p = abstractF2m;
        this.val$a = b;
    }

    public PreCompInfo precompute(PreCompInfo preCompInfo) {
        if (preCompInfo instanceof WTauNafPreCompInfo) {
            return preCompInfo;
        }
        preCompInfo = new WTauNafPreCompInfo();
        preCompInfo.setPreComp(Tnaf.getPreComp(this.val$p, this.val$a));
        return preCompInfo;
    }
}
