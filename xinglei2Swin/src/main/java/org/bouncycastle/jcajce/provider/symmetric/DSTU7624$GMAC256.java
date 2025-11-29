package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.DSTU7624Engine;
import org.bouncycastle.crypto.macs.KGMac;
import org.bouncycastle.crypto.modes.KGCMBlockCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;

public class DSTU7624$GMAC256 extends BaseMac {
    public DSTU7624$GMAC256() {
        super(new KGMac(new KGCMBlockCipher(new DSTU7624Engine(256)), 256));
    }
}
