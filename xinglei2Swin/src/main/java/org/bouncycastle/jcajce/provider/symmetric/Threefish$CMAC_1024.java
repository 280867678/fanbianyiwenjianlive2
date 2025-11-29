package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.ThreefishEngine;
import org.bouncycastle.crypto.macs.CMac;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;

public class Threefish$CMAC_1024 extends BaseMac {
    public Threefish$CMAC_1024() {
        super(new CMac(new ThreefishEngine(1024)));
    }
}
