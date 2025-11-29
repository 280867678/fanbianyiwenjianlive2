package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.SEEDEngine;
import org.bouncycastle.crypto.macs.CMac;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;

public class SEED$CMAC extends BaseMac {
    public SEED$CMAC() {
        super(new CMac(new SEEDEngine()));
    }
}
