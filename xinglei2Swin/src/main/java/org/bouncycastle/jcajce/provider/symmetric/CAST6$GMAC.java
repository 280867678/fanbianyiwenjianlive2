package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.CAST6Engine;
import org.bouncycastle.crypto.macs.GMac;
import org.bouncycastle.crypto.modes.GCMBlockCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;

public class CAST6$GMAC extends BaseMac {
    public CAST6$GMAC() {
        super(new GMac(new GCMBlockCipher(new CAST6Engine())));
    }
}
