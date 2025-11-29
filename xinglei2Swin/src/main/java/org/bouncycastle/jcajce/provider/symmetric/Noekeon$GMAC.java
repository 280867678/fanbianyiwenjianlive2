package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.NoekeonEngine;
import org.bouncycastle.crypto.macs.GMac;
import org.bouncycastle.crypto.modes.GCMBlockCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;

public class Noekeon$GMAC extends BaseMac {
    public Noekeon$GMAC() {
        super(new GMac(new GCMBlockCipher(new NoekeonEngine())));
    }
}
