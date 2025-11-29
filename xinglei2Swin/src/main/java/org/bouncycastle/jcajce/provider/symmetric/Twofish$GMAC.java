package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.TwofishEngine;
import org.bouncycastle.crypto.macs.GMac;
import org.bouncycastle.crypto.modes.GCMBlockCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;

public class Twofish$GMAC extends BaseMac {
    public Twofish$GMAC() {
        super(new GMac(new GCMBlockCipher(new TwofishEngine())));
    }
}
