package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.ARIAEngine;
import org.bouncycastle.crypto.macs.GMac;
import org.bouncycastle.crypto.modes.GCMBlockCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;

public class ARIA$GMAC extends BaseMac {
    public ARIA$GMAC() {
        super(new GMac(new GCMBlockCipher(new ARIAEngine())));
    }
}
