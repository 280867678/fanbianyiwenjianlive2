package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.SEEDEngine;
import org.bouncycastle.crypto.macs.GMac;
import org.bouncycastle.crypto.modes.GCMBlockCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;

public class SEED$GMAC extends BaseMac {
    public SEED$GMAC() {
        super(new GMac(new GCMBlockCipher(new SEEDEngine())));
    }
}
