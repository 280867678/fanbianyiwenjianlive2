package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.DSTU7624Engine;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;

public class DSTU7624$ECB_512 extends BaseBlockCipher {
    public DSTU7624$ECB_512() {
        super(new DSTU7624Engine(512));
    }
}
