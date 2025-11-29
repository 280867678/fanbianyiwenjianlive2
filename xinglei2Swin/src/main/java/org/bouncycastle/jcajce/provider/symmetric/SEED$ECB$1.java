package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.engines.SEEDEngine;
import org.bouncycastle.jcajce.provider.symmetric.util.BlockCipherProvider;

class SEED$ECB$1 implements BlockCipherProvider {
    SEED$ECB$1() {
    }

    public BlockCipher get() {
        return new SEEDEngine();
    }
}
