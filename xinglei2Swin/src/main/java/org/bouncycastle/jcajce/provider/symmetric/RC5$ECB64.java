package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.RC564Engine;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;

public class RC5$ECB64 extends BaseBlockCipher {
    public RC5$ECB64() {
        super(new RC564Engine());
    }
}
