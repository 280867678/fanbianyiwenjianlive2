package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.SM4Engine;
import org.bouncycastle.crypto.macs.GMac;
import org.bouncycastle.crypto.modes.GCMBlockCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;

public class SM4$GMAC extends BaseMac {
    public SM4$GMAC() {
        super(new GMac(new GCMBlockCipher(new SM4Engine())));
    }
}
