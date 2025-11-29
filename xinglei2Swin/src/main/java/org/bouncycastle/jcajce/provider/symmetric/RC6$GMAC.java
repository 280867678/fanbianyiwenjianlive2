package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.RC6Engine;
import org.bouncycastle.crypto.macs.GMac;
import org.bouncycastle.crypto.modes.GCMBlockCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;

public class RC6$GMAC extends BaseMac {
    public RC6$GMAC() {
        super(new GMac(new GCMBlockCipher(new RC6Engine())));
    }
}
