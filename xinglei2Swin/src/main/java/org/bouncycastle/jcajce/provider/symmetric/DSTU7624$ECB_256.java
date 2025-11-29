package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.DSTU7624Engine;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;

public class DSTU7624$ECB_256 extends BaseBlockCipher {
    public DSTU7624$ECB_256() {
        super(new DSTU7624Engine(256));
    }
}
