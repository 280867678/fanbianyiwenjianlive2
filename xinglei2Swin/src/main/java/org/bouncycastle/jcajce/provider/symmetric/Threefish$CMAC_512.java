package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.ThreefishEngine;
import org.bouncycastle.crypto.macs.CMac;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;

public class Threefish$CMAC_512 extends BaseMac {
    public Threefish$CMAC_512() {
        super(new CMac(new ThreefishEngine(512)));
    }
}
