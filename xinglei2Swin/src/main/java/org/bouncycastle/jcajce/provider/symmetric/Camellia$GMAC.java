package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.CamelliaEngine;
import org.bouncycastle.crypto.macs.GMac;
import org.bouncycastle.crypto.modes.GCMBlockCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;

public class Camellia$GMAC extends BaseMac {
    public Camellia$GMAC() {
        super(new GMac(new GCMBlockCipher(new CamelliaEngine())));
    }
}
